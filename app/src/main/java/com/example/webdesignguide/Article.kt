package com.example.webdesignguide

data class Article(val id: Int, val title: String, val category: String, val body: String, val favorite: Boolean = false)

object ArticleRules {
    fun filter(items: List<Article>, query: String, favorites: Boolean, category: String = "Усі"): List<Article> {
        val q = query.trim()
        return items.filter { a ->
            (!favorites || a.favorite) && (category == "Усі" || a.category == category) && (a.title.contains(q, true) || a.category.contains(q, true))
        }
    }
}
