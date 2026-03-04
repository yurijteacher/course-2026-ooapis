package ua.com.kneu.unit10.structural.adapter.v1;

public class UserAdapter extends User implements UserDetail{

    @Override
    public String getUser() {
        return getUsername();
    }
    @Override
    public String getPass() {
        return getPassword();
    }

}
