
package ut_presentation.Connections;

import lib_domain.Entities.Users;
import lib_repositories.Implementations.Connection;
import lib_repositories.Interfaces.IConnection;
import java.util.List;
import org.junit.Test;
import org.springframework.util.Assert;
import ut_presentation.Core.EntitiesCore;

public class UsersTest 
{
    private IConnection IConnection = null;
    private List<Users> list = null;
    private Users entity = null;

    public UsersTest() throws Exception
    {
        IConnection = new Connection();
    }
    
    @Test
    public void Execute()
    {
        Assert.isTrue(Insert());
        Assert.isTrue(Update());
        Assert.isTrue(Select());
        Assert.isTrue(Delete());
    }
    
    private boolean Insert()
    {
        this.entity = EntitiesCore.Users();
        this.entity = (Users)this.IConnection.Insert(this.entity);
        return true;
    }
    
    private boolean Update()
    {
        this.entity.setActive(false);
        this.entity = (Users)this.IConnection.Update(this.entity);
        return true;
    }
    
    private boolean Select()
    {
        this.list = this.IConnection.Select(Users.class);
        return !list.isEmpty();
    }
    
    private boolean Delete()
    {
        this.entity = (Users)this.IConnection.Delete(
            Users.class, this.entity.getId());
        return true;
    }
}