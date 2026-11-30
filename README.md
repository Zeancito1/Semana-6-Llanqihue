# Llanquihue Tour – Gestión de personas y servicios turísticos

## Autor
- **Nombre:** _(escribe aquí tu nombre completo)_
- **Carrera:** Analista Programador – DUOC UC
- **Asignatura:** Desarrollo Orientado a Objetos I – Semana 5 (Evaluación 2) y Semana 6 (Jerarquía de clases con herencia simple)

## Semana 6 – Jerarquía de servicios turísticos

### Objetivo de esta semana
Trabajar sobre el mismo proyecto para modelar los **servicios turísticos** de la agencia con **herencia simple**: una superclase con los atributos comunes (nombre y duración) y subclases que agregan atributos propios, usando `super(...)` en el constructor y sobrescribiendo `toString()`.

### Clases creadas

| Paquete | Clase | Descripción |
|---|---|---|
| `model` | `ServicioTuristico` | Superclase. Atributos: `nombre` y `duracionHoras`. |
| `model` | `RutaGastronomica` | Hereda de `ServicioTuristico`. Atributo adicional: `numeroDeParadas`. |
| `model` | `PaseoLacustre` | Hereda de `ServicioTuristico`. Atributo adicional: `tipoEmbarcacion`. |
| `model` | `ExcursionCultural` | Hereda de `ServicioTuristico`. Atributo adicional: `lugarHistorico`. |
| `data` | `GestorServicios` | Crea al menos dos objetos de cada subclase (método `crearServiciosDePrueba()`) y los muestra con `toString()`. |
| `ui` | `Main` | Ejecuta el programa de la semana 6: llama a `GestorServicios` y muestra los resultados por consola. |

### Instrucciones para ejecutar Main (Semana 6)

**En IntelliJ IDEA:** abrir `src/ui/Main.java` y presionar el botón verde ▶ (*Run 'Main.main()'*).

**Desde la terminal** (dentro de la carpeta `LlanquihueTour`, JDK 17 o superior):
```bash
javac -encoding UTF-8 -d out $(find src -name "*.java")
java -cp out ui.Main
```

**Con el JAR:**
```bash
java -cp dist/LlanquihueTour.jar ui.Main
```

> El programa de la Evaluación 2 (menú de personas con CSV) sigue disponible en `app.Main`.

---

## Descripción (Evaluación 2)
Aplicación de consola en Java (IntelliJ IDEA) para **Llanquihue Tour**, agencia de turismo de la Región de Los Lagos.
Es la continuación del proyecto de la Evaluación 1 (modelo de personas), ahora reorganizado en **paquetes funcionales** y ampliado para:

- **Leer los datos desde un archivo externo** (`data/personas.csv`).
- **Cargarlos en una colección dinámica** (`ArrayList<Persona>`).
- **Validar cada registro** con `try-catch` y una excepción propia (RUT con dígito verificador, correo, teléfono, números).
- **Evitar duplicados** por RUT.
- **Mostrar los datos por consola y buscarlos o filtrarlos** desde un menú.

Gestiona cuatro tipos de personas vinculadas a la agencia: **clientes, guías, operadores y proveedores**.

## Estructura del proyecto

```
LlanquihueTour/
├── data/
│   └── personas.csv
├── dist/
│   └── LlanquihueTour.jar
├── src/
│   ├── app/
│   │   └── Main.java              (Evaluación 2: menú de personas)
│   ├── ui/
│   │   └── Main.java              (Semana 6: muestra los servicios)
│   ├── data/
│   │   └── GestorServicios.java   (Semana 6: crea los objetos de prueba)
│   ├── model/
│   │   ├── ServicioTuristico.java (Semana 6)
│   │   ├── RutaGastronomica.java  (Semana 6)
│   │   ├── PaseoLacustre.java     (Semana 6)
│   │   ├── ExcursionCultural.java (Semana 6)
│   │   ├── Persona.java
│   │   ├── Direccion.java
│   │   ├── Cliente.java
│   │   ├── GuiaTuristico.java
│   │   ├── Operador.java
│   │   └── Proveedor.java
│   ├── service/
│   │   ├── GestorPersonas.java
│   │   ├── CargadorCsv.java
│   │   └── ResultadoCarga.java
│   ├── util/
│   │   └── Validador.java
│   └── exception/
│       └── DatoInvalidoException.java
├── .gitignore
└── README.md
```

## Paquetes y clases

