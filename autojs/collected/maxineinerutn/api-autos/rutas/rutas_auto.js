const express = require("express");

const {
    traerAutos,
    traerAuto,
    agregarAuto,
    modificarAuto,
    borrarAuto
} = require("../controlador/controlador_auto");

const rutas_auto = express.Router();


rutas_auto.get("/", traerAutos);

rutas_auto.get("/:id", traerAuto);

rutas_auto.post("/", agregarAuto);

rutas_auto.put("/:id", modificarAuto);

rutas_auto.delete("/:id", borrarAuto);

// se agregan para que se pueda modificar y eliminar autos mediante POST, ya que algunos clientes no soportan PUT y DELETE
rutas_auto.post("/modificar/:id", modificarAuto);

rutas_auto.post("/eliminar/:id", borrarAuto);


module.exports = rutas_auto;