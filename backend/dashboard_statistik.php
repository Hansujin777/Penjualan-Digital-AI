<?php

include "koneksi.php";

$totalProduk =
mysqli_num_rows(
    mysqli_query(
        $koneksi,
        "SELECT * FROM produk"
    )
);

$totalTransaksi =
mysqli_num_rows(
    mysqli_query(
        $koneksi,
        "SELECT * FROM transaksi"
    )
);

$totalPenjualan =
mysqli_fetch_assoc(

    mysqli_query(

        $koneksi,

        "SELECT
        SUM(jumlah_terjual)
        AS total_penjualan

        FROM transaksi"

    )

);

$totalKeuntungan =
mysqli_fetch_assoc(

    mysqli_query(

        $koneksi,

        "SELECT

        SUM(

        (produk.harga_jual
        -
        produk.harga_modal)

        *

        transaksi.jumlah_terjual

        ) AS total_keuntungan

        FROM transaksi

        JOIN produk

        ON transaksi.id_produk =
        produk.id_produk"

    )

);

$produkTerlaris =
mysqli_fetch_assoc(

    mysqli_query(

        $koneksi,

        "SELECT
        produk.nama_produk,

        SUM(
            transaksi.jumlah_terjual
        ) AS total

        FROM transaksi

        JOIN produk

        ON transaksi.id_produk =
        produk.id_produk

        GROUP BY produk.id_produk

        ORDER BY total DESC

        LIMIT 1"

    )

);

echo json_encode(

    array(

        "total_produk" =>
            $totalProduk,

        "total_transaksi" =>
            $totalTransaksi,

        "total_penjualan" =>
            $totalPenjualan["total_penjualan"],

        "total_keuntungan" =>
            $totalKeuntungan["total_keuntungan"],

        "produk_terlaris" =>
            $produkTerlaris["nama_produk"]

    )

);

?>