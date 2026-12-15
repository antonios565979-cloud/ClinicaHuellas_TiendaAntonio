# Clínica Huellas

Aplicación de escritorio desarrollada en **JavaFX** y **Maven** para la gestión en memoria de mascotas, dueños y visitas clínicas de **Clínica Huellas**. Los datos de ejemplo se cargan al iniciar la aplicación y los cambios realizados durante la sesión permanecen en memoria hasta cerrar el programa.

## Tecnologías y arquitectura

- **Lenguaje y UI:** Java, JavaFX (`javafx-controls`, `javafx-fxml`) y FXML.
- **Gestión de dependencias y compilación:** Maven (`pom.xml` con `maven-compiler-plugin` y `javafx-maven-plugin`).
- **Organización del código:**
    - `src/main/java/org/example/clinicahuellas/`: clase de arranque (`Main`) y configuración del módulo (`module-info.java`).
    - `src/main/java/org/example/clinicahuellas/model/`: clases de dominio (`Mascota` y `Visita`).
    - `src/main/java/org/example/clinicahuellas/data/`: repositorio en memoria (`ClinicaRepository`) con carga inicial de datos de ejemplo.
    - `src/main/java/org/example/clinicahuellas/controller/`: controladores de las vistas (`PrincipalController`, `AltaMascotaController`, `FichaMascotaController`).
    - `src/main/resources/org/example/clinicahuellas/`: vistas FXML (`principal.fxml`, `alta.fxml`, `ficha.fxml`) y recursos gráficos (`logo.png`).

## Cómo ejecutar el proyecto

### Desde consola con Maven

```bash
git clone https://github.com/antonios565979-cloud/ClinicaHuellas.git
cd ClinicaHuellas_TiendaAntonio
mvn clean javafx:run