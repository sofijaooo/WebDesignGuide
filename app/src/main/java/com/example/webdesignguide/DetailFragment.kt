package com.example.webdesignguide
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
class DetailFragment : Fragment(R.layout.fragment_detail) {
    private val vm: ArticleViewModel by activityViewModels()
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val id = requireArguments().getInt("articleId")
        val button = view.findViewById<Button>(R.id.favorite)
        button.setOnClickListener { vm.toggle(id) }
        view.findViewById<View>(R.id.back).setOnClickListener { findNavController().popBackStack() }
        vm.articles.observe(viewLifecycleOwner) { items ->
            val a = items.find { it.id == id }
            view.findViewById<TextView>(R.id.title).text = a?.title ?: "Статтю не знайдено"
            view.findViewById<TextView>(R.id.category).text = a?.category.orEmpty()
            val text = android.text.SpannableString(a?.body.orEmpty())
            val pattern = Regex("(?m)(?:\\A|(?<=\\n\\n))[^\\n]+")
            pattern.findAll(text).forEach { match ->
                text.setSpan(android.text.style.StyleSpan(android.graphics.Typeface.BOLD), match.range.first, match.range.last + 1, android.text.Spanned.SPAN_EXCLUSIVE_EXCLUSIVE)
            }
            view.findViewById<TextView>(R.id.body).text = text
            button.text = if (a?.favorite == true) "Видалити з обраного" else "Додати до обраного"
            button.isEnabled = a != null && vm.loading.value != true
        }
        vm.loading.observe(viewLifecycleOwner) { button.isEnabled = !it && vm.articles.value.orEmpty().any { a -> a.id == id } }
    }
}
