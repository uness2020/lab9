<?php
if ($_SERVER["REQUEST_METHOD"] == "POST") {
    include_once '../service/EtudiantService.php';
    $id = $_POST['id'];
    $es = new EtudiantService();
    $es->delete(new Etudiant($id, null, null, null, null));

    header('Content-Type: application/json');
    echo json_encode($es->findAllApi());
}
