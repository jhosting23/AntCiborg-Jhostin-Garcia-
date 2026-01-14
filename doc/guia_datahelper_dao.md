# 📘 GUÍA COMPLETA: PATRÓN DAO Y DATHELPER
## Sistema de Acceso a Datos - AntCiberDron

---

## 📋 ÍNDICE

1. Introducción al Patrón DAO
2. Arquitectura del Sistema
3. Componentes Principales
4. DTOs (Data Transfer Objects)
5. DAOs (Data Access Objects)
6. DataHelper - El Corazón del Sistema
7. Operaciones CRUD Completas
8. Ejemplos Prácticos por Tabla
9. Buenas Prácticas
10. Manejo de Errores
11. Casos de Uso Avanzados

---

## 1️⃣ INTRODUCCIÓN AL PATRÓN DAO

### ¿Qué es el Patrón DAO?

El **Data Access Object (DAO)** es un patrón de diseño que separa la lógica de negocio de la lógica de acceso a datos.

**Beneficios:**
- ✅ Código más organizado y mantenible
- ✅ Reutilización de código
- ✅ Separación de responsabilidades
- ✅ Facilita las pruebas
- ✅ Cambios en la BD sin afectar la lógica de negocio

### Flujo de Datos

```
[INTERFAZ USUARIO] 
       ↓
[BUSINESS LOGIC] 
       ↓
[DAO] → [DataHelper] → [BASE DE DATOS]
       ↑
[DTO] (Transporta datos)
```

---

## 2️⃣ ARQUITECTURA DEL SISTEMA

### Estructura de Capas

```
┌─────────────────────────────────────┐
│   CAPA DE PRESENTACIÓN (UI)         │
│   - Formularios                     │
│   - Ventanas                        │
└─────────────────────────────────────┘
              ↓ ↑
┌─────────────────────────────────────┐
│   CAPA DE NEGOCIO (Business Logic)  │
│   - Validaciones                    │
│   - Reglas de negocio               │
└─────────────────────────────────────┘
              ↓ ↑
┌─────────────────────────────────────┐
│   CAPA DE ACCESO A DATOS            │
│   - DAOs (GJSexoDAO)                │
│   - DTOs (GJSexoDTO)                │
│   - DataHelper (GJDataHelperSQLite) │
└─────────────────────────────────────┘
              ↓ ↑
┌─────────────────────────────────────┐
│   BASE DE DATOS (SQLite)            │
│   - Tablas                          │
│   - Relaciones                      │
└─────────────────────────────────────┘
```

---

## 3️⃣ COMPONENTES PRINCIPALES

### 3.1 DTO (Data Transfer Object)

**Definición:** Clase simple que representa una fila de la tabla en la base de datos.

**Características:**
- Solo contiene atributos (campos)
- Tiene getters y setters
- No contiene lógica de negocio
- Refleja exactamente la estructura de la tabla

**Ejemplo: GJSexoDTO.java**

```java
package GJDataAccessComponent.GJDTOs;

public class GJSexoDTO {
    // Atributos - Coinciden con las columnas de la tabla
    private Integer IdSexo;
    private String Nombre;
    private String Descripcion;
    private String Estado;
    private String FechaCreacion;
    private String FechaModifica;
    
    // Constructor vacío (obligatorio)
    public GJSexoDTO() {}
    
    // Constructor con parámetros (opcional pero útil)
    public GJSexoDTO(String nombre, String descripcion) {
        this.Nombre = nombre;
        this.Descripcion = descripcion;
    }
    
    // Getters y Setters
    public Integer getIdSexo() {
        return IdSexo;
    }
    
    public void setIdSexo(Integer idSexo) {
        this.IdSexo = idSexo;
    }
    
    public String getNombre() {
        return Nombre;
    }
    
    public void setNombre(String nombre) {
        this.Nombre = nombre;
    }
    
    public String getDescripcion() {
        return Descripcion;
    }
    
    public void setDescripcion(String descripcion) {
        this.Descripcion = descripcion;
    }
    
    public String getEstado() {
        return Estado;
    }
    
    public void setEstado(String estado) {
        this.Estado = estado;
    }
    
    public String getFechaCreacion() {
        return FechaCreacion;
    }
    
    public void setFechaCreacion(String fechaCreacion) {
        this.FechaCreacion = fechaCreacion;
    }
    
    public String getFechaModifica() {
        return FechaModifica;
    }
    
    public void setFechaModifica(String fechaModifica) {
        this.FechaModifica = fechaModifica;
    }
    
    // Método toString (útil para debugging)
    @Override
    public String toString() {
        return "GJSexoDTO{" +
                "IdSexo=" + IdSexo +
                ", Nombre='" + Nombre + '\'' +
                ", Descripcion='" + Descripcion + '\'' +
                ", Estado='" + Estado + '\'' +
                '}';
    }
}
```

### 3.2 DAO (Data Access Object)

**Definición:** Clase que proporciona métodos para acceder a los datos de una tabla específica.

**Características:**
- Hereda de DataHelper
- Proporciona acceso a operaciones CRUD
- Puede agregar métodos personalizados

**Ejemplo: GJSexoDAO.java**

