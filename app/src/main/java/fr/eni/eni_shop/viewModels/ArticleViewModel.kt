package fr.eni.eni_shop.viewModels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.CreationExtras
import fr.eni.eni_shop.bo.Article
import fr.eni.eni_shop.dao.ArticleDao
import fr.eni.eni_shop.repository.ArticleRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.launch

class ArticleViewModel(
    private val articleRepository : ArticleDao
) : ViewModel() {
    val categories = listOf<String>("men's clothing", "women's clothing", "other")
    private val _selectedCategories = MutableStateFlow<List<String>>(emptyList())
    val selectedCategories = _selectedCategories.asStateFlow()
    private val _articles = MutableStateFlow<List<Article>>(emptyList())
    val articles = _articles.asStateFlow()
    private var _filteredArticles = MutableStateFlow<List<Article>>(emptyList())
    val filteredArticles = _filteredArticles.asStateFlow()

    init {
        _articles.value = articleRepository.findAll()
        _filteredArticles.value = _articles.value
    }

    fun addCategoryFilter(category : String) {
        viewModelScope.launch {
            _selectedCategories.value += category
            refreshSelectedArticles()
        }
    }
    fun removeCategoryFilter(category : String) {
        viewModelScope.launch {
            _selectedCategories.value = _selectedCategories.value.filter { it != category }
            refreshSelectedArticles()
        }
    }

    fun refreshSelectedArticles() {
        viewModelScope.launch {
            _filteredArticles.value =
                if (selectedCategories.value.size == 0) articles.value
                else articles.value.filter {
                    it.category in selectedCategories.value
                }
        }
    }

    companion object {
        val Factory = object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(modelClass: Class<T>, extras: CreationExtras): T {
                val application = checkNotNull(
                    extras[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY]
                )
                return ArticleViewModel(
                    ArticleRepository()
                ) as T
            }
        }
    }
}