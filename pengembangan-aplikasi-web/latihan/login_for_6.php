<?php
session_start();

if (isset($_SESSION['user'])) {
    header("Location: Lat3_6a.php");
    exit();
}

$pesan = "";
if (isset($_POST['submit'])) {
    $username = $_POST['username'];
    $password = $_POST['password'];

    if ($username === 'admin' && $password === 'admin') {
        $_SESSION['user'] = $username;
        $_SESSION['pass'] = $password;
        header("Location: Lat3_6a.php");
        exit();
    } else {
        $pesan = "Username atau password salah!";
    }
}
?>
<!DOCTYPE html>
<html lang="id">
<head>
    <title>Halaman Login</title>
</head>
<body>
    <h2>Form Login</h2>
    <?php if ($pesan != "") echo "<p style='color:red;'>$pesan</p>"; ?>
    <form action="login_for_6.php" method="post">
        <p>Username: <input type="text" name="username" required></p>
        <p>Password: <input type="password" name="password" required></p>
        <p><input type="submit" name="submit" value="Login"></p>
    </form>
</body>
</html>