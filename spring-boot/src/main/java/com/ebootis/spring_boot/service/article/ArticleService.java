package com.ebootis.spring_boot.service.article;

import com.ebootis.spring_boot.dto.ArticleDTO;
import com.ebootis.spring_boot.model.Article;
import com.ebootis.spring_boot.service.generic.CombinedGenericService;


public interface ArticleService extends CombinedGenericService<Article,ArticleDTO,Integer> {

}
