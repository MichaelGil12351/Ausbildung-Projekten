package com.ebootis.spring_boot.mapper;

import com.ebootis.spring_boot.dto.ArticleDTO;
import com.ebootis.spring_boot.model.Article;
import org.springframework.stereotype.Component;

@Component
public class ArticleMapper implements Mapper<Article, ArticleDTO>{
    @Override
    public ArticleDTO toDTO(Article p_articleEntity) {
        if (p_articleEntity == null) return null;
        ArticleDTO articleDTO = new ArticleDTO();
        articleDTO.setName(p_articleEntity.getName());
        articleDTO.setDescription(p_articleEntity.getDescription());
        articleDTO.setForm(p_articleEntity.getForm());
        articleDTO.setPrice(p_articleEntity.getPrice());
        return articleDTO;
    }

    @Override
    public Article toEntity(ArticleDTO p_articleDTO) {
        if (p_articleDTO == null) return null;
        Article article = new Article();
        article.setName(p_articleDTO.getName());
        article.setDescription(p_articleDTO.getDescription());
        article.setForm(p_articleDTO.getForm());
        article.setPrice(p_articleDTO.getPrice());
        return article;
    }
}
