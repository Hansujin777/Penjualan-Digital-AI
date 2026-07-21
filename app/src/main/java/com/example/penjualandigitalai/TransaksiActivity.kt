package com.example.penjualandigitalai

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley
import org.json.JSONArray
import org.json.JSONObject

class TransaksiActivity : AppCompatActivity() {

    private lateinit var etIdProduk: EditText
    private lateinit var etTanggal: EditText
    private lateinit var etJumlah: EditText
    private lateinit var btnSimpanTransaksi: Button

    private lateinit var rvTransaksi: RecyclerView

    private var editMode = false

    private var idTransaksiDipilih = ""

    private val listTransaksi =
        ArrayList<Transaksi>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_transaksi)

        etIdProduk =
            findViewById(R.id.etIdProduk)

        etTanggal =
            findViewById(R.id.etTanggal)

        etJumlah =
            findViewById(R.id.etJumlah)

        btnSimpanTransaksi =
            findViewById(R.id.btnSimpanTransaksi)

        rvTransaksi =
            findViewById(R.id.rvTransaksi)

        rvTransaksi.layoutManager =
            LinearLayoutManager(this)

        btnSimpanTransaksi.setOnClickListener {

            if(editMode){

                updateTransaksi()

            }else{

                simpanTransaksi()

            }

        }

        loadTransaksi()
    }

    private fun simpanTransaksi() {

        val url =
            "http://10.0.2.2/penjualan_digital_api/tambah_transaksi.php"

        val request =
            object : StringRequest(
                Method.POST,
                url,
                { response ->

                    val json =
                        JSONObject(response)

                    Toast.makeText(
                        this,
                        json.getString("message"),
                        Toast.LENGTH_SHORT
                    ).show()

                    loadTransaksi()

                },
                {

                    Toast.makeText(
                        this,
                        "Gagal simpan transaksi",
                        Toast.LENGTH_SHORT
                    ).show()

                }
            ) {

                override fun getParams():
                        MutableMap<String, String> {

                    val params =
                        HashMap<String, String>()

                    params["id_produk"] =
                        etIdProduk.text.toString()

                    params["tanggal"] =
                        etTanggal.text.toString()

                    params["jumlah_terjual"] =
                        etJumlah.text.toString()

                    return params
                }
            }

        Volley.newRequestQueue(this)
            .add(request)

    }

    private fun loadTransaksi() {

        val url =
            "http://10.0.2.2/penjualan_digital_api/lihat_transaksi.php"

        val request =
            StringRequest(
                url,
                { response ->

                    listTransaksi.clear()

                    val jsonArray =
                        JSONArray(response)

                    for (i in 0 until jsonArray.length()) {

                        val obj =
                            jsonArray.getJSONObject(i)

                        listTransaksi.add(

                            Transaksi(

                                obj.getString("id_transaksi"),

                                obj.getString("id_produk"),

                                obj.getString("nama_produk"),

                                obj.getString("tanggal"),

                                obj.getString("jumlah_terjual")

                            )

                        )

                    }

                    rvTransaksi.adapter =
                        TransaksiAdapter(

                            listTransaksi,

                            object :
                                TransaksiAdapter.OnItemClickListener {

                                override fun onItemClick(
                                    transaksi: Transaksi
                                ) {

                                    editMode = true

                                    idTransaksiDipilih =
                                        transaksi.id_transaksi

                                    etIdProduk.setText(
                                        transaksi.id_produk
                                    )

                                    etTanggal.setText(
                                        transaksi.tanggal
                                    )

                                    etJumlah.setText(
                                        transaksi.jumlah_terjual
                                    )

                                    btnSimpanTransaksi.text =
                                        "UPDATE TRANSAKSI"

                                }

                                override fun onDeleteClick(
                                    transaksi: Transaksi
                                ) {

                                    hapusTransaksi(
                                        transaksi.id_transaksi
                                    )

                                }

                            }

                        )

                },
                {

                    Toast.makeText(
                        this,
                        "Gagal memuat transaksi",
                        Toast.LENGTH_SHORT
                    ).show()

                }
            )

        Volley.newRequestQueue(this)
            .add(request)

    }

    private fun updateTransaksi() {

        val url =
            "http://10.0.2.2/penjualan_digital_api/update_transaksi.php"

        val request =
            object : StringRequest(
                Method.POST,
                url,

                {

                    Toast.makeText(
                        this,
                        "Transaksi berhasil diupdate",
                        Toast.LENGTH_SHORT
                    ).show()

                    editMode = false

                    btnSimpanTransaksi.text =
                        "SIMPAN TRANSAKSI"

                    loadTransaksi()

                },

                {

                    Toast.makeText(
                        this,
                        "Gagal update",
                        Toast.LENGTH_SHORT
                    ).show()

                }

            ){

                override fun getParams():
                        MutableMap<String,String>{

                    val params =
                        HashMap<String,String>()

                    params["id_transaksi"] =
                        idTransaksiDipilih

                    params["id_produk"] =
                        etIdProduk.text.toString()

                    params["tanggal"] =
                        etTanggal.text.toString()

                    params["jumlah_terjual"] =
                        etJumlah.text.toString()

                    return params

                }

            }

        Volley.newRequestQueue(this)
            .add(request)

    }

    private fun hapusTransaksi(
        id: String
    ) {

        val url =
            "http://10.0.2.2/penjualan_digital_api/hapus_transaksi.php"

        val request =
            object : StringRequest(
                Method.POST,
                url,

                {

                    Toast.makeText(
                        this,
                        "Transaksi berhasil dihapus",
                        Toast.LENGTH_SHORT
                    ).show()

                    loadTransaksi()

                },

                {

                    Toast.makeText(
                        this,
                        "Gagal hapus",
                        Toast.LENGTH_SHORT
                    ).show()

                }

            ){

                override fun getParams():
                        MutableMap<String,String>{

                    val params =
                        HashMap<String,String>()

                    params["id_transaksi"] =
                        id

                    return params

                }

            }

        Volley.newRequestQueue(this)
            .add(request)
    }

}