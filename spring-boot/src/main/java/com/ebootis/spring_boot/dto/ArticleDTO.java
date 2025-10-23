package com.ebootis.spring_boot.dto;

import com.ebootis.spring_boot.model.Article;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class ArticleDTO {

    private Integer id;
    private String name;
    private String description;
    private String form;
    private Integer price;

    public ArticleDTO(Article p_article) {
        this.id = p_article.getId();
        this.name = p_article.getName();
        this.description = p_article.getDescription();
        this.form = p_article.getForm();
        this.price = p_article.getPrice();
    }
}