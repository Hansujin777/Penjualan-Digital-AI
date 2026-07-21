<?php

include "koneksi.php";

$query = mysqli_query(

    $koneksi,

    "SELECT

    transaksi.tanggal,

    SUM(
    (produk.harga_jual - produk.harga_modal)
    *
    transaksi.jumlah_terjual
    ) AS keuntungan

    FROM transaksi

    JOIN produk

    ON transaksi.id_produk =
    produk.id_produk

    GROUP BY transaksi.tanggal

    ORDER BY transaksi.tanggal"

);

$data = array();

while($row = mysqli_fetch_assoc($query)){

    $data[] = $row;

}

echo json_encode($data);

?>