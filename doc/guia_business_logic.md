# 📘 GUÍA COMPLETA: BUSINESS LOGIC CON FACTORY
## Sistema AntCiberDron - Enfoque Simplificado

---

## 📋 ÍNDICE

1. ¿Qué es Business Logic con Factory?
2. Arquitectura Simplificada
3. El FactoryBL - La Clase Universal
4. Cómo Usar FactoryBL Directamente
5. Ejemplos Prácticos con Todas las Tablas
6. Validaciones en la UI vs BL
7. Cuándo Crear BL Específico
8. Integración Completa UI-Factory-DAO
9. Buenas Prácticas
10. Casos de Uso Reales

---

## 1️⃣ ¿QUÉ ES BUSINESS LOGIC CON FACTORY?

### Concepto Principal

En lugar de crear **9 clases BL** (una por tabla), usamos **UNA SOLA clase Factory genérica** que funciona para TODAS las tablas.

### Comparación

#### ❌ Enfoque Tradicional (mucho código):
```
BusinessLogic/
├── GJSexoBL.java
├── GJEstadoBL.java
├── GJHormigaTipoBL.java
├── GJAlimentoTipoBL.java
├── GJAlimentoBL.java
├── GJHormigaBL.java
├── GJAntCiberDronBL.java
├── GJHormigaAlimentoBL.java
└── GJHormigaAntCiberDronBL.java
   (9 clases!!!)
```

#### ✅ Enfoque Factory (simple):
```
BusinessLogic/
└── GJFactoryBL.java  ← ¡SOLO UNA CLASE!
```

### ¿Por qué es mejor?

- 🎯 **Menos código**: Una clase en vez de 9
- 🔄 **Reutilizable**: Funciona para cualquier tabla
- 🛠️ **Fácil mantenimiento**: Cambios en un solo lugar
- ⚡ **Más rápido**: Menos archivos que crear

---

## 2️⃣ ARQUITECTURA SIMPLIFICADA

### Flujo de Datos

```
┌────────────────────────────────────┐
│   CAPA UI (Formularios)            │
│   - JFrame, JPanel                 │
│   - Botones, TextFields            │
└────────────┬───────────────────────┘
             │
             │ Crea FactoryBL<SexoDTO>
             ↓
┌────────────────────────────────────┐
│   FACTORY BL (UNA SOLA CLASE)      │
│   GJFactoryBL<T>                   │
│   - getAll()                       │
│   - getById()                      │
│   - add()                          │
│   - update()                       │
│   - delete()                       │
└────────────┬───────────────────────┘
             │
             │ Usa el DAO correspondiente
             ↓
┌────────────────────────────────────┐
│   CAPA DAO                         │
│   GJSexoDAO, GJHormigaDAO, etc.    │
└────────────┬───────────────────────┘
             │
             ↓
┌────────────────────────────────────┐
│   BASE DE DATOS (SQLite)           │
└────────────────────────────────────┘
```

---

## 3️⃣ EL FACTORYBL - LA CLASE UNIVERSAL

### GJFactoryBL.java - Código Completo Explicado

```java
package BusinessLogic;

import DataAccess.Interfaces.IDAO;
import Infrastructure.AppException;
import java.util.List;

/**
 * Factory genérico para Business Logic
 * ESTA CLASE FUNCIONA PARA TODAS LAS TABLAS
 * No necesitas crear BL individuales
 */
public class GJFactoryBL<T> {
    
    // El DAO que se usará (puede ser cualquier DAO)
    private final IDAO<T> oDAO;
    
    /**
     * Constructor que recibe la clase del DAO
     * Este es el "truco" que hace que funcione para todas las tablas
     * 
     * @param classDAO La clase del DAO (ej: GJSexoDAO.class)
     */
    public GJFactoryBL(Class<? extends IDAO<T>> classDAO) {
        try {
            // REFLECTION: Crea automáticamente una instancia del DAO
            // Sin necesidad de hacer "new GJSexoDAO()"
            this.oDAO = classDAO.getDeclaredConstructor().newInstance();
            
        } catch (Exception e) {
            AppException er = new AppException(
                "Error al instanciar classDAO<T>", 
                e, 
                getClass(), 
                "GJFactoryBL(...)"
            );
            throw new RuntimeException(er);
        }
    }
    
    /**
     * Obtiene TODOS los registros activos
     * Funciona para cualquier tabla
     */
    public List<T> getAll() throws AppException {
        return oDAO.readAll();
    }
    
    /**
     * Obtiene UN registro por su ID
     * Funciona para cualquier tabla
     */
    public T getById(Integer id) throws AppException {
        return oDAO.readBy(id);
    }
    
    /**
     * AGREGA un nuevo registro
     * Funciona para cualquier tabla
     */
    public boolean add(T entity) throws AppException {
        return oDAO.create(entity);
    }
    
    /**
     * ACTUALIZA un registro existente
     * Funciona para cualquier tabla
     */
    public boolean update(T entity) throws AppException {
        return oDAO.update(entity);
    }
    
    /**
     * ELIMINA (lógicamente) un registro
     * Funciona para cualquier tabla
     */
    public boolean delete(Integer id) throws AppException {
        return oDAO.delete(id);
    }
    
    /**
     * CUENTA los registros activos
     * Funciona para cualquier tabla
     */
    public Integer getCount() throws AppException {
        return oDAO.getMaxReg();
    }
}
```

### ¿Cómo Funciona la Magia?

```java
// Cuando haces esto:
GJFactoryBL<GJSexoDTO> factory = new GJFactoryBL<>(GJSexoDAO.class);

// Internamente pasa esto:
// 1. Recibe: GJSexoDAO.class
// 2. Usa Reflection para crear: new GJSexoDAO()
// 3. Lo guarda en: this.oDAO
// 4. Ahora puedes usar: factory.getAll(), factory.add(), etc.
```

