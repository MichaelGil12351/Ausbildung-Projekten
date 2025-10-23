package com.ebootis.spring_boot.service.article;

import com.ebootis.spring_boot.dto.ArticleDTO;
import com.ebootis.spring_boot.mapper.Mapper;
import com.ebootis.spring_boot.model.Article;
import com.ebootis.spring_boot.repository.ArticleRepository;
import com.ebootis.spring_boot.service.generic.CombinedGenericServiceImpl;
import org.springframework.stereotype.Service;
@Service
public class ArticleServiceImpl extends CombinedGenericServiceImpl<Article, ArticleDTO, Integer> implements ArticleService{

    public ArticleServiceImpl(ArticleRepository repository, Mapper<Article, ArticleDTO> mapper) {
        super(repository, mapper);
    }

}
