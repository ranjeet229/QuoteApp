package com.example.second_compose.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.second_compose.models.Qote

@Composable
fun QuoteListScreen(
    data: Array<Qote>,
    onClick: (quote:Qote) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(top = 48.dp, start = 8.dp, end = 8.dp)
    ) {
        Text(
            text = "Quotes App",
            modifier = Modifier
                .padding(bottom = 16.dp)
                .fillMaxWidth(),
            style = MaterialTheme.typography.headlineSmall
        )

        QuoteList(data = data, onClick)
    }
}
