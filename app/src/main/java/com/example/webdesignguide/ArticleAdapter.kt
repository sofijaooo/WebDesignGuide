package com.example.webdesignguide

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView

class ArticleAdapter(private val click: (Article) -> Unit) : ListAdapter<Article, ArticleAdapter.Holder>(object : DiffUtil.ItemCallback<Article>() {
    override fun areItemsTheSame(a: Article, b: Article) = a.id == b.id
    override fun areContentsTheSame(a: Article, b: Article) = a == b
}) {
    class Holder(view: View) : RecyclerView.ViewHolder(view) {
        val title: TextView = view.findViewById(R.id.cardTitle)
        val category: TextView = view.findViewById(R.id.cardCategory)
        val preview: TextView = view.findViewById(R.id.cardPreview)
        val symbol: TextView = view.findViewById(R.id.cardSymbol)
    }
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): Holder = Holder(LayoutInflater.from(parent.context).inflate(R.layout.item_article, parent, false))
    override fun onBindViewHolder(holder: Holder, position: Int) {
        val a = getItem(position)
        holder.title.text = if (a.favorite) "★ ${a.title}" else a.title
        holder.category.text = "${a.category} · ${maxOf(1, (a.body.split(Regex("\\s+")).size + 179) / 180)} хв читання"
        holder.preview.text = a.body.substringAfter('\n').substringBefore("\n\n")
        holder.symbol.text = listOf("Aa", "◉", "▦", "▯", "↗", "✓", "≡", "◇").getOrElse(a.id - 1) { "•" }
        holder.itemView.setOnClickListener { click(a) }
    }
}
