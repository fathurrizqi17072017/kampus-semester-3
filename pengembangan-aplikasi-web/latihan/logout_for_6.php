<?php
session_start();
session_unset();
session_destroy();
header("Location: login_for_6.php");
exit();
?>