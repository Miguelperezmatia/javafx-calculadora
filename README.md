# 🧮 Calculadora JavaFX – Multidioma y con temas

Aplicación de escritorio hecha con **JavaFX** que realiza operaciones básicas, con interfaz en **español e inglés** y **tres temas visuales** que se pueden cambiar en tiempo real.

![Captura de la aplicación](img/captura.png)

## ✨ Funcionalidades

- **Operaciones**: sumar, restar, multiplicar y dividir.
- **Internacionalización (i18n)**: todos los textos salen de archivos `.properties` y la app se muestra en el idioma del sistema (español o inglés).
- **Temas en tiempo real** con [AtlantaFX](https://github.com/mkpaz/atlantafx): Cupertino Light, Cupertino Dark y Dracula.
- **Validación de datos**: el botón *Calcular* solo se activa cuando los dos números son válidos y hay una operación elegida.
- **Control de errores**: avisa en lugar de fallar al dividir entre cero.

## 🏗️ Estructura

```
src/main/
├── java/com/miguelpm/altum/
│   ├── MainApplication.java   # Arranque, tema inicial e idioma
│   ├── MainController.java    # Lógica de la interfaz (patrón MVC)
│   └── Option.java            # Modelo clave/valor para los desplegables
└── resources/
    ├── com/miguelpm/altum/main-view.fxml   # Vista en FXML
    └── i18n/messages_*.properties          # Textos en español e inglés
```

La interfaz está definida en **FXML** y separada de la lógica (**controlador**), siguiendo el patrón MVC de JavaFX.

## 🛠️ Tecnologías

Java 25 · JavaFX 25 · FXML · AtlantaFX · Maven

## ▶️ Cómo ejecutarlo

Necesitas **JDK 25** o superior.

```bash
# Windows
mvnw.cmd javafx:run

# Linux / macOS
./mvnw javafx:run
```

---

Proyecto realizado en el módulo de **Desarrollo de Interfaces** del ciclo de **Desarrollo de Aplicaciones Multiplataforma (DAM)**.
