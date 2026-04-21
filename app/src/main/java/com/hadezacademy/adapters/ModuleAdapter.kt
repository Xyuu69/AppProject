package com.hadezacademy.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.hadezacademy.R
import com.hadezacademy.models.Module
import android.widget.TextView
import com.google.android.material.chip.Chip

class ModuleAdapter(private val moduleList: List<Module>) : RecyclerView.Adapter<ModuleAdapter.ModuleViewHolder>() {

    inner class ModuleViewHolder(itemView: android.view.View) : RecyclerView.ViewHolder(itemView) {
        private val tvTitle: TextView = itemView.findViewById(R.id.tv_title)
        private val tvDescription: TextView = itemView.findViewById(R.id.tv_description)
        private val tvAuthor: TextView = itemView.findViewById(R.id.tv_author)
        private val chipCategory: Chip = itemView.findViewById(R.id.chip_category)
        private val chipPremium: Chip = itemView.findViewById(R.id.chip_premium)

        fun bind(module: Module) {
            tvTitle.text = module.title
            tvDescription.text = module.description
            tvAuthor.text = "by ${module.author}"
            
            chipCategory.text = module.category
            
            if (module.isPremium) {
                chipPremium.visibility = android.view.View.VISIBLE
            } else {
                chipPremium.visibility = android.view.View.GONE
            }
            
            // Add animation
            itemView.animation = android.view.animation.AnimationUtils.loadAnimation(
                itemView.context,
                R.anim.fade_in_scale
            )
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ModuleViewHolder {
        val itemView = LayoutInflater.from(parent.context).inflate(
            R.layout.item_module,
            parent,
            false
        )
        return ModuleViewHolder(itemView)
    }

    override fun onBindViewHolder(holder: ModuleViewHolder, position: Int) {
        holder.bind(moduleList[position])
    }

    override fun getItemCount(): Int = moduleList.size
}
