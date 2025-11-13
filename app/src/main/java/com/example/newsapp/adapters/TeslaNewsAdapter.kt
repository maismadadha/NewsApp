package com.example.newsapp.adapters

import android.util.Log
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.newsapp.R
import com.example.newsapp.databinding.ItemNewsBinding
import com.example.newsapp.pojo.Article
import com.example.newsapp.pojo.NewsResponse

class TeslaNewsAdapter(
    var articles: List<Article>,
    var listener: NewsListener
) :
    RecyclerView.Adapter<TeslaNewsAdapter.ViewHolder>() {


    inner class ViewHolder(val binding: ItemNewsBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemNewsBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        // to current item
        val article = articles[position]
        // set data to views
        holder.binding.tvTitle.text = article.title
        //pic from url
        Glide.with(holder.itemView.context)
            .load(article.urlToImage)
            .placeholder(R.drawable.placeholder)
            .into(holder.binding.NewsImage)

        holder.itemView.setOnClickListener {
            listener.onNewsClick(article)
        }
        holder.binding.tvTitle.setOnClickListener {
            listener.onTitleClick(article.title)
        }


    }

    override fun getItemCount(): Int {
        Log.d("SIZZEEE", articles.size.toString())
        return articles.size
    }

}