package fr.eni.eni_shop.dao

import fr.eni.eni_shop.dao.memory.ArticleDaoMemoryImpl

abstract class DaoFactory {
    companion object {
        fun createArticleDao(type: DaoType) : ArticleDao {
            val dao: ArticleDao
            when(type) {
                DaoType.MEMORY -> dao = ArticleDaoMemoryImpl()
                DaoType.NETWORK -> TODO()
            }
            return dao
        }
    }
}