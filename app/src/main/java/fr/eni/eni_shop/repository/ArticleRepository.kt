package fr.eni.eni_shop.repository

import fr.eni.eni_shop.bo.Article
import fr.eni.eni_shop.dao.ArticleDao
import fr.eni.eni_shop.dao.DaoFactory
import fr.eni.eni_shop.dao.DaoType

class ArticleRepository (
    private val articleDao : ArticleDao = DaoFactory.createArticleDao(DaoType.MEMORY)
) : ArticleDao {

    override fun findAll() : List<Article> {
        return articleDao.findAll()
    }

    override fun findById(id: Long): Article? {
        return articleDao.findById(id)
    }

    override fun insert(article: Article): Long {
        return  articleDao.insert(article)
    }
}