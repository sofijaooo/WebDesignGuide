package com.example.webdesignguide

import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView

class ArticleAdapter(private val click: (Article) -> Unit) : ListAdapter<Article, ArticleAdapter.Holder>(object : DiffUtil.ItemCallback<Article>() {
    override fun areItemsTheSame(a: Article, b: Article) = a.id == b.id
    override fun areContentsTheSame(a: Article, b: Article) = a == b
}) {
    class Holder(val text: TextView) : RecyclerView.ViewHolder(text)
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): Holder {
        val text = TextView(parent.context).apply {
            val pad = (16 * resources.displayMetrics.density).toInt()
            setPadding(pad, pad, pad, pad); textSize = 19f
            layoutParams = RecyclerView.LayoutParams(-1, -2)
        }
        return Holder(text)
    }
    override fun onBindViewHolder(holder: Holder, position: Int) {
        val article = getItem(position)
        holder.text.text = "${if (article.favorite) "★ " else ""}${article.title}\n${article.category}"
        holder.text.setOnClickListener { click(article) }
    }
}
