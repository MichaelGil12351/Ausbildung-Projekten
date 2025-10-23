package com.ebootis.spring_boot.controllers;

import com.ebootis.spring_boot.model.Article;
import com.ebootis.spring_boot.model.Location;
import com.ebootis.spring_boot.service.location.LocationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("api/location")
public class LocationCtrl {


//    @Autowired
//    private LocationService m_locationService;

//    @GetMapping("/all")
//    public ResponseEntity<List<Location>> listAllAutors(){
//        List<Location> locations = m_locationService.listLocation();
//        return new ResponseEntity<>(locations, HttpStatus.OK);
//    }
}
