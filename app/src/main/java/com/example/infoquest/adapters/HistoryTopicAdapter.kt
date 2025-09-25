package com.example.infoquest.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.infoquest.R
import com.example.infoquest.data.HistoryTopic

class HistoryTopicAdapter(
    private var topics: List<HistoryTopic>,
    private val onClick: (HistoryTopic) -> Unit
) : RecyclerView.Adapter<HistoryTopicAdapter.HistoryTopicViewHolder>() {

    // Make sure these drawables exist with the exact names
    // (Your earlier code used "buddism" without the 'h')
    private val localImages = intArrayOf(
        R.drawable.buddism1,
        R.drawable.buddism2,
        R.drawable.buddism3,
        R.drawable.buddism4,
        R.drawable.buddism5
    )

    inner class HistoryTopicViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val thumbnail: ImageView = view.findViewById(R.id.iv_topic_thumbnail)
        val title: TextView = view.findViewById(R.id.tv_topic_title)
        val duration: TextView = view.findViewById(R.id.tv_topic_duration)
        val rating: TextView = view.findViewById(R.id.tv_topic_rating)
        val typeIcon: ImageView = view.findViewById(R.id.iv_topic_type)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): HistoryTopicViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_history_topic, parent, false)
        return HistoryTopicViewHolder(view)
    }

    override fun onBindViewHolder(holder: HistoryTopicViewHolder, position: Int) {
        val topic = topics[position]

        holder.title.text = topic.title
        holder.duration.text = topic.duration
        holder.rating.text = topic.rating.toString()

        // Type icon
        when (topic.type) {
            "Video" -> holder.typeIcon.setImageResource(R.drawable.ic_play_circle)
            "Audio" -> holder.typeIcon.setImageResource(R.drawable.ic_headphones)
            "Article" -> holder.typeIcon.setImageResource(R.drawable.ic_article)
            else -> holder.typeIcon.setImageResource(R.drawable.ic_play_circle)
        }

        holder.thumbnail.scaleType = ImageView.ScaleType.CENTER_CROP

        // Stable key so each row keeps the same random image
        val stableKey = "${topic.title}#$position"

        // SAFE non-negative index: use bitmask to drop the sign bit
        val safeHash = (stableKey.hashCode() and 0x7fffffff)
        val index = if (localImages.isNotEmpty()) safeHash % localImages.size else -1

        // Fallback if something goes wrong
        val imgRes = if (index in localImages.indices) {
            localImages[index]
        } else {
            R.drawable.ic_history_placeholder
        }

        // Use Glide even for local drawables (better memory handling & caching)
        Glide.with(holder.itemView.context)
            .load(imgRes)
            .placeholder(R.drawable.ic_history_placeholder)
            .centerCrop()
            .into(holder.thumbnail)

        holder.itemView.setOnClickListener { onClick(topic) }
    }

    override fun getItemCount(): Int = topics.size

    fun updateData(newTopics: List<HistoryTopic>) {
        topics = newTopics
        notifyDataSetChanged()
    }
}
