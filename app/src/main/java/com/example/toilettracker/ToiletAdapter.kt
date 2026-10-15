package com.example.toilettracker

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
class ToiletAdapter (
    private var toilets: List<ToiletModel>,
    private val onEdit: (ToiletModel) -> Unit,
    private val onDelete: (ToiletModel) -> Unit):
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
        val editButton: Button =
            itemView.findViewById(R.id.editButton)
        val deleteButton: Button =
            itemView.findViewById(R.id.deleteButton)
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

    holder.editButton.setOnClickListener {
        onEdit(toilet)
    }

    holder.deleteButton.setOnClickListener {
        onDelete(toilet)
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