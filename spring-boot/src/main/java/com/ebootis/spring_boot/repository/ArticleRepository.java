package com.ebootis.spring_boot.repository;

import com.ebootis.spring_boot.model.Article;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ArticleRepository extends JpaRepository<Article,Integer> {

}
