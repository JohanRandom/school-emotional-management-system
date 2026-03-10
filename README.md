# Sistema de Gestión Emocional Escolar

![Sistema](screenshots/SIGEE.png)

Aplicación de escritorio desarrollada en **Java (Swing) y MySQL** para gestionar el bienestar emocional de estudiantes en instituciones educativas.

El sistema permite registrar diagnósticos emocionales, realizar seguimientos clínicos y generar consultas sobre el estado emocional de los estudiantes.

## Características

- Autenticación de usuarios
- Gestión de perfiles
- Gestión de personas
- Gestión de usuarios
- Gestión de tipos de persona
- Registro de diagnósticos
- Registro de orientaciones clínicas
- Registro de estudiantes
- Registro de seguimiento emocional
- Consulta de estudiantes con sus registros
- Informe de registros por rango de fechas

## Tecnologías utilizadas

- Java
- Swing
- MySQL
- JDBC
- NetBeans

## Arquitectura

El sistema está organizado utilizando una arquitectura en capas:

conexion → gestión de conexión a la base de datos  
dao → acceso a datos (CRUD)  
modelo → entidades del sistema  
vista → interfaz gráfica desarrollada en Swing

## Base de datos

La base de datos utilizada es **MySQL**.

El script de creación se encuentra en:
database/bienestar_escolar.sql

## Ejecución del proyecto

Requisitos:

- Java JDK 17 o superior
- MySQL
- NetBeans o cualquier IDE compatible con Java

Pasos para ejecutar:

1. Clonar el repositorio
2. Importar el proyecto en NetBeans
3. Crear la base de datos `bienestar_escolar`
4. Ejecutar el script SQL incluido
5. Ejecutar la aplicación

## Capturas del sistema

### Login

![Login](screenshots/login.png)

### Menú principal

![Menu](screenshots/menu.png)

### Gestión de personas

![Personas](screenshots/gestion_persona.png)

### Registro de estudiantes

![Registro](screenshots/registro_estudiante.png)

### Detalle de registros

![Detalle](screenshots/detalle_registro.png)

---

## Autor

Proyecto desarrollado por **Johan Moreno** como parte de su formación en **Desarrollo de Software**.
