package ru.practicum.android.diploma.search.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
fun Search(onNavClick: () -> Unit) {
    Column {
        Text("search")
        Button(onClick = onNavClick) {
            Text("To filters")
        }
    }
}
