
package ssb_services.Implementations;

import java.util.Date;
import java.util.HashMap;
import javax.persistence.EntityManagerFactory;
import lib_domain.Core.Convertions;
import lib_domain.Core.JsonHelper;
import lib_domain.Entities.Products;
import lib_repositories.Interfaces.IProductsRepository;
import lib_repositories.Interfaces.IUsersRepository;
import lib_repositories.Interfaces.IUsersTokenRepository;
import org.springframework.core.env.Environment;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ssb_services.Core.Configuration;

@RestController
@RequestMapping("/Products")
public class ProductsService
{      
    private Environment environment = null;
    private IProductsRepository IRepository = null;
    private IUsersRepository IUsersRepository = null;
    
    public ProductsService(Environment environment, IProductsRepository iRepository, IUsersRepository iUsersRepository) 
    {
        this.environment = environment;
        this.IRepository = iRepository;
        this.IUsersRepository = iUsersRepository;
        
        EntityManagerFactory entityManagerFactory = Configuration.getEntityManagerFactory(environment);
        this.IRepository.setEntityManagerFactory(entityManagerFactory);
        this.IUsersRepository.setEntityManagerFactory(entityManagerFactory);
    }
    
    @GetMapping("/Select") 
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
            
            HashMap<String, Object> data = JsonHelper.ConvertToObject(income);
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
    
    @PostMapping("/Where")
    public String Where(@RequestBody String income, @RequestHeader("Authorization") String authorization) 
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
            
            HashMap<String, Object> data = JsonHelper.ConvertToObject(income);
            Products entity = JsonHelper.ConvertToClass(data.get("Entity").toString(), Products.class);
            
            response.put("Entities", 
                JsonHelper.ConvertToString(this.IRepository.Where(entity)));
            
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
    
    @PostMapping("/Insert") 
    public String Insert(@RequestBody String income, @RequestHeader("Authorization") String authorization) 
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
            
            HashMap<String, Object> data = JsonHelper.ConvertToObject(income);
            Products entity = JsonHelper.ConvertToClass(data.get("Entity").toString(), Products.class);
            
            response.put("Entity", 
           JsonHelper.ClassToString(this.IRepository.Insert(entity)));
            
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
    
    @PutMapping("/Update") 
    public String Update(@RequestBody String income, @RequestHeader("Authorization") String authorization) 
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
            
            HashMap<String, Object> data = JsonHelper.ConvertToObject(income);
            Products entity = JsonHelper.ConvertToClass(data.get("Entity").toString(), Products.class);
            
            response.put("Entity", 
           JsonHelper.ClassToString(this.IRepository.Update(entity)));
            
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
    
    @DeleteMapping("/Delete") 
    public String Delete(@RequestBody String income, @RequestHeader("Authorization") String authorization) 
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
            
            HashMap<String, Object> data = JsonHelper.ConvertToObject(income);
            Products entity = JsonHelper.ConvertToClass(data.get("Entity").toString(), Products.class);
            
            response.put("Entity", 
           JsonHelper.ClassToString(this.IRepository.Delete(entity)));
            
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