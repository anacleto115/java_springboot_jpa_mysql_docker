
package ut_presentation.Repositories;

import lib_domain.Entities.Users;
import java.util.List;
import lib_repositories.Interfaces.IConnection;
import lib_repositories.Implementations.Connection;
import lib_repositories.Interfaces.IUsersRepository;
import lib_repositories.Implementations.UsersRepository;
import lib_repositories.Implementations.AuditsRepository;
import org.junit.Test;
import org.springframework.util.Assert;
import ut_presentation.Core.EntitiesCore;

public class UsersTest 
{
    private IUsersRepository IRepository = null;
    private List<Users> list = null;
    private Users entity = null;

    public UsersTest() throws Exception
    {
        IConnection IConnection = new Connection();
        IRepository = new UsersRepository(IConnection, 
            new AuditsRepository(IConnection));
    }
    
    @Test
    public void Execute() throws Exception
    {
        Assert.isTrue(Insert());
        Assert.isTrue(Where());
        Assert.isTrue(Update());
        Assert.isTrue(Select());
        Assert.isTrue(Delete());
    }
    
    private boolean Select() throws Exception
    {
        this.list = this.IRepository.Select();
        return !list.isEmpty();
    }
    
    private boolean Where() throws Exception
    {
        this.list = this.IRepository.Where(this.entity);
        return !list.isEmpty();
    }
    
    private boolean Insert() throws Exception
    {
        this.entity = EntitiesCore.Users();
        this.entity = (Users)this.IRepository.Insert(this.entity);
        return true;
    }
    
    private boolean Update() throws Exception
    {
        this.entity.setActive(false);
        this.entity = (Users)this.IRepository.Update(this.entity);
        return true;
    }
    
    private boolean Delete() throws Exception
    {
        this.entity = (Users)this.IRepository.Delete(this.entity);
        return true;
    }
}