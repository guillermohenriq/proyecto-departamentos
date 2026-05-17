# Proyecto Departamentos de Honduras / Honduras Departments Project

> Versión bilingüe — Español primero, English below.

---

## 🇪🇸 Español

Aplicación de escritorio en Java Swing (NetBeans) para administrar los 18 departamentos de Honduras: alta y baja de registros, búsquedas por rangos, ordenamientos por cualquier atributo, cálculo de densidad poblacional y persistencia en archivo.

### Características

- **CRUD** sobre los departamentos (agregar, eliminar, actualizar, ver registro, navegación primero/anterior/siguiente/último).
- **Carga de datos predefinidos** con los 18 departamentos de Honduras (código, nombre, año de creación, cabecera, extensión departamental, población, extensión territorial).
- **Cálculo automático** de la densidad poblacional (`DenPob = Población / ExtTer`).
- **Filtrado** por rango (menor a, mayor a, entre) sobre los atributos: `CodDep`, `Año`, `Población`, `ExtTer` y `DenPob`.
- **Ordenamiento** ascendente y descendente por cualquier atributo (`CodDep`, `NomDep`, `Año`, `CabDep`, `ExtDep`, `Población`, `ExtTer`, `DenPob`).
- **Persistencia** en archivo (Guardar / Leer).
- **Interfaz gráfica** con `JFrame` + `JTable` y diálogos `JOptionPane` para los menús de filtrado y ordenamiento.

### Estructura del proyecto

```
Proyecto/
├── build.xml                  # Script Ant generado por NetBeans
├── manifest.mf                # Manifest del JAR
├── nbproject/                 # Configuración del proyecto NetBeans
│   ├── project.xml
│   ├── project.properties
│   └── build-impl.xml
├── src/
│   └── proyecto/
│       ├── Proyecto.java          # Clase principal (main) y datos predefinidos
│       ├── Departamento.java      # Modelo: atributos, GuardaReg, Calculos, ImprimeReg
│       └── FormDepartamento.java  # JFrame con toda la UI y la lógica de filtros/orden
└── test/
```

### Clases principales

| Clase | Responsabilidad |
|-------|-----------------|
| `Proyecto` | Punto de entrada. Inicializa el arreglo de departamentos, carga los datos predefinidos e instancia `FormDepartamento`. |
| `Departamento` | Modelo de datos. Atributos del departamento y métodos `GuardaReg`, `Calculos` (densidad), `ImprimeReg`. |
| `FormDepartamento` | Ventana principal Swing. Contiene los menús de filtrado (`MenuFiltrar`, `MenuAtributos`, `ListarCodDepMenorA`, etc.), de ordenamiento (`OrdAscXCodDep`, `OrdDescXAño`, …), y los handlers de cada botón. |

### Requisitos

- **JDK 25** (configurado en `nbproject/project.properties`: `javac.source=25`, `javac.target=25`).
- **Apache Ant** o **Apache NetBeans** para compilar.

### Compilación y ejecución

#### Con NetBeans
1. Abrir el directorio del proyecto desde NetBeans (`File → Open Project`).
2. Pulsar **Run** (F6).

#### Con Ant desde la línea de comandos

```bash
ant clean jar
java -jar dist/Proyecto.jar
```

#### Con `javac` directamente

```bash
javac -d build/classes src/proyecto/*.java
java -cp build/classes proyecto.Proyecto
```

### Uso rápido

1. Pulsar **Inicializa** para crear el arreglo vacío.
2. Pulsar **Datos** para cargar los 18 departamentos predefinidos.
3. Pulsar **Calcular** para calcular la densidad poblacional.
4. Pulsar **Listar** para mostrar la tabla.
5. **Filtrar** y **Ordenar** abren menús (`JOptionPane`) donde se elige el atributo y el criterio.
6. **Guardar** / **Leer** persisten o restauran los registros desde archivo.

### Datos de origen

Los 18 registros precargados corresponden a los departamentos oficiales de Honduras con su año de creación, cabecera departamental, extensión y población aproximada (ver `Proyecto.datos()`).

### Licencia

Proyecto académico — uso libre con atribución.

---

## 🇬🇧 English

Java Swing (NetBeans) desktop application to manage the 18 departments of Honduras: record creation/deletion, range-based searches, sorting by any attribute, population density calculation and file-based persistence.

### Features

- **CRUD** over departments (add, delete, update, view record, navigation first/previous/next/last).
- **Preloaded dataset** with the 18 Honduran departments (code, name, year of creation, capital city, departmental extension, population, territorial extension).
- **Automatic calculation** of population density (`DenPob = Population / ExtTer`).
- **Filtering** by range (less than, greater than, between) over: `CodDep`, `Año` (Year), `Population`, `ExtTer` and `DenPob`.
- **Sorting** ascending and descending by any attribute (`CodDep`, `NomDep`, `Año`, `CabDep`, `ExtDep`, `Population`, `ExtTer`, `DenPob`).
- **File persistence** (Save / Read).
- **GUI** built with `JFrame` + `JTable` and `JOptionPane` dialogs for filter/sort menus.

### Project structure

```
Proyecto/
├── build.xml                  # NetBeans-generated Ant script
├── manifest.mf                # JAR manifest
├── nbproject/                 # NetBeans project configuration
│   ├── project.xml
│   ├── project.properties
│   └── build-impl.xml
├── src/
│   └── proyecto/
│       ├── Proyecto.java          # Main class and preloaded data
│       ├── Departamento.java      # Model: attributes, GuardaReg, Calculos, ImprimeReg
│       └── FormDepartamento.java  # JFrame with the full UI and filter/sort logic
└── test/
```

### Main classes

| Class | Responsibility |
|-------|----------------|
| `Proyecto` | Entry point. Initializes the department array, loads the preloaded data and instantiates `FormDepartamento`. |
| `Departamento` | Data model. Department attributes plus `GuardaReg`, `Calculos` (density) and `ImprimeReg` methods. |
| `FormDepartamento` | Main Swing window. Holds the filter menus (`MenuFiltrar`, `MenuAtributos`, `ListarCodDepMenorA`, …), the sort menus (`OrdAscXCodDep`, `OrdDescXAño`, …), and the action handlers for every button. |

### Requirements

- **JDK 25** (set in `nbproject/project.properties`: `javac.source=25`, `javac.target=25`).
- **Apache Ant** or **Apache NetBeans** to build.

### Build & run

#### With NetBeans
1. Open the project directory in NetBeans (`File → Open Project`).
2. Press **Run** (F6).

#### With Ant from the command line

```bash
ant clean jar
java -jar dist/Proyecto.jar
```

#### With `javac` directly

```bash
javac -d build/classes src/proyecto/*.java
java -cp build/classes proyecto.Proyecto
```

### Quick usage

1. Click **Inicializa** to create the empty array.
2. Click **Datos** to load the 18 preloaded departments.
3. Click **Calcular** to compute population density.
4. Click **Listar** to render the table.
5. **Filtrar** and **Ordenar** open `JOptionPane` menus where you pick the attribute and the criterion.
6. **Guardar** / **Leer** persist or restore the records from file.

### Source data

The 18 preloaded records match the official departments of Honduras with their year of creation, capital city, extension and approximate population (see `Proyecto.datos()`).

### License

Academic project — free use with attribution.
