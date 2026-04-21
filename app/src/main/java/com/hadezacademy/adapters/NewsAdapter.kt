package com.hadezacademy.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.hadezacademy.R
import com.hadezacademy.models.News
import android.widget.TextView

class NewsAdapter(private val newsList: List<News>) : RecyclerView.Adapter<NewsAdapter.NewsViewHolder>() {

    inner class NewsViewHolder(itemView: android.view.View) : RecyclerView.ViewHolder(itemView) {
        private val tvTitle: TextView = itemView.findViewById(R.id.tv_title)
        private val tvContent: TextView = itemView.findViewById(R.id.tv_content)
        private val tvAuthor: TextView = itemView.findViewById(R.id.tv_author)
        private val tvDate: TextView = itemView.findViewById(R.id.tv_date)

        fun bind(news: News) {
            tvTitle.text = news.title
            tvContent.text = news.content
            tvAuthor.text = "by ${news.author}"
            
            val dateFormat = android.text.format.DateFormat.getDateFormat(itemView.context)
            tvDate.text = dateFormat.format(java.util.Date(news.createdAt))
            
            // Add animation
            itemView.animation = android.view.animation.AnimationUtils.loadAnimation(
                itemView.context,
                R.anim.fade_in_scale
            )
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NewsViewHolder {
        val itemView = LayoutInflater.from(parent.context).inflate(
            R.layout.item_news,
            parent,
            false
        )
        return NewsViewHolder(itemView)
    }

    override fun onBindViewHolder(holder: NewsViewHolder, position: Int) {
        holder.bind(newsList[position])
    }

    override fun getItemCount(): Int = newsList.size
}
