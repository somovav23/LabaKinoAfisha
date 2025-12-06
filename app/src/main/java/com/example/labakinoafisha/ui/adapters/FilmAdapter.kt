package com.example.labakinoafisha.ui.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.labakinoafisha.data.models.Film
import com.example.labakinoafisha.R

class FilmAdapter(private val onItemClick: (Film) -> Unit) :
    ListAdapter<Film, FilmAdapter.FilmViewHolder>(FilmDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FilmViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_film, parent, false)
        return FilmViewHolder(view)
    }

    override fun onBindViewHolder(holder: FilmViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class FilmViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val title: TextView = itemView.findViewById(R.id.filmTitle)
        private val genre: TextView = itemView.findViewById(R.id.filmGenre)
        private val poster: ImageView = itemView.findViewById(R.id.filmPoster)

        fun bind(film: Film) {
            title.text = film.title
            genre.text = film.genre

            val context = itemView.context
            val resourceId = context.resources.getIdentifier(
                film.poster,
                "drawable",
                context.packageName
            )

            if (resourceId != 0) {
                poster.setImageResource(resourceId)
            }

            itemView.setOnClickListener {
                onItemClick(film)
            }
        }
    }

    class FilmDiffCallback : DiffUtil.ItemCallback<Film>() {
        override fun areItemsTheSame(oldItem: Film, newItem: Film): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: Film, newItem: Film): Boolean {
            return oldItem == newItem
        }
    }
}