const mongoose = require("mongoose");

const conectarBD = async () => {

    await mongoose.connect(process.env.MONGO_URI);

    console.log("Conectado a MongoDB");
    console.log("Base de datos:", mongoose.connection.name);
    // console.log("Colecciones:");

    // const colecciones = await mongoose.connection.db.listCollections().toArray();

    // colecciones.forEach(c => {
    //     console.log(" -", c.name);
    // });

};

module.exports = conectarBD;