package com.example.labakinoafisha.ui.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.labakinoafisha.R
import com.example.labakinoafisha.data.models.Session

class SessionAdapter(private val onItemClick: (Session) -> Unit) :
    ListAdapter<Session, SessionAdapter.SessionViewHolder>(SessionDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SessionViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_session, parent, false)
        return SessionViewHolder(view)
    }

    override fun onBindViewHolder(holder: SessionViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class SessionViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val time: TextView = itemView.findViewById(R.id.sessionTime)
        private val date: TextView = itemView.findViewById(R.id.sessionDate)
        private val price: TextView = itemView.findViewById(R.id.sessionPrice)
        private val seats: TextView = itemView.findViewById(R.id.sessionSeats)

        fun bind(session: Session) {
            time.text = session.time
            date.text = session.date
            price.text = "${session.price} " + itemView.context.getString(R.string.currency_rub)
            seats.text = itemView.context.getString(R.string.available_seats) + ": ${session.availableSeats}"

            itemView.setOnClickListener {
                onItemClick(session)
            }
        }
    }

    class SessionDiffCallback : DiffUtil.ItemCallback<Session>() {
        override fun areItemsTheSame(oldItem: Session, newItem: Session): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: Session, newItem: Session): Boolean {
            return oldItem == newItem
        }
    }
}