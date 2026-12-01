package ru.practicum.android.diploma.search.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
fun Search(onFilterClick: () -> Unit, onJobClick: () -> Unit) {
    Column {
        Text("search")
        Button(onClick = onFilterClick) {
            Text("To filters")
        }
        Button(onClick = onJobClick) {
            Text("To details")
        }
    }
}
