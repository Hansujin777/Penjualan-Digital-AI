<?php

include "koneksi.php";

$id_produk = $_POST['id_produk'];
$tanggal = $_POST['tanggal'];
$jumlah_terjual = $_POST['jumlah_terjual'];

$query = mysqli_query(
    $koneksi,
    "INSERT INTO transaksi
    (id_produk,tanggal,jumlah_terjual)

    VALUES
    ('$id_produk','$tanggal','$jumlah_terjual')"
);

if($query){

    echo json_encode([
        "status"=>"success",
        "message"=>"Transaksi berhasil"
    ]);

}else{

    echo json_encode([
        "status"=>"error",
        "message"=>"Gagal"
    ]);

}
?>