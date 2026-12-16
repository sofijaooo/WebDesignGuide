package com.example.webdesignguide

import android.app.Application
import android.os.AsyncTask
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.LiveData

@Suppress("DEPRECATION")
class ArticleViewModel(app: Application) : AndroidViewModel(app) {
    private val repository = ArticleRepository(app)
    private val _articles = MutableLiveData<List<Article>>(emptyList())
    val articles: LiveData<List<Article>> = _articles
    private val _visible = MutableLiveData<List<Article>>(emptyList())
    val visible: LiveData<List<Article>> = _visible
    val loading = MutableLiveData(false)
    val error = MutableLiveData<String?>(null)
    var query = ""
        private set
    var favorites = false
        private set
    var category = "Усі"
        private set
    init { reload() }
    fun selectCategory(value: String) { category = value; publish() }
    fun search(text: String) { query = text; publish() }
    fun onlyFavorites(value: Boolean) { favorites = value; publish() }
    private fun publish() { _visible.value = ArticleRules.filter(_articles.value.orEmpty(), query, favorites, category) }
    fun reload() = execute(null)
    fun toggle(id: Int) = execute(id)
    private fun execute(id: Int?) {
        if (loading.value == true) return
        loading.value = true
        error.value = null
        object : AsyncTask<Unit, Unit, Result<List<Article>>>() {
            override fun doInBackground(vararg params: Unit): Result<List<Article>> = runCatching {
                if (id != null) repository.toggle(id)
                repository.getAll()
            }
            override fun onPostExecute(result: Result<List<Article>>) {
                result.onSuccess { _articles.value = it; publish() }
                    .onFailure { error.value = "Помилка завантаження: ${it.message}" }
                loading.value = false
            }
        }.execute()
    }
}
