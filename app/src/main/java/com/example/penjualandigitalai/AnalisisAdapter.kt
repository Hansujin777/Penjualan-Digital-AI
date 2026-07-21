package com.example.penjualandigitalai

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class AnalisisAdapter(

    private val listAnalisis: ArrayList<Analisis>

) : RecyclerView.Adapter<AnalisisAdapter.ViewHolder>() {

    class ViewHolder(
        itemView: View
    ) : RecyclerView.ViewHolder(itemView) {

        val tvNamaProduk: TextView =
            itemView.findViewById(R.id.tvNamaProduk)

        val tvTerjual: TextView =
            itemView.findViewById(R.id.tvTerjual)

        val tvStrategi: TextView =
            itemView.findViewById(R.id.tvStrategi)

        val tvPenjualan: TextView =
            itemView.findViewById(R.id.tvPenjualan)

        val tvKeuntungan: TextView =
            itemView.findViewById(R.id.tvKeuntungan)

        val tvTrend: TextView =
            itemView.findViewById(R.id.tvTrend)

    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {

        val view =
            LayoutInflater.from(parent.context)
                .inflate(
                    R.layout.item_analisis,
                    parent,
                    false
                )

        return ViewHolder(view)

    }

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {

        val analisis =
            listAnalisis[position]

        holder.tvNamaProduk.text =
            analisis.nama_produk

        holder.tvTerjual.text =
            "Total Terjual : ${analisis.total_terjual}"

        holder.tvPenjualan.text =
            "Kategori Penjualan : ${analisis.penjualan}"

        holder.tvKeuntungan.text =
            "Keuntungan : ${analisis.keuntungan}"

        holder.tvTrend.text =
            "Trend : ${analisis.trend}"

        holder.tvStrategi.text =
            "🎯 Rekomendasi : ${analisis.strategi}"

        when (analisis.strategi) {

            "Pertahankan Harga" -> {

                holder.tvStrategi.setTextColor(
                    android.graphics.Color.parseColor("#4CAF50")
                )

            }

            "Prioritaskan Penjualan" -> {

                holder.tvStrategi.setTextColor(
                    android.graphics.Color.parseColor("#2196F3")
                )

            }

            "Naikkan Harga Jual" -> {

                holder.tvStrategi.setTextColor(
                    android.graphics.Color.parseColor("#FF9800")
                )

            }

            "Evaluasi Produk" -> {

                holder.tvStrategi.setTextColor(
                    android.graphics.Color.parseColor("#F44336")
                )

            }

            "Berikan Promo" -> {

                holder.tvStrategi.setTextColor(
                    android.graphics.Color.parseColor("#9C27B0")
                )

            }

        }

    }

    override fun getItemCount(): Int {

        return listAnalisis.size

    }

}