---

## 4️⃣ CÓMO USAR FACTORYBL DIRECTAMENTE

### Patrón de Uso General

```java
// PASO 1: Importar
import BusinessLogic.GJFactoryBL;
import DataAccess.GJDAOs.GJSexoDAO;  // El DAO que necesites
import DataAccess.GJDTOs.GJSexoDTO;  // El DTO correspondiente

// PASO 2: Crear el Factory (especifica DTO y DAO)
GJFactoryBL<GJSexoDTO> factory = new GJFactoryBL<>(GJSexoDAO.class);

// PASO 3: Usar los métodos CRUD
List<GJSexoDTO> lista = factory.getAll();
GJSexoDTO uno = factory.getById(1);
boolean creado = factory.add(nuevoSexo);
boolean actualizado = factory.update(sexoModificado);
boolean eliminado = factory.delete(5);
```

### Lo Genial: Funciona Igual Para Todas las Tablas

```java
// Para SEXO
GJFactoryBL<GJSexoDTO> sexoFactory = 
    new GJFactoryBL<>(GJSexoDAO.class);

// Para HORMIGA (¡misma clase Factory!)
GJFactoryBL<GJHormigaDTO> hormigaFactory = 
    new GJFactoryBL<>(GJHormigaDAO.class);

// Para ALIMENTO (¡misma clase Factory!)
GJFactoryBL<GJAlimentoDTO> alimentoFactory = 
    new GJFactoryBL<>(GJAlimentoDAO.class);

// ¡Y así para todas las 9 tablas!
```

---

## 5️⃣ EJEMPLOS PRÁCTICOS CON TODAS LAS TABLAS

### Ejemplo 1: CRUD Completo de Sexo

```java
package BusinessLogic.Examples;

import BusinessLogic.GJFactoryBL;
import DataAccess.GJDAOs.GJSexoDAO;
import DataAccess.GJDTOs.GJSexoDTO;
import Infrastructure.AppException;
import java.util.List;

public class EjemploSexoCRUD {
    
    public static void main(String[] args) {
        try {
            // 1. CREAR EL FACTORY
            GJFactoryBL<GJSexoDTO> factory = new GJFactoryBL<>(GJSexoDAO.class);
            
            // 2. CREATE - Insertar nuevo sexo
            System.out.println("=== CREATE ===");
            GJSexoDTO nuevoSexo = new GJSexoDTO();
            nuevoSexo.setNombre("Intersexual");
            nuevoSexo.setDescripcion("Hormiga con características mixtas");
            
            boolean creado = factory.add(nuevoSexo);
            System.out.println("Creado: " + creado);
            
            // 3. READ ALL - Listar todos
            System.out.println("\n=== READ ALL ===");
            List<GJSexoDTO> todosSexos = factory.getAll();
            System.out.println("Total sexos: " + todosSexos.size());
            for(GJSexoDTO sexo : todosSexos) {
                System.out.println("- ID: " + sexo.getIdSexo() + 
                                 " | Nombre: " + sexo.getNombre());
            }
            
            // 4. READ BY ID - Buscar uno
            System.out.println("\n=== READ BY ID ===");
            GJSexoDTO sexo = factory.getById(1);
            if(sexo != null) {
                System.out.println("Encontrado: " + sexo.getNombre());
            }
            
            // 5. UPDATE - Actualizar
            System.out.println("\n=== UPDATE ===");
            sexo.setDescripcion("Descripción actualizada");
            boolean actualizado = factory.update(sexo);
            System.out.println("Actualizado: " + actualizado);
            
            // 6. DELETE - Eliminar
            System.out.println("\n=== DELETE ===");
            boolean eliminado = factory.delete(6);
            System.out.println("Eliminado: " + eliminado);
            
            // 7. COUNT - Contar
            System.out.println("\n=== COUNT ===");
            Integer total = factory.getCount();
            System.out.println("Total activos: " + total);
            
        } catch (AppException e) {
            System.err.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
```

### Ejemplo 2: Gestionar Hormigas

```java
package BusinessLogic.Examples;

import BusinessLogic.GJFactoryBL;
import DataAccess.GJDAOs.GJHormigaDAO;
import DataAccess.GJDTOs.GJHormigaDTO;
import Infrastructure.AppException;
import java.util.List;

public class EjemploHormigaGestion {
    
    public static void main(String[] args) {
        try {
            // Crear Factory para Hormigas
            GJFactoryBL<GJHormigaDTO> factory = 
                new GJFactoryBL<>(GJHormigaDAO.class);
            
            // CREAR NUEVA HORMIGA
            GJHormigaDTO nuevaHormiga = new GJHormigaDTO();
            nuevaHormiga.setIdHormigaTipo(2);  // Soldado
            nuevaHormiga.setIdSexo(1);         // Macho
            nuevaHormiga.setIdEstado(1);       // Vive
            nuevaHormiga.setNombre("Soldado Zeus");
            nuevaHormiga.setDescripcion("Soldado de élite");
            
            boolean creado = factory.add(nuevaHormiga);
            System.out.println("Hormiga creada: " + creado);
            
            // LISTAR TODAS LAS HORMIGAS
            List<GJHormigaDTO> hormigas = factory.getAll();
            System.out.println("\n=== LISTA DE HORMIGAS ===");
            for(GJHormigaDTO h : hormigas) {
                System.out.println("ID: " + h.getIdHormiga() + 
                                 " | Nombre: " + h.getNombre() +
                                 " | Tipo: " + h.getIdHormigaTipo());
            }
            
            // ACTUALIZAR HORMIGA
            GJHormigaDTO hormiga = factory.getById(1);
            if(hormiga != null) {
                hormiga.setDescripcion("Reina con nuevas habilidades");
                factory.update(hormiga);
                System.out.println("\nHormiga actualizada");
            }
            
        } catch (AppException e) {
            e.printStackTrace();
        }
    }
}
```

