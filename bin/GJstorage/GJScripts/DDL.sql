-- ==============================================================================
-- CURSO BASICO DE SQL (DDL - Definición de Datos)
-- ==============================================================================
-- 1. DROP TABLE: Borra una tabla si existe.
--    * IMPORTANTE: El orden importa. Borra primero las tablas "hijas" (las que referencian)
--    y luego las "padres".
-- ==============================================================================

DROP VIEW IF EXISTS vwHormiga; -- Borramos la vista primero
DROP TABLE IF EXISTS AntCiberDron;
DROP TABLE IF EXISTS Hormiga;
DROP TABLE IF EXISTS HormigaTipo;
DROP TABLE IF EXISTS AlimentoTipo;
DROP TABLE IF EXISTS Sexo;
DROP TABLE IF EXISTS Estado;

-- ==============================================================================
-- 2. CREATE TABLE: Crea el contenedor de los datos.
--    * PRIMARY KEY: Identificador único (1, 2, 3...).
--    * AUTOINCREMENT: La base de datos pone el número sola.
--    * NOT NULL: Obligatorio llenar el dato.
--    * UNIQUE: No se puede repetir el nombre.
-- ==============================================================================

CREATE TABLE AlimentoTipo (
     IdAlimentoTipo INTEGER PRIMARY KEY AUTOINCREMENT
    ,Nombre         VARCHAR(50) NOT NULL UNIQUE
    ,Descripcion    VARCHAR(100)
    
    ,Estado         VARCHAR(1)  NOT NULL DEFAULT 'A'
    ,FechaCreacion  DATETIME    DEFAULT (datetime('now','localtime'))
    ,FechaModifica  DATETIME    DEFAULT (datetime('now','localtime'))
);

CREATE TABLE HormigaTipo (
     IdHormigaTipo  INTEGER PRIMARY KEY AUTOINCREMENT     
    ,Nombre         VARCHAR(50) NOT NULL UNIQUE
    ,Descripcion    VARCHAR(100) 

    ,Estado         VARCHAR(1)  NOT NULL DEFAULT 'A'
    ,FechaCreacion  DATETIME    DEFAULT (datetime('now','localtime'))
    ,FechaModifica  DATETIME    DEFAULT (datetime('now','localtime'))
);

CREATE TABLE Sexo (
     IdSexo         INTEGER PRIMARY KEY AUTOINCREMENT
    ,Nombre         VARCHAR(15) NOT NULL UNIQUE
    ,Descripcion    VARCHAR(50)

    ,Estado         VARCHAR(1)  NOT NULL DEFAULT 'A'
    ,FechaCreacion  DATETIME    DEFAULT (datetime('now','localtime'))
    ,FechaModifica  DATETIME    DEFAULT (datetime('now','localtime'))
);

CREATE TABLE Estado (
     IdEstado       INTEGER PRIMARY KEY AUTOINCREMENT
    ,Nombre         VARCHAR(15) NOT NULL UNIQUE
    ,Descripcion    VARCHAR(50)

    ,Estado         VARCHAR(1)  NOT NULL DEFAULT 'A'
    ,FechaCreacion  DATETIME    DEFAULT (datetime('now','localtime'))
    ,FechaModifica  DATETIME    DEFAULT (datetime('now','localtime'))
);

CREATE TABLE Hormiga (
     IdHormiga      INTEGER PRIMARY KEY AUTOINCREMENT
    ,IdHormigaTipo  INTEGER NOT NULL REFERENCES HormigaTipo (IdHormigaTipo)
    ,IdSexo         INTEGER NOT NULL REFERENCES Sexo        (IdSexo)
    ,IdEstado       INTEGER NOT NULL REFERENCES Estado      (IdEstado)
    ,Nombre         VARCHAR(50) NOT NULL 
    ,Descripcion    VARCHAR(100)
    
    ,Estado         VARCHAR(1)  NOT NULL DEFAULT 'A'
    ,FechaCreacion  DATETIME    DEFAULT (datetime('now','localtime'))
    ,FechaModifica  DATETIME    DEFAULT (datetime('now','localtime'))
);

CREATE TABLE AntCiberDron (
     IdAntCiberDron INTEGER PRIMARY KEY AUTOINCREMENT
    ,IdHormiga      INTEGER NOT NULL REFERENCES Hormiga (IdHormiga)
    ,Serie          VARCHAR(20) NOT NULL UNIQUE
    
    ,Estado         VARCHAR(1)  NOT NULL DEFAULT 'A'
    ,FechaCreacion  DATETIME    DEFAULT (datetime('now','localtime'))
    ,FechaModifica  DATETIME    DEFAULT (datetime('now','localtime'))
);

