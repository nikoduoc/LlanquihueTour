# LlanquihueTourApp

Aplicacion Java para la agencia de turismo **Llanquihue Tour**. El proyecto carga datos de tours desde un archivo `.txt`, crea objetos `Tour`, los almacena en un `ArrayList`, recorre la coleccion completa y filtra resultados segun condiciones de negocio.

---

## Proposito

Cumplir la actividad de Semana 4: construir una lista de objetos desde archivo, usando lectura linea por linea, separacion de datos con `split(";")`, creacion de objetos, almacenamiento dinamico en `ArrayList`, recorrido y filtrado.

---

## Estructura del proyecto

```
LlanquihueTour/
├── src/
│   ├── model/
│   │   ├── Tour.java               # Clase evaluada: atributos, getters, setters y toString()
│   ├── data/
│   │   └── GestorDatos.java        # Lee resources/tours.txt y retorna ArrayList<Tour>
│   ├── ui/
│   │   └── Main.java               # Ejecuta lectura, recorrido y filtros de tours
├── resources/
│   └── tours.txt                   # Copia del archivo solicitado en la pauta
├── files/
│   └── tours.txt                   # Archivo usado por Main, siguiendo la guia PuertoGamesA
└── README.md
```

### Datos del archivo

El archivo `files/tours.txt` contiene los datos que lee el programa. Tambien se mantiene una copia en `resources/tours.txt`, como pide la pauta. Ambos contienen al menos 5 registros con el formato:

```txt
id;nombre;tipo;duracionHoras;precio
```

Ejemplo:

```txt
1;Ruta gastronomica del lago;gastronomico;4;35000
```

### Funcionalidades implementadas

- Clase `Tour` con 5 atributos, constructores, getters, setters y `toString()`.
- Paquetes `model`, `data`, `ui` y carpeta `resources`.
- Lectura de archivo con `BufferedReader`.
- Separacion de datos con `split(";")`.
- Creacion de objetos `Tour`.
- Almacenamiento en `ArrayList<Tour>`.
- Recorrido de la coleccion completa.
- Filtro por tipo `gastronomico`.
- Filtro por precio menor o igual a `$40000`.

---

## Requisitos

- Java 11 o superior
- NetBeans IDE (o cualquier entorno compatible con proyectos Ant)

---

## Compilación y ejecución

### Desde NetBeans

1. Abrir NetBeans IDE.
2. Seleccionar **File → Open Project** y navegar hasta la carpeta `LlanquihueTour`.
3. Hacer clic derecho sobre el proyecto en el panel izquierdo y seleccionar **Build**.
4. Una vez compilado, seleccionar **Run** (o presionar `F6`) para ejecutar la clase `ui.Main`.


### Desde consola

```bash
ant run
```

### Salida esperada

Al ejecutar el programa se imprime:

- Catalogo completo de tours cargados desde `resources/tours.txt`.
- Tours filtrados por tipo `gastronomico`.
- Tours filtrados por precio menor o igual a `$40000`.

---

## Autor

Nicolás Ahumada C.  
Asignatura: Desarrollo Orientado a Objetos I  
Institución: Duoc UC
# LlanquihueTour
