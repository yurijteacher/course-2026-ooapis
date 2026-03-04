package ua.com.kneu.unit9.association.many_to_many.v1;

import java.util.Date;

public class RolesHasUsers {

    private Roles roles;
    private User user;
    private String description;
    private Date creationDate;

    public Date getCreationDate() {
        return creationDate;
    }

    public void setCreationDate(Date creationDate) {
        this.creationDate = creationDate;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public RolesHasUsers() {
    }

    public RolesHasUsers(Roles roles, User user) {
        this.roles = roles;
        this.user = user;
    }

    public Roles getRoles() {
        return roles;
    }

    public void setRoles(Roles roles) {
        this.roles = roles;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}
