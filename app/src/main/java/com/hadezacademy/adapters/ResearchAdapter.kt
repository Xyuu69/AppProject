package com.hadezacademy.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.hadezacademy.R
import com.hadezacademy.models.Research
import android.widget.TextView
import com.google.android.material.chip.Chip

class ResearchAdapter(private val researchList: List<Research>) : RecyclerView.Adapter<ResearchAdapter.ResearchViewHolder>() {

    inner class ResearchViewHolder(itemView: android.view.View) : RecyclerView.ViewHolder(itemView) {
        private val tvTitle: TextView = itemView.findViewById(R.id.tv_title)
        private val tvContent: TextView = itemView.findViewById(R.id.tv_content)
        private val tvAuthor: TextView = itemView.findViewById(R.id.tv_author)
        private val tvDate: TextView = itemView.findViewById(R.id.tv_date)
        private val chipCoinName: Chip = itemView.findViewById(R.id.chip_coin_name)
        private val chipAnalysis: Chip = itemView.findViewById(R.id.chip_analysis)

        fun bind(research: Research) {
            tvTitle.text = research.title
            tvContent.text = research.content
            tvAuthor.text = "by ${research.author}"
            
            val dateFormat = android.text.format.DateFormat.getDateFormat(itemView.context)
            tvDate.text = dateFormat.format(java.util.Date(research.createdAt))
            
            chipCoinName.text = "${research.coinName} (${research.coinSymbol})"
            chipAnalysis.text = research.analysis
            
            // Add animation
            itemView.animation = android.view.animation.AnimationUtils.loadAnimation(
                itemView.context,
                R.anim.fade_in_scale
            )
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ResearchViewHolder {
        val itemView = LayoutInflater.from(parent.context).inflate(
            R.layout.item_research,
            parent,
            false
        )
        return ResearchViewHolder(itemView)
    }

    override fun onBindViewHolder(holder: ResearchViewHolder, position: Int) {
        holder.bind(researchList[position])
    }

    override fun getItemCount(): Int = researchList.size
}
