# 🎬 Películas y Directores - API REST con Spring Boot

Un servicio web modular desarrollado en Java utilizando **Spring Tool Suite (STS)** que simula un catálogo cinematográfico interactivo. 
El proyecto implementa la arquitectura de controladores de Spring para exponer rutas web dinámicas encargadas de consultar, 
filtrar e indexar estructuras de datos en memoria mediante variables de entorno en la URL.

## 🎯 Objetivos de la Actividad
* **Implementar Controladores REST:** 
* **Dominar el Mapeo de Rutas:** 
* **Capturar Parámetros Dinámicos:** 
* **Gestionar Estructuras de Datos:** 
---

## 🛠️ Arquitectura y Estructura del Proyecto

Para asegurar que el framework de Spring Boot escanee de forma automática los componentes del software (*Component Scanning*), 
la estructura de paquetes se diseñó respetando el posicionamiento jerárquico a partir del paquete base:

```text
PeliculasYDirectores/
└── src/main/java/
    ├── com.amancay/
    │   └── PeliculasYDirectoresApplication.java   # Clase principal (Configuración de Spring Boot)
    └── com.amancay.controladores/
        └── ControladorPeliculas.java              # Controlador REST de la aplicación
