<?php

include "koneksi.php";

$penjualan = $_POST['penjualan'];
$keuntungan = $_POST['keuntungan'];
$trend = $_POST['trend'];

$query = mysqli_query(
    $koneksi,
    "SELECT strategi
     FROM training_data
     WHERE penjualan='$penjualan'
     AND keuntungan='$keuntungan'
     AND trend='$trend'
     LIMIT 1"
);

if(mysqli_num_rows($query) > 0){

    $data = mysqli_fetch_assoc($query);

    echo json_encode([
        "status" => "success",
        "strategi" => $data['strategi']
    ]);

}else{

    echo json_encode([
        "status" => "gagal",
        "strategi" => "Data tidak ditemukan"
    ]);

}

?>