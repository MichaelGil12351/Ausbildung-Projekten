package com.ebootis.spring_boot.controllers;

import com.ebootis.spring_boot.model.Article;
import com.ebootis.spring_boot.model.Process;
import com.ebootis.spring_boot.service.process.ProcessService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("api/process")
public class ProcessCtrl {

//    @Autowired
//    private ProcessService m_processService;

   // @GetMapping("/all")
    //public ResponseEntity<List<Process>> listAllAutors(){
//        List<Process> processes = m_processService.();
      //  return new ResponseEntity<>(processes, HttpStatus.OK);
    //}
}
