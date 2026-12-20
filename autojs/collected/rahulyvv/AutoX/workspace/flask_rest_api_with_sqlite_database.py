import sqlite3
from flask import Flask, jsonify

app = Flask(__name__)
app.config['SQLALCHEMY_DATABASE_URI'] = 'sqlite:///database.db'
db = sqlite3.connect('database.db')

def get_users():
    users = db.execute("SELECT * FROM users").fetchall()
    return jsonify(users)

def get_products():
    products = db.execute("SELECT * FROM products").fetchall()
    return jsonify(products)

if __name__ == '__main__':
    app.run(debug=True, port=5001)