# kata6

**Autor**<br>
  [Aray Castellano Tacoronte](https://github.com/Arallama)

1. **Objetivo de la entrega**<br>
  Proyecto realizado para la asignatura IS2 de la ULPGC, donde el objetivo es practicar el acceso a bases de datos con JDBC,
  copiando registros de personas desde SQLite a MySQL, mediante una interfaz de almacenamiento y dialectos SQL
  que permiten intercambiar el motor de base de datos.

2. **Cómo compilar y ejecutar**<br>
  Es necesario tener Docker Desktop en ejecución.<br>
  1. Levantar MySQL y Adminer desde la carpeta del proyecto, y esperar a que MySQL termine de arrancar:
  ```bash
  docker compose up -d
  ```
  2. En IntelliJ IDEA, en la configuración de ejecución de Main, añadir las variables de entorno:<br>
  ```MYSQL_USER=user;MYSQL_PASSWORD=1234```
  3. Ejecutar Main con el botón run (▶). Copia las personas de SQLite a MySQL y las muestra por consola.

  Los datos de MySQL se pueden consultar con Adminer en ```http://localhost:8080```
  (servidor ```mysql```, usuario ```user```, contraseña ```1234```, base de datos ```people```).

3. **Dependencias y versión de JDK**<br>
  Gestor de dependencias: Maven<br>
  Dependencias:<br>
  MySQL Connector/J 26.10.0 (```com.mysql:mysql-connector-j```)<br>
  SQLite JDBC 3.54.1.0 (```org.xerial:sqlite-jdbc```)<br>
  Imágenes Docker: ```mysql:8.4``` y ```adminer```<br>
  JDK: Oracle OpenJDK 27

4. **Estructura de la entrega y clases principales**<br>
```text
kata6/
├── src/main/java/software/ulpgc/katas/
│   ├── architecture/
│   │   ├── Person.java
│   │   └── PersonStore.java
│   └── infraestructure/
│       ├── dialects/
│       │   ├── MySqlDialect.java
│       │   └── SqliteDialect.java
│       ├── SqlDialect.java
│       ├── SqlPersonStore.java
│       └── Main.java
├── db/sqlite/people.db
├── docker-compose.yaml
├── pom.xml
├── .gitignore
└── README.md
```
```Person```: Se trata de un ```record``` con ```id```, ```name``` y ```birthday``` como atributos.<br>
```PersonStore```: Interfaz con los métodos ```read```, ```write``` y ```delete```.<br>
```SqlDialect```: Interfaz que define las sentencias SQL que cambian según la base de datos.<br>
```SqliteDialect``` y ```MySqlDialect```: Implementan ```SqlDialect``` para cada motor. El borrado todavía no está implementado.<br>
```SqlPersonStore```: Implementa ```PersonStore``` usando JDBC. Crea la tabla si no existe e inserta o actualiza las personas.<br>
```Main```: Lee las personas de SQLite, las escribe en MySQL y muestra el resultado por consola.<br>
```people.db```: Base de datos SQLite con los datos de origen.<br>

5. **Flujo Git usado**<br>
  Ramas: ```master```.
  Proceso: el trabajo y los commits se realizaron directamente en ```master```, y se hizo un push al GitHub de la rama.

6. **Video Explicativo**<br>
  https://youtu.be/nKi0bjT604Q