### Ejemplo 3: Gestionar Alimentos

```java
package BusinessLogic.Examples;

import BusinessLogic.GJFactoryBL;
import DataAccess.GJDAOs.GJAlimentoDAO;
import DataAccess.GJDTOs.GJAlimentoDTO;
import Infrastructure.AppException;

public class EjemploAlimentoGestion {
    
    public static void main(String[] args) {
        try {
            // Crear Factory para Alimentos
            GJFactoryBL<GJAlimentoDTO> factory = 
                new GJFactoryBL<>(GJAlimentoDAO.class);
            
            // CREAR NUEVO ALIMENTO
            GJAlimentoDTO nuevoAlimento = new GJAlimentoDTO();
            nuevoAlimento.setIdAlimentoTipo(1);  // Carnívoro
            nuevoAlimento.setNombre("Super Proteína XL");
            nuevoAlimento.setDescripcion("Alta concentración proteica");
            
            boolean creado = factory.add(nuevoAlimento);
            System.out.println("Alimento creado: " + creado);
            
            // LISTAR TODOS
            factory.getAll().forEach(a -> {
                System.out.println("- " + a.getNombre());
            });
            
        } catch (AppException e) {
            e.printStackTrace();
        }
    }
}
```

### Ejemplo 4: Asignar Dron a Hormiga

```java
package BusinessLogic.Examples;

import BusinessLogic.GJFactoryBL;
import DataAccess.GJDAOs.GJHormigaAntCiberDronDAO;
import DataAccess.GJDTOs.GJHormigaAntCiberDronDTO;
import Infrastructure.AppException;

public class EjemploAsignarDron {
    
    public static void main(String[] args) {
        try {
            // Factory para la relación Hormiga-Dron
            GJFactoryBL<GJHormigaAntCiberDronDTO> factory = 
                new GJFactoryBL<>(GJHormigaAntCiberDronDAO.class);
            
            // ASIGNAR DRON A HORMIGA
            GJHormigaAntCiberDronDTO asignacion = new GJHormigaAntCiberDronDTO();
            asignacion.setIdHormiga(2);
            asignacion.setIdAntCiberDron(3);
            asignacion.setDescripcion("Dron de combate asignado");
            
            boolean asignado = factory.add(asignacion);
            System.out.println("Dron asignado: " + asignado);
            
            // LISTAR ASIGNACIONES
            System.out.println("\n=== ASIGNACIONES ===");
            factory.getAll().forEach(a -> {
                System.out.println("Hormiga " + a.getIdHormiga() + 
                                 " → Dron " + a.getIdAntCiberDron());
            });
            
        } catch (AppException e) {
            e.printStackTrace();
        }
    }
}
```

---

## 6️⃣ VALIDACIONES EN LA UI VS BL

### ¿Dónde Validar?

Con el enfoque Factory simple, las **validaciones van en la UI** (formularios).

#### Validaciones en la UI (Formulario)

```java
// En tu JFrame o JPanel

private void btnGuardarActionPerformed(ActionEvent evt) {
    try {
        // VALIDACIÓN 1: Campo nombre no vacío
        String nombre = txtNombre.getText().trim();
        if(nombre.isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "El nombre es obligatorio", 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // VALIDACIÓN 2: Longitud máxima
        if(nombre.length() > 20) {
            JOptionPane.showMessageDialog(this, 
                "El nombre no puede exceder 20 caracteres", 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // VALIDACIÓN 3: ComboBox seleccionado
        if(cmbTipo.getSelectedIndex() == -1) {
            JOptionPane.showMessageDialog(this, 
                "Debe seleccionar un tipo", 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Si pasa las validaciones, guardar
        GJFactoryBL<GJSexoDTO> factory = new GJFactoryBL<>(GJSexoDAO.class);
        
        GJSexoDTO sexo = new GJSexoDTO();
        sexo.setNombre(nombre);
        sexo.setDescripcion(txtDescripcion.getText());
        
        boolean guardado = factory.add(sexo);
        
        if(guardado) {
            JOptionPane.showMessageDialog(this, 
                "Guardado exitosamente", 
                "Éxito", 
                JOptionPane.INFORMATION_MESSAGE);
            limpiarCampos();
            cargarTabla();
        }
        
    } catch (AppException e) {
        JOptionPane.showMessageDialog(this, 
            "Error: " + e.getMessage(), 
            "Error", 
            JOptionPane.ERROR_MESSAGE);
    }
}
```

---

## 7️⃣ CUÁNDO CREAR BL ESPECÍFICO

### ¿Necesitas crear GJSexoBL.java, GJHormigaBL.java, etc.?

**Solo SI tienes lógica de negocio compleja** que no cabe en la UI.

#### Ejemplos de cuándo SÍ crear BL específico:

✅ **Reglas de negocio complejas**
```java
// Ejemplo: Solo puede haber 1 Reina activa
public class GJHormigaBL {
    private GJFactoryBL<GJHormigaDTO> factory;
    
    public boolean crear(GJHormigaDTO hormiga) throws AppException {
        // REGLA: Solo 1 Reina
        if(esReina(hormiga.getIdHormigaTipo())) {
            if(existeReinaActiva()) {
                throw new AppException("Ya existe una Reina activa");
            }
        }
        return factory.add(hormiga);
    }
}
```

✅ **Cálculos complejos**
```java
public class GJHormigaBL {
    public double calcularEficienciaColonia() {
        // Cálculo complejo basado en múltiples tablas
    }
}
```

✅ **Operaciones que involucran múltiples tablas**
```java
public class GJHormigaBL {
    public boolean asignarAlimentoYDron(int idHormiga, int idAlimento, int idDron) {
        // Operación que afecta 3 tablas
    }
}
```

#### Ejemplos de cuándo NO crear BL específico:

