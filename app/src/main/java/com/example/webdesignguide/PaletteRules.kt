package com.example.webdesignguide

data class DesignPalette(val name: String, val colors: List<String>)

object PaletteRules {
    val palettes = listOf(
        DesignPalette("Natural Green", listOf("#173F35", "#286B53", "#83AE92", "#D9E8D5", "#F5F5EF")),
        DesignPalette("Ocean Blue", listOf("#142B4A", "#405C9C", "#8CA9D5", "#DCE7F5", "#F5F8FC")),
        DesignPalette("Warm Sand", listOf("#49352A", "#A15F3E", "#D4A574", "#EDDCC8", "#FAF5EE")),
        DesignPalette("Soft Rose", listOf("#47263A", "#93506E", "#CE92AA", "#F1D9E2", "#FFF6F8"))
    )
    fun next(index: Int): Int = (index + 1) % palettes.size
    fun previous(index: Int): Int = (index + palettes.size - 1) % palettes.size
}
