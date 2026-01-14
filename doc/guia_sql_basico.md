# 📘 GUÍA SQL ESENCIAL - SQLITE
## Lo que DEBES saber para crear tablas, insertar y consultar datos

---

## 📋 ÍNDICE

1. Conceptos Básicos de SQL
2. CREATE TABLE - Crear Tablas
3. INSERT - Insertar Datos
4. SELECT - Consultar/Ver Datos
5. UPDATE - Actualizar Datos
6. DELETE - Eliminar Datos
7. Consultas con WHERE - Filtros
8. Consultas con JOIN - Unir Tablas
9. Comandos Útiles
10. Errores Comunes y Soluciones

---

## 1️⃣ CONCEPTOS BÁSICOS DE SQL

### ¿Qué es SQL?

**SQL** (Structured Query Language) = Lenguaje para comunicarte con la base de datos

### Tipos de Comandos

| Tipo | Qué hace | Comandos |
|------|----------|----------|
| **DDL** | Definir estructura | CREATE, DROP, ALTER |
| **DML** | Manipular datos | INSERT, UPDATE, DELETE |
| **DQL** | Consultar datos | SELECT |

### Sintaxis Básica

```sql
-- Comentario de una línea

/*
   Comentario
   de varias
   líneas
*/

-- SQL NO es case-sensitive, pero por convención:
-- COMANDOS en MAYÚSCULAS
-- nombres_tablas en minúsculas

SELECT * FROM tabla;  -- Punto y coma al final
```

---

## 2️⃣ CREATE TABLE - CREAR TABLAS

### Sintaxis Básica

```sql
CREATE TABLE nombre_tabla (
    columna1 TIPO_DATO RESTRICCIONES,
    columna2 TIPO_DATO RESTRICCIONES,
    ...
);
```

### Tipos de Datos en SQLite

| Tipo | Descripción | Ejemplo |
|------|-------------|---------|
| **INTEGER** | Números enteros | 1, 100, -5 |
| **TEXT** | Texto/cadenas | 'Hola', 'Juan' |
| **REAL** | Números decimales | 3.14, 10.5 |
| **BLOB** | Datos binarios | Imágenes, archivos |
| **NULL** | Sin valor | NULL |

### Restricciones (Constraints)

| Restricción | Qué hace |
|-------------|----------|
| **PRIMARY KEY** | Identifica únicamente cada fila |
| **AUTOINCREMENT** | Incrementa automáticamente el valor |
| **NOT NULL** | El campo no puede estar vacío |
| **UNIQUE** | No permite valores duplicados |
| **DEFAULT** | Valor por defecto si no se especifica |
| **CHECK** | Valida que cumpla una condición |
| **FOREIGN KEY** | Relaciona con otra tabla |

### Ejemplo Simple

```sql
CREATE TABLE Estudiante (
    IdEstudiante INTEGER PRIMARY KEY AUTOINCREMENT,
    Nombre TEXT NOT NULL,
    Edad INTEGER,
    Email TEXT UNIQUE
);
```

### Ejemplo con Todas las Restricciones

```sql
CREATE TABLE Producto (
    IdProducto INTEGER PRIMARY KEY AUTOINCREMENT,
    Nombre TEXT NOT NULL,
    Precio REAL DEFAULT 0.0,
    Stock INTEGER CHECK(Stock >= 0),
    Categoria TEXT,
    Estado CHAR(1) DEFAULT 'A' CHECK(Estado IN ('A', 'X')),
    FechaCreacion DATETIME DEFAULT (datetime('now', 'localtime'))
);
```

### Ejemplo con Foreign Key (Relación)

```sql
-- Tabla padre
CREATE TABLE Categoria (
    IdCategoria INTEGER PRIMARY KEY AUTOINCREMENT,
    Nombre TEXT NOT NULL
);

-- Tabla hijo (relacionada)
CREATE TABLE Producto (
    IdProducto INTEGER PRIMARY KEY AUTOINCREMENT,
    Nombre TEXT NOT NULL,
    IdCategoria INTEGER NOT NULL,
    FOREIGN KEY (IdCategoria) REFERENCES Categoria(IdCategoria)
);
```

### Ejemplos de tu Proyecto AntCiberDron