❌ **CRUD simple** → Usa Factory directamente  
❌ **Validaciones básicas** → En la UI  
❌ **Listar datos** → Usa Factory directamente

---

## 8️⃣ INTEGRACIÓN COMPLETA UI-FACTORY-DAO

### Ejemplo Real: Formulario de Gestión de Sexos

```java
package UserInterface.Forms;

import BusinessLogic.GJFactoryBL;
import DataAccess.GJDAOs.GJSexoDAO;
import DataAccess.GJDTOs.GJSexoDTO;
import Infrastructure.AppException;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class GJFormSexo extends JFrame {
    
    // Componentes UI
    private JTextField txtNombre;
    private JTextArea txtDescripcion;
    private JTable tablaSexos;
    private JButton btnGuardar;
    private JButton btnActualizar;
    private JButton btnEliminar;
    private JButton btnNuevo;
    
    // Factory
    private GJFactoryBL<GJSexoDTO> factory;
    private GJSexoDTO sexoSeleccionado;
    
    public GJFormSexo() {
        try {
            // Inicializar Factory
            factory = new GJFactoryBL<>(GJSexoDAO.class);
            
            // Inicializar componentes
            initComponents();
            
            // Cargar datos
            cargarTabla();
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    private void initComponents() {
        // Configurar ventana
        setTitle("Gestión de Sexos");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        // Crear componentes (código Swing estándar)
        // ...
    }
    
    /**
     * CARGAR DATOS EN LA TABLA
     */
    private void cargarTabla() {
        try {
            // Obtener todos los sexos
            List<GJSexoDTO> sexos = factory.getAll();
            
            // Modelo de tabla
            DefaultTableModel model = new DefaultTableModel();
            model.addColumn("ID");
            model.addColumn("Nombre");
            model.addColumn("Descripción");
            
            // Llenar tabla
            for(GJSexoDTO sexo : sexos) {
                model.addRow(new Object[]{
                    sexo.getIdSexo(),
                    sexo.getNombre(),
                    sexo.getDescripcion()
                });
            }
            
            tablaSexos.setModel(model);
            
        } catch (AppException e) {
            mostrarError("Error al cargar datos", e);
        }
    }
    
    /**
     * GUARDAR NUEVO REGISTRO
     */
    private void btnGuardarActionPerformed() {
        try {
            // VALIDACIONES
            if(!validarCampos()) {
                return;
            }
            
            // Crear DTO
            GJSexoDTO nuevoSexo = new GJSexoDTO();
            nuevoSexo.setNombre(txtNombre.getText().trim());
            nuevoSexo.setDescripcion(txtDescripcion.getText().trim());
            
            // Guardar usando Factory
            boolean guardado = factory.add(nuevoSexo);
            
            if(guardado) {
                JOptionPane.showMessageDialog(this, 
                    "Sexo guardado exitosamente",
                    "Éxito",
                    JOptionPane.INFORMATION_MESSAGE);
                limpiarCampos();
                cargarTabla();
            }
            
        } catch (AppException e) {
            mostrarError("Error al guardar", e);
        }
    }
    
    /**
     * ACTUALIZAR REGISTRO EXISTENTE
     */
    private void btnActualizarActionPerformed() {
        try {
            // Verificar que hay un sexo seleccionado
            if(sexoSeleccionado == null) {
                JOptionPane.showMessageDialog(this,
                    "Debe seleccionar un registro de la tabla",
                    "Advertencia",
                    JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            // VALIDACIONES
            if(!validarCampos()) {
                return;
            }
            
            // Actualizar datos del DTO
            sexoSeleccionado.setNombre(txtNombre.getText().trim());
            sexoSeleccionado.setDescripcion(txtDescripcion.getText().trim());
            
            // Actualizar usando Factory
            boolean actualizado = factory.update(sexoSeleccionado);
            
            if(actualizado) {
                JOptionPane.showMessageDialog(this,
                    "Sexo actualizado exitosamente",
                    "Éxito",
                    JOptionPane.INFORMATION_MESSAGE);
                limpiarCampos();
                cargarTabla();
            }
            
        } catch (AppException e) {
            mostrarError("Error al actualizar", e);
        }
    }
    
    /**
     * ELIMINAR REGISTRO
     */
    private void btnEliminarActionPerformed() {
        try {
            // Verificar selección
            if(sexoSeleccionado == null) {
                JOptionPane.showMessageDialog(this,
                    "Debe seleccionar un registro de la tabla",
                    "Advertencia",
                    JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            // Confirmar eliminación
            int confirmacion = JOptionPane.showConfirmDialog(this,
                "¿Está seguro de eliminar el registro?",
                "Confirmar",
                JOptionPane.YES_NO_OPTION);
            
            if(confirmacion == JOptionPane.YES_OPTION) {
                // Eliminar usando Factory
                boolean eliminado = factory.delete(sexoSeleccionado.getIdSexo());
                
                if(eliminado) {
                    JOptionPane.showMessageDialog(this,
                        "Sexo eliminado exitosamente",
                        "Éxito",
                        JOptionPane.INFORMATION_MESSAGE);
                    limpiarCampos();
                    cargarTabla();
                }
            }
            
        } catch (AppException e) {
            mostrarError("Error al eliminar", e);
        }
    }
    
    /**
     * SELECCIONAR REGISTRO DE LA TABLA
     */
    private void tablaMouseClicked() {
        try {
            int filaSeleccionada = tablaSexos.getSelectedRow();
            
            if(filaSeleccionada >= 0) {
                // Obtener ID de la fila seleccionada
                Integer id = (Integer) tablaSexos.getValueAt(filaSeleccionada, 0);
                
                // Buscar el sexo completo
                sexoSeleccionado = factory.getById(id);
                
                // Llenar campos del formulario
                if(sexoSeleccionado != null) {
                    txtNombre.setText(sexoSeleccionado.getNombre());
                    txtDescripcion.setText(sexoSeleccionado.getDescripcion());
                }
            }
            
        } catch (AppException e) {
            mostrarError("Error al seleccionar", e);
        }
    }
    
    /**
     * VALIDAR CAMPOS DEL FORMULARIO
     */
    private boolean validarCampos() {
        // Validación 1: Nombre obligatorio
        if(txtNombre.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "El nombre es obligatorio",
                "Error de validación",
                JOptionPane.ERROR_MESSAGE);
            txtNombre.requestFocus();
            return false;
        }
        
        // Validación 2: Longitud máxima
        if(txtNombre.getText().length() > 20) {
            JOptionPane.showMessageDialog(this,
                "El nombre no puede exceder 20 caracteres",
                "Error de validación",
                JOptionPane.ERROR_MESSAGE);
            txtNombre.requestFocus();
            return false;
        }
        
        return true;
    }
    
    /**
     * LIMPIAR CAMPOS
     */
    private void limpiarCampos() {
        txtNombre.setText("");
        txtDescripcion.setText("");
        sexoSeleccionado = null;
        tablaSexos.clearSelection();
    }
    
    /**
     * MOSTRAR ERROR
     */
    private void mostrarError(String mensaje, Exception e) {
        JOptionPane.showMessageDialog(this,
            mensaje + ": " + e.getMessage(),
            "Error",
            JOptionPane.ERROR_MESSAGE);
        e.printStackTrace();
    }
}
```

