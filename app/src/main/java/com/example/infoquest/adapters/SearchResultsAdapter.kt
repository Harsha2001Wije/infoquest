package com.example.infoquest.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.infoquest.R
import com.example.infoquest.data.SearchResult

class SearchResultsAdapter(
    private var searchResults: List<SearchResult>,
    private val onItemClick: (SearchResult) -> Unit
) : RecyclerView.Adapter<SearchResultsAdapter.SearchResultViewHolder>() {

    class SearchResultViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val ivContentImage: ImageView = itemView.findViewById(R.id.iv_content_image)
        val tvContentCategory: TextView = itemView.findViewById(R.id.tv_content_category)
        val tvContentTitle: TextView = itemView.findViewById(R.id.tv_content_title)
        val tvContentDescription: TextView = itemView.findViewById(R.id.tv_content_description)
        val tvDuration: TextView = itemView.findViewById(R.id.tv_duration)
        val btnPlay: ImageButton = itemView.findViewById(R.id.btn_play)
        val btnBookmark: ImageButton = itemView.findViewById(R.id.btn_content_bookmark)
        val tvContentType: TextView = itemView.findViewById(R.id.tv_content_type)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SearchResultViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_search_result, parent, false)
        return SearchResultViewHolder(view)
    }

    override fun onBindViewHolder(holder: SearchResultViewHolder, position: Int) {
        val searchResult = searchResults[position]
        
        holder.tvContentCategory.text = searchResult.category
        holder.tvContentTitle.text = searchResult.title
        holder.tvContentDescription.text = searchResult.description
        holder.tvDuration.text = searchResult.duration
        holder.tvContentType.text = searchResult.contentType
        
        // Set category-based image
        val imageRes = when (searchResult.category.lowercase()) {
            "science" -> R.drawable.placeholder_science
            "history" -> R.drawable.placeholder_history
            "technology" -> R.drawable.placeholder_technology
            "arts" -> R.drawable.placeholder_science // You can create a placeholder for arts
            "nature" -> R.drawable.placeholder_science // You can create a placeholder for nature
            else -> R.drawable.placeholder_science
        }
        holder.ivContentImage.setImageResource(imageRes)
        
        // Set bookmark state
        val bookmarkIcon = if (searchResult.isBookmarked) {
            R.drawable.ic_bookmark_filled
        } else {
            R.drawable.ic_bookmark_outline
        }
        holder.btnBookmark.setImageResource(bookmarkIcon)
        
        // Set content type icon for play button based on content type
        val playIcon = when (searchResult.contentType.lowercase()) {
            "video" -> R.drawable.ic_play
            "audio" -> R.drawable.ic_play
            "text" -> R.drawable.ic_content
            else -> R.drawable.ic_play
        }
        holder.btnPlay.setImageResource(playIcon)
        
        // Click listeners
        holder.itemView.setOnClickListener {
            onItemClick(searchResult)
        }
        
        holder.btnPlay.setOnClickListener {
            onItemClick(searchResult)
        }
        
        holder.btnBookmark.setOnClickListener {
            searchResult.isBookmarked = !searchResult.isBookmarked
            notifyItemChanged(position)
        }
    }

    override fun getItemCount(): Int = searchResults.size
    
    fun updateResults(newResults: List<SearchResult>) {
        searchResults = newResults
        notifyDataSetChanged()
    }
}