```sql
-- Tabla simple
CREATE TABLE Sexo (
    IdSexo INTEGER PRIMARY KEY AUTOINCREMENT,
    Nombre VARCHAR(20) NOT NULL UNIQUE,
    Descripcion VARCHAR(100),
    Estado CHAR(1) DEFAULT 'A' CHECK(Estado IN ('A', 'X')),
    FechaCreacion DATETIME DEFAULT (datetime('now', 'localtime')),
    FechaModifica DATETIME DEFAULT (datetime('now', 'localtime'))
);

-- Tabla con múltiples FKs
CREATE TABLE Hormiga (
    IdHormiga INTEGER PRIMARY KEY AUTOINCREMENT,
    IdHormigaTipo INTEGER NOT NULL,
    IdSexo INTEGER NOT NULL,
    IdEstado INTEGER NOT NULL,
    Nombre VARCHAR(50) NOT NULL,
    Descripcion VARCHAR(200),
    Estado CHAR(1) DEFAULT 'A' CHECK(Estado IN ('A', 'X')),
    FechaCreacion DATETIME DEFAULT (datetime('now', 'localtime')),
    FechaModifica DATETIME DEFAULT (datetime('now', 'localtime')),
    FOREIGN KEY (IdHormigaTipo) REFERENCES HormigaTipo(IdHormigaTipo),
    FOREIGN KEY (IdSexo) REFERENCES Sexo(IdSexo),
    FOREIGN KEY (IdEstado) REFERENCES Estado(IdEstado)
);

-- Tabla de relación muchos a muchos
CREATE TABLE HormigaAlimento (
    IdHormigaAlimento INTEGER PRIMARY KEY AUTOINCREMENT,
    IdHormiga INTEGER NOT NULL,
    IdAlimento INTEGER NOT NULL,
    Descripcion VARCHAR(200),
    Estado CHAR(1) DEFAULT 'A' CHECK(Estado IN ('A', 'X')),
    FechaCreacion DATETIME DEFAULT (datetime('now', 'localtime')),
    FechaModifica DATETIME DEFAULT (datetime('now', 'localtime')),
    FOREIGN KEY (IdHormiga) REFERENCES Hormiga(IdHormiga),
    FOREIGN KEY (IdAlimento) REFERENCES Alimento(IdAlimento),
    UNIQUE(IdHormiga, IdAlimento)
);
```

### Eliminar una Tabla

```sql
DROP TABLE nombre_tabla;

-- Si no estás seguro si existe
DROP TABLE IF EXISTS nombre_tabla;
```

---

## 3️⃣ INSERT - INSERTAR DATOS

### Sintaxis Básica

```sql
INSERT INTO nombre_tabla (columna1, columna2, columna3)
VALUES (valor1, valor2, valor3);
```

### Ejemplo Simple

```sql
INSERT INTO Sexo (Nombre, Descripcion)
VALUES ('Macho', 'Hormiga de sexo masculino');
```

### Insertar Múltiples Filas

```sql
INSERT INTO Sexo (Nombre, Descripcion) VALUES 
    ('Macho', 'Hormiga de sexo masculino'),
    ('Hembra', 'Hormiga de sexo femenino'),
    ('Híbrido', 'Hormiga híbrida'),
    ('Asexual', 'Hormiga asexual');
```

### Insertar con Foreign Keys

```sql
-- Primero insertar en tabla padre
INSERT INTO HormigaTipo (Nombre, Descripcion)
VALUES ('Soldado', 'Hormiga defensora');

-- Luego en tabla hijo (usa el ID de la tabla padre)
INSERT INTO Hormiga (IdHormigaTipo, IdSexo, IdEstado, Nombre, Descripcion)
VALUES (2, 1, 1, 'Soldado Ares', 'Soldado de élite');
```

### Insertar Sin Especificar Columnas (NO RECOMENDADO)

```sql
-- Solo si sabes el orden EXACTO de las columnas
INSERT INTO Sexo VALUES (NULL, 'Neutro', 'Sin sexo definido', 'A', datetime('now'), datetime('now'));
```

### Insertar Valores NULL

```sql
INSERT INTO Hormiga (IdHormigaTipo, IdSexo, IdEstado, Nombre, Descripcion)
VALUES (1, 2, 1, 'Larva 01', NULL);  -- Descripción vacía
```

### Ejemplos de tu Proyecto

