<?php

include "koneksi.php";

$query = mysqli_query(

    $koneksi,

    "SELECT
        produk.id_produk,
        produk.nama_produk,
        produk.harga_modal,
        produk.harga_jual,

        SUM(transaksi.jumlah_terjual)
        AS total_terjual

    FROM produk

    JOIN transaksi

    ON produk.id_produk =
    transaksi.id_produk

    GROUP BY produk.id_produk"

);

$data = array();

while($row = mysqli_fetch_assoc($query)){

    $totalTerjual =
        $row['total_terjual'];

    $profitPerProduk =
        ($row['harga_jual']
        -
        $row['harga_modal'])
        *
        $totalTerjual;

    if($totalTerjual >= 20){

        $penjualan = "Tinggi";

    }else{

        $penjualan = "Rendah";

    }

    if($profitPerProduk >= 25000){

        $keuntungan = "Tinggi";

    }else{

        $keuntungan = "Rendah";

    }

    $trend = "Naik";

    // DECISION TREE

    if($penjualan == "Tinggi"){

        if($keuntungan == "Tinggi"){

            $strategi =
                "Pertahankan Harga";

        }else{

            $strategi =
                "Naikkan Harga Jual";

        }

    }else{

        if($keuntungan == "Tinggi"){

            $strategi =
                "Promosi Produk";

        }else{

            $strategi =
                "Evaluasi Produk";

        }

    }

    $row['penjualan'] =
        $penjualan;

    $row['keuntungan'] =
        $keuntungan;

    $row['trend'] =
        $trend;

    $row['strategi'] =
        $strategi;

    $data[] = $row;

}

echo json_encode($data);

?>