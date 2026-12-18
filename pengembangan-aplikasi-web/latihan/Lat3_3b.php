<?php
session_start();

function hitungFaktorial($n) {
    if ($n <= 1) {
        return 1;
    }
    $hasil = 1;
    for ($i = 2; $i <= $n; $i++) {
        $hasil *= $i;
    }
    return $hasil;
}

if (isset($_POST['angka'])) {
    $angka = (int)$_POST['angka'];
    $faktorial = hitungFaktorial($angka);

    echo "Angka yang dimasukkan: " . $angka . "<br>";
    echo "Hasil Faktorial: " . $faktorial . "<br><br>";

    $_SESSION['data'] = [
        'angka' => $angka,
        'faktorial' => $faktorial,
        'nim' => '12345678',
        'nama' => 'Siswa Pembelajar'
    ];

    echo '<a href="Lat3_3c.php">Ke Halaman Ketiga</a>';
}
?>