<?php

include "koneksi.php";

$query = mysqli_query(

    $koneksi,

    "SELECT

    tanggal,

    SUM(jumlah_terjual)
    AS total_penjualan

    FROM transaksi

    GROUP BY tanggal

    ORDER BY tanggal ASC"

);

$data = array();

while($row = mysqli_fetch_assoc($query)){

    $data[] = $row;

}

echo json_encode($data);

?>