```sql
-- Insertar Estados
INSERT INTO Estado (Nombre, Descripcion) VALUES 
    ('Vive', 'Hormiga viva y activa'),
    ('Muere', 'Hormiga fallecida');

-- Insertar Hormiga completa
INSERT INTO Hormiga (IdHormigaTipo, IdSexo, IdEstado, Nombre, Descripcion)
VALUES (4, 2, 1, 'Reina Athena', 'Reina fundadora de la colonia principal');

-- Insertar AntCiberDron
INSERT INTO AntCiberDron (Serie)
VALUES ('ACD-2026-ALPHA-001');

-- Insertar relación Hormiga-Dron
INSERT INTO HormigaAntCiberDron (IdHormiga, IdAntCiberDron, Descripcion)
VALUES (1, 1, 'Reina Athena vinculada al dron principal');
```

---

## 4️⃣ SELECT - CONSULTAR/VER DATOS

### Sintaxis Básica

```sql
SELECT columna1, columna2, ...
FROM nombre_tabla;
```

### Seleccionar TODO (todas las columnas)

```sql
SELECT * FROM Sexo;
```

### Seleccionar Columnas Específicas

```sql
SELECT IdSexo, Nombre FROM Sexo;
```

### SELECT con Alias (renombrar columnas)

```sql
SELECT 
    IdSexo AS ID,
    Nombre AS NombreSexo,
    Descripcion AS Detalle
FROM Sexo;
```

### Ordenar Resultados (ORDER BY)

```sql
-- Orden ascendente (A-Z, 1-9)
SELECT * FROM Sexo ORDER BY Nombre ASC;

-- Orden descendente (Z-A, 9-1)
SELECT * FROM Sexo ORDER BY Nombre DESC;

-- Ordenar por múltiples columnas
SELECT * FROM Hormiga 
ORDER BY IdHormigaTipo ASC, Nombre ASC;
```

### Limitar Resultados (LIMIT)

```sql
-- Solo los primeros 5
SELECT * FROM Hormiga LIMIT 5;

-- Del 6 al 10 (saltar 5, tomar 5)
SELECT * FROM Hormiga LIMIT 5 OFFSET 5;
```

### Eliminar Duplicados (DISTINCT)

```sql
SELECT DISTINCT IdHormigaTipo FROM Hormiga;
```

### Contar Registros (COUNT)

```sql
-- Contar todos
SELECT COUNT(*) FROM Sexo;

-- Contar con alias
SELECT COUNT(*) AS TotalSexos FROM Sexo;

-- Contar distintos
SELECT COUNT(DISTINCT IdHormigaTipo) AS TiposUnicos FROM Hormiga;
```

### Funciones de Agregación

```sql
-- Sumar
SELECT SUM(Stock) AS TotalStock FROM Producto;

-- Promedio
SELECT AVG(Precio) AS PrecioPromedio FROM Producto;

-- Máximo
SELECT MAX(Edad) AS EdadMaxima FROM Estudiante;

-- Mínimo
SELECT MIN(Edad) AS EdadMinima FROM Estudiante;
```

---

## 5️⃣ UPDATE - ACTUALIZAR DATOS

### Sintaxis Básica

```sql
UPDATE nombre_tabla
SET columna1 = valor1, columna2 = valor2
WHERE condicion;
```

### ⚠️ IMPORTANTE: Siempre usar WHERE

```sql
-- ❌ PELIGRO: Actualiza TODAS las filas
UPDATE Sexo SET Nombre = 'Test';

-- ✅ CORRECTO: Actualiza solo la fila con ID = 1
UPDATE Sexo SET Nombre = 'Macho' WHERE IdSexo = 1;
```

### Actualizar Una Columna

```sql
UPDATE Sexo 
SET Descripcion = 'Nueva descripción'
WHERE IdSexo = 1;
```

### Actualizar Múltiples Columnas

```sql
UPDATE Hormiga
SET Nombre = 'Reina Athena II',
    Descripcion = 'Reina actualizada',
    FechaModifica = datetime('now', 'localtime')
WHERE IdHormiga = 1;
```

### Actualizar con Cálculos

```sql
UPDATE Producto
SET Precio = Precio * 1.10  -- Aumentar precio 10%
WHERE IdCategoria = 1;
```

### Ejemplos de tu Proyecto

