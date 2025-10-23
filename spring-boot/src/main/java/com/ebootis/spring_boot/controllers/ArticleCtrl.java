package com.ebootis.spring_boot.controllers;

import com.ebootis.spring_boot.dto.ArticleDTO;
import com.ebootis.spring_boot.service.article.ArticleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("api/article")
public class ArticleCtrl {

    @Autowired
    private ArticleService m_articleService;

    @PostMapping
    public ResponseEntity<ArticleDTO> createArticle(@RequestBody ArticleDTO articleDTO) {
        ArticleDTO created = m_articleService.createDTO(articleDTO);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }
    @GetMapping("/all")
    public ResponseEntity<List<ArticleDTO>> listAllArticle(){
        List<ArticleDTO> articles = m_articleService.getAllDTO();
        return new ResponseEntity<>(articles, HttpStatus.OK);
    }
    @GetMapping("/{id}")
    public ResponseEntity<ArticleDTO> getArticleById(@PathVariable Integer id) {
        Optional<ArticleDTO> articleDTO = m_articleService.getDTOById(id);

        if (articleDTO.isPresent()) {
            return ResponseEntity.ok(articleDTO.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
