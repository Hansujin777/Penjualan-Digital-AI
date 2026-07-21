<?php

include "koneksi.php";

$id_produk = $_POST['id_produk'];
$nama_produk = $_POST['nama_produk'];
$kategori = $_POST['kategori'];
$harga_modal = $_POST['harga_modal'];
$harga_jual = $_POST['harga_jual'];

$query = mysqli_query(
    $koneksi,
    "UPDATE produk SET
    nama_produk='$nama_produk',
    kategori='$kategori',
    harga_modal='$harga_modal',
    harga_jual='$harga_jual'
    WHERE id_produk='$id_produk'"
);

if($query){

    echo json_encode([
        "status" => "success",
        "message" => "Produk berhasil diupdate"
    ]);

}else{

    echo json_encode([
        "status" => "error",
        "message" => "Gagal update produk"
    ]);

}

?>