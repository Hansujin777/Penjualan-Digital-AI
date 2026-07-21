<?php

include "koneksi.php";

$nama_produk = $_POST['nama_produk'];
$kategori = $_POST['kategori'];
$harga_modal = $_POST['harga_modal'];
$harga_jual = $_POST['harga_jual'];

$query = mysqli_query(
    $koneksi,
    "INSERT INTO produk
    (nama_produk,kategori,harga_modal,harga_jual)
    VALUES
    ('$nama_produk','$kategori','$harga_modal','$harga_jual')"
);

if($query){

    echo json_encode([
        "status"=>"success",
        "message"=>"Produk berhasil ditambahkan"
    ]);

}else{

    echo json_encode([
        "status"=>"failed",
        "message"=>"Produk gagal ditambahkan"
    ]);

}

?>