| Paquete | Clase | Rol |
|---|---|---|
| `model` | `Persona` | Clase base: RUT, nombre, apellido, teléfono, correo y dirección. Sus setters validan los datos. |
| `model` | `Direccion` | Calle, número, comuna y región. **Composición:** `Persona` tiene un atributo `Direccion`. |
| `model` | `Cliente` | Hereda de `Persona`. Agrega nacionalidad y tipo de tour de interés. |
| `model` | `GuiaTuristico` | Hereda de `Persona`. Agrega idioma y años de experiencia. |
| `model` | `Operador` | Hereda de `Persona`. Agrega tipo de servicio y zona. |
| `model` | `Proveedor` | Hereda de `Persona`. Agrega rubro y tarifa base. |
| `service` | `GestorPersonas` | Guarda las personas en un `ArrayList`; agrega sin duplicar, busca por RUT o nombre y filtra por tipo o comuna. |
| `service` | `CargadorCsv` | Lee el CSV línea a línea, crea los objetos y registra las líneas con error. |
| `service` | `ResultadoCarga` | Resumen de la carga: registros cargados y rechazados con su motivo. |
| `util` | `Validador` | Validaciones reutilizables de texto, RUT, correo, teléfono y números. |
| `exception` | `DatoInvalidoException` | Excepción propia que se lanza ante un dato inválido. |
| `app` | `Main` | Clase principal: carga el archivo y muestra el menú por consola. |

## Principios de POO aplicados
- **Encapsulamiento:** todos los atributos son `private`, con constructores, getters y setters públicos. Los setters validan.
- **Herencia:** `Cliente`, `GuiaTuristico`, `Operador` y `Proveedor` extienden `Persona`.
- **Composición:** `Persona` contiene un objeto `Direccion`.
- **Polimorfismo:** cada clase sobrescribe `toString()` y `getTipo()`.
- **Colecciones genéricas:** `List<Persona>` / `ArrayList<Persona>` y `Map<String, Integer>` para el resumen.
- **Manejo de excepciones:** `try-catch` al cargar el archivo y `try-with-resources` para cerrar la lectura.

## Formato del archivo `data/personas.csv`

```
tipo,rut,nombre,apellido,telefono,correo,calle,numero,comuna,region,dato1,dato2
```

| Tipo | `dato1` | `dato2` |
|---|---|---|
| `CLIENTE` | nacionalidad | tipo de tour de interés |
| `GUIA` | idioma | años de experiencia |
| `OPERADOR` | tipo de servicio | zona |
| `PROVEEDOR` | rubro | tarifa base (CLP) |

Las líneas que empiezan con `#` se ignoran. Al final del archivo hay **4 registros inválidos a propósito**
(RUT duplicado, dígito verificador incorrecto, correo sin arroba y tarifa no numérica) para mostrar que el sistema los rechaza e informa el motivo.

## Cómo compilar y ejecutar

### En IntelliJ IDEA
1. Abrir IntelliJ → *File > Open* → seleccionar la carpeta `LlanquihueTour`.
2. Verificar que `src` esté marcada como *Sources Root* (clic derecho > *Mark Directory as > Sources Root*) y que haya un JDK 17 o superior en *File > Project Structure*.
3. Abrir `src/app/Main.java` y presionar el botón verde ▶ (*Run 'Main.main()'*).
   El programa lee `data/personas.csv`, por lo que debe ejecutarse con la carpeta raíz del proyecto como directorio de trabajo (es el valor por defecto de IntelliJ).

### Desde la terminal (requiere JDK 17 o superior)
```bash
# Dentro de la carpeta LlanquihueTour
javac -encoding UTF-8 -d out $(find src -name "*.java")
java -cp out app.Main
```

### Con el JAR de distribución
```bash
# Dentro de la carpeta LlanquihueTour (donde está data/)
java -jar dist/LlanquihueTour.jar
# o con otro archivo: java -jar dist/LlanquihueTour.jar ruta/otro.csv
```

## Menú de la aplicación
```
1. Listar todas las personas (ordenadas por nombre)
2. Buscar por RUT
3. Buscar por nombre (coincidencia parcial)
4. Filtrar por tipo (cliente / guía / operador / proveedor)
5. Filtrar por comuna
6. Ver resumen
0. Salir
```

## Ejemplo de salida
```
==============================================
   LLANQUIHUE TOUR - Gestión de personas
==============================================
Archivo leído: data/personas.csv
Registros cargados correctamente: 12
Registros rechazados: 4
  - Línea 15: RUT duplicado: 12.345.678-5 ya está registrado (Camila Soto).
  - Línea 16: RUT con dígito verificador incorrecto: '11.111.111-2'.
  - Línea 17: Correo inválido: 'correo-sin-arroba'.
  - Línea 18: El campo 'tarifa base' debe ser un número entero: 'abc'.

=== Filtro por tipo (3) ===
[Guía turístico] RUT: 12.345.678-5 | Nombre: Camila Soto | Teléfono: +56 9 1111 2222 | ... | Idioma: Español / Inglés | Años de experiencia: 8
...
```
