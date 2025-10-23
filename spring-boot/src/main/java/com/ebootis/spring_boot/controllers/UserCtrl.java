package com.ebootis.spring_boot.controllers;

import com.ebootis.spring_boot.dto.UserDTO;
import com.ebootis.spring_boot.service.user.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/user")
public class UserCtrl {

    @Autowired
    private UserService m_userService;

    @PostMapping
    public ResponseEntity<UserDTO> createUser(@RequestBody UserDTO p_userDTO) {
        UserDTO created = m_userService.createUser(p_userDTO);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }
    @GetMapping("/all")
    public ResponseEntity<List<UserDTO>> listAllUsers(){
        List<UserDTO> articles = m_userService.getAllUser();
        return new ResponseEntity<>(articles, HttpStatus.OK);
    }

}
