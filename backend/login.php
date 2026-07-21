<?php

include "koneksi.php";

$username = $_POST['username'];
$password = $_POST['password'];

$query = mysqli_query(
    $koneksi,
    "SELECT * FROM user
     WHERE username='$username'
     AND password='$password'"
);

if(mysqli_num_rows($query) > 0){

    echo json_encode([
        "status" => "success",
        "message" => "Login Berhasil"
    ]);

}else{

    echo json_encode([
        "status" => "failed",
        "message" => "Username atau Password Salah"
    ]);

}