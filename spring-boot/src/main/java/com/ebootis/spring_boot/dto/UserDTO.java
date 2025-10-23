package com.ebootis.spring_boot.dto;

import com.ebootis.spring_boot.model.User;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class UserDTO {
    private Integer id;
    private String username;
    private String password;
    private String rol;

    public UserDTO(User p_user) {
//        this.id = p_user.getId();
        this.username = p_user.getUsername();
//        this.password = p_user.getPassword();
        this.rol = p_user.getRole();
    }
}