-- ==============================================================================
-- 3. CREATE VIEW (La "Vista" Mágica):
--    * Esto sirve para responder a: "¿Qué significan esos números?"
--    * Une las tablas para mostrar TEXTO en lugar de IDs (1, 2...).
-- ==============================================================================
CREATE VIEW vwHormiga AS
SELECT 
      H.IdHormiga
    , HT.Nombre AS Tipo
    , S.Nombre  AS Sexo
    , E.Nombre  AS EstadoHormiga
    , H.Nombre  AS Nombre
    , H.Descripcion
    , H.Estado
    , H.FechaCreacion
    , H.FechaModifica
FROM Hormiga H
JOIN HormigaTipo HT ON H.IdHormigaTipo = HT.IdHormigaTipo
JOIN Sexo S         ON H.IdSexo        = S.IdSexo
JOIN Estado E       ON H.IdEstado      = E.IdEstado
WHERE H.Estado = 'A';
-- ==============================================================================
-- 4. INSERT DATA: Llena las tablas con datos iniciales.

-- ==============================================================================
-- CURSO BASICO DE SQL (DML - Manipulación de Datos)
-- ==============================================================================
-- 1. INSERT INTO: Agrega filas a la tabla.
--    Sintaxis: INSERT INTO Tabla (Columna1, Columna2) VALUES (Valor1, Valor2);
-- ==============================================================================

-- A. Llenamos los catálogos (Tablas Padres)
INSERT INTO Sexo (Nombre, Descripcion) VALUES 
 ('Macho',   'Masculino'),
 ('Hembra',  'Femenina'),
 ('Hibrido', 'Hibrido'),
 ('Asexual', 'Asexual');

INSERT INTO AlimentoTipo (Nombre, Descripcion) VALUES 
 ('Carnivoro',    'Proteina'),
 ('Herbivoro',    'Vegetales'),
 ('Omnivoro',     'De todo'),
 ('Nectarivoro',  'Azucar');

INSERT INTO HormigaTipo (Nombre, Descripcion) VALUES 
 ('Larva',       'En etapa de Larva'),
 ('Soldado',     'Encargada de la Defensa'),
 ('Rastreadora', 'Encargada de buscar alimento'),
 ('Reina',       'Encargada de la reproduccion'),
 ('Zangano',     'Macho para reproduccion');

INSERT INTO Estado (Nombre, Descripcion) VALUES 
 ('Vive',  'Esta viva'),
 ('Muere', 'Ha muerto'),
 ('Finge', 'Su muerte');

-- B. Llenamos la tabla principal (Hormiga) usando los IDs de arriba
-- Supongamos: 1=Larva, 2=Soldado | 1=Macho, 2=Hembra | 1=Vive
INSERT INTO Hormiga (IdHormigaTipo, IdSexo, IdEstado, Nombre, Descripcion) VALUES 
 (1, 2, 1, 'Hormiga1', 'Primera hormiga de prueba'),
 (2, 1, 1, 'Hormiga2', 'Segunda hormiga soldado'),
 (3, 2, 1, 'Hormiga3', 'Tercera hormiga rastreadora'),
 (4, 2, 1, 'Hormiga4', 'La Reina madre');

-- C. Insertar un AntCiberDron
INSERT INTO AntCiberDron (IdHormiga, Serie) VALUES (2, 'S001');

-- ==============================================================================
-- 2. UPDATE: ¿Cómo corregir un dato?
--    * SIEMPRE usa el WHERE, o cambiarás TODOS los registros.
-- ==============================================================================
-- Corrección: Cambiamos el nombre de la Hormiga 1
-- UPDATE Hormiga SET Nombre = 'Pepe' WHERE IdHormiga = 1;

-- ==============================================================================
-- 3. DELETE: ¿Cómo borrar un dato?
--    * SIEMPRE usa el WHERE. ¡Cuidado! Es irreversible.
-- ==============================================================================
-- Borrado: Eliminamos la hormiga 3
-- DELETE FROM Hormiga WHERE IdHormiga = 3;

-- ==============================================================================
-- 4. SELECT: ¿Cómo ver los datos?
-- ==============================================================================
-- Ver datos crudos (con números):
-- SELECT * FROM Hormiga;

-- Ver datos bonitos (usando la VISTA que creamos):
SELECT * FROM vwHormiga;

SELECT * FROM Sexo;