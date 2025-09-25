package com.example.infoquest.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.infoquest.R
import com.example.infoquest.data.ScienceTopic

class ScienceTopicAdapter(
    private var topics: List<ScienceTopic>,
    private val onClick: (ScienceTopic) -> Unit
) : RecyclerView.Adapter<ScienceTopicAdapter.ScienceTopicViewHolder>() {

    inner class ScienceTopicViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val thumbnail: ImageView = view.findViewById(R.id.iv_topic_thumbnail)
        val title: TextView = view.findViewById(R.id.tv_topic_title)
        val duration: TextView = view.findViewById(R.id.tv_topic_duration)
        val rating: TextView = view.findViewById(R.id.tv_topic_rating)
        val typeIcon: ImageView = view.findViewById(R.id.iv_topic_type)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ScienceTopicViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_science_topic, parent, false)
        return ScienceTopicViewHolder(view)
    }

    override fun onBindViewHolder(holder: ScienceTopicViewHolder, position: Int) {
        val topic = topics[position]

        holder.title.text = topic.title
        holder.duration.text = topic.duration
        holder.rating.text = topic.rating.toString()

        // Set type icon based on content type
        when (topic.type) {
            "Video" -> holder.typeIcon.setImageResource(R.drawable.ic_play_circle)
            "Audio" -> holder.typeIcon.setImageResource(R.drawable.ic_headphones)
            "Article" -> holder.typeIcon.setImageResource(R.drawable.ic_article)
            "Interactive" -> holder.typeIcon.setImageResource(R.drawable.ic_interactive)
            else -> holder.typeIcon.setImageResource(R.drawable.ic_play_circle)
        }

        // Load thumbnail image
        Glide.with(holder.itemView.context)
            .load(topic.imageUrl)
            .placeholder(R.drawable.ic_science_placeholder)
            .into(holder.thumbnail)

        // Handle item click
        holder.itemView.setOnClickListener { onClick(topic) }
    }

    override fun getItemCount(): Int = topics.size

    fun updateData(newTopics: List<ScienceTopic>) {
        topics = newTopics
        notifyDataSetChanged()
    }
}
