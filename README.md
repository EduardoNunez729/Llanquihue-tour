# Evaluacion Final - Desarrollo de objetos caso LLanquihue Tour
 Autor del proyecto
Nombre completo: Eduardo Nuñez Pino
Sección: 002A
Carrera: Analista Programador
Sede: Online


Este proyecto corresponde a la Evaluación Final Transversal de la asignatura Desarrollo Orientado a Objetos I. Se trata de un sistema orientado a objetos desarrollado en Java, cuyo objetivo es modelar y gestionar entidades representativas de un dominio real, aplicando los principios de encapsulamiento, composición, herencia, polimorfismo e interfaces.


El proyecto fue desarrollado a partir de un caso contextualizado, abordando problemáticas reales y proponiendo una solución estructurada, modular y reutilizable.


Estructura general del proyecto
```plaintext
EvaluacionFinal/
├── datos/                      # Archivos .txt con los datos de prueba
│   ├── clientes.txt
│   ├── guias.txt
│   ├── proveedores.txt
│   ├── paquetes.txt
│   └── reservas.txt
└── src/
    ├── app/                    # Clase principal (Main) y menú de consola
    │   ├── Main.java
    │   └── Menu.java
    ├── model/                  # Clases de dominio
    │   ├── Persona.java
    │   ├── Cliente.java
    │   ├── Guia.java
    │   ├── Proveedor.java
    │   ├── Rut.java
    │   ├── Direccion.java
    │   ├── PaqueteTuristico.java
    │   └── Reserva.java
    ├── data/                   # Gestor con las colecciones y operaciones del sistema
    │   └── GestorServicios.java
    ├── utils/                  # Lectura de archivos .txt y validaciones
    │   ├── LectorArchivos.java
    │   └── RutInvalidoException.java
    └── interfaces/             # Interfaces implementadas por las clases
        └── Registrable.java
````
Instrucciones para clonar y ejecutar el proyecto

Clona el repositorio desde GitHub:

git clone https://github.com/EduardoNunez729/Llanquihue-tour

Abre el proyecto en NetBeans

Verifica que los archivos .txt estén correctamente ubicados.

Ejecuta el archivo Main.java desde el paquete app.

Sigue las instrucciones en consola o en la interfaz gráfica.






---------------------------------------------------------------------------------------------------



---Se actualiza version semana 7 con lo solicitado para semana 8, conservando el codigo principal que se ha estado contruyendo clase a clase, modificando la estructura de los paquetes para organizar el codigo.


Estructura general del proyecto:


```plaintext
📁 src/
├── data/
  ├── GestorEntidades/ 
├── model/  
  ├── GuiaTuristico/
  ├── RecursoAgencia/
  ├── Registrable/
  ├── Vehiculo/
├── app/       
  ├── Main/ # Clase principal con el método main
  
````
Instrucciones para ejecutar el proyecto
Ejecutar Main.java






---Se actualiza version semana 6 con lo solicitado para semana 7, conservando el codigo principal que se ha estado contruyendo clase a clase, modificando la estructura de los paquetes para organizar el codigo.

Estructura general del proyecto:


```plaintext
📁 src/
├── data/
  ├── GestorServicios/ 
├── model/  
  ├── ExcursionCultural/
  ├── PaseoLacustre/
  ├── RutaGastronomica/
  ├── ServicioTuristico
├── app/       
  ├── Main/ # Clase principal con el método main
  
````
Instrucciones para ejecutar el proyecto
Ejecutar Main.java





---Se actualiza version semana 5 con lo solicitado para semana 6, conservando el codigo principal que se ha estado contruyendo clase a clase, modificando la estructura de los paquetes para organizar el codigo.

Estructura general del proyecto:


```plaintext
📁 src/
├── data/
  ├── GestorServicios/ 
├── model/  
  ├── ExcursionCultural/
  ├── PaseoLacustre/
  ├── RutaGastronomica/
  ├── ServicioTuristico
├── ui/       
  ├── Main/ # Clase principal con el método main
  
````
Instrucciones para ejecutar el proyecto
Ejecutar Main.java





----Se actualiza version semana 4 con lo solicitado para semana 5, conservando el codigo principal que se ha estado contruyendo clase a clase, modificando la estructura de los paquetes para organizar el codigo.
* Estructura general del proyecto:
  
```plaintext
📁 src/
├── app/
  ├── Main/  # Clase principal con el método main
├── Servicie/  
  ├── GestorDatos/ # Clases de dominio (Nombre, tipo, precio).
├── model/       
  ├── Tour/ 
├── resources/         
  ├── tour.txt/ # Archivo txt

````

Instrucciones para clonar y ejecutar el proyecto
Ejecutar Main.java





Trabajo semana 4
Autor del proyecto

- Nombre completo: Eduardo Nuñez Pino
- Carrera: Analista Programador Computacional
- Sede: Online
- Descripción general del sistema: Este proyecto corresponde a la Evaluación Semana 4 de la asignatura Desarrollo Orientado a Objetos I. Se trata de un sistema orientado a objetos desarrollado en Java, cuyo objetivo es modelar y gestionar entidades representativas de un dominio real, aplicando los principios de encapsulamiento, composición, herencia, polimorfismo e interfaces.
  
El proyecto fue desarrollado a partir de un caso contextualizado, la empresa Llanquihue Tour carece de un sistema estructurado, que consiste en la lectura de datos desde un archivo .txt para instanciar objetos que serán almacenados en una colección del tipo ArrayList. Además, se  aplicaron operaciones básicas sobre la colección, tales como recorrido, búsqueda y filtrado, con el objetivo de fortalecer la manipulación de estructuras dinámicas y el vínculo entre archivos externos y objetos en Java.


* Estructura general del proyecto:
```plaintext
📁 src/
├── data/          
  ├── GestorDatos/ # Clases de dominio (Nombre, tipo, precio).
├── model/       
  ├── Tour/ 
├── resources/         
  ├── tour.txt/ # Archivo txt
├── ui/
  ├── EncargoS4/  # Clase principal con el método main
````

Instrucciones para clonar y ejecutar el proyecto
Ejecutar EncargoS4

Clona el repositorio desde GitHub: git clone https://github.com/EduardoNunez729/Llanquihue-tour.git

Abre el proyecto en NetBeans

Ejecuta el archivo EncargoS4.java desde el paquete ui.
