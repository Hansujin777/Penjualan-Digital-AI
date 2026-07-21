package com.example.penjualandigitalai

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class TransaksiAdapter(

    private val listTransaksi: ArrayList<Transaksi>,

    private val listener: OnItemClickListener

) : RecyclerView.Adapter<TransaksiAdapter.ViewHolder>() {

    interface OnItemClickListener {

        fun onItemClick(
            transaksi: Transaksi
        )

        fun onDeleteClick(
            transaksi: Transaksi
        )

    }

    class ViewHolder(
        itemView: View
    ) : RecyclerView.ViewHolder(itemView) {

        val tvNamaProduk: TextView =
            itemView.findViewById(R.id.tvNamaProduk)

        val tvTanggal: TextView =
            itemView.findViewById(R.id.tvTanggal)

        val tvJumlah: TextView =
            itemView.findViewById(R.id.tvJumlah)

        val btnEdit: Button =
            itemView.findViewById(R.id.btnEditTransaksi)

        val btnHapus: Button =
            itemView.findViewById(R.id.btnHapusTransaksi)

    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {

        val view =
            LayoutInflater.from(parent.context)
                .inflate(
                    R.layout.item_transaksi,
                    parent,
                    false
                )

        return ViewHolder(view)

    }

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {

        val transaksi =
            listTransaksi[position]

        holder.tvNamaProduk.text =
            transaksi.nama_produk

        holder.tvTanggal.text =
            "Tanggal : ${transaksi.tanggal}"

        holder.tvJumlah.text =
            "Terjual : ${transaksi.jumlah_terjual}"

        holder.btnEdit.setOnClickListener {

            listener.onItemClick(
                transaksi
            )

        }

        holder.btnHapus.setOnClickListener {

            listener.onDeleteClick(
                transaksi
            )

        }

    }

    override fun getItemCount(): Int {

        return listTransaksi.size

    }

}