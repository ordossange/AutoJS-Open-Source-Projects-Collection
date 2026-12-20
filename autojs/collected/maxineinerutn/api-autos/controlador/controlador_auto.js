const Auto = require("../modelos/modelo_auto");


// GET /autos
const traerAutos = async (req, res) => {

    try {

        const autos = await Auto.find();

        res.status(200).json(autos);

    } catch (error) {

        res.status(500).json({
            mensaje: "Error al obtener los autos desde la base de datos",
            error: error.message
        });

    }

};


// GET /autos/:id
const traerAuto = async (req, res) => {

    try {

        const id = Number(req.params.id);

        const auto = await Auto.findOne({ id: id });

        if ( ! auto) {

            return res.status(404).json({
                mensaje: "No existe un auto con ese id en la base de datos"
            });

        }

        res.status(200).json(auto);

    } catch (error) {

        res.status(500).json({
            mensaje: "Error al obtener el auto desde la base de datos",
            error: error.message
        });

    }

};


// POST /autos
const agregarAuto = async (req, res) => {

    try {

        let { id, marca, precio, color } = req.body;

        // Si no se recibe id, generar uno automáticamente
        if (id === undefined || id === null || id === "") {

            const ultimoAuto = await Auto
                .findOne()
                .sort({ id: -1 });

            id = ultimoAuto ? ultimoAuto.id + 1 : 1;

        } else {

            // Si se recibió un id, convertirlo a Number
            id = Number(id);

            if (isNaN(id)) {

                return res.status(400).json({
                    mensaje: "El id debe ser numérico"
                });

            }
        }

        const autoExistente = await Auto.findOne({ id: id });

        if (autoExistente) {

            return res.status(400).json({
                mensaje: "Ya existe un auto con ese id en la base de datos"
            });

        }

        const nuevoAuto = new Auto({
            id,
            marca,
            precio,
            color
        });

        const autoGuardado = await nuevoAuto.save();

        res.status(201).json(autoGuardado);

    } catch (error) {

        res.status(500).json({
            mensaje: "Error al agregar el auto a la base de datos",
            error: error.message
        });

    }

};


// PUT /autos/:id
const modificarAuto = async (req, res) => {

    try {

        const id = Number(req.params.id);

        const autoModificado = await Auto.findOneAndUpdate(
            { id: id },
            req.body,
            {
                returnDocument: "after",
                runValidators: true
            }
        );

        if (!autoModificado) {

            return res.status(404).json({
                mensaje: "No existe un auto con ese id en la base de datos"
            });

        }

        res.status(200).json(autoModificado);
        
    } catch (error) {

        res.status(500).json({
            mensaje: "Error al modificar el auto en la base de datos",
            error: error.message
        });

    }

};


// DELETE /autos/:id
const borrarAuto = async (req, res) => {

    try {

        const id = Number(req.params.id);

        const autoEliminado = await Auto.findOneAndDelete({
            id: id
        });

        if (!autoEliminado) {

            return res.status(404).json({
                mensaje: "No existe un auto con ese id en la base de datos"
            });

        }

        res.status(200).json({
            mensaje: "Auto eliminado correctamente",
            auto: autoEliminado
        });

    } catch (error) {

        res.status(500).json({
            mensaje: "Error al eliminar el auto de la base de datos",
            error: error.message
        });

    }

};


module.exports = {
    traerAutos,
    traerAuto,
    agregarAuto,
    modificarAuto,
    borrarAuto
};