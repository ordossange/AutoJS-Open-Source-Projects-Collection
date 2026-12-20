const mongoose = require("mongoose");

const autoSchema = new mongoose.Schema({
    id: {
        type: Number,
        required: true,
        unique: true
    },

    marca: {
        type: String,
        required: true
    },

    precio: {
        type: Number,
        required: true
    },

    color: {
        type: String,
        required: true
    }
});

module.exports = mongoose.models.Auto || mongoose.model("Auto", autoSchema);