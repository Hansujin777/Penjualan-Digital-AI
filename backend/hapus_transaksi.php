<?php

include "koneksi.php";

$id_transaksi =
$_POST['id_transaksi'];

$query =
mysqli_query(

    $koneksi,

    "DELETE FROM transaksi
    WHERE id_transaksi='$id_transaksi'"

);

if($query){

    echo json_encode([
        "status"=>"success",
        "message"=>"Transaksi berhasil dihapus"
    ]);

}else{

    echo json_encode([
        "status"=>"error",
        "message"=>"Gagal hapus transaksi"
    ]);

}
?>