```java
package GJDataAccessComponent.GJDAOs;

import GJDataAccessComponent.GJDTOs.GJSexoDTO;
import GJDataAccessComponent.GJHelpers.GJDataHelperSQLiteDAO;
import GJInfrastructureComponent.GJAppException;

public class GJSexoDAO extends GJDataHelperSQLiteDAO<GJSexoDTO> {
    
    // Constructor - conecta el DTO con la tabla
    public GJSexoDAO() throws GJAppException {
        super(GJSexoDTO.class, "Sexo", "IdSexo");
        //     ↑ Clase DTO    ↑ Tabla  ↑ Columna PK
    }
    
    // Aquí puedes agregar métodos personalizados
    // Por ejemplo: buscar por nombre
    public GJSexoDTO buscarPorNombre(String nombre) throws GJAppException {
        List<GJSexoDTO> todos = readAll();
        for(GJSexoDTO sexo : todos) {
            if(sexo.getNombre().equalsIgnoreCase(nombre)) {
                return sexo;
            }
        }
        return null;
    }
}
```

---

## 4️⃣ DTOs COMPLETOS - TODAS LAS TABLAS

### GJEstadoDTO.java

```java
package GJDataAccessComponent.GJDTOs;

public class GJEstadoDTO {
    private Integer IdEstado;
    private String Nombre;
    private String Descripcion;
    private String Estado;
    private String FechaCreacion;
    private String FechaModifica;
    
    public GJEstadoDTO() {}
    
    // Getters y Setters
    public Integer getIdEstado() { return IdEstado; }
    public void setIdEstado(Integer idEstado) { this.IdEstado = idEstado; }
    
    public String getNombre() { return Nombre; }
    public void setNombre(String nombre) { this.Nombre = nombre; }
    
    public String getDescripcion() { return Descripcion; }
    public void setDescripcion(String descripcion) { this.Descripcion = descripcion; }
    
    public String getEstado() { return Estado; }
    public void setEstado(String estado) { this.Estado = estado; }
    
    public String getFechaCreacion() { return FechaCreacion; }
    public void setFechaCreacion(String fechaCreacion) { this.FechaCreacion = fechaCreacion; }
    
    public String getFechaModifica() { return FechaModifica; }
    public void setFechaModifica(String fechaModifica) { this.FechaModifica = fechaModifica; }
}
```

### GJHormigaTipoDTO.java

```java
package GJDataAccessComponent.GJDTOs;

public class GJHormigaTipoDTO {
    private Integer IdHormigaTipo;
    private String Nombre;
    private String Descripcion;
    private String Estado;
    private String FechaCreacion;
    private String FechaModifica;
    
    public GJHormigaTipoDTO() {}
    
    // Getters y Setters
    public Integer getIdHormigaTipo() { return IdHormigaTipo; }
    public void setIdHormigaTipo(Integer idHormigaTipo) { this.IdHormigaTipo = idHormigaTipo; }
    
    public String getNombre() { return Nombre; }
    public void setNombre(String nombre) { this.Nombre = nombre; }
    
    public String getDescripcion() { return Descripcion; }
    public void setDescripcion(String descripcion) { this.Descripcion = descripcion; }
    
    public String getEstado() { return Estado; }
    public void setEstado(String estado) { this.Estado = estado; }
    
    public String getFechaCreacion() { return FechaCreacion; }
    public void setFechaCreacion(String fechaCreacion) { this.FechaCreacion = fechaCreacion; }
    
    public String getFechaModifica() { return FechaModifica; }
    public void setFechaModifica(String fechaModifica) { this.FechaModifica = fechaModifica; }
}
```

### GJAlimentoTipoDTO.java

```java
package GJDataAccessComponent.GJDTOs;

public class GJAlimentoTipoDTO {
    private Integer IdAlimentoTipo;
    private String Nombre;
    private String Descripcion;
    private String Estado;
    private String FechaCreacion;
    private String FechaModifica;
    
    public GJAlimentoTipoDTO() {}
    
    // Getters y Setters
    public Integer getIdAlimentoTipo() { return IdAlimentoTipo; }
    public void setIdAlimentoTipo(Integer idAlimentoTipo) { this.IdAlimentoTipo = idAlimentoTipo; }
    
    public String getNombre() { return Nombre; }
    public void setNombre(String nombre) { this.Nombre = nombre; }
    
    public String getDescripcion() { return Descripcion; }
    public void setDescripcion(String descripcion) { this.Descripcion = descripcion; }
    
    public String getEstado() { return Estado; }
    public void setEstado(String estado) { this.Estado = estado; }
    
    public String getFechaCreacion() { return FechaCreacion; }
    public void setFechaCreacion(String fechaCreacion) { this.FechaCreacion = fechaCreacion; }
    
    public String getFechaModifica() { return FechaModifica; }
    public void setFechaModifica(String fechaModifica) { this.FechaModifica = fechaModifica; }
}
```

### GJAlimentoDTO.java

```java
package GJDataAccessComponent.GJDTOs;

public class GJAlimentoDTO {
    private Integer IdAlimento;
    private Integer IdAlimentoTipo;
    private String Nombre;
    private String Descripcion;
    private String Estado;
    private String FechaCreacion;
    private String FechaModifica;
    
    public GJAlimentoDTO() {}
    
    // Getters y Setters
    public Integer getIdAlimento() { return IdAlimento; }
    public void setIdAlimento(Integer idAlimento) { this.IdAlimento = idAlimento; }
    
    public Integer getIdAlimentoTipo() { return IdAlimentoTipo; }
    public void setIdAlimentoTipo(Integer idAlimentoTipo) { this.IdAlimentoTipo = idAlimentoTipo; }
    
    public String getNombre() { return Nombre; }
    public void setNombre(String nombre) { this.Nombre = nombre; }
    
    public String getDescripcion() { return Descripcion; }
    public void setDescripcion(String descripcion) { this.Descripcion = descripcion; }
    
    public String getEstado() { return Estado; }
    public void setEstado(String estado) { this.Estado = estado; }
    
    public String getFechaCreacion() { return FechaCreacion; }
    public void setFechaCreacion(String fechaCreacion) { this.FechaCreacion = fechaCreacion; }
    
    public String getFechaModifica() { return FechaModifica; }
    public void setFechaModifica(String fechaModifica) { this.FechaModifica = fechaModifica; }
}
```

