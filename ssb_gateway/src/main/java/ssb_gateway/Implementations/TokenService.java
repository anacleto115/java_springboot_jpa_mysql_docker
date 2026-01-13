
package ssb_gateway.Implementations;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import javax.persistence.EntityManagerFactory;
import lib_domain.Core.Convertions;
import lib_domain.Core.JsonHelper;
import lib_domain.Entities.Users;
import lib_repositories.Interfaces.IUsersRepository;
import lib_repositories.Interfaces.IUsersTokenRepository;
import org.springframework.core.env.Environment;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ssb_gateway.Core.Configuration;

@RestController
@RequestMapping("/Token")
public class TokenService
{
    private Environment environment = null;
    private IUsersRepository IRepository = null;
    
    public TokenService(Environment environment, IUsersRepository iRepository) 
    {
        this.environment = environment;
        this.IRepository = iRepository;
        
        EntityManagerFactory entityManagerFactory = Configuration.getEntityManagerFactory(environment);
        this.IRepository.setEntityManagerFactory(entityManagerFactory);
    }
    
    @PostMapping("/Version")
    public String Version(@RequestBody String income, @RequestHeader("Authorization") String authorization) 
    {
        HashMap<String, Object> response = new HashMap<String, Object>();
        try
        {            
            if (!((IUsersTokenRepository)this.IRepository)
                .CheckCode(authorization, environment.getProperty("app.secret")))
            {
                response.put("Error", "lbNotAutentication");
                return JsonHelper.ConvertToString(response);
            }
            
            HashMap<String, Object> data = JsonHelper.ConvertToObject(income);
            
            response.put("Version", environment.getProperty("app.version"));
            response.put("Response", "OK");
            response.put("Date", Convertions.DateToString(new Date()));
            return JsonHelper.ConvertToString(response);
        }
        catch (Exception ex)
        {
            response.put("Error", ex.toString());
            return JsonHelper.ConvertToString(response);
        }
    }
    
    @PostMapping("/Authenticate")
    public String Authenticate(@RequestBody String income) 
    {
        HashMap<String, Object> response = new HashMap<String, Object>();
        try
        {
            HashMap<String, Object> data = JsonHelper.ConvertToObject(income);
            Users entity = JsonHelper.ConvertToClass(data.get("Entity").toString(), Users.class);
            
            List<Users> list = this.IRepository.Where(entity);
            if (list.isEmpty())
            {
                response.put("Error", "lbMissingInformation");
                return JsonHelper.ConvertToString(response);
            }
            entity = list.get(0);
            response.put("Token", ((IUsersTokenRepository)this.IRepository)
                .CreateCode(entity, environment.getProperty("app.secret")));
            
            response.put("Response", "OK");
            response.put("Date", Convertions.DateToString(new Date()));
            return JsonHelper.ConvertToString(response);
        }
        catch (Exception ex)
        {
            response.put("Error", ex.toString());
            return JsonHelper.ConvertToString(response);
        }
    }
}