---

## 9️⃣ BUENAS PRÁCTICAS

### ✅ DO's (Hacer)

1. **Siempre validar en la UI antes de llamar al Factory**
```java
// Primero validar
if(txtNombre.getText().isEmpty()) {
    mostrarError("Nombre obligatorio");
    return;
}

// Luego usar Factory
factory.add(sexo);
```

2. **Usar try-catch siempre**
```java
try {
    factory.add(objeto);
} catch (AppException e) {
    mostrarError(e);
}
```

3. **Recargar tabla después de cambios**
```java
factory.add(objeto);
cargarTabla();  // Actualizar la vista
```

4. **Limpiar campos después de guardar**
```java
factory.add(objeto);
limpiarCampos();
cargarTabla();
```

5. **Confirmar antes de eliminar**
```java
int confirm = JOptionPane.showConfirmDialog(...);
if(confirm == JOptionPane.YES_OPTION) {
    factory.delete(id);
}
```

### ❌ DON'Ts (No hacer)

1. **NO crear Factory en cada método**
```java
// ❌ MAL - Crea Factory múltiples veces
public void metodo1() {
    GJFactoryBL<GJSexoDTO> factory = new GJFactoryBL<>(GJSexoDAO.class);
}
public void metodo2() {
    GJFactoryBL<GJSexoDTO> factory = new GJFactoryBL<>(GJSexoDAO.class);
}

// ✅ BIEN - Factory como atributo de clase
public class FormSexo {
    private GJFactoryBL<GJSexoDTO> factory;
    
    public FormSexo() {
        factory = new GJFactoryBL<>(GJSexoDAO.class);
    }
}
```

2. **NO olvidar validaciones**
```java
// ❌ MAL
factory.add(sexo);  // Sin validar

// ✅ BIEN
if(validarCampos()) {
    factory.add(sexo);
}
```

3. **NO ignorar excepciones**
```java
// ❌ MAL
try {
    factory.add(sexo);
} catch(Exception e) {
    // Catch vacío
}

// ✅ BIEN
try {
    factory.add(sexo);
} catch(Exception e) {
    mostrarError(e);
    e.printStackTrace();
}
```

4. **NO mezclar lógica de UI y datos**
```java
// ❌ MAL - Todo junto
btnGuardar.addActionListener(e -> {
    GJSexoDTO sexo = new GJSexoDTO();
    sexo.setNombre(txtNombre.getText());
    factory.add(sexo);
    cargarTabla();
    // ... más código mezclado
});

// ✅ BIEN - Métodos separados
btnGuardar.addActionListener(e -> guardarSexo());

private void guardarSexo() {
    // Lógica organizada
}
```

---

## 🔟 CASOS DE USO REALES

### Caso 1: Llenar ComboBox desde la BD

```java
/**
 * Llenar un JComboBox con datos de una tabla
 * Ejemplo: ComboBox de Tipos de Hormiga
 */
private void cargarComboTipos() {
    try {
        // Factory para HormigaTipo
        GJFactoryBL<GJHormigaTipoDTO> factory = 
            new GJFactoryBL<>(GJHormigaTipoDAO.class);
        
        // Obtener todos los tipos
        List<GJHormigaTipoDTO> tipos = factory.getAll();
        
        // Limpiar combo
        cmbTipo.removeAllItems();
        
        // Agregar opción por defecto
        cmbTipo.addItem("-- Seleccione --");
        
        // Llenar combo
        for(GJHormigaTipoDTO tipo : tipos) {
            cmbTipo.addItem(tipo);  // Agrega el objeto completo
        }
        
        // Configurar renderer para mostrar solo el nombre
        cmbTipo.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(
                JList<?> list, Object value, int index, 
                boolean isSelected, boolean cellHasFocus) {
                
                super.getListCellRendererComponent(
                    list, value, index, isSelected, cellHasFocus);
                
                if(value instanceof GJHormigaTipoDTO) {
                    GJHormigaTipoDTO tipo = (GJHormigaTipoDTO) value;
                    setText(tipo.getNombre());
                }
                return this;
            }
        });
        
    } catch (AppException e) {
        mostrarError("Error al cargar tipos", e);
    }
}

/**
 * Obtener el ID del tipo seleccionado
 */
private Integer obtenerTipoSeleccionado() {
    Object selected = cmbTipo.getSelectedItem();
    
    if(selected instanceof GJHormigaTipoDTO) {
        GJHormigaTipoDTO tipo = (GJHormigaTipoDTO) selected;
        return tipo.getIdHormigaTipo();
    }
    return null;
}
```

