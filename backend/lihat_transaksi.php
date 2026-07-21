<?php

include "koneksi.php";

$query =
mysqli_query(

    $koneksi,

    "SELECT
    transaksi.*,
    produk.nama_produk

    FROM transaksi

    JOIN produk

    ON transaksi.id_produk =
    produk.id_produk"

);

$data = array();

while(
$row =
mysqli_fetch_assoc($query)
){

$data[] = $row;

}

echo json_encode($data);

?>