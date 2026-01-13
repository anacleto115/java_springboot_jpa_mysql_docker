
package lib_domain.Entities;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Column;
import javax.persistence.Table;

@Entity
@Table(name = "users")
public class Users 
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int Id = 0;
    
    @Column(name = "name", nullable = false, length = 150)
    private String Name = null;
    
    @Column(name = "password", nullable = false, length = 150)
    private String Password = null;
    
    @Column(name = "active", nullable = false)
    private boolean Active = false;
    
    
    public Users() { }

    
    public void setId(int v) { Id = v; }
    public int getId() { return Id; }
    
    public void setName(String v) { Name = v; }
    public String getName() { return Name; }
    
    public void setPassword(String v) { Password = v; }
    public String getPassword() { return Password; }
    
    public void setActive(boolean v) { Active = v; }
    public boolean getActive() { return Active; }
}
