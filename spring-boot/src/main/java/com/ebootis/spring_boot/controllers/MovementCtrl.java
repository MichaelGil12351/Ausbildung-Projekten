package com.ebootis.spring_boot.controllers;

import com.ebootis.spring_boot.model.Article;
import com.ebootis.spring_boot.model.Movement;
import com.ebootis.spring_boot.service.movement.MovementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("api/movement")
public class MovementCtrl {

//    @Autowired
//    private MovementService m_movementService;
//
//    @GetMapping("/all")
//    public ResponseEntity<List<Movement>> listAllAutors(){
//        List<Movement> articles = m_movementService.listMovement();
//        return new ResponseEntity<>(articles, HttpStatus.OK);
//    }
}