### Caso 2: Búsqueda/Filtrado en Tabla

```java
/**
 * Buscar sexos por nombre
 */
private void buscarPorNombre() {
    try {
        String busqueda = txtBuscar.getText().trim().toLowerCase();
        
        // Obtener todos
        GJFactoryBL<GJSexoDTO> factory = 
            new GJFactoryBL<>(GJSexoDAO.class);
        List<GJSexoDTO> todos = factory.getAll();
        
        // Filtrar
        List<GJSexoDTO> filtrados = new ArrayList<>();
        for(GJSexoDTO sexo : todos) {
            if(sexo.getNombre().toLowerCase().contains(busqueda)) {
                filtrados.add(sexo);
            }
        }
        
        // Mostrar resultados
        actualizarTabla(filtrados);
        
        // Mostrar mensaje si no hay resultados
        if(filtrados.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "No se encontraron resultados",
                "Búsqueda",
                JOptionPane.INFORMATION_MESSAGE);
        }
        
    } catch (AppException e) {
        mostrarError("Error en búsqueda", e);
    }
}

/**
 * Actualizar tabla con lista filtrada
 */
private void actualizarTabla(List<GJSexoDTO> lista) {
    DefaultTableModel model = new DefaultTableModel();
    model.addColumn("ID");
    model.addColumn("Nombre");
    model.addColumn("Descripción");
    
    for(GJSexoDTO sexo : lista) {
        model.addRow(new Object[]{
            sexo.getIdSexo(),
            sexo.getNombre(),
            sexo.getDescripcion()
        });
    }
    
    tablaSexos.setModel(model);
}
```

### Caso 3: Reportes/Estadísticas

```java
/**
 * Generar reporte de hormigas por tipo
 */
private void generarReporte() {
    try {
        GJFactoryBL<GJHormigaDTO> hormigaFactory = 
            new GJFactoryBL<>(GJHormigaDAO.class);
        GJFactoryBL<GJHormigaTipoDTO> tipoFactory = 
            new GJFactoryBL<>(GJHormigaTipoDAO.class);
        
        List<GJHormigaDTO> hormigas = hormigaFactory.getAll();
        List<GJHormigaTipoDTO> tipos = tipoFactory.getAll();
        
        StringBuilder reporte = new StringBuilder();
        reporte.append("=== REPORTE DE HORMIGAS POR TIPO ===\n\n");
        
        // Contar por tipo
        for(GJHormigaTipoDTO tipo : tipos) {
            int count = 0;
            for(GJHormigaDTO h : hormigas) {
                if(h.getIdHormigaTipo().equals(tipo.getIdHormigaTipo())) {
                    count++;
                }
            }
            reporte.append(tipo.getNombre())
                   .append(": ")
                   .append(count)
                   .append(" hormigas\n");
        }
        
        reporte.append("\nTotal: ").append(hormigas.size());
        
        // Mostrar reporte
        JTextArea txtReporte = new JTextArea(reporte.toString());
        txtReporte.setEditable(false);
        JScrollPane scroll = new JScrollPane(txtReporte);
        scroll.setPreferredSize(new Dimension(400, 300));
        
        JOptionPane.showMessageDialog(this, scroll, 
            "Reporte", JOptionPane.INFORMATION_MESSAGE);
        
    } catch (AppException e) {
        mostrarError("Error al generar reporte", e);
    }
}
```

### Caso 4: Validar Dependencias Antes de Eliminar

```java
/**
 * Eliminar hormiga verificando dependencias
 */
private void eliminarHormiga() {
    try {
        if(hormigaSeleccionada == null) {
            JOptionPane.showMessageDialog(this,
                "Debe seleccionar una hormiga",
                "Advertencia",
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        // VERIFICAR SI TIENE DRONES ASIGNADOS
        GJFactoryBL<GJHormigaAntCiberDronDTO> dronFactory = 
            new GJFactoryBL<>(GJHormigaAntCiberDronDAO.class);
        
        List<GJHormigaAntCiberDronDTO> asignaciones = dronFactory.getAll();
        boolean tieneDrones = false;
        
        for(GJHormigaAntCiberDronDTO a : asignaciones) {
            if(a.getIdHormiga().equals(hormigaSeleccionada.getIdHormiga())) {
                tieneDrones = true;
                break;
            }
        }
        
        if(tieneDrones) {
            JOptionPane.showMessageDialog(this,
                "No se puede eliminar. La hormiga tiene drones asignados",
                "Error",
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // VERIFICAR SI TIENE ALIMENTOS ASIGNADOS
        GJFactoryBL<GJHormigaAlimentoDTO> alimentoFactory = 
            new GJFactoryBL<>(GJHormigaAlimentoDAO.class);
        
        List<GJHormigaAlimentoDTO> alimentaciones = alimentoFactory.getAll();
        boolean tieneAlimentos = false;
        
        for(GJHormigaAlimentoDTO a : alimentaciones) {
            if(a.getIdHormiga().equals(hormigaSeleccionada.getIdHormiga())) {
                tieneAlimentos = true;
                break;
            }
        }
        
        if(tieneAlimentos) {
            int opcion = JOptionPane.showConfirmDialog(this,
                "La hormiga tiene alimentos asignados. ¿Desea eliminarlos también?",
                "Confirmar",
                JOptionPane.YES_NO_OPTION);
            
            if(opcion == JOptionPane.YES_OPTION) {
                // Eliminar alimentos primero
                for(GJHormigaAlimentoDTO a : alimentaciones) {
                    if(a.getIdHormiga().equals(hormigaSeleccionada.getIdHormiga())) {
                        alimentoFactory.delete(a.getIdHormigaAlimento());
                    }
                }
            } else {
                return;
            }
        }
        
        // Confirmar eliminación final
        int confirmacion = JOptionPane.showConfirmDialog(this,
            "¿Está seguro de eliminar esta hormiga?",
            "Confirmar eliminación",
            JOptionPane.YES_NO_OPTION);
        
        if(confirmacion == JOptionPane.YES_OPTION) {
            GJFactoryBL<GJHormigaDTO> hormigaFactory = 
                new GJFactoryBL<>(GJHormigaDAO.class);
            
            boolean eliminado = hormigaFactory.delete(
                hormigaSeleccionada.getIdHormiga());
            
            if(eliminado) {
                JOptionPane.showMessageDialog(this,
                    "Hormiga eliminada exitosamente",
                    "Éxito",
                    JOptionPane.INFORMATION_MESSAGE);
                limpiarCampos();
                cargarTabla();
            }
        }
        
    } catch (AppException e) {
        mostrarError("Error al eliminar", e);
    }
}
```

