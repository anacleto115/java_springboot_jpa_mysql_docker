
package ssb_gateway.Implementations;

import java.util.Date;
import java.util.HashMap;
import javax.persistence.EntityManagerFactory;
import lib_domain.Core.Convertions;
import lib_domain.Core.JsonHelper;
import lib_repositories.Interfaces.IApisRepository;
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
@RequestMapping("/Apis")
public class ApisService
{
    private Environment environment = null;
    private IApisRepository IRepository = null;
    private IUsersRepository IUsersRepository = null;
    
    public ApisService(Environment environment, IApisRepository iRepository, IUsersRepository iUsersRepository) 
    {
        this.environment = environment;
        this.IRepository = iRepository;
        this.IUsersRepository = iUsersRepository;
        
        EntityManagerFactory entityManagerFactory = Configuration.getEntityManagerFactory(environment);
        this.IRepository.setEntityManagerFactory(entityManagerFactory);
        this.IUsersRepository.setEntityManagerFactory(entityManagerFactory);
    }
    
    @PostMapping("/Select")  
    public String Select(@RequestBody String income, @RequestHeader("Authorization") String authorization)
    {
        HashMap<String, Object> response = new HashMap<String, Object>();
        try
        {
            if (!((IUsersTokenRepository)this.IUsersRepository)
                .CheckCode(authorization, environment.getProperty("app.secret")))
            {
                response.put("Error", "lbNotAutentication");
                return JsonHelper.ConvertToString(response);
            }
            
            response.put("Entities", 
           JsonHelper.ConvertToString(this.IRepository.Select()));
            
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