### GJHormigaDTO.java

```java
package GJDataAccessComponent.GJDTOs;

public class GJHormigaDTO {
    private Integer IdHormiga;
    private Integer IdHormigaTipo;
    private Integer IdSexo;
    private Integer IdEstado;
    private String Nombre;
    private String Descripcion;
    private String Estado;
    private String FechaCreacion;
    private String FechaModifica;
    
    public GJHormigaDTO() {}
    
    // Getters y Setters
    public Integer getIdHormiga() { return IdHormiga; }
    public void setIdHormiga(Integer idHormiga) { this.IdHormiga = idHormiga; }
    
    public Integer getIdHormigaTipo() { return IdHormigaTipo; }
    public void setIdHormigaTipo(Integer idHormigaTipo) { this.IdHormigaTipo = idHormigaTipo; }
    
    public Integer getIdSexo() { return IdSexo; }
    public void setIdSexo(Integer idSexo) { this.IdSexo = idSexo; }
    
    public Integer getIdEstado() { return IdEstado; }
    public void setIdEstado(Integer idEstado) { this.IdEstado = idEstado; }
    
    public String getNombre() { return Nombre; }
    public void setNombre(String nombre) { this.Nombre = nombre; }
    
    public String getDescripcion() { return Descripcion; }
    public void setDescripcion(String descripcion) { this.Descripcion = descripcion; }
    
    public String getEstado() { return Estado; }
    public void setEstado(String estado) { this.Estado = estado; }
    
    public String getFechaCreacion() { return FechaCreacion; }
    public void setFechaCreacion(String fechaCreacion) { this.FechaCreacion = fechaCreacion; }
    
    public String getFechaModifica() { return FechaModifica; }
    public void setFechaModifica(String fechaModifica) { this.FechaModifica = fechaModifica; }
}
```

### GJAntCiberDronDTO.java

```java
package GJDataAccessComponent.GJDTOs;

public class GJAntCiberDronDTO {
    private Integer IdAntCiberDron;
    private String Serie;
    private String Estado;
    private String FechaCreacion;
    private String FechaModifica;
    
    public GJAntCiberDronDTO() {}
    
    // Getters y Setters
    public Integer getIdAntCiberDron() { return IdAntCiberDron; }
    public void setIdAntCiberDron(Integer idAntCiberDron) { this.IdAntCiberDron = idAntCiberDron; }
    
    public String getSerie() { return Serie; }
    public void setSerie(String serie) { this.Serie = serie; }
    
    public String getEstado() { return Estado; }
    public void setEstado(String estado) { this.Estado = estado; }
    
    public String getFechaCreacion() { return FechaCreacion; }
    public void setFechaCreacion(String fechaCreacion) { this.FechaCreacion = fechaCreacion; }
    
    public String getFechaModifica() { return FechaModifica; }
    public void setFechaModifica(String fechaModifica) { this.FechaModifica = fechaModifica; }
}
```

### GJHormigaAlimentoDTO.java

```java
package GJDataAccessComponent.GJDTOs;

public class GJHormigaAlimentoDTO {
    private Integer IdHormigaAlimento;
    private Integer IdHormiga;
    private Integer IdAlimento;
    private String Descripcion;
    private String Estado;
    private String FechaCreacion;
    private String FechaModifica;
    
    public GJHormigaAlimentoDTO() {}
    
    // Getters y Setters
    public Integer getIdHormigaAlimento() { return IdHormigaAlimento; }
    public void setIdHormigaAlimento(Integer id) { this.IdHormigaAlimento = id; }
    
    public Integer getIdHormiga() { return IdHormiga; }
    public void setIdHormiga(Integer idHormiga) { this.IdHormiga = idHormiga; }
    
    public Integer getIdAlimento() { return IdAlimento; }
    public void setIdAlimento(Integer idAlimento) { this.IdAlimento = idAlimento; }
    
    public String getDescripcion() { return Descripcion; }
    public void setDescripcion(String descripcion) { this.Descripcion = descripcion; }
    
    public String getEstado() { return Estado; }
    public void setEstado(String estado) { this.Estado = estado; }
    
    public String getFechaCreacion() { return FechaCreacion; }
    public void setFechaCreacion(String fechaCreacion) { this.FechaCreacion = fechaCreacion; }
    
    public String getFechaModifica() { return FechaModifica; }
    public void setFechaModifica(String fechaModifica) { this.FechaModifica = fechaModifica; }
}
```

### GJHormigaAntCiberDronDTO.java

