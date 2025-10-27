package com.example.second_compose.screens

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import com.example.second_compose.models.Qote

@Composable
fun QuoteList(data: Array<Qote>, onClick: ( quote :Qote) -> Unit) {
    LazyColumn (content = {
        items(data){
            Quotelistitems(quote = it, onClick)
        }
    })
}
