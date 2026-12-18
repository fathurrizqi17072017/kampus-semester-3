    <?php
    session_start();
    if (!isset($_SESSION['user'])) {
        header("Location: login_for_6.php");
        exit();
    }

    $num_cd_order = isset($_COOKIE['cd_order']) ? $_COOKIE['cd_order'] : 0;
    $num_dvd_order = isset($_COOKIE['dvd_order']) ? $_COOKIE['dvd_order'] : 0;
    ?>
    <!DOCTYPE html>
    <html>
    <head>
        <title>Order Summary</title>
    </head>
    <body>
        <p><u>Order Summary</u></p>
        <?php
        echo "Ordered CD: " . $num_cd_order . " pieces <br>";
        echo "Ordered DVD: " . $num_dvd_order . " pieces <br>";
        ?>
        <br>
        <a href="Lat3_6a.php">Edit Order</a><br>
        <a href="logout_for_6.php">Logout</a>
    </body>
    </html>