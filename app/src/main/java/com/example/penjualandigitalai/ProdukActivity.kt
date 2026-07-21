package com.example.penjualandigitalai

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley
import org.json.JSONObject
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import org.json.JSONArray

class ProdukActivity : AppCompatActivity() {

    private lateinit var etNamaProduk: EditText
    private lateinit var etKategori: EditText
    private lateinit var etModal: EditText
    private lateinit var etJual: EditText
    private lateinit var btnSimpan: Button

    private lateinit var rvProduk: RecyclerView

    private val listProduk =
        ArrayList<Produk>()

    private var idProduk = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_produk)

        etNamaProduk = findViewById(R.id.etNamaProduk)
        etKategori = findViewById(R.id.etKategori)
        etModal = findViewById(R.id.etModal)
        etJual = findViewById(R.id.etJual)
        btnSimpan = findViewById(R.id.btnSimpan)

        rvProduk = findViewById(R.id.rvProduk)

        rvProduk.layoutManager =
            LinearLayoutManager(this)

        btnSimpan.setOnClickListener {

            if(idProduk.isEmpty()){

                simpanProduk()

            }else{

                updateProduk()

            }

        }

        loadProduk()
    }

    private fun simpanProduk() {

        val url =
            "http://10.0.2.2/penjualan_digital_api/tambah_produk.php"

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

                    loadProduk()

                },
                { error ->

                    Toast.makeText(
                        this,
                        error.message,
                        Toast.LENGTH_LONG
                    ).show()

                }
            ) {

                override fun getParams():
                        MutableMap<String, String> {

                    val params =
                        HashMap<String, String>()

                    params["nama_produk"] =
                        etNamaProduk.text.toString()

                    params["kategori"] =
                        etKategori.text.toString()

                    params["harga_modal"] =
                        etModal.text.toString()

                    params["harga_jual"] =
                        etJual.text.toString()

                    return params
                }

            }

        Volley.newRequestQueue(this)
            .add(request)

    }

    private fun updateProduk() {

        val url =
            "http://10.0.2.2/penjualan_digital_api/update_produk.php"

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

                    idProduk = ""

                    btnSimpan.text =
                        "SIMPAN PRODUK"

                    etNamaProduk.setText("")
                    etKategori.setText("")
                    etModal.setText("")
                    etJual.setText("")

                    loadProduk()

                },
                { error ->

                    Toast.makeText(
                        this,
                        error.message,
                        Toast.LENGTH_LONG
                    ).show()

                }
            ) {

                override fun getParams():
                        MutableMap<String, String> {

                    val params =
                        HashMap<String, String>()

                    params["id_produk"] =
                        idProduk

                    params["nama_produk"] =
                        etNamaProduk.text.toString()

                    params["kategori"] =
                        etKategori.text.toString()

                    params["harga_modal"] =
                        etModal.text.toString()

                    params["harga_jual"] =
                        etJual.text.toString()

                    return params

                }

            }

        Volley.newRequestQueue(this)
            .add(request)

    }

    private fun loadProduk() {

        val url =
            "http://10.0.2.2/penjualan_digital_api/lihat_produk.php"

        val request =
            StringRequest(
                url,

                { response ->

                    listProduk.clear()

                    val jsonArray =
                        JSONArray(response)

                    for (i in 0 until jsonArray.length()) {

                        val obj =
                            jsonArray.getJSONObject(i)

                        listProduk.add(

                            Produk(

                                obj.getString("id_produk"),
                                obj.getString("nama_produk"),
                                obj.getString("kategori"),
                                obj.getString("harga_modal"),
                                obj.getString("harga_jual")

                            )

                        )

                    }

                    rvProduk.adapter =
                        ProdukAdapter(
                            listProduk,
                            object : ProdukAdapter.OnItemClickListener {

                                override fun onItemClick(
                                    produk: Produk
                                ) {

                                    idProduk =
                                        produk.id_produk

                                    etNamaProduk.setText(
                                        produk.nama_produk
                                    )

                                    etKategori.setText(
                                        produk.kategori
                                    )

                                    etModal.setText(
                                        produk.harga_modal
                                    )

                                    etJual.setText(
                                        produk.harga_jual
                                    )

                                    btnSimpan.text =
                                        "UPDATE PRODUK"



                                }

                                override fun onDeleteClick(
                                    produk: Produk
                                ) {

                                    hapusProduk(
                                        produk.id_produk
                                    )

                                }

                            }
                        )
                },

                {

                    Toast.makeText(
                        this,
                        "Gagal memuat data",
                        Toast.LENGTH_SHORT
                    ).show()

                }

            )

        Volley.newRequestQueue(this)
            .add(request)

    }

    private fun hapusProduk(
        id: String
    ) {

        val url =
            "http://10.0.2.2/penjualan_digital_api/hapus_produk.php"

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

                    loadProduk()

                },
                { error ->

                    Toast.makeText(
                        this,
                        error.message,
                        Toast.LENGTH_LONG
                    ).show()

                }
            ) {

                override fun getParams():
                        MutableMap<String, String> {

                    val params =
                        HashMap<String, String>()

                    params["id_produk"] = id

                    return params

                }

            }

        Volley.newRequestQueue(this)
            .add(request)

    }
}