```java
package GJDataAccessComponent.GJDTOs;

public class GJHormigaAntCiberDronDTO {
    private Integer IdHormigaAntCiberDron;
    private Integer IdHormiga;
    private Integer IdAntCiberDron;
    private String Descripcion;
    private String Estado;
    private String FechaCreacion;
    private String FechaModifica;
    
    public GJHormigaAntCiberDronDTO() {}
    
    // Getters y Setters
    public Integer getIdHormigaAntCiberDron() { return IdHormigaAntCiberDron; }
    public void setIdHormigaAntCiberDron(Integer id) { this.IdHormigaAntCiberDron = id; }
    
    public Integer getIdHormiga() { return IdHormiga; }
    public void setIdHormiga(Integer idHormiga) { this.IdHormiga = idHormiga; }
    
    public Integer getIdAntCiberDron() { return IdAntCiberDron; }
    public void setIdAntCiberDron(Integer idAntCiberDron) { this.IdAntCiberDron = idAntCiberDron; }
    
    public String getDescripcion() { return Descripcion; }
    public void setDescripcion(String descripcion) { this.Descripcion = descripcion; }
    
    public String getEstado() { return Estado; }
    public void setEstado(String estado) { this.Estado = estado; }
    
    public String getFechaCreacion() { return FechaCreacion; }
    public void setFechaCreacion(String fechaCreacion) { this.FechaCreacion = fechaCreacion; }
    
    public String getFechaModifica() { return FechaModifica; }
    public void setFechaModifica(String fechaModifica) { this.FechaModifica = fechaModifica; }
}
```

---

## 5️⃣ DAOs COMPLETOS - TODAS LAS TABLAS

### GJEstadoDAO.java

```java
package GJDataAccessComponent.GJDAOs;

import GJDataAccessComponent.GJDTOs.GJEstadoDTO;
import GJDataAccessComponent.GJHelpers.GJDataHelperSQLiteDAO;
import GJInfrastructureComponent.GJAppException;

public class GJEstadoDAO extends GJDataHelperSQLiteDAO<GJEstadoDTO> {
    public GJEstadoDAO() throws GJAppException {
        super(GJEstadoDTO.class, "Estado", "IdEstado");
    }
}
```

### GJHormigaTipoDAO.java

```java
package GJDataAccessComponent.GJDAOs;

import GJDataAccessComponent.GJDTOs.GJHormigaTipoDTO;
import GJDataAccessComponent.GJHelpers.GJDataHelperSQLiteDAO;
import GJInfrastructureComponent.GJAppException;

public class GJHormigaTipoDAO extends GJDataHelperSQLiteDAO<GJHormigaTipoDTO> {
    public GJHormigaTipoDAO() throws GJAppException {
        super(GJHormigaTipoDTO.class, "HormigaTipo", "IdHormigaTipo");
    }
}
```

### GJAlimentoTipoDAO.java

```java
package GJDataAccessComponent.GJDAOs;

import GJDataAccessComponent.GJDTOs.GJAlimentoTipoDTO;
import GJDataAccessComponent.GJHelpers.GJDataHelperSQLiteDAO;
import GJInfrastructureComponent.GJAppException;

public class GJAlimentoTipoDAO extends GJDataHelperSQLiteDAO<GJAlimentoTipoDTO> {
    public GJAlimentoTipoDAO() throws GJAppException {
        super(GJAlimentoTipoDTO.class, "AlimentoTipo", "IdAlimentoTipo");
    }
}
```

### GJAlimentoDAO.java

```java
package GJDataAccessComponent.GJDAOs;

import GJDataAccessComponent.GJDTOs.GJAlimentoDTO;
import GJDataAccessComponent.GJHelpers.GJDataHelperSQLiteDAO;
import GJInfrastructureComponent.GJAppException;

public class GJAlimentoDAO extends GJDataHelperSQLiteDAO<GJAlimentoDTO> {
    public GJAlimentoDAO() throws GJAppException {
        super(GJAlimentoDTO.class, "Alimento", "IdAlimento");
    }
}
```

### GJHormigaDAO.java

```java
package GJDataAccessComponent.GJDAOs;

import GJDataAccessComponent.GJDTOs.GJHormigaDTO;
import GJDataAccessComponent.GJHelpers.GJDataHelperSQLiteDAO;
import GJInfrastructureComponent.GJAppException;

public class GJHormigaDAO extends GJDataHelperSQLiteDAO<GJHormigaDTO> {
    public GJHormigaDAO() throws GJAppException {
        super(GJHormigaDTO.class, "Hormiga", "IdHormiga");
    }
}
```

### GJAntCiberDronDAO.java

```java
package GJDataAccessComponent.GJDAOs;

import GJDataAccessComponent.GJDTOs.GJAntCiberDronDTO;
import GJDataAccessComponent.GJHelpers.GJDataHelperSQLiteDAO;
import GJInfrastructureComponent.GJAppException;

public class GJAntCiberDronDAO extends GJDataHelperSQLiteDAO<GJAntCiberDronDTO> {
    public GJAntCiberDronDAO() throws GJAppException {
        super(GJAntCiberDronDTO.class, "AntCiberDron", "IdAntCiberDron");
    }
}
```

### GJHormigaAlimentoDAO.java

```java
package GJDataAccessComponent.GJDAOs;

import GJDataAccessComponent.GJDTOs.GJHormigaAlimentoDTO;
import GJDataAccessComponent.GJHelpers.GJDataHelperSQLiteDAO;
import GJInfrastructureComponent.GJAppException;

public class GJHormigaAlimentoDAO extends GJDataHelperSQLiteDAO<GJHormigaAlimentoDTO> {
    public GJHormigaAlimentoDAO() throws GJAppException {
        super(GJHormigaAlimentoDTO.class, "HormigaAlimento", "IdHormigaAlimento");
    }
}
```

### GJHormigaAntCiberDronDAO.java

