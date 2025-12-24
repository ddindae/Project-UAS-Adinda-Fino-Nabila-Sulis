package com.example.project260.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.ImageView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.project260.databinding.ViewholderPicBinding

class PicAdapter (val items: List<String>, private val onImageSelected:(String)-> Unit):
RecyclerView.Adapter<PicAdapter.ViewHolder>(){
    private var selectedPosition=-1
    private var lastSelectedPosition=-1
    class ViewHolder(val binding: ViewholderPicBinding):
    RecyclerView.ViewHolder(binding.root)



    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): PicAdapter.ViewHolder {
        val binding= ViewholderPicBinding.inflate(LayoutInflater.from(parent.context), parent, false)
    return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: PicAdapter.ViewHolder, position: Int) {
        val item=items[position]
        holder.binding.pic.loadImage(item)
        holder.binding.root.setOnClickListener {
            val position=position
            if(position!= RecyclerView.NO_POSITION){
                lastSelectedPosition=selectedPosition
                selectedPosition=position
                notifyItemChanged(lastSelectedPosition)
                notifyItemChanged(selectedPosition)
                onImageSelected(item)
            }
        }
    }

    override fun getItemCount(): Int = items.size
    fun ImageView.loadImage(url: String){
        Glide.with(this.context)
            .load(url)
            .into(this)
    }

}