```sql
-- Cambiar estado de hormiga
UPDATE Hormiga
SET IdEstado = 2,  -- Muere
    FechaModifica = datetime('now', 'localtime')
WHERE IdHormiga = 5;

-- Actualizar descripción de sexo
UPDATE Sexo
SET Descripcion = 'Descripción actualizada'
WHERE Nombre = 'Macho';

-- Eliminación lógica (cambiar Estado a 'X')
UPDATE Hormiga
SET Estado = 'X',
    FechaModifica = datetime('now', 'localtime')
WHERE IdHormiga = 3;
```

---

## 6️⃣ DELETE - ELIMINAR DATOS

### Sintaxis Básica

```sql
DELETE FROM nombre_tabla
WHERE condicion;
```

### ⚠️ IMPORTANTE: Siempre usar WHERE

```sql
-- ❌ PELIGRO: Borra TODAS las filas
DELETE FROM Sexo;

-- ✅ CORRECTO: Borra solo la fila con ID = 1
DELETE FROM Sexo WHERE IdSexo = 1;
```

### Ejemplos

```sql
-- Eliminar un registro específico
DELETE FROM Sexo WHERE IdSexo = 5;

-- Eliminar múltiples registros
DELETE FROM Hormiga WHERE IdEstado = 2;  -- Eliminar todas las muertas

-- Eliminar basado en condición múltiple
DELETE FROM Producto WHERE Stock = 0 AND Estado = 'X';
```

### Eliminación Lógica vs Física

```sql
-- FÍSICA (borra realmente, NO RECOMENDADO)
DELETE FROM Hormiga WHERE IdHormiga = 5;

-- LÓGICA (solo marca como eliminado, RECOMENDADO)
UPDATE Hormiga 
SET Estado = 'X',
    FechaModifica = datetime('now', 'localtime')
WHERE IdHormiga = 5;
```

---

## 7️⃣ CONSULTAS CON WHERE - FILTROS

### Operadores de Comparación

| Operador | Significado | Ejemplo |
|----------|-------------|---------|
| `=` | Igual | `WHERE Edad = 20` |
| `!=` o `<>` | Diferente | `WHERE Estado != 'X'` |
| `>` | Mayor que | `WHERE Precio > 100` |
| `<` | Menor que | `WHERE Stock < 10` |
| `>=` | Mayor o igual | `WHERE Edad >= 18` |
| `<=` | Menor o igual | `WHERE Precio <= 50` |

### Operadores Lógicos

```sql
-- AND (ambas condiciones deben cumplirse)
SELECT * FROM Hormiga 
WHERE IdHormigaTipo = 2 AND IdSexo = 1;

-- OR (al menos una condición debe cumplirse)
SELECT * FROM Hormiga 
WHERE IdHormigaTipo = 2 OR IdHormigaTipo = 3;

-- NOT (negación)
SELECT * FROM Sexo 
WHERE NOT Nombre = 'Macho';
```

### Operadores Especiales

```sql
-- BETWEEN (rango)
SELECT * FROM Producto 
WHERE Precio BETWEEN 10 AND 50;

-- IN (lista de valores)
SELECT * FROM Hormiga 
WHERE IdHormigaTipo IN (2, 3, 4);

-- LIKE (búsqueda de patrones)
SELECT * FROM Hormiga 
WHERE Nombre LIKE 'Soldado%';  -- Empieza con "Soldado"

SELECT * FROM Hormiga 
WHERE Nombre LIKE '%Reina%';  -- Contiene "Reina"

-- IS NULL / IS NOT NULL
SELECT * FROM Hormiga 
WHERE Descripcion IS NULL;

SELECT * FROM Hormiga 
WHERE Descripcion IS NOT NULL;
```

### Ejemplos de tu Proyecto

```sql
-- Hormigas vivas
SELECT * FROM Hormiga WHERE Estado = 'A';

-- Hormigas Soldado machos
SELECT * FROM Hormiga 
WHERE IdHormigaTipo = 2 AND IdSexo = 1 AND Estado = 'A';

-- Sexos que no son Macho ni Hembra
SELECT * FROM Sexo 
WHERE Nombre NOT IN ('Macho', 'Hembra');

-- Hormigas cuyo nombre empieza con 'Reina'
SELECT * FROM Hormiga 
WHERE Nombre LIKE 'Reina%';

-- Hormigas sin descripción
SELECT * FROM Hormiga 
WHERE Descripcion IS NULL OR Descripcion = '';
```

---

## 8️⃣ CONSULTAS CON JOIN - UNIR TABLAS

### Tipos de JOIN