### Caso 5: Exportar Datos a CSV

```java
/**
 * Exportar lista de hormigas a CSV
 */
private void exportarACSV() {
    try {
        GJFactoryBL<GJHormigaDTO> factory = 
            new GJFactoryBL<>(GJHormigaDAO.class);
        
        List<GJHormigaDTO> hormigas = factory.getAll();
        
        // Seleccionar archivo
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Guardar CSV");
        fileChooser.setSelectedFile(new File("hormigas.csv"));
        
        int userSelection = fileChooser.showSaveDialog(this);
        
        if(userSelection == JFileChooser.APPROVE_OPTION) {
            File fileToSave = fileChooser.getSelectedFile();
            
            // Escribir CSV
            try(PrintWriter writer = new PrintWriter(fileToSave)) {
                // Encabezados
                writer.println("ID,Nombre,Tipo,Sexo,Estado,Descripcion");
                
                // Datos
                for(GJHormigaDTO h : hormigas) {
                    writer.printf("%d,%s,%d,%d,%d,%s\n",
                        h.getIdHormiga(),
                        h.getNombre(),
                        h.getIdHormigaTipo(),
                        h.getIdSexo(),
                        h.getIdEstado(),
                        h.getDescripcion() != null ? h.getDescripcion() : ""
                    );
                }
                
                JOptionPane.showMessageDialog(this,
                    "Datos exportados exitosamente",
                    "Éxito",
                    JOptionPane.INFORMATION_MESSAGE);
            }
        }
        
    } catch (Exception e) {
        mostrarError("Error al exportar", e);
    }
}
```

---

## 1️⃣1️⃣ PLANTILLA RÁPIDA DE FORMULARIO

### Plantilla para Cualquier Entidad

```java
package UserInterface.Forms;

import BusinessLogic.GJFactoryBL;
import DataAccess.GJDAOs.*; // Importa el DAO que necesites
import DataAccess.GJDTOs.*; // Importa el DTO que necesites
import Infrastructure.AppException;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;

/**
 * PLANTILLA GENÉRICA
 * Copia y adapta para cada entidad
 */
public class FormGenerico extends JFrame {
    
    // ===== COMPONENTES UI =====
    private JTextField txtCampo1;
    private JTextField txtCampo2;
    private JTable tabla;
    private JButton btnGuardar;
    private JButton btnActualizar;
    private JButton btnEliminar;
    private JButton btnNuevo;
    
    // ===== FACTORY Y DTO =====
    private GJFactoryBL<XXXXDTO> factory;  // Cambia XXXX por tu entidad
    private XXXXDTO objetoSeleccionado;
    
    // ===== CONSTRUCTOR =====
    public FormGenerico() {
        try {
            // Inicializar Factory (CAMBIA ESTO)
            factory = new GJFactoryBL<>(XXXXDAO.class);
            
            initComponents();
            cargarTabla();
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    // ===== INIT COMPONENTS =====
    private void initComponents() {
        setTitle("Gestión de XXXX");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        // TODO: Crear componentes Swing aquí
    }
    
    // ===== CARGAR TABLA =====
    private void cargarTabla() {
        try {
            List<XXXXDTO> lista = factory.getAll();
            
            DefaultTableModel model = new DefaultTableModel();
            model.addColumn("ID");
            model.addColumn("Campo1");
            model.addColumn("Campo2");
            // Agrega más columnas según necesites
            
            for(XXXXDTO obj : lista) {
                model.addRow(new Object[]{
                    obj.getIdXXXX(),
                    obj.getCampo1(),
                    obj.getCampo2()
                });
            }
            
            tabla.setModel(model);
            
        } catch (AppException e) {
            mostrarError("Error al cargar datos", e);
        }
    }
    
    // ===== GUARDAR =====
    private void guardar() {
        try {
            if(!validarCampos()) return;
            
            XXXXDTO nuevo = new XXXXDTO();
            nuevo.setCampo1(txtCampo1.getText().trim());
            nuevo.setCampo2(txtCampo2.getText().trim());
            
            boolean guardado = factory.add(nuevo);
            
            if(guardado) {
                JOptionPane.showMessageDialog(this, "Guardado exitosamente");
                limpiarCampos();
                cargarTabla();
            }
            
        } catch (AppException e) {
            mostrarError("Error al guardar", e);
        }
    }
    
    // ===== ACTUALIZAR =====
    private void actualizar() {
        try {
            if(objetoSeleccionado == null) {
                JOptionPane.showMessageDialog(this, "Seleccione un registro");
                return;
            }
            
            if(!validarCampos()) return;
            
            objetoSeleccionado.setCampo1(txtCampo1.getText().trim());
            objetoSeleccionado.setCampo2(txtCampo2.getText().trim());
            
            boolean actualizado = factory.update(objetoSeleccionado);
            
            if(actualizado) {
                JOptionPane.showMessageDialog(this, "Actualizado exitosamente");
                limpiarCampos();
                cargarTabla();
            }
            
        } catch (AppException e) {
            mostrarError("Error al actualizar", e);
        }
    }
    
    // ===== ELIMINAR =====
    private void eliminar() {
        try {
            if(objetoSeleccionado == null) {
                JOptionPane.showMessageDialog(this, "Seleccione un registro");
                return;
            }
            
            int confirmacion = JOptionPane.showConfirmDialog(this,
                "¿Está seguro de eliminar?",
                "Confirmar",
                JOptionPane.YES_NO_OPTION);
            
            if(confirmacion == JOptionPane.YES_OPTION) {
                boolean eliminado = factory.delete(objetoSeleccionado.getIdXXXX());
                
                if(eliminado) {
                    JOptionPane.showMessageDialog(this, "Eliminado exitosamente");
                    limpiarCampos();
                    cargarTabla();
                }
            }
            
        } catch (AppException e) {
            mostrarError("Error al eliminar", e);
        }
    }
    
    // ===== SELECCIONAR DE TABLA =====
    private void seleccionarDeTabla() {
        try {
            int fila = tabla.getSelectedRow();
            
            if(fila >= 0) {
                Integer id = (Integer) tabla.getValueAt(fila, 0);
                objetoSeleccionado = factory.getById(id);
                
                if(objetoSeleccionado != null) {
                    txtCampo1.setText(objetoSeleccionado.getCampo1());
                    txtCampo2.setText(objetoSeleccionado.getCampo2());
                }
            }
            
        } catch (AppException e) {
            mostrarError("Error al seleccionar", e);
        }
    }
    
    // ===== VALIDACIONES =====
    private boolean validarCampos() {
        if(txtCampo1.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Campo 1 es obligatorio");
            return false;
        }
        // Agrega más validaciones según necesites
        return true;
    }
    
    // ===== LIMPIAR =====
    private void limpiarCampos() {
        txtCampo1.setText("");
        txtCampo2.setText("");
        objetoSeleccionado = null;
        tabla.clearSelection();
    }
    
    // ===== MOSTRAR ERROR =====
    private void mostrarError(String mensaje, Exception e) {
        JOptionPane.showMessageDialog(this,
            mensaje + ": " + e.getMessage(),
            "Error",
            JOptionPane.ERROR_MESSAGE);
        e.printStackTrace();
    }
}
```