```java
package GJDataAccessComponent.GJDAOs;

import GJDataAccessComponent.GJDTOs.GJHormigaAntCiberDronDTO;
import GJDataAccessComponent.GJHelpers.GJDataHelperSQLiteDAO;
import GJInfrastructureComponent.GJAppException;

public class GJHormigaAntCiberDronDAO extends GJDataHelperSQLiteDAO<GJHormigaAntCiberDronDTO> {
    public GJHormigaAntCiberDronDAO() throws GJAppException {
        super(GJHormigaAntCiberDronDTO.class, "HormigaAntCiberDron", "IdHormigaAntCiberDron");
    }
}
```

---

## 6️⃣ DATAHELPER - FUNCIONAMIENTO INTERNO

### Métodos Disponibles

El DataHelper hereda estos métodos a todos los DAOs:

| Método | Descripción | Retorna |
|--------|-------------|---------|
| `create(T entity)` | Inserta un nuevo registro | boolean |
| `readBy(Integer id)` | Busca un registro por ID | T (objeto) |
| `readAll()` | Obtiene todos los registros activos | List\<T\> |
| `update(T entity)` | Actualiza un registro existente | boolean |
| `delete(Integer id)` | Elimina lógicamente (Estado='X') | boolean |
| `getMaxReg()` | Cuenta registros activos | Integer |

---

## 7️⃣ OPERACIONES CRUD COMPLETAS

### 7.1 CREATE - Insertar Nuevo Registro

**Pasos:**
1. Crear instancia del DTO
2. Llenar los datos (NO el ID, NO Estado, NO Fechas)
3. Llamar al método `create()` del DAO
4. Verificar resultado

**Ejemplo Completo:**

```java
// En tu BusinessLogic o Main
import GJDataAccessComponent.GJDAOs.GJSexoDAO;
import GJDataAccessComponent.GJDTOs.GJSexoDTO;
import GJInfrastructureComponent.GJAppException;

public class EjemploCreate {
    public static void main(String[] args) {
        try {
            // 1. Crear el DAO
            GJSexoDAO sexoDAO = new GJSexoDAO();
            
            // 2. Crear el DTO con los datos
            GJSexoDTO nuevoSexo = new GJSexoDTO();
            nuevoSexo.setNombre("Intersexual");
            nuevoSexo.setDescripcion("Hormiga con características de ambos sexos");
            
            // 3. Insertar en la BD
            boolean resultado = sexoDAO.create(nuevoSexo);
            
            // 4. Verificar
            if(resultado) {
                System.out.println("✓ Sexo creado exitosamente");
            } else {
                System.out.println("✗ Error al crear el sexo");
            }
            
        } catch (GJAppException e) {
            System.out.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
```

**⚠️ IMPORTANTE:**
- NO asignes el ID (se genera automáticamente)
- NO asignes Estado (se pone 'A' automáticamente)
- NO asignes FechaCreacion ni FechaModifica (automáticas)

---

### 7.2 READ - Leer Registros

#### A) Leer UN registro por ID

```java
public class EjemploReadById {
    public static void main(String[] args) {
        try {
            GJSexoDAO sexoDAO = new GJSexoDAO();
            
            // Buscar el sexo con ID = 1
            GJSexoDTO sexo = sexoDAO.readBy(1);
            
            if(sexo != null) {
                System.out.println("ID: " + sexo.getIdSexo());
                System.out.println("Nombre: " + sexo.getNombre());
                System.out.println("Descripción: " + sexo.getDescripcion());
            } else {
                System.out.println("No se encontró el registro");
            }
            
        } catch (GJAppException e) {
            e.printStackTrace();
        }
    }
}
```

#### B) Leer TODOS los registros

```java
import java.util.List;

public class EjemploReadAll {
    public static void main(String[] args) {
        try {
            GJSexoDAO sexoDAO = new GJSexoDAO();
            
            // Obtener todos los sexos
            List<GJSexoDTO> listaSexos = sexoDAO.readAll();
            
            System.out.println("Total de sexos: " + listaSexos.size());
            
            // Mostrar todos
            for(GJSexoDTO sexo : listaSexos) {
                System.out.println("--------------------");
                System.out.println("ID: " + sexo.getIdSexo());
                System.out.println("Nombre: " + sexo.getNombre());
                System.out.println("Descripción: " + sexo.getDescripcion());
            }
            
        } catch (GJAppException e) {
            e.printStackTrace();
        }
    }
}
```

---

### 7.3 UPDATE - Actualizar Registro

**Pasos:**
1. Obtener el registro existente (readBy)
2. Modificar los campos necesarios
3. Llamar al método update()
4. FechaModifica se actualiza automáticamente

**Ejemplo Completo:**

```java
public class EjemploUpdate {
    public static void main(String[] args) {
        try {
            GJSexoDAO sexoDAO = new GJSexoDAO();
            
            // 1. Obtener el registro a modificar
            GJSexoDTO sexo = sexoDAO.readBy(1);
            
            if(sexo != null) {
                // 2. Modificar los campos deseados
                sexo.setDescripcion("Descripción actualizada");
                
                // 3. Guardar los cambios
                boolean resultado = sexoDAO.update(sexo);
                
                if(resultado) {
                    System.out.println("✓ Registro actualizado exitosamente");
                } else {
                    System.out.println("✗ Error al actualizar");
                }
            } else {
                System.out.println("Registro no encontrado");
            }
            
        } catch (GJAppException e) {
            e.printStackTrace();
        }
    }
}
```

**⚠️ IMPORTANTE:**
- Debes tener el objeto completo con su ID
- FechaModifica se actualiza automáticamente
- NO modifiques FechaCreacion

---

### 7.4 DELETE - Eliminar Registro (Lógico)

**Importante:** Este método NO borra físicamente el registro, solo cambia Estado='X'

