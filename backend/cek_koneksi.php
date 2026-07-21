<?php

include "koneksi.php";

if($koneksi){
    echo "Database Terkoneksi";
}else{
    echo "Database Gagal";
}

?>