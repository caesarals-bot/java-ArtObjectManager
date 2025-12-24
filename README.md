# 🎨 ArtObjectManager - Sistema de Gestión de Arte

**Instituto:** IACC  
**Asignatura:** Programación Orientada a Objetos II (POO2)  
**Estudiante:** Cesar londoño  
**Semana:** Proyecto Final  

---

## 📖 Descripción del Proyecto

**ArtObjectManager** es una aplicación de escritorio desarrollada en Java que permite la gestión integral (CRUD) de una colección de obras de arte. El sistema implementa una arquitectura **MVC (Modelo-Vista-Controlador)** estricta, asegurando la separación de responsabilidades y un código mantenible.

La persistencia de datos se maneja a través de una base de datos **MySQL** containerizada en Docker, conectada mediante JDBC.

---

## 🚀 Características Principales

*   **Arquitectura MVC:** Separación clara entre la interfaz (Swing), la lógica de control y el acceso a datos.
*   **Patrón DAO:** Implementación de `ArtObjectDAO` para encapsular todas las consultas SQL.
*   **Conexión Robusta:** Uso del patrón **Singleton** en `DatabaseConnector` para una gestión eficiente de recursos.
*   **Interfaz Gráfica (GUI):** Desarrollada con Java Swing (`JFrame`, `JTable`), ofreciendo una experiencia de usuario intuitiva.
*   **Base de Datos Dockerizada:** Entorno de base de datos reproducible y aislado.

---

## 🛠️ Tecnologías Utilizadas

*   **Lenguaje:** Java (JDK 17+)
*   **Base de Datos:** MySQL 8.0 (Docker)
*   **Gestión de Dependencias:** Maven
*   **Interfaz:** Java Swing
*   **Driver:** MySQL Connector/J 8.3.0

---

## 📂 Estructura del Proyecto

```text
src/cl/iacc/artmanager/
├── model/          # Lógica de Negocio y Datos
│   ├── ArtObject.java       # POJO (Entidad)
│   └── ArtObjectDAO.java    # Acceso a Datos (CRUD)
├── view/           # Interfaz de Usuario
│   └── MainFrame.java       # Ventana Principal
├── controller/     # Coordinación
│   └── ArtController.java   # Lógica de Eventos
├── utils/          # Utilidades
│   └── DatabaseConnector.java # Conexión JDBC (Singleton)
└── Main.java       # Punto de Entrada
```

---

## ⚙️ Instrucciones de Instalación y Ejecución

### 1. Prerrequisitos
*   Java JDK 17 o superior.
*   Docker y Docker Compose instalados.
*   IDE compatible con Maven (IntelliJ IDEA, Eclipse).

### 2. Configuración de Base de Datos
El proyecto utiliza un contenedor MySQL existente (`mysql_hr_system`). Para inicializar la base de datos de arte:

1.  Asegúrate de que el contenedor esté corriendo:
    ```bash
    docker start mysql_hr_system
    ```
2.  Carga el esquema de base de datos:
    ```powershell
    # En PowerShell (Windows)
    cd D:\java\ArtObjectManager
    Get-Content resources\database.sql | docker exec -i mysql_hr_system mysql -u root -proot_password
    ```

### 3. Ejecución de la Aplicación
1.  Abre el proyecto en tu IDE.
2.  Permite que Maven descargue las dependencias (`pom.xml`).
3.  Ejecuta la clase principal: `cl.iacc.artmanager.Main`.

---

## 🧪 Pruebas Realizadas

*   **Conexión:** Verificación de conectividad con MySQL en puerto 3306.
*   **CRUD:**
    *   ✅ **Create:** Inserción de nuevas obras.
    *   ✅ **Read:** Visualización en `JTable`.
    *   ✅ **Update:** Edición de registros existentes.
    *   ✅ **Delete:** Eliminación de obras por ID.

---

## 📝 Licencia
Este proyecto es de carácter educativo para la asignatura de POO2 en IACC.