```java
public class EjemploDelete {
    public static void main(String[] args) {
        try {
            GJSexoDAO sexoDAO = new GJSexoDAO();
            
            // Eliminar (lógicamente) el registro con ID = 5
            boolean resultado = sexoDAO.delete(5);
            
            if(resultado) {
                System.out.println("✓ Registro eliminado exitosamente");
                System.out.println("(Estado cambiado a 'X')");
            } else {
                System.out.println("✗ Error al eliminar");
            }
            
        } catch (GJAppException e) {
            e.printStackTrace();
        }
    }
}
```

**Ventajas de eliminación lógica:**
- No pierdes los datos permanentemente
- Puedes auditar qué se eliminó y cuándo
- Puedes "restaurar" cambiando Estado='A'

---

### 7.5 COUNT - Contar Registros

```java
public class EjemploCount {
    public static void main(String[] args) {
        try {
            GJSexoDAO sexoDAO = new GJSexoDAO();
            
            // Contar registros activos
            Integer total = sexoDAO.getMaxReg();
            
            System.out.println("Total de sexos activos: " + total);
            
        } catch (GJAppException e) {
            e.printStackTrace();
        }
    }
}
```

---

## 8️⃣ EJEMPLOS PRÁCTICOS POR TABLA

### Ejemplo 1: Gestión de Hormigas

```java
import GJDataAccessComponent.GJDAOs.*;
import GJDataAccessComponent.GJDTOs.*;
import java.util.List;

public class GestionHormigas {
    public static void main(String[] args) {
        try {
            // 1. CREAR UNA HORMIGA NUEVA
            GJHormigaDAO hormigaDAO = new GJHormigaDAO();
            
            GJHormigaDTO nuevaHormiga = new GJHormigaDTO();
            nuevaHormiga.setIdHormigaTipo(2);  // Soldado
            nuevaHormiga.setIdSexo(1);         // Macho
            nuevaHormiga.setIdEstado(1);       // Vive
            nuevaHormiga.setNombre("Soldado Ares");
            nuevaHormiga.setDescripcion("Soldado de élite especializado en combate");
            
            boolean creado = hormigaDAO.create(nuevaHormiga);
            System.out.println("Hormiga creada: " + creado);
            
            // 2. LISTAR TODAS LAS HORMIGAS
            List<GJHormigaDTO> hormigas = hormigaDAO.readAll();
            System.out.println("\n=== LISTA DE HORMIGAS ===");
            for(GJHormigaDTO h : hormigas) {
                System.out.println("ID: " + h.getIdHormiga() + 
                                 " | Nombre: " + h.getNombre());
            }
            
            // 3. ACTUALIZAR UNA HORMIGA
            GJHormigaDTO hormiga = hormigaDAO.readBy(1);
            if(hormiga != null) {
                hormiga.setDescripcion("Reina actualizada con nuevas capacidades");
                hormigaDAO.update(hormiga);
                System.out.println("\nHormiga actualizada");
            }
            
            // 4. ELIMINAR UNA HORMIGA
            hormigaDAO.delete(6);
            System.out.println("Hormiga eliminada (lógicamente)");
            
        } catch (GJAppException e) {
            e.printStackTrace();
        }
    }
}
```

### Ejemplo 2: Asignar Alimento a Hormiga

```java
public class AsignarAlimento {
    public static void main(String[] args) {
        try {
            GJHormigaAlimentoDAO haDAO = new GJHormigaAlimentoDAO();
            
            // Crear relación: Hormiga 3 come Alimento 2
            GJHormigaAlimentoDTO relacion = new GJHormigaAlimentoDTO();
            relacion.setIdHormiga(3);
            relacion.setIdAlimento(2);
            relacion.setDescripcion("Dieta especial para rastreadora");
            
            boolean resultado = haDAO.create(relacion);
            
            if(resultado) {
                System.out.println("✓ Alimento asignado a la hormiga");
            }
            
        } catch (GJAppException e) {
            e.printStackTrace();
        }
    }
}
```

### Ejemplo 3: Asignar Dron a Hormiga

```java
public class AsignarDron {
    public static void main(String[] args) {
        try {
            GJHormigaAntCiberDronDAO hadDAO = new GJHormigaAntCiberDronDAO();
            
            // Asignar dron 2 a hormiga 4
            GJHormigaAntCiberDronDTO asignacion = new GJHormigaAntCiberDronDTO();
            asignacion.setIdHormiga(4);
            asignacion.setIdAntCiberDron(2);
            asignacion.setDescripcion("Dron de combate asignado al soldado");
            
            boolean resultado = hadDAO.create(asignacion);
            
            if(resultado) {
                System.out.println("✓ Dron asignado correctamente");
            }
            
        } catch (GJAppException e) {
            e.printStackTrace();
        }
    }
}
```

### Ejemplo 4: Crear un Nuevo Tipo de Alimento

```java
public class CrearAlimento {
    public static void main(String[] args) {
        try {
            GJAlimentoDAO alimentoDAO = new GJAlimentoDAO();
            
            GJAlimentoDTO nuevoAlimento = new GJAlimentoDTO();
            nuevoAlimento.setIdAlimentoTipo(3);  // Omnívoro
            nuevoAlimento.setNombre("Super Proteína Mix");
            nuevoAlimento.setDescripcion("Mezcla de alta energía para hormigas de combate");
            
            boolean creado = alimentoDAO.create(nuevoAlimento);
            
            if(creado) {
                System.out.println("✓ Nuevo alimento creado");
                
                // Mostrar todos los alimentos
                List<GJAlimentoDTO> alimentos = alimentoDAO.readAll();
                System.out.println("\nTotal de alimentos: " + alimentos.size());
            }
            
        } catch (GJAppException e) {
            e.printStackTrace();
        }
    }
}
```

