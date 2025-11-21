<div align="center">
  <h1>🛡️ SpamVision Android</h1>
  <p>Aplicación móvil inteligente para detección de SMS spam usando IA</p>
  
  ![Kotlin](https://img.shields.io/badge/Kotlin-1.9.0-purple?logo=kotlin)
  ![Jetpack Compose](https://img.shields.io/badge/Jetpack%20Compose-1.5.0-green?logo=jetpackcompose)
  ![Android](https://img.shields.io/badge/Android-7.0%2B-blue?logo=android)
  ![License](https://img.shields.io/badge/License-MIT-yellow)
</div>

---

## 📖 Descripción

**SpamVision** es una aplicación móvil Android moderna que protege a los usuarios de mensajes SMS fraudulentos mediante un sistema híbrido de inteligencia artificial. Combina análisis en tiempo real con un modelo de lenguaje natural (BETO) fine-tuned específicamente para detectar spam en español.

### ✨ Características Principales

- 🧠 **Detección Inteligente**: Análisis híbrido con AFD (Autómata Finito Determinista) + Modelo BETO
- 🎨 **Interfaz Moderna**: Diseño Material 3 con Jetpack Compose y animaciones fluidas
- 📊 **Análisis Detallado**: Visualización de probabilidades y confianza del modelo
- ⚡ **Respuesta Instantánea**: Resultados en menos de 2 segundos
- 🔒 **Seguro y Privado**: Procesamiento en servidor sin almacenar datos personales
- 🌐 **API REST**: Conexión con backend FastAPI optimizado

### 🎯 Problema que Resuelve

Los mensajes SMS fraudulentos están en aumento, engañando a usuarios con ofertas falsas, premios inexistentes y phishing bancario. SpamVision proporciona una capa de protección inmediata, permitiendo a los usuarios verificar mensajes sospechosos antes de tomar acción.

---

## 🛠️ Tech Stack

### **Frontend**
- **Lenguaje**: Kotlin 1.9.0
- **UI Framework**: Jetpack Compose
- **Arquitectura**: MVVM (Model-View-ViewModel)
- **Networking**: Retrofit 2 + OkHttp
- **Serialización**: Gson
- **Async**: Kotlin Coroutines

### **Diseño**
- Material Design 3
- Animaciones con Compose Animation API
- Gradientes personalizados
- Componentes reutilizables

---

## 📸 Screenshots

| Pantalla Principal | Análisis Seguro | Spam Detectado |
|:------------------:|:---------------:|:--------------:|
| ![Main](docs/screenshots/main.png) | ![Safe](docs/screenshots/safe.png) | ![Spam](docs/screenshots/spam.png) |

---

## 🚀 Instalación y Configuración

### Prerrequisitos

- **Android Studio**: Arctic Fox o superior
- **JDK**: 11 o superior
- **Android SDK**: API Level 24 (Android 7.0) o superior
- **Backend API**: [spamvision-api](https://github.com/tu-usuario/spamvision-api) ejecutándose

### Pasos de Instalación

1. **Clonar el repositorio**
