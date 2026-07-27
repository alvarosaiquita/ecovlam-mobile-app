# EcoVLAM — Aplicación Móvil de Gestión de Reciclaje y Puntos Verdes

![Kotlin](https://img.shields.io/badge/Kotlin-1.7-7F52FF?logo=kotlin&logoColor=white)
![Android](https://img.shields.io/badge/Android-SDK_32-3DDC84?logo=android&logoColor=white)
![Firebase](https://img.shields.io/badge/Firebase-Auth_%7C_Firestore-FFCA28?logo=firebase&logoColor=black)
![Google Maps](https://img.shields.io/badge/Google_Maps-API-4285F4?logo=googlemaps&logoColor=white)
![License: CC BY-NC 4.0](https://img.shields.io/badge/License-CC_BY--NC_4.0-lightgrey.svg)

<div align="center">
  <img src="design/screens/INDEX%20-%20APP.png" alt="Pantalla de Inicio" width="30%">
  <img src="design/screens/HOME%20RECICLADOR.png" alt="Home Reciclador" width="30%">
  <img src="design/screens/MAPA%20-%20PUNTO%20VERDE.png" alt="Mapa Puntos Verdes" width="30%">
</div>

> **Proyecto de Sistemas de Información** — Aplicación móvil nativa Android desarrollada en Kotlin para la gestión integral de reciclaje urbano, sistema de puntos de recompensa y geolocalización de Puntos Verdes.

---

## Descripción del Proyecto

**EcoVLAM** es una aplicación móvil Android nativa diseñada para promover y gestionar el reciclaje urbano mediante un sistema de gamificación basado en puntos. La plataforma conecta a **recicladores** (ciudadanos) con **encargados** de puntos de recolección, permitiendo el seguimiento de materiales reciclados, la acumulación de puntos y el canje por recompensas.

### Funcionalidades implementadas

| Módulo | Activities / Fragments | Descripción |
|--------|----------------------|-------------|
| **Autenticación** | `Login`, `Registro`, `RegistroCorreo`, `RegistroGoogle`, `OlvidoClave`, `SplashScreen` | Login con email/contraseña y Google Sign-In vía Firebase Auth. Recuperación de contraseña. |
| **Perfil Reciclador** | `Principal`, `PrincipalFragment`, `PerfilFragment`, `PerfilFragmento` | Dashboard principal del reciclador con visualización de perfil y datos personales. |
| **Gestión de Puntos** | `OtorgarPuntos`, `MovimientosFragment`, `Movimiento` | El encargado otorga puntos al reciclador. Historial de movimientos de puntos. |
| **Recompensas y Canjes** | `CanjeRecompensaReciclador`, `CanjeEmprendedor`, `Comprobante_recompensa`, `Recompensa` | Catálogo de recompensas, proceso de canje y generación de comprobantes. |
| **Mapa de Puntos Verdes** | `Mapa`, `MapaFragment`, `PuntoVerde` | Geolocalización de puntos de reciclaje en Google Maps con marcadores interactivos. |
| **Panel Encargado** | `PrincipalEnc`, `FragmentoPrincipalEnc`, `FragmentoPerfilEnc`, `FragmentoMovimientosEnc` | Dashboard del encargado de punto verde con gestión de recicladores y movimientos. |

### Modelos de datos

- `Reciclador` — Datos del usuario reciclador
- `Reciclaje` — Registro de material reciclado
- `Movimiento` — Transacción de puntos
- `Canje` — Operación de canje de recompensa
- `Recompensa` — Catálogo de premios disponibles
- `PuntoVerde` — Ubicación georreferenciada de punto de reciclaje
- `Total` — Acumulado de puntos del reciclador

---

## Estructura del Repositorio

```
ecovlam-mobile-app/
├── README.md
├── .gitignore
├── build.gradle                       # Configuración raíz Gradle
├── settings.gradle
├── gradle.properties
├── gradlew / gradlew.bat
├── gradle/                            # Gradle Wrapper
├── app/
│   ├── build.gradle                   # Dependencias del módulo app
│   ├── google-services.json           # Configuración Firebase
│   ├── proguard-rules.pro
│   └── src/
│       └── main/
│           ├── AndroidManifest.xml     # 15 activities declaradas
│           ├── java/com/ecovlan/       # 46 clases Kotlin
│           └── res/                    # Layouts, drawables, values, menús
├── docs/
│   └── SI-2022_PROYECTO-DE-CAMPO.pdf  # Documentación completa del proyecto
├── design/
│   └── screens/                       # 16 capturas de pantallas UI de alta fidelidad
└── assets/
    └── logo/                          # Logos de la aplicación
```

---

## Stack Tecnológico

| Categoría | Tecnología | Versión |
|-----------|-----------|---------|
| Lenguaje | Kotlin | 1.7.10 |
| Plataforma | Android | SDK 32 (API 32) / Min SDK 22 |
| Build System | Gradle | 7.3.1 |
| Autenticación | Firebase Auth | BOM 31.1.0 |
| Base de datos | Firebase Cloud Firestore | KTX |
| Mapas | Google Maps SDK | 18.0.2 |
| Login Social | Google Sign-In (Play Services Auth) | 20.4.0 |
| UI Components | Material Design | 1.7.0 |
| Listas | RecyclerView | 1.2.1 |
| Red | Volley | 1.2.1 |
| Navegación | Fragment KTX | 1.5.4 |
| View Binding | Habilitado en `build.gradle` | — |
| Testing | JUnit 4 + Espresso | 4.13.2 / 3.4.0 |

---

## Instalación y Ejecución Local

### Prerrequisitos

- **Android Studio** Flamingo (2022.2.1) o superior
- **JDK 8** o superior
- **Android SDK 32** instalado
- Cuenta de Firebase con proyecto configurado

### Pasos

1. Clonar el repositorio:
   ```bash
   git clone https://github.com/tu-usuario/ecovlam-mobile-app.git
   cd ecovlam-mobile-app
   ```

2. Abrir el proyecto en **Android Studio** (`File > Open > seleccionar directorio raíz`)

3. Configurar Firebase:
   - Crear un proyecto en [Firebase Console](https://console.firebase.google.com/)
   - Habilitar **Authentication** (Email/Password + Google Sign-In)
   - Habilitar **Cloud Firestore**
   - Descargar `google-services.json` y reemplazar el existente en `app/`

4. Configurar Google Maps API Key:
   - Obtener una API key en [Google Cloud Console](https://console.cloud.google.com/)
   - Agregar en `local.properties`:
     ```
     MAPS_API_KEY=tu_api_key_aquí
     ```
   - Actualizar `AndroidManifest.xml` reemplazando `YOUR_API_KEY` por `${MAPS_API_KEY}`

5. Sincronizar Gradle y ejecutar:
   ```
   Build > Make Project
   Run > Run 'app'
   ```

---

## Contexto Académico

- **Institución:** Universidad Nacional de Jujuy — Facultad de Ingeniería
- **Carrera:** Ingeniería en Informática
- **Materia:** Sistemas de Información (4to Año)
- **Tipo:** Trabajo de Campo
- **Año:** 2022

---

## Licencia

Este proyecto está bajo la Licencia **Creative Commons Attribution-NonCommercial 4.0 International (CC BY-NC 4.0)**. 

> **Nota:** Proyecto académico desarrollado como trabajo de campo de la materia Sistemas de Información.