---

## 9️⃣ BUENAS PRÁCTICAS

### ✅ DO's (Hacer)

1. **Siempre usar try-catch**
```java
try {
    // operaciones con DAO
} catch (GJAppException e) {
    e.printStackTrace();
    // Manejo del error
}
```

2. **Validar antes de insertar/actualizar**
```java
if(hormiga.getNombre() == null || hormiga.getNombre().isEmpty()) {
    System.out.println("Error: El nombre es obligatorio");
    return;
}
```

3. **Verificar si existe antes de actualizar**
```java
GJSexoDTO sexo = sexoDAO.readBy(id);
if(sexo != null) {
    // Actualizar
} else {
    System.out.println("Registro no encontrado");
}
```

4. **Cerrar recursos (el DataHelper ya lo hace)**
El DataHelper maneja automáticamente la apertura y cierre de conexiones.

5. **Usar nombres descriptivos**
```java
GJHormigaDTO hormigaSoldado = new GJHormigaDTO();
// Mejor que: GJHormigaDTO h = new GJHormigaDTO();
```

### ❌ DON'Ts (No hacer)

1. **NO asignar IDs manualmente**
```java
// ❌ MAL
nuevoSexo.setIdSexo(100);  // El ID se genera automáticamente

// ✅ BIEN
nuevoSexo.setNombre("Nuevo Sexo");
```

2. **NO modificar campos de auditoría**
```java
// ❌ MAL
hormiga.setFechaCreacion("2026-01-01");
hormiga.setFechaModifica("2026-01-01");

// ✅ BIEN
// No toques estos campos, son automáticos
```

3. **NO olvidar verificar null**
```java
// ❌ MAL
GJSexoDTO sexo = sexoDAO.readBy(999);
System.out.println(sexo.getNombre());  // Puede causar NullPointerException

// ✅ BIEN
GJSexoDTO sexo = sexoDAO.readBy(999);
if(sexo != null) {
    System.out.println(sexo.getNombre());
}
```

4. **NO usar delete para borrado físico**
```java
// El método delete() hace eliminación LÓGICA (Estado='X')
// Si necesitas borrar físicamente, necesitarías otro método
```

---

## 🔟 MANEJO DE ERRORES

### Tipos de Excepciones

```java
try {
    GJSexoDAO dao = new GJSexoDAO();
    dao.create(nuevoSexo);
    
} catch (GJAppException e) {
    // Errores de la aplicación (BD, SQL, etc.)
    System.out.println("Error de aplicación: " + e.getMessage());
    e.printStackTrace();
    
} catch (Exception e) {
    // Otros errores inesperados
    System.out.println("Error inesperado: " + e.getMessage());
    e.printStackTrace();
}
```

### Logging de Errores

```java
import java.util.logging.Logger;
import java.util.logging.Level;

public class EjemploLogging {
    private static final Logger logger = Logger.getLogger(EjemploLogging.class.getName());
    
    public static void main(String[] args) {
        try {
            GJSexoDAO dao = new GJSexoDAO();
            // operaciones...
            
        } catch (GJAppException e) {
            logger.log(Level.SEVERE, "Error en operación DAO", e);
        }
    }
}
```

---

## 1️⃣1️⃣ CASOS DE USO AVANZADOS

### Caso 1: Validar Duplicados Antes de Insertar

```java
public boolean existeSexoPorNombre(String nombre) throws GJAppException {
    GJSexoDAO dao = new GJSexoDAO();
    List<GJSexoDTO> todos = dao.readAll();
    
    for(GJSexoDTO sexo : todos) {
        if(sexo.getNombre().equalsIgnoreCase(nombre)) {
            return true;
        }
    }
    return false;
}

// Uso:
if(!existeSexoPorNombre("Macho")) {
    // Crear el nuevo sexo
} else {
    System.out.println("Ya existe un sexo con ese nombre");
}
```

### Caso 2: Búsqueda Personalizada

```java
public List<GJHormigaDTO> buscarHormigasPorTipo(Integer idTipo) throws GJAppException {
    GJHormigaDAO dao = new GJHormigaDAO();
    List<GJHormigaDTO> todas = dao.readAll();
    List<GJHormigaDTO> resultado = new ArrayList<>();
    
    for(GJHormigaDTO h : todas) {
        if(h.getIdHormigaTipo().equals(idTipo)) {
            resultado.add(h);
        }
    }
    return resultado;
}
```

### Caso 3: Actualización Masiva

```java
public void actualizarEstadoTodasHormigas(Integer nuevoEstado) throws GJAppException {
    GJHormigaDAO dao = new GJHormigaDAO();
    List<GJHormigaDTO> hormigas = dao.readAll();
    
    for(GJHormigaDTO h : hormigas) {
        h.setIdEstado(nuevoEstado);
        dao.update(h);
    }
    
    System.out.println("Actualizadas " + hormigas.size() + " hormigas");
}
```

### Caso 4: Reporte Completo