```
┌─────────┐         ┌─────────┐
│ Tabla A │         │ Tabla B │
└─────────┘         └─────────┘

INNER JOIN: Solo coincidencias
  A ∩ B

LEFT JOIN: Todos de A + coincidencias de B
  A ∪ (A ∩ B)

RIGHT JOIN: Todos de B + coincidencias de A
  B ∪ (A ∩ B)
```

### INNER JOIN (más común)

```sql
SELECT columnas
FROM tabla1
INNER JOIN tabla2 ON tabla1.columna = tabla2.columna;
```

### Ejemplos Básicos

```sql
-- Productos con su categoría
SELECT 
    p.Nombre AS Producto,
    c.Nombre AS Categoria
FROM Producto p
INNER JOIN Categoria c ON p.IdCategoria = c.IdCategoria;

-- Estudiantes con sus cursos
SELECT 
    e.Nombre AS Estudiante,
    c.Nombre AS Curso
FROM Estudiante e
INNER JOIN Inscripcion i ON e.IdEstudiante = i.IdEstudiante
INNER JOIN Curso c ON i.IdCurso = c.IdCurso;
```

### Ejemplos de tu Proyecto AntCiberDron

```sql
-- Hormigas con su tipo, sexo y estado
SELECT 
    h.IdHormiga,
    h.Nombre AS NombreHormiga,
    ht.Nombre AS TipoHormiga,
    s.Nombre AS Sexo,
    e.Nombre AS Estado
FROM Hormiga h
INNER JOIN HormigaTipo ht ON h.IdHormigaTipo = ht.IdHormigaTipo
INNER JOIN Sexo s ON h.IdSexo = s.IdSexo
INNER JOIN Estado e ON h.IdEstado = e.IdEstado
WHERE h.Estado = 'A';

-- Hormigas con sus alimentos
SELECT 
    h.Nombre AS Hormiga,
    a.Nombre AS Alimento,
    at.Nombre AS TipoAlimento,
    ha.Descripcion
FROM HormigaAlimento ha
INNER JOIN Hormiga h ON ha.IdHormiga = h.IdHormiga
INNER JOIN Alimento a ON ha.IdAlimento = a.IdAlimento
INNER JOIN AlimentoTipo at ON a.IdAlimentoTipo = at.IdAlimentoTipo
WHERE ha.Estado = 'A';

-- Hormigas con sus drones
SELECT 
    h.Nombre AS Hormiga,
    acd.Serie AS SerieDron,
    had.Descripcion
FROM HormigaAntCiberDron had
INNER JOIN Hormiga h ON had.IdHormiga = h.IdHormiga
INNER JOIN AntCiberDron acd ON had.IdAntCiberDron = acd.IdAntCiberDron
WHERE had.Estado = 'A';

-- Alimentos con su tipo
SELECT 
    a.IdAlimento,
    a.Nombre AS NombreAlimento,
    at.Nombre AS TipoAlimento,
    a.Descripcion
FROM Alimento a
INNER JOIN AlimentoTipo at ON a.IdAlimentoTipo = at.IdAlimentoTipo
WHERE a.Estado = 'A';
```

### LEFT JOIN

```sql
-- Todas las hormigas, aunque no tengan dron asignado
SELECT 
    h.Nombre AS Hormiga,
    acd.Serie AS Dron
FROM Hormiga h
LEFT JOIN HormigaAntCiberDron had ON h.IdHormiga = had.IdHormiga
LEFT JOIN AntCiberDron acd ON had.IdAntCiberDron = acd.IdAntCiberDron;
```

### JOIN con WHERE

```sql
-- Solo soldados con sus drones
SELECT 
    h.Nombre AS Hormiga,
    ht.Nombre AS Tipo,
    acd.Serie AS Dron
FROM Hormiga h
INNER JOIN HormigaTipo ht ON h.IdHormigaTipo = ht.IdHormigaTipo
INNER JOIN HormigaAntCiberDron had ON h.IdHormiga = had.IdHormiga
INNER JOIN AntCiberDron acd ON had.IdAntCiberDron = acd.IdAntCiberDron
WHERE ht.Nombre = 'Soldado' AND h.Estado = 'A';
```

---

## 9️⃣ COMANDOS ÚTILES

### Ver Todas las Tablas

```sql
SELECT name FROM sqlite_master WHERE type='table';
```

### Ver Estructura de una Tabla

```sql
PRAGMA table_info(Hormiga);
```

### Ver Foreign Keys

