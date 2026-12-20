const express = require("express");
const dotenv = require("dotenv");

const conectarBD = require("./bd/conexion");
const rutas_auto = require("./rutas/rutas_auto");

dotenv.config();

const app = express();

const cors = require("cors");

app.use(cors());

// para procesar application/x-www-form-urlencoded.
app.use(express.urlencoded({ extended: true }));

app.use(express.json());

app.use("/autos", rutas_auto);

app.get("/", (req, res) => {
    res.json({
        mensaje: "API de autos funcionando correctamente"
    });
});

const PORT = process.env.PORT || 3000;

const iniciarServidor = async () => {

    try {

        await conectarBD();

        app.listen(PORT, () => {
            console.log(`Servidor ejecutándose en puerto ${PORT}`);
        });

    } catch (error) {

        console.error("Error al conectar con MongoDB:");
        console.error(error.message);

    }

};

iniciarServidor();