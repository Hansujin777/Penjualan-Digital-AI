package com.example.penjualandigitalai

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import android.widget.Button

class ProdukAdapter(
    private val listProduk: ArrayList<Produk>,
    private val listener: OnItemClickListener
) : RecyclerView.Adapter<ProdukAdapter.ViewHolder>() {

    interface OnItemClickListener {

        fun onItemClick(
            produk: Produk
        )

        fun onDeleteClick(
            produk: Produk
        )

    }

    class ViewHolder(itemView: View)
        : RecyclerView.ViewHolder(itemView) {

        val tvNama: TextView =
            itemView.findViewById(R.id.tvNama)

        val tvKategori: TextView =
            itemView.findViewById(R.id.tvKategori)

        val tvModal: TextView =
            itemView.findViewById(R.id.tvModal)

        val tvJual: TextView =
            itemView.findViewById(R.id.tvJual)

        val btnHapus: Button =
            itemView.findViewById(R.id.btnHapus)

    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {

        val view =
            LayoutInflater.from(parent.context)
                .inflate(
                    R.layout.item_produk,
                    parent,
                    false
                )

        return ViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {

        val produk =
            listProduk[position]

        holder.tvNama.text =
            produk.nama_produk

        holder.tvKategori.text =
            "Kategori : ${produk.kategori}"

        holder.tvModal.text =
            "Modal : Rp ${produk.harga_modal}"

        holder.tvJual.text =
            "Jual : Rp ${produk.harga_jual}"

        holder.itemView.setOnClickListener {

            listener.onItemClick(produk)

        }

        holder.btnHapus.setOnClickListener {

            listener.onDeleteClick(
                produk
            )

        }

    }

    override fun getItemCount(): Int {

        return listProduk.size

    }

}