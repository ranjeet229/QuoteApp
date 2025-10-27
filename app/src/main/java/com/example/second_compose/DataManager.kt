package com.example.second_compose

import android.content.Context
import androidx.compose.runtime.mutableStateOf
import com.example.second_compose.models.Qote
import com.google.gson.Gson

object DataManager {

    var data = emptyArray<Qote>()
    var currentQuote: Qote? = null

    var currentPage = mutableStateOf(Pages.LISTING)
    var isDataLoaded = mutableStateOf(false)
    //file read...
    fun loadAssetsFromFile(context: Context){
        val inputStream = context.assets.open("quotes.json")
        val size:Int = inputStream.available()
        val buffer = ByteArray(size)
        inputStream.read(buffer)
        inputStream.close()
        val json = String(buffer, Charsets.UTF_8)
        val gson = Gson()
        data = gson.fromJson(json, Array<Qote>::class.java)
        isDataLoaded.value = true
    }
    fun switchPages(quote: Qote?){
        if(currentPage.value == Pages.LISTING){
            currentQuote = quote
            currentPage.value = Pages.DETAIL
        }else{
            currentPage.value = Pages.LISTING
        }
    }
}