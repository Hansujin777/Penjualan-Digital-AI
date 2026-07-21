<?php

$koneksi = mysqli_connect(
    "localhost",
    "root",
    "",
    "db_penjualan_digital"
);

if (!$koneksi) {
    die("Koneksi gagal");
}

?>