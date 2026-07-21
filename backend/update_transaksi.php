<?php

include "koneksi.php";

$id_transaksi = $_POST['id_transaksi'];
$id_produk = $_POST['id_produk'];
$tanggal = $_POST['tanggal'];
$jumlah_terjual = $_POST['jumlah_terjual'];

$query = mysqli_query(

    $koneksi,

    "UPDATE transaksi SET

    id_produk='$id_produk',
    tanggal='$tanggal',
    jumlah_terjual='$jumlah_terjual'

    WHERE id_transaksi='$id_transaksi'"

);

if($query){

    echo json_encode([
        "status"=>"success",
        "message"=>"Transaksi berhasil diupdate"
    ]);

}else{

    echo json_encode([
        "status"=>"error",
        "message"=>"Gagal update transaksi"
    ]);

}
?>