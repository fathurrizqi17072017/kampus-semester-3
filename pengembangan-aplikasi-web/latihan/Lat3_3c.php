<?php
session_start();

if (isset($_SESSION['data'])) {
    echo "Data dari Session:<br>";
    echo "Angka: " . $_SESSION['data']['angka'] . "<br>";
    echo "Faktorial: " . $_SESSION['data']['faktorial'] . "<br>";
    echo "NIM: " . $_SESSION['data']['nim'] . "<br>";
    echo "Nama: " . $_SESSION['data']['nama'] . "<br>";

    session_unset();
    session_destroy();
    echo "<br>Session berhasil dihapus.";
} else {
    echo "Session tidak ditemukan.";
}
?>