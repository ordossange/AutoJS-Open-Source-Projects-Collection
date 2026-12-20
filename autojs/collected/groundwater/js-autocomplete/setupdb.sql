DROP TABLE IF EXISTS token;
CREATE TABLE token (
    id serial PRIMARY KEY,
    value TEXT,
    type VARCHAR(256),
    trimmed BOOLEAN,
    UNIQUE(value, type)
);

DROP TABLE IF EXISTS package;
CREATE TABLE package (
    id serial PRIMARY KEY,
    name TEXT,
    namespace TEXT,
    UNIQUE(name, namespace)
);

DROP TABLE IF EXISTS file;
CREATE TABLE file (
    id serial PRIMARY KEY,
    path TEXT UNIQUE,
    language TEXT,
    package INTEGER REFERENCES package,
    length INT
);

DROP TABLE IF EXISTS point;
CREATE TABLE point (
    id serial PRIMARY KEY,
    file INTEGER REFERENCES file(id),
    token INTEGER REFERENCES token(id),
    row INTEGER,
    col INTEGER,
    position INTEGER,
    UNIQUE(file, position)
);

DROP TABLE IF EXISTS dependency;
CREATE TABLE dependency (
    id serial PRIMARY KEY,
    source INTEGER REFERENCES package,
    depends INTEGER REFERENCES package,
    UNIQUE(source, depends)
);
