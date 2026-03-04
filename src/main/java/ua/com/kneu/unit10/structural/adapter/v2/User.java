package ua.com.kneu.unit10.structural.adapter.v2;

import lombok.*;
import ua.com.kneu.unit10.structural.adapter.v1.UserDetail;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString

public class User implements UserDetail {

    private String username;
    private String password;


    @Override
    public String getUser() {
        return username;
    }

    @Override
    public String getPass() {
        return password;
    }
}
