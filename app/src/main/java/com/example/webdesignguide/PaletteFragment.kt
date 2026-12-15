package com.example.webdesignguide
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.ViewCompositionStrategy
import androidx.compose.ui.unit.dp
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
class PaletteFragment : Fragment() {
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View = ComposeView(requireContext()).apply {
        setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed)
        setContent {
            MaterialTheme {
                var index by remember { mutableIntStateOf(0) }
                val colors = listOf(Color(0xFF405C9C), Color(0xFF286B53), Color(0xFF93506E))
                val names = listOf("Синя", "Зелена", "Рожева")
                val color by animateColorAsState(colors[index], label = "palette")
                Surface(Modifier.fillMaxSize()) {
                    Column(Modifier.padding(24.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
                        Button(onClick = { findNavController().popBackStack() }) { Text("Назад") }
                        Text("Колірні палітри", style = MaterialTheme.typography.headlineMedium)
                        Text(names[index])
                        Box(Modifier.fillMaxWidth().height(180.dp).background(color))
                        Button(onClick = { index = (index + 1) % colors.size }) { Text("Змінити колір") }
                    }
                }
            }
        }
    }
}
