package com.example.webdesignguide

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.ViewCompositionStrategy
import androidx.compose.ui.unit.dp
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController

class PaletteFragment : Fragment() {
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View = ComposeView(requireContext()).apply {
        setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed)
        setContent {
            MaterialTheme(colorScheme = lightColorScheme(primary = Color(0xFF405C9C))) {
                var index by rememberSaveable { mutableIntStateOf(0) }
                val palette = PaletteRules.palettes[index]
                val context = LocalContext.current
                val roles = listOf("Текст", "Основний", "Акцент", "Поверхня", "Фон")
                Surface(Modifier.fillMaxSize()) {
                    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        TextButton(onClick = { findNavController().popBackStack() }) { Text("← Назад") }
                        Text("Колірні палітри", style = MaterialTheme.typography.headlineMedium)
                        Text("${index + 1} / ${PaletteRules.palettes.size} · ${palette.name}", style = MaterialTheme.typography.titleMedium)
                        Text("Натисніть на відтінок, щоб скопіювати HEX-код.")
                        palette.colors.forEachIndexed { i, hex ->
                            val shade by animateColorAsState(Color(android.graphics.Color.parseColor(hex)), label = "shade$i")
                            Row(Modifier.fillMaxWidth().height(68.dp).clip(RoundedCornerShape(12.dp)).background(shade).clickable {
                                val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                                clipboard.setPrimaryClip(ClipData.newPlainText("HEX", hex))
                                Toast.makeText(context, "Скопійовано $hex", Toast.LENGTH_SHORT).show()
                            }.padding(16.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                                val ink = if (i < 2) Color.White else Color(0xFF17212B)
                                Text(roles[i], color = ink)
                                Text(hex, color = ink)
                            }
                        }
                        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            OutlinedButton(onClick = { index = PaletteRules.previous(index) }, modifier = Modifier.weight(1f)) { Text("Попередня") }
                            Button(onClick = { index = PaletteRules.next(index) }, modifier = Modifier.weight(1f)) { Text("Наступна") }
                        }
                    }
                }
            }
        }
    }
}
