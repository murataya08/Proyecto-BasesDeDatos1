# Proyecto Final del Curso

Esta es una aplicación de escritorio para la gestión operativa y administrativa de un restaurante conectada a PostgreSQL mediante JDBC, diseñada para centralizar el trabajo diario del personal en un entorno estructurado y confiable. Permite registrar, consultar, actualizar y eliminar información de clientes, reservaciones, mesas, miembros del staff y sus roles, menús y platillos, ingredientes y tipos de ingrediente, así como definir las recetas por platillo y administrar las órdenes junto con sus platillos solicitados, cantidades y comentarios. De este modo, el sistema busca agilizar la operación en sala y cocina, mantener la coherencia de los datos entre módulos relacionados y ofrecer una base sólida para el control de la actividad del restaurante.

## Tecnologías y arquitectura

* **Lenguaje:** Java (JDK 17 o superior recomendado).
* **Interfaz gráfica:** JavaFX y conectividad JDBC.
* **Base de datos:** PostgreSQL 14 o superior.


## Entregables:

### /docs
* E01 Documento de diseño de la base de datos (pdf)
* E02 Diagrama entidad–relación (ERD) (drawio y pdf)
* E03 Esquema relacional (Integrado en E01)
* E04 Diccionario de datos (Integrado en E01)
* E10 Evidencias de pruebas funcionales
* E11 Evidencias de los tres informes generados

### /sql
* E05 Script de creación de la base de datos y sus tablas
* E06 Script de inserción de datos de prueba
* E06 Script de pruebas de restricciones de integridad

### /src/main
* E08 Código fuente de la aplicación Java + Swing

### README.md
* E09 Documentación técnica de la aplicación (Markdown)

## Instalación y ejecución

 1. Crear la base de datos `restaurant` en PostgreSQL.
 2. Ejecutar Script de creación de tablas y restricciones (`sql/01_create.sql`).
 3. Ejecutar Script de inserción de datos de prueba (`sql/02_insert.sql`).
 4. Ejecutar Script de pruebas de integridad (`sql/03_test.sql`).
 5. Ejecutar la aplicación (Clase principal de Launcher.java)

Nota: si el hay error de conexion es igual a null al hacer el login, aniadir la el archivo en /lib como libreria con clic derecho en IntelijIdea

## Guía rápida de uso

* **Seleccionar para editar o eliminar:** Haz clic sobre un registro en la tabla correspondiente para cargar sus datos en el formulario.
* **Limpiar formulario:** Usa el botón **Limpiar** para restablecer los campos y crear un registro nuevo.
