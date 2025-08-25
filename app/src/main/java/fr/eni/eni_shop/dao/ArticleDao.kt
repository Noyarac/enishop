package fr.eni.eni_shop.dao

import fr.eni.eni_shop.bo.Article

interface ArticleDao {

    fun findAll() : List<Article>
    fun findById(id : Long) : Article?
    fun insert(article: Article) : Long
}