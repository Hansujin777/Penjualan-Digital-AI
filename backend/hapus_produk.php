<?php

include "koneksi.php";

$id_produk = $_POST['id_produk'];

$query =
mysqli_query(
    $koneksi,
    "DELETE FROM produk
    WHERE id_produk='$id_produk'"
);

if($query){

    echo json_encode([
        "status"=>"success",
        "message"=>"Produk berhasil dihapus"
    ]);

}else{

    echo json_encode([
        "status"=>"error",
        "message"=>"Gagal menghapus produk"
    ]);

}

?>