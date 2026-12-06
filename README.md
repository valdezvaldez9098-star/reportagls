# ReportaGLS

Aplicación móvil nativa (Android) para que los habitantes de Gabriel Leyva Solano, Guasave,
Sinaloa, reporten fallas de servicios públicos (baches, alumbrado, agua, basura) con foto,
categoría y ubicación GPS, y les den seguimiento hasta su resolución.

Proyecto integrador — IS26 Desarrollo Móvil Nativo.
Autor: José Aldair García Valdez.

## Ficha técnica

|Elemento|Detalle|
|-|-|
|IDE|Android Studio Quail 3 \| 2026.1.3|
|Lenguaje|Kotlin 2.2.10|
|Paquete|`com.gls.reportagls`|
|SDK mínimo (minSdk)|24 (Android 7.0)|
|SDK objetivo (targetSdk)|37|
|SDK compilación (compileSdk)|37|
|Gestor de dependencias|Gradle (Kotlin DSL) 9.6.0|
|Sistema de UI|Jetpack Compose + Material 3|
|Arquitectura|MVVM con separación por capas (ui / domain / data / di)|
|Control de versiones|Git + GitHub|

## Dependencias principales

* AndroidX Core KTX, Lifecycle y Activity Compose
* Jetpack Compose (BOM) + Material 3
* Lifecycle ViewModel Compose (`StateFlow`)
* Cámara por intent del sistema (`TakePicturePreview`)
* Ubicación del sistema (`LocationManager`)
* Persistencia local en JSON + almacenamiento interno de fotografías
* Coroutines / Flow (estado reactivo)
* Retrofit 2 + OkHttp 4 + Gson (capa de conectividad REST, con backend simulado)
* WorkManager (sincronización periódica cada 15 minutos, restricciones de red/batería y monitoreo de `WorkInfo` en Compose)

> Servicios externos que requieren credenciales y no forman parte de esta
> entrega local: Firebase (Auth, Firestore, Storage, FCM), Google Maps Compose,
> CameraX y Room para persistencia avanzada.

## Estructura del proyecto

```
app/src/main/java/com/gls/reportagls/
├── MainActivity.kt
├── ReportaGlsApplication.kt   # Application + contenedor de dependencias
├── ui/                        # Pantallas Compose, organizadas por feature
│   ├── login/                 # Registro e inicio de sesión
│   ├── home/                  # Mapa esquemático + lista de reportes cercanos
│   ├── report/                # Formulario para crear un nuevo reporte
│   ├── detail/                # Detalle y estatus de un reporte
│   ├── myreports/             # Historial personal filtrable por estatus
│   ├── admin/                 # Cambio de estatus (rol administrador)
│   ├── common/ theme/         # Componentes reutilizables y tema Material 3
│   └── ReportaGlsApp.kt       # Navegación y Scaffold principal
├── domain/                    # Modelos de dominio (Report, User, LatLng)
├── data/                      # Repositorios y acceso a datos
│   ├── local/                 # Persistencia local (JSON / SharedPreferences)
│   ├── remote/                # DTO, contrato Retrofit, backend simulado e interceptor
│   ├── SyncManager.kt         # Sincronización local ↔ API REST
│   ├── SyncMerge.kt           # Regla pura de reconciliación local/remoto
│   └── SyncWorker.kt          # Tarea periódica de WorkManager
├── viewmodel/                 # Estado único de la app (StateFlow)
├── util/                      # Geo, fotos, ubicación y estado de red
└── di/                        # Contenedor de dependencias
```

Esta separación mantiene la UI, la lógica de negocio y el acceso a datos independientes
entre sí, siguiendo el criterio de separación de responsabilidades visto en clase.

## Cómo ejecutar el proyecto

1. Clonar el repositorio: `git clone https://github.com/valdezvaldez9098-star/reportagls.git`
2. Abrir la carpeta en Android Studio.
3. Dejar que Gradle sincronice las dependencias.
4. Ejecutar en un emulador o dispositivo con Android 7.0 o superior.

Cuentas de demostración:

* Ciudadano: `ciudadano` / `1234`
* Administrador: `admin` / `admin123`

## Versión final (1.0.0)

APK release instalable generada con `gradlew :app:assembleRelease`:

* `app/build/outputs/apk/release/app-release.apk`
* Copia de entrega: `dist/ReportaGLS-v1.0.0-final.apk`
* `versionCode`: 2 · `versionName`: 1.0.0 · `minSdk` 24 · `targetSdk` 37
* SHA-256: `5619E99BCAFB041D4E1C639744985F65E3B86EAA0DBFFB72965F704C44856BC4`
* Tamaño: 9.26 MB

> La APK está firmada con la clave de depuración para instalación directa
> (no está preparada para publicarse en Google Play). La optimización R8 se
> desactiva en release para no alterar Retrofit/Gson.

## Estado del proyecto

Primer avance (MVP funcional, Actividad 11.1): autenticación local con roles,
creación y consulta de reportes, mapa esquemático y lista con filtros por
categoría y radio, detalle con estatus, historial "Mis reportes" y panel de
administración. La persistencia es local y funciona sin conexión.

Segundo avance (Actividad 13.1, dos semanas posteriores): se añadió la capa de
**conectividad** con Retrofit + OkHttp + Gson y un backend simulado mediante un
interceptor; `SyncManager` sincroniza la persistencia local con la API, mantiene
una cola de reportes pendientes y permite probar el modo sin conexión desde la
pantalla de inicio. El detalle muestra el estado de sincronización de cada reporte.

Versión final local (1.0.0): la app queda funcional de extremo a extremo con
autenticación, reportes, persistencia, filtros, mapa esquemático, panel admin,
conectividad REST simulada, sincronización manual y **sincronización periódica
con WorkManager**. La suite unitaria cubre geolocalización, filtros, mapeo DTO y
reconciliación local/remoto (12 pruebas, 0 fallos).

Quedan como trabajo futuro los servicios que dependen de credenciales externas:
Firebase Auth/Firestore/Storage, FCM, Google Maps real, CameraX, Room y pruebas
de UI instrumentadas.

## Documentación de entrega

* `documentacion/Actividad_13_1_Revision_de_Avance_Garcia_Valdez_Jose_Aldair.md` y `.pdf`
* `documentacion/Actividad_15_1_Presentacion_y_Guion_Demostracion_Garcia_Valdez_Jose_Aldair.md` y `.pdf`
* `dist/ReportaGLS-v1.0.0-final.apk` (artefacto local, ignorado por Git)

