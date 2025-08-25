package fr.eni.eni_shop.dao.memory

import fr.eni.eni_shop.bo.Article
import fr.eni.eni_shop.dao.ArticleDao
import java.util.Date

private const val TAG = "ArticleDAOMemoryImpl"

class ArticleDaoMemoryImpl : ArticleDao {
    companion object {
        private val articlesInMemory: MutableList<Article> = mutableListOf<Article>(
            Article(
                id = 1,
                name = "Fjallraven - Foldsack No. 1 Backpack, Fits 15 Laptops",
                description = "Your perfect pack for everyday use and walks in the forest. Stash your laptop (up to 15 inches) in the padded sleeve, your everyday",
                price = 109.95,
                urlImage = "https://i.imgur.com/cHddUCu.jpeg",
                category = "women's clothing",
                date = Date()
            ),
            Article(
                id = 2,
                name = "Mens Casual Premium Slim Fit T-Shirts",
                description = "Slim-fitting style, contrast raglan long sleeve, three-button henley placket, light weight & soft fabric for breathable and comfortable wearing. And Solid stitched shirts with round neck made for durability and a great fit for casual fashion wear and diehard baseball fans. The Henley style round neckline includes a three-button placket.",
                price = 22.3,
                urlImage = "https://i.imgur.com/cHddUCu.jpeg",
                category = "men's clothing",
                date = Date()
            ),
            Article(
                id = 3,
                name = "Mens Cotton Jacket",
                description = "great outerwear jackets for Spring/Autumn/Winter, suitable for many occasions, such as working, hiking, camping, mountain/rock climbing, cycling, traveling or other outdoors. Good gift choice for you or your family member. A warm hearted love to Father, husband or son in this thanksgiving or Christmas Day.",
                price = 55.99,
                urlImage = "https://i.imgur.com/cHddUCu.jpeg",
                category = "men's clothing",
                date = Date(),
            )
        )
    }

    override fun findAll() : List<Article> {
        return articlesInMemory
    }

    override fun findById(id: Long): Article? {
        return articlesInMemory.find{ article -> article.id == id  }
    }

    override fun insert(article: Article): Long {
        val id = (articlesInMemory.maxOfOrNull { article -> article.id } ?: 0) + 1
        article.id = id
        articlesInMemory.add(article)
        return id
    }
}