package com.example.newsapp.adapters

import com.example.newsapp.pojo.Article

interface NewsListener {
    fun onNewsClick(article: Article)
    fun onTitleClick(title: String)
}