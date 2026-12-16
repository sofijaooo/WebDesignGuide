package com.example.webdesignguide
import org.junit.Assert.assertEquals
import org.junit.Test
class ArticleRulesTest {
    private val items = listOf(Article(1,"Типографіка","UI","Текст",true), Article(2,"Навігація","UX","Меню"))
    @Test fun emptyQueryReturnsAll() = assertEquals(2, ArticleRules.filter(items,"",false).size)
    @Test fun caseInsensitiveSearch() = assertEquals(listOf(1), ArticleRules.filter(items," ТИПО ",false).map { it.id })
    @Test fun categorySearch() = assertEquals(listOf(2), ArticleRules.filter(items,"ux",false).map { it.id })
    @Test fun favoritesOnly() = assertEquals(listOf(1), ArticleRules.filter(items,"",true).map { it.id })
    @Test fun combinedFilters() = assertEquals(0, ArticleRules.filter(items,"UX",true).size)
    @Test fun missingQuery() = assertEquals(0, ArticleRules.filter(items,"xyz",false).size)
    @Test fun categoryFilter() = assertEquals(listOf(2), ArticleRules.filter(items,"",false,"UX").map { it.id })
}
