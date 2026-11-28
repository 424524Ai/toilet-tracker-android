package com.example.toilettracker.views.toiletlist

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import timber.log.Timber
import android.net.Uri
import android.widget.ImageView
import com.example.toilettracker.R
import com.example.toilettracker.models.ToiletModel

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

        // Displays the photo associated with the toilet.
        val toiletImage: ImageView =
            itemView.findViewById(R.id.toiletImage)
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

        // Load the saved image URI for this toilet.
        val imageUri = toilet.imageUri?.let { Uri.parse(it) }

        if (imageUri != null) {
            holder.toiletImage.setImageURI(imageUri)
        } else {
            // Reset the image for toilets without a photo.
            holder.toiletImage.setImageResource(
                android.R.drawable.ic_menu_gallery
            )
        }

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