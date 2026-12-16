package com.example.webdesignguide
import org.junit.Assert.*
import org.junit.Test
class PaletteRulesTest {
    @Test fun nextChangesPalette() = assertEquals(1, PaletteRules.next(0))
    @Test fun nextWraps() = assertEquals(0, PaletteRules.next(PaletteRules.palettes.lastIndex))
    @Test fun previousWraps() = assertEquals(PaletteRules.palettes.lastIndex, PaletteRules.previous(0))
    @Test fun validColors() = assertTrue(PaletteRules.palettes.all { it.colors.size == 5 && it.colors.all { hex -> hex.matches(Regex("#[0-9A-F]{6}")) } })
    @Test fun distinctPalettes() = assertEquals(PaletteRules.palettes.size, PaletteRules.palettes.map { it.colors }.distinct().size)
}