---

## 1️⃣2️⃣ RESUMEN FINAL

### Flujo Completo Paso a Paso

```
1. Usuario interactúa con UI (click botón guardar)
   ↓
2. UI valida datos del formulario
   ↓
3. Si válido → Crea DTO con los datos
   ↓
4. Llama Factory: factory.add(dto)
   ↓
5. Factory llama DAO: dao.create(dto)
   ↓
6. DAO ejecuta SQL INSERT
   ↓
7. Retorna true/false a Factory
   ↓
8. Factory retorna true/false a UI
   ↓
9. UI muestra mensaje de éxito/error
   ↓
10. UI actualiza la tabla (cargarTabla())
```

### Checklist de Implementación

- [ ] FactoryBL creado en BusinessLogic/
- [ ] Factory importado en formularios
- [ ] Factory como atributo de clase (no crear múltiples veces)
- [ ] Validaciones implementadas en UI
- [ ] Try-catch en todos los métodos que usan Factory
- [ ] Método cargarTabla() implementado
- [ ] Método limpiarCampos() implementado
- [ ] Selección de tabla funcionando
- [ ] Botones CRUD conectados a métodos
- [ ] Confirmación antes de eliminar
- [ ] Mensajes de éxito/error al usuario

### Código Mínimo para Empezar

```java
// 1. Importar
import BusinessLogic.GJFactoryBL;
import DataAccess.GJDAOs.GJSexoDAO;
import DataAccess.GJDTOs.GJSexoDTO;

// 2. Crear Factory (en constructor)
GJFactoryBL<GJSexoDTO> factory = new GJFactoryBL<>(GJSexoDAO.class);

// 3. Usar métodos CRUD
try {
    // CREATE
    GJSexoDTO nuevo = new GJSexoDTO();
    nuevo.setNombre("Test");
    factory.add(nuevo);
    
    // READ
    List<GJSexoDTO> todos = factory.getAll();
    GJSexoDTO uno = factory.getById(1);
    
    // UPDATE
    uno.setNombre("Nuevo nombre");
    factory.update(uno);
    
    // DELETE
    factory.delete(5);
    
} catch(AppException e) {
    e.printStackTrace();
}
```

---

## 🎓 CONCLUSIÓN

### Lo Más Importante

1. **Factory es UNIVERSAL**: Una clase para todas las tablas
2. **No necesitas crear BL por tabla**: Solo usa Factory directamente
3. **Validaciones en la UI**: El formulario valida antes de llamar Factory
4. **Factory simplifica todo**: Solo pasas DAO.class y ya funciona

### Para tu Prueba Recuerda

✅ Factory se crea una vez como atributo de clase  
✅ Pasas el DAO.class al constructor  
✅ Usas los 6 métodos: getAll, getById, add, update, delete, getCount  
✅ Siempre validas antes de guardar  
✅ Siempre usas try-catch  
✅ Actualizas la tabla después de cambios  

### Ventajas del Enfoque Factory

🎯 **Simple**: 1 clase en vez de 9  
⚡ **Rápido**: Menos código que escribir  
🔄 **Reutilizable**: Funciona para todo  
🛠️ **Mantenible**: Cambios en un solo lugar  

---

**¡Éxito en tu prueba! Con Factory tu código será más limpio y profesional.** 🚀

---

*Documento creado: Enero 2026*  
*Versión: 2.0 - Enfoque Factory Simplificado*