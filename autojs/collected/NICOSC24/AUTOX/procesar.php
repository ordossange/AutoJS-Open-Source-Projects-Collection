<?php
header('Content-Type: text/html; charset=utf-8');

$servidor = "localhost";
$usuario = "root";
$password = "";
$base_datos = "concesionario_db";

$conn = new mysqli($servidor,$usuario, $password,$base_datos);

if ($conn->connect_error) {
    die("Error de conexión: " . $conn->connect_error);
}

$conn->set_charset("utf8mb4");

if ($_SERVER["REQUEST_METHOD"] == "POST") {
    $nombre    = isset($_POST['nombre']) ? trim($_POST['nombre']) : '';
    $correo    = isset($_POST['correo']) ? trim($_POST['correo']) : '';$telefono  = isset($_POST['telefono']) ? trim($_POST['telefono']) : '';
    $categoria = isset($_POST['categoria']) ? trim($_POST['categoria']) : '';$mensaje   = isset($_POST['mensaje']) ? trim($_POST['mensaje']) : '';

    if (empty($nombre) || empty($correo) \vert{}\vert{} empty($telefono) || empty($categoria) \vert{}\vert{} empty($mensaje)) {
        echo "<script>
                alert('Por favor, completa todos los campos obligatorios.');
                window.history.back();
              </script>";
        exit;
    }

    if (!filter_var($correo, FILTER_VALIDATE_EMAIL)) {
        echo "<script>
                alert('El formato del correo electrónico no es válido.');
                window.history.back();
              </script>";
        exit;
    }

    $stmt =$conn->prepare("INSERT INTO consultas_asesoria (nombre, correo, telefono, categoria, mensaje) VALUES (?, ?, ?, ?, ?)");
    $stmt->bind_param("sssss", $nombre, $correo,$telefono, $categoria,$mensaje);

    if ($stmt->execute()) {
        echo "<script>
                alert('¡Solicitud enviada con éxito! Un asesor de AUTOX se pondrá en contacto contigo pronto.');
                window.location.href = 'index.html';
              </script>";
    } else {
        echo "<script>
                alert('Ocurrió un error al guardar los datos. Inténtalo nuevamente.');
                window.history.back();
              </script>";
    }

    $stmt->close();
} else {
    header("Location: index.html");
    exit;
}

$conn->close();
?>