```java
public void generarReporteHormigas() throws GJAppException {
    GJHormigaDAO hormigaDAO = new GJHormigaDAO();
    GJHormigaTipoDAO tipoDAO = new GJHormigaTipoDAO();
    GJSexoDAO sexoDAO = new GJSexoDAO();
    
    List<GJHormigaDTO> hormigas = hormigaDAO.readAll();
    
    System.out.println("=== REPORTE DE HORMIGAS ===\n");
    
    for(GJHormigaDTO h : hormigas) {
        GJHormigaTipoDTO tipo = tipoDAO.readBy(h.getIdHormigaTipo());
        GJSexoDTO sexo = sexoDAO.readBy(h.getIdSexo());
        
        System.out.println("Nombre: " + h.getNombre());
        System.out.println("Tipo: " + (tipo != null ? tipo.getNombre() : "N/A"));
        System.out.println("Sexo: " + (sexo != null ? sexo.getNombre() : "N/A"));
        System.out.println("Descripción: " + h.getDescripcion());
        System.out.println("----------------------------\n");
    }
}
```

---

## 📊 RESUMEN RÁPIDO

### Flujo Básico de Trabajo

```
1. Crear DTO y DAO para cada tabla
2. En Business Logic, instanciar el DAO
3. Usar métodos CRUD según necesites:
   - create() → Insertar
   - readBy() → Buscar uno
   - readAll() → Listar todos
   - update() → Modificar
   - delete() → Eliminar (lógico)
4. Siempre usar try-catch
5. Validar datos antes de operaciones
```

### Checklist de Implementación

- [ ] DTOs creados con todos los campos
- [ ] DTOs tienen constructor vacío
- [ ] DTOs tienen getters y setters
- [ ] DAOs creados heredando DataHelper
- [ ] DAOs con constructor correcto (clase, tabla, PK)
- [ ] Configuración de BD en GJAppConfig
- [ ] Manejo de excepciones implementado
- [ ] Validaciones de datos antes de insertar
- [ ] Pruebas de cada operación CRUD

---

## 🎯 CONSEJOS FINALES

1. **Practica con cada tabla:** Haz un CRUD completo de cada entidad

2. **Prueba en orden:** Primero las tablas catálogo (Estado, Sexo, etc.), luego las principales

3. **Verifica en DB Browser:** Después de cada operación, revisa la BD para confirmar

4. **Documenta tu código:** Agrega comentarios explicando qué hace cada parte

5. **Maneja errores apropiadamente:** Nunca dejes un catch vacío

6. **Valida antes de guardar:** Verifica que los datos sean correctos antes de insertarlos

7. **Usa nombres descriptivos:** Facilita entender el código después

8. **Haz backups:** Guarda copias de tu BD antes de operaciones masivas

---

## 📝 PLANTILLA DE CÓDIGO GENÉRICO

```java
// Plantilla para cualquier operación CRUD

import GJDataAccessComponent.GJDAOs.*;
import GJDataAccessComponent.GJDTOs.*;
import GJInfrastructureComponent.GJAppException;
import java.util.List;

public class PlantillaGenerica {
    
    public static void operacionCRUD() {
        try {
            // 1. Instanciar DAO
            GJ[NombreTabla]DAO dao = new GJ[NombreTabla]DAO();
            
            // 2. CREATE - Insertar
            GJ[NombreTabla]DTO nuevo = new GJ[NombreTabla]DTO();
            nuevo.set[Campo1]("valor");
            nuevo.set[Campo2]("valor");
            boolean creado = dao.create(nuevo);
            
            // 3. READ - Leer uno
            GJ[NombreTabla]DTO item = dao.readBy(1);
            
            // 4. READ ALL - Leer todos
            List<GJ[NombreTabla]DTO> lista = dao.readAll();
            
            // 5. UPDATE - Actualizar
            if(item != null) {
                item.set[Campo1]("nuevo valor");
                boolean actualizado = dao.update(item);
            }
            
            // 6. DELETE - Eliminar
            boolean eliminado = dao.delete(1);
            
            // 7. COUNT - Contar
            Integer total = dao.getMaxReg();
            
        } catch (GJAppException e) {
            System.err.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
```

---

## ✅ VERIFICACIÓN FINAL

Antes de usar en producción, verifica:

- ✅ Todas las tablas tienen su DTO
- ✅ Todas las tablas tienen su DAO
- ✅ La ruta de la BD está correcta en GJAppConfig
- ✅ Puedes hacer CREATE exitosamente
- ✅ Puedes hacer READ exitosamente
- ✅ Puedes hacer UPDATE exitosamente
- ✅ Puedes hacer DELETE exitosamente
- ✅ Los errores se capturan correctamente
- ✅ Las validaciones funcionan
- ✅ Los datos se guardan correctamente en la BD

---

## 📚 GLOSARIO

- **DTO:** Data Transfer Object - Objeto que transporta datos
- **DAO:** Data Access Object - Objeto que accede a datos
- **CRUD:** Create, Read, Update, Delete - Operaciones básicas
- **PK:** Primary Key - Clave primaria
- **FK:** Foreign Key - Clave foránea
- **Eliminación Lógica:** Cambiar Estado='X' en vez de borrar
- **Auditoría:** Campos para rastrear cambios (FechaCreacion, FechaModifica)

---

## 🎓 CONCLUSIÓN

Este sistema te permite:

1. **Abstracción total:** No escribes SQL manualmente
2. **Reutilización:** Un DataHelper para todas las tablas
3. **Mantenibilidad:** Cambios en una sola clase afectan a todas
4. **Seguridad:** PreparedStatements previenen SQL Injection
5. **Auditoría:** Fechas automáticas de creación y modificación
6. **Flexibilidad:** Puedes agregar métodos personalizados en los DAOs

**¡Éxito en tu proyecto AntCiberDron!** 🐜🤖

---

*Documento creado: Enero 2026*  
*Autor: Sistema de Documentación Técnica*  
*Versión: 1.0*