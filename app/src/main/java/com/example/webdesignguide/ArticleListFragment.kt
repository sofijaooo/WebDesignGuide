package com.example.webdesignguide

import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.core.os.bundleOf
import androidx.core.widget.doAfterTextChanged
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout
import com.google.android.material.switchmaterial.SwitchMaterial

class ArticleListFragment : Fragment(R.layout.fragment_list) {
    private val vm: ArticleViewModel by activityViewModels()
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val list = view.findViewById<RecyclerView>(R.id.list)
        val refresh = view.findViewById<SwipeRefreshLayout>(R.id.refresh)
        val empty = view.findViewById<TextView>(R.id.empty)
        val adapter = ArticleAdapter { article ->
            findNavController().navigate(R.id.detailFragment, bundleOf("articleId" to article.id))
        }
        list.layoutManager = LinearLayoutManager(requireContext())
        list.adapter = adapter
        val search = view.findViewById<EditText>(R.id.search)
        search.setText(vm.query)
        search.doAfterTextChanged { vm.search(it.toString()) }
        val favorites = view.findViewById<SwitchMaterial>(R.id.favorites)
        favorites.isChecked = vm.favorites
        favorites.setOnCheckedChangeListener { _, checked -> vm.onlyFavorites(checked) }
        val filters = view.findViewById<com.google.android.material.chip.ChipGroup>(R.id.categories)
        filters.check(when (vm.category) { "UI" -> R.id.filterUi; "UX" -> R.id.filterUx; else -> R.id.filterAll })
        filters.setOnCheckedStateChangeListener { _, ids ->
            vm.selectCategory(when (ids.firstOrNull()) { R.id.filterUi -> "UI"; R.id.filterUx -> "UX"; else -> "Усі" })
        }
        view.findViewById<View>(R.id.palette).setOnClickListener { findNavController().navigate(R.id.paletteFragment) }
        refresh.setOnRefreshListener { vm.reload() }
        vm.visible.observe(viewLifecycleOwner) { adapter.submitList(it); empty.visibility = if (it.isEmpty()) View.VISIBLE else View.GONE }
        vm.loading.observe(viewLifecycleOwner) { refresh.isRefreshing = it }
        vm.error.observe(viewLifecycleOwner) { if (it != null) Toast.makeText(requireContext(), it, Toast.LENGTH_LONG).show() }
    }
}
