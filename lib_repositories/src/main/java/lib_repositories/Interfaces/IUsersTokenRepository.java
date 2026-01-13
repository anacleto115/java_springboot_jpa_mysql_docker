
package lib_repositories.Interfaces;

import javax.persistence.EntityManagerFactory;
import lib_domain.Entities.Users;

public interface IUsersTokenRepository
{
    void setEntityManagerFactory(EntityManagerFactory entityManagerFactory);
    
    String CreateCode(Users entity, String code) throws Exception;
    boolean CheckCode(String data, String code) throws Exception;
}