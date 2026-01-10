# RickAndMortyApp 🛸

Aplicación Android desarrollada en **Kotlin** utilizando **Jetpack Compose**, arquitectura modular y principios de **Clean Architecture**.  
Consume la API pública de *Rick and Morty* para mostrar personajes y su detalle, aplicando buenas prácticas modernas de desarrollo Android.

---

## 📱 Características

- UI 100% declarativa con **Jetpack Compose**
- Arquitectura modular y escalable
- Navegación con **Navigation Compose**
- Inyección de dependencias con **Hilt**
- Consumo de API REST con **Retrofit + OkHttp**
- Manejo de estados con **Kotlin Coroutines**
- Diseño reusable mediante **Design System**
- Soporte para múltiples entornos (`dev`, `qa`, `prod`)
- Debug de red con **Chucker**
- Animaciones con **Lottie**
- Carga de imágenes con **Coil**

---

## 🌿 Estrategia de ramas (Branch Strategy)

El desarrollo del proyecto siguió una **estrategia basada en ramas por feature**, permitiendo un flujo de trabajo ordenado, escalable y alineado a proyectos reales de equipo.

### Ramas de desarrollo

- **`feature/character`**  
  Implementación del **módulo Character List**, incluyendo:
  - Listado de personajes
  - Consumo de API
  - UI en Jetpack Compose

- **`feature/character_detail`**  
  Implementación del **módulo Character Detail**, incluyendo:
  - Navegación desde el listado
  - Visualización del detalle del personaje

- **`feature/config_application`**  
  Configuración base de la aplicación, incluyendo:
  - **Design System**
  - **Networking**
  - Inyección de dependencias
  - Configuración global del proyecto

### Rama principal

- **`main`**  
  Contiene el **flujo completo e integrado** de la aplicación, con código estable y listo para ejecución.

📌 Beneficios de esta estrategia:
- Desarrollo en paralelo
- Integración controlada de features
- Código más mantenible
- Escalabilidad del proyecto

---

## 🧰 Tech Stack

### Lenguaje & Build
- **Kotlin 2.0.21**
- **Gradle (Kotlin DSL)**
- **Android Gradle Plugin 8.13.2**
- **Java 11**
- **Version Catalog (libs.versions.toml)**

---

### UI
- **Jetpack Compose**
- **Compose BOM 2024.05.00**
- **Material 3**
- **Compose Navigation**
- **Compose Tooling & Preview**

---

### Arquitectura
- **Clean Architecture**
- **Modularización por capas**
- Separación clara de responsabilidades:
  - Presentation
  - Domain
  - Infrastructure (Data)

---

### Inyección de dependencias
- **Hilt (Dagger) 2.49**
- **Hilt Navigation Compose**

---

### Networking
- **Retrofit 2.9.0**
- **OkHttp 4.9.1**
- **Gson Converter**
- **Logging Interceptor**
- **Chucker (solo en debug)**

---

### Concurrencia
- **Kotlin Coroutines 1.7.1**

---

### Imágenes & Animaciones
- **Coil Compose**
- **Lottie Compose**

---
## 🎥 Demo de la aplicación

https://github.com/luisrojash/RickAndMortApp/blob/main/videos/SVID_20260110_050336_1.mp4

https://github.com/luisrojash/RickAndMortApp/blob/main/videos/SVID_20260110_050437_1.mp4

## 📦 Descargar APK

[⬇️ Descargar RickAndMortyApp APK](https://github.com/luisrojash/RickAndMortApp/blob/main/videos/app-dev-debug.apk)


## 🧱 Estructura del proyecto

### Core Modules || Feature Modules
```text
:core
 ├── common          -> utilidades compartidas (coroutines, dispatchers)
 ├── designsystem    -> componentes UI reutilizables (Compose + Lottie)
 ├── networking      -> configuración Retrofit / OkHttp
 ├── navigation      -> navegación centralizada con Compose
 └── domain          -> contratos y lógica base

:features
 ├── character
 │   ├── domain
 │   ├── infrastructure
 │   └── presentation
 │
 └── characterdetail
     ├── domain
     ├── infrastructure
     └── presentation

