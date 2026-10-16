package com.example.toilettracker

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import timber.log.Timber
import kotlin.time.TimedValue

class ToiletAdapter (
    private var toilets: List<ToiletModel>,
    private val listener: OnToiletListener):
 RecyclerView.Adapter<ToiletAdapter.ToiletViewHolder>(){
    class ToiletViewHolder(itemView: View):
            RecyclerView.ViewHolder(itemView) {
        val nameText: TextView =
            itemView.findViewById(R.id.nameText)
        val descriptionText: TextView =
            itemView.findViewById(R.id.descriptionText)
        val coordinatesText: TextView =
            itemView.findViewById(R.id.coordinatesText)
        val openingHoursText: TextView =
            itemView.findViewById(R.id.openingHoursText)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ToiletViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_toilet, parent, false)
        return ToiletViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: ToiletViewHolder,
        position: Int
    ) {
    val toilet = toilets[position]

    holder.nameText.text = toilet.name
    holder.descriptionText.text = toilet.description

    holder.coordinatesText.text =
        "Latitude: ${toilet.latitude}, Longitude: ${toilet.longitude}"

    holder.openingHoursText.text =
        "Opening Hours: ${toilet.openingHours}"

    holder.itemView.setOnClickListener {
        Timber.d("Toilet item clicked: id = ${toilet.id}")
        listener.onToiletClick(toilet)
    }

    holder.itemView.setOnLongClickListener {
        Timber.d("Toilet item long pressed: id = ${toilet.id}")
        listener.onToiletLongClick(toilet)
    }
}

    override fun getItemCount(): Int {
    return toilets.size
    }

    fun updateToilets(newToilets: List<ToiletModel>){
        toilets = newToilets
        notifyDataSetChanged()
    }
}