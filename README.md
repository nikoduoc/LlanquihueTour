# LlanquihueTour

Sistema de gestión de personas para la agencia de turismo **Llanquihue Tour**, ubicada en la comuna de Llanquihue, Región de Los Lagos. El proyecto modela de forma orientada a objetos las distintas entidades que participan en el ecosistema de la agencia: clientes, guías turísticos, proveedores y empleados, unificándolas bajo una estructura común y reutilizable.

---

## Propósito

Reemplazar la gestión manual de registros por un modelo de clases que centralice la información de todas las personas relacionadas con la agencia, aplicando encapsulamiento, composición y herencia como base para futuras expansiones del sistema.

---

## Estructura del proyecto

```
LlanquihueTour/
├── src/
│   ├── app/
│   │   └── Main.java               # Punto de entrada; instancia y muestra todos los objetos
│   ├── model/
│   │   ├── Persona.java            # Clase base con atributos comunes (nombre, RUT, teléfono, correo, dirección)
│   │   ├── Direccion.java          # Clase de composición; representa la dirección física de una persona
│   │   ├── Rut.java                # Clase de valor; valida y almacena el RUT en formato chileno
│   │   ├── Cliente.java            # Subclase de Persona; agrega preferencia de viaje
│   │   ├── Guia.java               # Subclase de Persona; agrega idioma certificado
│   │   ├── Proveedor.java          # Subclase de Persona; agrega tipo de servicio prestado
│   │   └── Empleado.java           # Subclase de Persona; agrega cargo dentro de la agencia
│   └── util/
│       └── RutInvalidoException.java  # Excepción personalizada para RUT con formato inválido
└── README.md
```

### Relaciones entre clases

- **Herencia:** `Cliente`, `Guia`, `Proveedor` y `Empleado` extienden `Persona`.
- **Composición:** `Persona` contiene un objeto `Direccion` y un objeto `Rut` como atributos.
- **Excepción personalizada:** `Rut` lanza `RutInvalidoException` si el formato no es válido.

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
4. Una vez compilado, seleccionar **Run** (o presionar `F6`) para ejecutar la clase `Main`.


### Salida esperada

Al ejecutar el programa se imprimirán por consola los datos completos de cada entidad (cliente, guía, proveedor y empleado) con su nombre, RUT, teléfono, correo, dirección y atributo específico del rol.

---

## Autor

Nicolás Ahumada C.  
Asignatura: Desarrollo Orientado a Objetos I  
Institución: Duoc UC
