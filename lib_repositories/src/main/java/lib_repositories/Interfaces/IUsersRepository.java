
package lib_repositories.Interfaces;

import lib_domain.Entities.Users;
import java.util.List;
import javax.persistence.EntityManagerFactory;

public interface IUsersRepository
{
    void setEntityManagerFactory(EntityManagerFactory entityManagerFactory);
    
    List<Users> Select() throws Exception;
    List<Users> Where(Users entity) throws Exception;
    Users Insert(Users entity) throws Exception;
    Users Update(Users entity) throws Exception;
    Users Delete(Users entity) throws Exception;
}