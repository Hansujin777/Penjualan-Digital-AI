package com.example.penjualandigitalai

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import android.widget.TextView
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley
import org.json.JSONObject
import com.github.mikephil.charting.charts.BarChart
import com.github.mikephil.charting.data.BarData
import com.github.mikephil.charting.data.BarDataSet
import com.github.mikephil.charting.data.BarEntry
import org.json.JSONArray
import com.android.volley.Request
import com.github.mikephil.charting.formatter.IndexAxisValueFormatter

class DashboardActivity : AppCompatActivity() {

    private lateinit var btnAnalisis: Button
    private lateinit var tvTotalProduk: TextView
    private lateinit var tvTotalTransaksi: TextView
    private lateinit var tvTotalPenjualan: TextView
    private lateinit var tvProdukTerlaris: TextView

    private lateinit var tvTotalKeuntungan: TextView

    private lateinit var barChart: BarChart


    private fun loadStatistik() {

        val url =
            "http://10.0.2.2/penjualan_digital_api/dashboard_statistik.php"

        val request =
            StringRequest(

                url,

                { response ->

                    val json =
                        JSONObject(response)

                    tvTotalProduk.text =
                        "Total Produk : ${
                            json.getString("total_produk")
                        }"

                    tvTotalTransaksi.text =
                        "Total Transaksi : ${
                            json.getString("total_transaksi")
                        }"

                    tvTotalPenjualan.text =
                        "Total Penjualan : ${
                            json.getString("total_penjualan")
                        }"

                    tvTotalKeuntungan.text =
                        "Total Keuntungan : Rp ${
                            json.getString("total_keuntungan")
                        }"

                    tvProdukTerlaris.text =
                        "Produk Terlaris : ${
                            json.getString("produk_terlaris")
                        }"

                },

                {

                }

            )

        Volley.newRequestQueue(this)
            .add(request)

    }

    private fun loadGrafik() {

        val entries =
            ArrayList<BarEntry>()

        val labels =
            ArrayList<String>()

        val url =
            "http://10.0.2.2/penjualan_digital_api/grafik_penjualan.php"

        val request =
            StringRequest(

                Request.Method.GET,
                url,

                { response ->

                    val jsonArray =
                        JSONArray(response)

                    for(i in 0 until jsonArray.length()){

                        val obj =
                            jsonArray.getJSONObject(i)

                        entries.add(

                            BarEntry(
                                i.toFloat(),
                                obj.getString("total_penjualan").toFloat()
                            )

                        )

                        val tanggal =
                            obj.getString("tanggal")

                        labels.add(
                            tanggal.substring(8,10)
                        )

                    }

                    val dataSet =
                        BarDataSet(
                            entries,
                            "Penjualan Harian"
                        )

                    val data =
                        BarData(dataSet)

                    barChart.data = data

                    barChart.xAxis.valueFormatter =
                        IndexAxisValueFormatter(labels)

                    barChart.xAxis.granularity = 1f

                    barChart.xAxis.labelCount =
                        labels.size

                    barChart.invalidate()

                    barChart.invalidate()

                },

                {

                }

            )

        Volley.newRequestQueue(this)
            .add(request)

    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_dashboard)

        val btnProduk = findViewById<Button>(R.id.btnProduk)

        btnProduk.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    ProdukActivity::class.java
                )
            )

        }

        val btnTransaksi =
            findViewById<Button>(R.id.btnTransaksi)

        btnTransaksi.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    TransaksiActivity::class.java
                )
            )

        }

        btnAnalisis =
            findViewById(R.id.btnAnalisis)

        btnAnalisis.setOnClickListener {

            startActivity(

                Intent(
                    this,
                    AnalisisActivity::class.java
                )

            )

        }



        barChart =
            findViewById(R.id.barChart)



        tvTotalProduk =
            findViewById(R.id.tvTotalProduk)

        tvTotalTransaksi =
            findViewById(R.id.tvTotalTransaksi)

        tvTotalPenjualan =
            findViewById(R.id.tvTotalPenjualan)

        tvProdukTerlaris =
            findViewById(R.id.tvProdukTerlaris)

        tvTotalKeuntungan =
            findViewById(R.id.tvTotalKeuntungan)

        loadStatistik()
    }

    override fun onResume() {
        super.onResume()

        loadStatistik()

        loadGrafik()
    }
}