```sql
PRAGMA foreign_key_list(Hormiga);
```

### Activar Foreign Keys (importante en SQLite)

```sql
PRAGMA foreign_keys = ON;
```

### Vaciar una Tabla (eliminar todos los datos)

```sql
DELETE FROM nombre_tabla;
```

### Resetear AUTOINCREMENT

```sql
DELETE FROM sqlite_sequence WHERE name='nombre_tabla';
```

---

## 🔟 ERRORES COMUNES Y SOLUCIONES

### Error 1: "no such table"

```sql
-- ❌ Error
SELECT * FROM Sexos;  -- Tabla se llama "Sexo", no "Sexos"

-- ✅ Solución
SELECT * FROM Sexo;
```

### Error 2: "no such column"

```sql
-- ❌ Error
SELECT IdSexos FROM Sexo;  -- Columna se llama "IdSexo"

-- ✅ Solución
SELECT IdSexo FROM Sexo;
```

### Error 3: Foreign Key Violation

```sql
-- ❌ Error: Intentar insertar ID que no existe
INSERT INTO Hormiga (IdHormigaTipo, IdSexo, IdEstado, Nombre)
VALUES (999, 1, 1, 'Test');  -- IdHormigaTipo 999 no existe

-- ✅ Solución: Verificar que el ID exista
SELECT * FROM HormigaTipo WHERE IdHormigaTipo = 2;  -- Verificar primero
INSERT INTO Hormiga (IdHormigaTipo, IdSexo, IdEstado, Nombre)
VALUES (2, 1, 1, 'Test');
```

### Error 4: UNIQUE Constraint

```sql
-- ❌ Error: Nombre duplicado
INSERT INTO Sexo (Nombre) VALUES ('Macho');  -- Ya existe

-- ✅ Solución: Cambiar el nombre o actualizar el existente
INSERT INTO Sexo (Nombre) VALUES ('Macho2');
```

### Error 5: NOT NULL Constraint

```sql
-- ❌ Error: Campo obligatorio vacío
INSERT INTO Hormiga (IdHormigaTipo) VALUES (2);  -- Faltan IdSexo, IdEstado, Nombre

-- ✅ Solución: Proporcionar todos los campos obligatorios
INSERT INTO Hormiga (IdHormigaTipo, IdSexo, IdEstado, Nombre)
VALUES (2, 1, 1, 'Soldado 1');
```

---

## 📝 CHEAT SHEET RÁPIDA

### Crear Tabla

```sql
CREATE TABLE Tabla (
    Id INTEGER PRIMARY KEY AUTOINCREMENT,
    Nombre TEXT NOT NULL,
    Estado CHAR(1) DEFAULT 'A'
);
```

### Insertar

```sql
INSERT INTO Tabla (Nombre) VALUES ('Valor');
```

### Ver Todo

```sql
SELECT * FROM Tabla;
```

### Ver Filtrado

```sql
SELECT * FROM Tabla WHERE Estado = 'A';
```

### Actualizar

```sql
UPDATE Tabla SET Nombre = 'Nuevo' WHERE Id = 1;
```

### Eliminar

```sql
DELETE FROM Tabla WHERE Id = 1;
```

### JOIN Simple

```sql
SELECT a.*, b.Nombre
FROM TablaA a
INNER JOIN TablaB b ON a.IdB = b.IdB;
```

---

## 🎯 PARA TU PRUEBA RECUERDA

### ✅ Crear Tablas
- PRIMARY KEY AUTOINCREMENT para IDs
- NOT NULL para campos obligatorios
- FOREIGN KEY para relaciones
- DEFAULT para valores automáticos
- CHECK para validaciones

### ✅ Insertar
- Especificar columnas: `INSERT INTO tabla (col1, col2)`
- No insertar el ID (es automático)
- Respetar foreign keys (insertar padre antes que hijo)

### ✅ Consultar
- `SELECT *` para todo
- `WHERE` para filtrar
- `ORDER BY` para ordenar
- `JOIN` para relacionar tablas

### ✅ Actualizar
- Siempre usar WHERE (¡importante!)
- Actualizar FechaModifica

### ✅ Eliminar
- Preferir eliminación lógica (UPDATE Estado = 'X')
- Si es física, siempre usar WHERE

---

**¡Éxito en tu prueba de SQL!** 🚀

---

*Guía creada: Enero 2026*  
*Versión: 1.0*