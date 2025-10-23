package com.ebootis.spring_boot.service.user;

import com.ebootis.spring_boot.dto.UserDTO;

import java.util.List;

public interface UserService {
    UserDTO createUser(UserDTO user);
    List<UserDTO> getAllUser();
}
