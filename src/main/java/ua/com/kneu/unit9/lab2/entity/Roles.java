package ua.com.kneu.unit9.lab2.entity;

import java.util.HashSet;
import java.util.Set;

public class Roles {

    private Long id;
    private String name; // USER, MANAGER, ADMIN

    private Set<Users> users =  new HashSet<>();

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Set<Users> getUsers() {
        return users;
    }

    public void setUsers(Set<Users> users) {
        this.users = users;
    }
}
