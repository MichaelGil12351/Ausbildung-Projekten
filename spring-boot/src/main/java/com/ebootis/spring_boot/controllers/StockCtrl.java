package com.ebootis.spring_boot.controllers;

import com.ebootis.spring_boot.model.Article;
import com.ebootis.spring_boot.service.stock.StockService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("api/stock")
public class StockCtrl {

//    @Autowired
//    private StockService m_stockService;

//    @GetMapping("/all")
//    public ResponseEntity<List<Article>> listAllAutors(){
//        List<Article> articles = m_articleService.allArticle();
//        return new ResponseEntity<>(articles, HttpStatus.OK);
//    }


}
