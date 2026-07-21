package com.example.penjualandigitalai

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley
import org.json.JSONArray

class AnalisisActivity : AppCompatActivity() {

    private lateinit var rvAnalisis: RecyclerView

    private val listAnalisis =
        ArrayList<Analisis>()

    override fun onCreate(
        savedInstanceState: Bundle?
    ) {

        super.onCreate(savedInstanceState)

        setContentView(
            R.layout.activity_analisis
        )

        rvAnalisis =
            findViewById(R.id.rvAnalisis)

        rvAnalisis.layoutManager =
            LinearLayoutManager(this)

        loadAnalisis()

    }

    private fun loadAnalisis() {

        val url =
            "http://10.0.2.2/penjualan_digital_api/analisis.php"

        val request =
            StringRequest(

                url,

                { response ->

                    listAnalisis.clear()

                    val jsonArray =
                        JSONArray(response)

                    for(i in 0 until jsonArray.length()) {

                        val obj =
                            jsonArray.getJSONObject(i)

                        listAnalisis.add(

                            Analisis(

                                obj.getString("nama_produk"),

                                obj.getString("total_terjual"),

                                obj.getString("penjualan"),

                                obj.getString("keuntungan"),

                                obj.getString("trend"),

                                obj.getString("strategi")

                            )

                        )

                    }

                    rvAnalisis.adapter =
                        AnalisisAdapter(
                            listAnalisis
                        )

                },

                {

                    Toast.makeText(
                        this,
                        "Gagal memuat analisis",
                        Toast.LENGTH_SHORT
                    ).show()

                }

            )

        Volley.newRequestQueue(this)
            .add(request)

    }

}