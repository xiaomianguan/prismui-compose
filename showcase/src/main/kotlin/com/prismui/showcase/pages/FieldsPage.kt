package com.prismui.showcase.pages

import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.runtime.Composable
import com.prismui.*
import com.prismui.icons.GlyphIcon
import com.prismui.icons.Glyphs
import com.prismui.showcase.ShowcaseScaffold

@Composable
fun FieldsPage() {
    val name = rememberTextFieldState("Ada Lovelace")
    val empty = rememberTextFieldState()
    val error = rememberTextFieldState("not an email")
    val counted = rememberTextFieldState("Hello")
    val money = rememberTextFieldState("42")
    val disabled = rememberTextFieldState()
    val filled = rememberTextFieldState()
    val secret = rememberTextFieldState("hunter2")
    val query = rememberTextFieldState("prism")
    ShowcaseScaffold("Fields") {
        TextField(name)
        TextField(empty, decoration = InputDecoration(hintText = "Hint text", helperText = "Helper text under the field"))
        TextField(error, decoration = InputDecoration(errorText = "Enter a valid email"))
        TextField(counted, maxLength = 20)
        TextField(money, decoration = InputDecoration(prefixText = "$ ", suffixText = "USD", prefixIcon = { GlyphIcon(Glyphs.search) }))
        TextField(disabled, enabled = false, decoration = InputDecoration(hintText = "Disabled"))
        FilledInputTheme { TextField(filled, decoration = InputDecoration(hintText = "Filled field")) }
        SecretTextFormField(secret)
        SearchField(fill = Theme.colorScheme.surfaceContainerHighest)
        SearchField(state = query)
    }
}
