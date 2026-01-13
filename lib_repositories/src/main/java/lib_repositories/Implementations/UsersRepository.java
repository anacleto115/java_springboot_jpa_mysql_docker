
package lib_repositories.Implementations;

import java.util.HashMap;
import lib_domain.Entities.Audits;
import lib_domain.Entities.Users;
import lib_repositories.Interfaces.IConnection;
import lib_repositories.Interfaces.IUsersRepository;
import java.util.List;
import javax.persistence.EntityManagerFactory;
import lib_repositories.Interfaces.IAuditsRepository;
import lib_repositories.Interfaces.IUsersTokenRepository;
import org.springframework.stereotype.Component;
import com.nimbusds.jose.*;
import com.nimbusds.jose.crypto.*;
import com.nimbusds.jwt.*;
import java.util.Date;

@Component
public class UsersRepository implements IUsersRepository, IUsersTokenRepository
{
    private IConnection IConnection = null;
    private IAuditsRepository IAuditsRepository = null;
    
    public UsersRepository(IConnection iConnection, IAuditsRepository iAuditsRepository)
    {
        this.IConnection = iConnection;
        this.IAuditsRepository = iAuditsRepository;
    }

    @Override
    public void setEntityManagerFactory(EntityManagerFactory entityManagerFactory) 
    {
        this.IConnection.setEntityManagerFactory(entityManagerFactory);
    }

    @Override
    public List<Users> Select() throws Exception
    {
        List list = this.IConnection.Select(Users.class);
        this.IAuditsRepository.Insert(
            new Audits("Users.Select", ""));
        return list;
    }

    @Override
    public List<Users> Where(Users entity) throws Exception
    {
        if (Validate(entity))
            throw new Exception("lbMissingInformation");
        
        String where = "SELECT x FROM Users x WHERE x.Name = :name AND x.Password = :password AND x.Active = 1";
        HashMap<String, Object> parameters = new HashMap<String, Object>();
        parameters.put("name", entity.getName());
        parameters.put("password", entity.getPassword());
        List list = this.IConnection.Where(Users.class, where, parameters);
        this.IAuditsRepository.Insert(
            new Audits("Users.Where", ""));
        return list;
    }

    @Override
    public Users Insert(Users entity) throws Exception
    {
        if (Validate(entity))
            throw new Exception("lbMissingInformation");

        if (entity.getId() != 0)
            throw new Exception("lbWasSaved");

        entity = (Users)this.IConnection.Insert(entity);
        this.IAuditsRepository.Insert(
            new Audits("Users.Insert", String.valueOf(entity.getId())));
        return entity;
    }

    @Override
    public Users Update(Users entity) throws Exception
    {
        if (Validate(entity))
            throw new Exception("lbMissingInformation");

        if (entity.getId() == 0)
            throw new Exception("lbWasNotSaved");

        entity = (Users)this.IConnection.Update(entity);
        this.IAuditsRepository.Insert(
            new Audits("Users.Update", String.valueOf(entity.getId())));
        return entity;
    }

    @Override
    public Users Delete(Users entity) throws Exception
    {
        if (Validate(entity))
            throw new Exception("lbMissingInformation");

        if (entity.getId() == 0)
            throw new Exception("lbWasNotSaved");

        entity = (Users)this.IConnection.Delete(Users.class,entity.getId());
        this.IAuditsRepository.Insert(
            new Audits("Users.Delete", String.valueOf(entity.getId())));
        return entity;
    }

    @Override
    public String CreateCode(Users entity, String code) throws Exception 
    {
        long durationMillis = (60 * 1000) * 60; // 1 hour
        Date now = new Date();
        Date expiration = new Date(now.getTime() + durationMillis);

        JWTClaimsSet claimsSet = new JWTClaimsSet.Builder()
            .subject(entity.getName())
            .issueTime(now)
            .expirationTime(expiration)
            .build();

        SignedJWT signedJWT = new SignedJWT(
            new JWSHeader(JWSAlgorithm.HS256),
            claimsSet
        );

        JWSSigner signer = new MACSigner(code);
        signedJWT.sign(signer);

        return signedJWT.serialize();     
    }
    
    @Override
    public boolean CheckCode(String data, String code) throws Exception
    {
        SignedJWT signedJWT = SignedJWT.parse(data);
        MACVerifier verifier = new MACVerifier(code);
        Date expirationTime = signedJWT.getJWTClaimsSet().getExpirationTime();
        Date now = new Date();
        if (!signedJWT.verify(verifier) ||
            now.after(expirationTime)) 
            return false;
        String name = signedJWT.getJWTClaimsSet().getSubject();
        
        String where = "SELECT x FROM Users x WHERE x.Name = :name AND x.Active = 1";
        HashMap<String, Object> parameters = new HashMap<String, Object>();
        parameters.put("name", name);
        return !this.IConnection.Where(Users.class, where, parameters).isEmpty();
    }

    private boolean Validate(Users entity) 
    {
        return entity == null ||
            entity.getName() == null ||
            entity.getPassword() == null;
    }
}