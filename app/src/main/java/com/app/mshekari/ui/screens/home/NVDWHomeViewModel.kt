package com.app.mshekari.ui.screens.home

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

data class ArticleCard(
    val id: Int,
    val title: String,
    val description: String,
    val imageUrl: String
)

class NVDWHomeViewModel : ViewModel() {

    private val _articles = MutableStateFlow<List<ArticleCard>>(emptyList())
    val articles: StateFlow<List<ArticleCard>> = _articles.asStateFlow()

    init {
        loadArticles()
    }

    private fun loadArticles() {
        val dummyData =
            listOf(
                ArticleCard(
                    1,
                    "Biophilic Design: Greenery Indoors",
                    "Discover how plants and natural materials are reshaping modern home interiors.",
                    "https://images.unsplash.com/photo-1618221195710-dd6b41faaea6?auto=format&fit=crop&q=80&w=800"
                ),
                ArticleCard(
                    2,
                    "Outdoor Kitchens Are Having a Moment",
                    "From pizza ovens to alfresco fridges, outdoor cooking is the upgrade worth making.",
                    "https://images.unsplash.com/photo-1506905925346-21bda4d32df4?auto=format&fit=crop&q=80&w=800"
                ),
                ArticleCard(
                    3,
                    "The Quiet Home: Noise-Reducing Tech",
                    "How modern appliances with brushless motors and insulated drums are making homes calmer.",
                    "https://images.unsplash.com/photo-1556909211-36987daf7b4d?auto=format&fit=crop&q=80&w=800"
                ),
                ArticleCard(
                    4,
                    "Water Efficiency at Home",
                    "Smart dishwashers, eco-washers, and pressure washers that save hundreds of litres yearly.",
                    "https://images.unsplash.com/photo-1585771724684-38269d6639fd?auto=format&fit=crop&q=80&w=800"
                )
            )
        _articles.value = dummyData
    }

    fun getArticle(id: Int): ArticleCard? {
        return articles.value.find { it.id == id }
    }
}
