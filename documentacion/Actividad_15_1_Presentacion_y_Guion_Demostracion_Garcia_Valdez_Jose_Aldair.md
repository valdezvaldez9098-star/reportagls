# ReportaGLS — Presentación ejecutiva y guion de demostración

## Actividad 15.1 · Demostración del Proyecto Integrador

**Alumno:** José Aldair García Valdez  
**Materia:** IS26 Desarrollo Móvil Nativo  
**Grupo:** 4-01  
**Profesor:** Dr. Gibrán Uriel Coronel  
**Proyecto:** ReportaGLS — reportes ciudadanos de Guasave, Sinaloa  
**Fecha:** 06/12/2026  
**Modalidad de entrega:** no presencial (video + presentación + APK + repositorio)

<div class="pagebreak"></div>

## Nota sobre la modalidad no presencial

Esta entrega sustituye la demostración presencial en el salón por un **video de demostración funcional** grabado sobre un dispositivo físico Android, acompañado de esta presentación ejecutiva, la APK release instalable y el enlace al repositorio oficial.

El video cumple las mismas funciones que la exposición en vivo:

1. Ejecuta la aplicación real, no mockups ni capturas.
2. Recorre todos los módulos: autenticación, reportes, filtros, mapa, detalle, panel administrador y sincronización.
3. Demuestra persistencia, corrutinas, manejo de estados y tareas en segundo plano con WorkManager.
4. Argumenta arquitectura, pruebas, errores y publicación.
5. Cierra con el enlace al repositorio y la ubicación de los artefactos.

<div class="pagebreak"></div>

# 1. Resumen del proyecto

**ReportaGLS** es una aplicación Android nativa para que la ciudadanía de Gabriel Leyva Solano, Guasave, Sinaloa, registre y dé seguimiento a reportes urbanos: baches, alumbrado, basura, fugas de agua, inseguridad y otros.

## Módulos principales

| Módulo | Función |
|---|---|
| Autenticación local | Registro e inicio de sesión con dos roles: ciudadano y administrador. |
| Inicio ciudadano | Lista y mapa esquemático de reportes cercanos, filtros por categoría y radio. |
| Nuevo reporte | Categoría, descripción, fotografía opcional, ubicación y dirección. |
| Detalle | Estado, fecha, autor, distancia, evidencia y sincronización. |
| Panel administrador | Cambio de estatus de los reportes y filtros por estado. |
| Sincronización | API REST simulada con Retrofit/OkHttp/Gson, cola local de pendientes y modo sin conexión. |
| Segundo plano | WorkManager programa una sincronización periódica cada 15 minutos con restricciones de red y batería. |

**Credenciales de demostración**

| Rol | Usuario | Contraseña |
|---|---|---|
| Ciudadano | `ciudadano` | `1234` |
| Administrador | `admin` | `admin123` |

<div class="pagebreak"></div>

# 2. Guion de la demostración funcional (video)

Duración objetivo: **8 a 10 minutos**. Grabar en vertical, 1080p, con micrófono y notificaciones silenciadas.

## 2.1 Apertura (0:00–0:40)

- Presentarse: nombre, materia, proyecto ReportaGLS.
- Explicar el problema: los reportes urbanos se pierden en mensajes y grupos; no hay seguimiento ni estatus claro.
- Indicar que se usará la **APK release 1.0.0** instalada en un dispositivo Android físico.

## 2.2 Inicio de sesión y módulo ciudadano (0:40–1:30)

1. Abrir ReportaGLS.
2. Iniciar sesión con `ciudadano` / `1234`.
3. Mostrar la pantalla de inicio: mapa esquemático, lista de reportes, filtros por categoría y control de radio.
4. Mover el radio y cambiar una categoría para demostrar el filtrado reactivo.

## 2.3 Crear un reporte (1:30–3:00)

1. Presionar el botón de nuevo reporte.
2. Elegir categoría, por ejemplo **Bache**.
3. Escribir una descripción breve.
4. Mostrar la ubicación detectada y la dirección.
5. Tomar o adjuntar una fotografía (si el dispositivo lo permite; si no, continuar sin foto).
6. Guardar.
7. Señalar que el reporte aparece de inmediato y queda como **pendiente de sincronizar** hasta que se envíe a la API.

## 2.4 Detalle, filtros y mapa (3:00–4:00)

1. Abrir el reporte recién creado.
2. Mostrar estado, fecha, autor, coordenadas y distancia.
3. Regresar al inicio y demostrar el filtro por categoría y por radio.
4. Mostrar el mapa esquemático con los puntos de los reportes.

## 2.5 Conectividad y sincronización (4:00–5:30)

1. Presionar **Sincronizar** y mostrar el mensaje de resultado.
2. Activar **Simular sin conexión**.
3. Crear otro reporte: debe quedar pendiente y la tarjeta debe indicar “Sin conexión”.
4. Presionar **Simular en línea** y luego **Sincronizar**.
5. Mostrar que la cola de pendientes se vacía y el mensaje confirma los reportes enviados y recibidos.

## 2.6 Tarea en segundo plano con WorkManager (5:30–6:30)

1. En la tarjeta de sincronización, mostrar el estado del **worker periódico**.
2. Presionar **Worker ahora**.
3. Observar la transición de estado: `EN COLA` → `EN EJECUCIÓN` → `COMPLETADA` (puede pasar rápido a `COMPLETADA`).
4. Explicar que la tarea periódica se registra cada 15 minutos, es única, requiere red y batería no baja, y sobrevive al cierre de la app.
5. Opcional técnico: mostrar en Android Studio la clase `SyncWorker` y la programación en `ReportaGlsApplication`.

## 2.7 Panel administrador (6:30–7:15)

1. Cerrar sesión.
2. Entrar como `admin` / `admin123`.
3. Abrir un reporte y cambiar su estatus, por ejemplo de **Recibido** a **En proceso**.
4. Cerrar sesión, entrar como ciudadano y mostrar el nuevo estatus reflejado.

## 2.8 Arquitectura, pruebas y publicación (7:15–9:30)

- Mostrar brevemente el árbol de paquetes en Android Studio.
- Explicar MVVM, StateFlow, repositorio, inyección de dependencias manual y separación de capas.
- Mostrar la suite de pruebas y el comando `gradlew :app:testDebugUnitTest`: **12 pruebas, 0 fallos**.
- Mostrar la APK release, su versión `1.0.0`, su SHA-256 y el certificado de firma.
- Aclarar que la firma actual es de depuración para entrega académica y que el paso a producción sería un keystore propio.

## 2.9 Cierre (9:30–10:00)

- Repositorio: `https://github.com/valdezvaldez9098-star/reportagls`
- Recordar que la app no requiere credenciales externas ni claves de API.
- Cerrar con aprendizajes y trabajo futuro: Room, API real, Firebase, CameraX y pruebas de UI.

<div class="pagebreak"></div>

# 3. Arquitectura y código

## 3.1 Patrón MVVM con flujo unidireccional

```text
┌────────────────────────────────────────────────────────────┐
│                         UI (Compose)                       │
│  LoginScreen · HomeScreen · ReportFormScreen · Detail      │
│  AdminScreen · ProfileScreen                               │
└──────────────────────────┬─────────────────────────────────┘
                           │ eventos del usuario
                           ▼
┌────────────────────────────────────────────────────────────┐
│              ReportaGlsViewModel (MVVM + UDF)              │
│  UiState inmutable · MutableStateFlow privado              │
│  StateFlow público · corrutinas con viewModelScope         │
└──────────────────────────┬─────────────────────────────────┘
                           │
         ┌─────────────────┼──────────────────┐
         ▼                 ▼                  ▼
┌────────────────┐ ┌────────────────┐ ┌─────────────────────┐
│  Repositorios  │ │  SyncManager   │ │  WorkManager        │
│  Report/User   │ │  merge + cola  │ │  SyncWorker         │
└───────┬────────┘ └───────┬────────┘ └──────────┬──────────┘
        │                  │                     │
        ▼                  ▼                     ▼
┌────────────────┐ ┌────────────────┐ ┌─────────────────────┐
│ Persistencia   │ │ API REST       │ │ Trabajo periódico   │
│ JSON local     │ │ Retrofit/OkHttp│ │ 15 min · red+batería│
└────────────────┘ └────────────────┘ └─────────────────────┘
```

## 3.2 Organización por capas

| Paquete | Responsabilidad |
|---|---|
| `domain` | Modelos inmutables: `Report`, `User`, `LatLng`, enums de categoría y estatus. |
| `data` | Repositorios, almacenamiento JSON, `SyncManager`, `SyncMerge` y `SyncWorker`. |
| `data.remote` | DTO, contrato Retrofit, backend simulado e interceptor OkHttp. |
| `di` | `AppModule`: construye repositorios, Retrofit, backend y sincronización. |
| `viewmodel` | `UiState` y `ReportaGlsViewModel`; toda la lógica de presentación. |
| `ui` | Pantallas Compose, navegación y componentes reutilizables. |
| `util` | Geolocalización, red, fotos, formato y filtros puros. |
| `test` | Pruebas unitarias JUnit de reglas de negocio. |

## 3.3 Decisiones justificadas

- **MVVM + StateFlow** para una única fuente de verdad, supervivencia a cambios de configuración y UI reactiva.
- **Inyección de dependencias manual** con `AppModule`: suficiente para el tamaño del proyecto, sin introducir Hilt innecesariamente.
- **Repositorios** como frontera entre la UI y las fuentes de datos local/remota.
- **DTO separado del modelo de dominio** para no acoplar la app al contrato de red.
- **Interceptor OkHttp simulado** para demostrar la capa REST sin depender de credenciales externas.
- **Funciones puras** (`mergeReports`, `filterReports`, `distanceMeters`) para poder probarlas con JUnit sin Android.

<div class="pagebreak"></div>

# 4. Diseño de interfaz

- **Jetpack Compose + Material 3** con tema claro, tarjetas, tipografía consistente y componentes reutilizables.
- **Navegación simple** con rutas de Compose y paso de identificadores, no de objetos completos.
- **Jerarquía visual clara**: encabezado, tarjeta de estado de sincronización, filtros y contenido.
- **Mapa esquemático con Canvas**: dibuja los reportes y el usuario sin depender de Google Maps ni de una API key.
- **Tarjetas de reporte** con categoría, estado, distancia y fecha; puntos de color por categoría.
- **Formularios con validación** y mensajes de error claros.
- **Modo sin conexión visible** para que el usuario entienda por qué un reporte está pendiente.
- **Accesibilidad**: textos descriptivos, áreas táctiles amplias, contraste alto y soporte de fuente del sistema.

<div class="pagebreak"></div>

# 5. Flujos reactivos y manejo de estados

1. La pantalla observa `uiState` con `collectAsStateWithLifecycle()`.
2. El usuario emite eventos: iniciar sesión, crear reporte, cambiar filtro, sincronizar.
3. El ViewModel actualiza un `MutableStateFlow` privado con `copy(...)`.
4. Compose recompone solo las partes afectadas.
5. Las operaciones de disco y red se ejecutan en corrutinas con `Dispatchers.IO` y `viewModelScope`.
6. `WorkManager` observa y reporta el estado de las tareas en segundo plano mediante `WorkInfo`.

**Estados visibles de sincronización:** conectado, sincronizando, sin conexión, pendientes por enviar, estado del worker periódico y última ejecución manual.

<div class="pagebreak"></div>

# 6. Persistencia y tareas en segundo plano

## 6.1 Persistencia local

- Los reportes y la sesión se guardan en almacenamiento local de la app.
- La colección de reportes se serializa a JSON; cada reporte incluye la bandera `synced`.
- Al crear o cambiar el estatus de un reporte, se marca como **no sincronizado**.
- Al iniciar la app, se recuperan los reportes y la sesión.

**Ventaja:** cero dependencias externas y arranque rápido.  
**Limitación:** para grandes volúmenes o consultas complejas conviene migrar a Room.

## 6.2 Sincronización con la API

1. Se leen los reportes locales y los remotos.
2. `mergeReports` reconcilia por identificador:
   - reporte remoto nuevo → se agrega como sincronizado;
   - cambio de estatus remoto → gana el remoto;
   - reporte local pendiente → se envía a la API.
3. Se actualiza la persistencia local.
4. Se muestra el resultado al usuario.

## 6.3 WorkManager

- `SyncWorker` extiende `CoroutineWorker` y ejecuta la sincronización fuera del hilo principal.
- Se programa un `PeriodicWorkRequest` cada **15 minutos** (mínimo de Android).
- Restricciones: **red conectada** y **batería no baja**.
- Se usa `enqueueUniquePeriodicWork` con política `KEEP` para evitar duplicados.
- Si falla, devuelve `Result.retry()`; si funciona, `Result.success()`.
- La pantalla muestra el estado real del worker (`EN COLA`, `EN EJECUCIÓN`, `COMPLETADA`, etc.).
- También existe una ejecución manual única (“Worker ahora”) para demostrar el monitoreo.

<div class="pagebreak"></div>

# 7. Pruebas y resolución de errores

## 7.1 Suite unitaria

Comando:

```powershell
.\gradlew.bat :app:testDebugUnitTest
```

Resultado: **12 pruebas, 0 fallos**.

| Archivo | Pruebas | Qué valida |
|---|---:|---|
| `GeoTest` | 3 | Distancia Haversine y formato de distancia. |
| `ReportFilterTest` | 3 | Filtro por categoría, radio y orden por cercanía. |
| `ReportDtoTest` | 2 | Ida y vuelta DTO ↔ dominio y valores desconocidos. |
| `SyncMergeTest` | 3 | Reportes remotos nuevos, cambios de estatus y pendientes locales. |
| `ExampleUnitTest` | 1 | Prueba base de configuración de JUnit. |

## 7.2 Errores atendidos durante el desarrollo

| Error | Causa | Solución |
|---|---|---|
| Crash al abrir la app | Faltaba `ACCESS_NETWORK_STATE`; `isOnline()` lanzaba `SecurityException`. | Se declaró el permiso en el manifiesto y se protegió la llamada con `runCatching`. |
| Firma release no reconocida por `jarsigner` | Firma solo en esquema v2. | Se verificó con `apksigner`, que sí valida v2. |
| `lintVitalRelease` colgado | Problema del entorno con la tarea de lint. | Se compiló con `-x lintVitalRelease -x lintVitalAnalyzeRelease` y se validó la APK con `apksigner`. |
| R8 podía romper Retrofit/Gson | Reglas de ofuscación no configuradas. | Se desactivó la optimización en release para la entrega académica. |

**Aprendizaje:** los permisos de Android no son opcionales; una llamada a un servicio protegido debe declararse y además defenderse en código.

<div class="pagebreak"></div>

# 8. Publicación y artefactos

## 8.1 APK release

| Dato | Valor |
|---|---|
| Archivo | `ReportaGLS-v1.0.0-final.apk` |
| Paquete | `com.gls.reportagls` |
| `versionCode` | `2` |
| `versionName` | `1.0.0` |
| Tamaño | 9,262,039 bytes (9.26 MB) |
| SHA-256 | `5619E99BCAFB041D4E1C639744985F65E3B86EAA0DBFFB72965F704C44856BC4` |
| Firma | Certificado Android Debug (`CN=Android Debug`) |
| Verificación | `apksigner verify --print-certs` correcta |

## 8.2 Estrategia de firma

- La APK está firmada y es instalable en un dispositivo físico.
- Para la entrega académica se usa el certificado de depuración, que permite instalar y actualizar la app.
- **Limitación honesta:** no es una firma de producción ni sirve para publicar en Google Play.
- **Siguiente paso:** generar un keystore propio, guardarlo fuera del repositorio y firmar con `signingConfigs` y variables de entorno.

## 8.3 Variables de entorno y secretos

- El proyecto no contiene API keys, contraseñas de servicios ni tokens.
- El backend es local y simulado; no requiere credenciales externas.
- Si se integraran Firebase o Google Maps, las claves vivirían en `local.properties` o variables de entorno, nunca en Git.
- La contraseña local se almacena con hash SHA-256; para producción se debería usar un algoritmo con sal (por ejemplo, bcrypt/Argon2) y autenticación de servidor.

## 8.4 Documentación

- `README.md` con ficha técnica, arquitectura, credenciales, comandos y versión final.
- Reporte de avance de la Actividad 13.1 en Markdown y PDF.
- Esta presentación y guion de la Actividad 15.1.
- Historial de commits en GitHub.

<div class="pagebreak"></div>

# 9. Defensa técnica: preguntas probable

**1. ¿Por qué MVVM y no MVC?**  
Porque separa la lógica de presentación de la UI, permite probar reglas sin Android y evita que la pantalla conozca la fuente de datos.

**2. ¿Por qué StateFlow?**  
Porque es un flujo observable, seguro entre hilos, con estado inicial y una única fuente de verdad; sobrevive a cambios de configuración cuando vive en el ViewModel.

**3. ¿Por qué JSON y no Room?**  
Para el alcance del proyecto, JSON reduce dependencias y demuestra persistencia real. Room sería la evolución natural para consultas, migraciones y volúmenes mayores.

**4. ¿Por qué un backend simulado?**  
Porque la materia no exige credenciales de un servicio real y así se demuestra el contrato REST, la serialización, la cola offline y el manejo de errores sin costos ni claves.

**5. ¿Cómo funciona la sincronización offline?**  
Cada reporte tiene `synced`. Al crear o cambiar estatus se marca pendiente. Al sincronizar se mezcla local y remoto, se envían los pendientes y se marcan como sincronizados.

**6. ¿Cómo evitas tareas duplicadas?**  
Con `enqueueUniquePeriodicWork` y `ExistingPeriodicWorkPolicy.KEEP`; el trabajo periódico tiene un nombre único.

**7. ¿Por qué restricción de batería?**  
Para no despertar el dispositivo innecesariamente; WorkManager espera a que la batería no esté baja y haya red.

**8. ¿Qué cubren las pruebas?**  
Geolocalización, filtros, mapeo DTO y reconciliación local/remoto. Son pruebas puras, rápidas y deterministas.

**9. ¿Qué falta en pruebas?**  
Pruebas de integración con Room/API real y pruebas de UI con Compose; se documentan como trabajo futuro.

**10. ¿Qué error fue el más importante?**  
El crash por `ACCESS_NETWORK_STATE`: enseñó que declarar el permiso no basta, también hay que defender la llamada.

**11. ¿Por qué el mapa es esquemático?**  
Para evitar una API key y costos, y para demostrar el cálculo de distancias con Haversine. Google Maps sería una integración posterior.

**12. ¿Qué mejorarías con más tiempo?**  
Room, API real, Firebase Auth/Firestore/Storage, FCM, CameraX, keystore de producción y pruebas instrumentadas.

<div class="pagebreak"></div>

# 10. Checklist de grabación y entrega en Moodle

## 10.1 Antes de grabar

- Instalar la APK release en el dispositivo físico.
- Verificar en Ajustes → Aplicaciones que la versión sea `1.0.0`.
- Cerrar sesión y dejar la app en la pantalla de login.
- Silenciar notificaciones y activar modo No molestar.
- Batería mayor al 50 % y espacio libre suficiente.
- Grabar en vertical, 1080p, con micrófono.
- Ensayar una vez el recorrido completo.

## 10.2 Durante la grabación

- Hablar claro y explicar qué se está demostrando antes de cada acción.
- No mostrar datos personales reales.
- Si una acción tarda, explicar qué está ocurriendo.
- Mostrar los estados de sincronización y el worker.
- Cerrar con el enlace del repositorio.

## 10.3 Archivos para subir a Moodle

| # | Archivo | Descripción |
|---|---|---|
| 1 | `ReportaGLS-v1.0.0-final.apk` | APK release instalable y firmada. |
| 2 | `Actividad_15_1_Presentacion_y_Guion_Demostracion_Garcia_Valdez_Jose_Aldair.pdf` | Esta presentación ejecutiva. |
| 3 | `ReportaGLS_Demostracion_Final.mp4` | Video de 8 a 10 minutos con la demo real. |
| 4 | Enlace de GitHub | `https://github.com/valdezvaldez9098-star/reportagls` |
| 5 | Opcional | `README.md`, reporte de la Actividad 13.1 y capturas. |

**Texto sugerido para el comentario de Moodle:**

> Entrego la Actividad 15.1 en modalidad no presencial. Incluyo el video de demostración funcional sobre dispositivo físico, la presentación ejecutiva en PDF, la APK release 1.0.0 firmada y el enlace al repositorio. Credenciales de prueba: ciudadano/1234 y admin/admin123. Suite unitaria: 12 pruebas, 0 fallos. SHA-256 de la APK: 5619E99BCAFB041D4E1C639744985F65E3B86EAA0DBFFB72965F704C44856BC4.

<div class="pagebreak"></div>

# 11. Guion literal sugerido para el video

> **0:00–0:30**  
> “Buen día. Soy José Aldair García Valdez, de la materia Desarrollo Móvil Nativo. Presento ReportaGLS, una aplicación Android nativa para registrar y dar seguimiento a reportes urbanos en Gabriel Leyva Solano, Guasave. La demo se hace sobre un dispositivo físico con la APK release uno punto cero cero.”

> **0:30–1:15**  
> “El problema es que los reportes ciudadanos se pierden en mensajes y grupos, sin estatus ni seguimiento. ReportaGLS centraliza el reporte, la ubicación, la evidencia y el cambio de estatus. Inicio sesión como ciudadano.”

> **1:15–2:30**  
> “En la pantalla principal tenemos un mapa esquemático, la lista de reportes y filtros por categoría y radio. Voy a crear un reporte de bache. Selecciono categoría, escribo la descripción, reviso la ubicación y guardo. El reporte aparece de inmediato y queda pendiente de sincronizar.”

> **2:30–3:30**  
> “Abro el detalle: aquí se ven estado, fecha, autor, coordenadas y distancia. Regreso y muestro cómo el filtro por categoría y el radio actualizan la lista en tiempo real.”

> **3:30–5:00**  
> “Ahora la conectividad. Sincronizo y la app confirma los reportes enviados y recibidos. Activo el modo sin conexión, creo otro reporte y observo que queda pendiente. Vuelvo a modo en línea y sincronizo; la cola se vacía.”

> **5:00–6:00**  
> “La sincronización también corre en segundo plano con WorkManager. La tarea periódica se programa cada quince minutos, requiere red y batería no baja, y es única para evitar duplicados. Presiono ‘Worker ahora’ y la interfaz muestra el estado real del trabajo: en cola, en ejecución o completada.”

> **6:00–7:00**  
> “Cierro sesión y entro como administrador. Cambio el estatus de un reporte de recibido a en proceso. Vuelvo a entrar como ciudadano y el cambio se refleja.”

> **7:00–8:30**  
> “En la arquitectura uso MVVM con flujo unidireccional, StateFlow, repositorios, inyección de dependencias manual y separación de capas: dominio, datos, UI y utilidades. La persistencia local es JSON; la capa remota usa Retrofit, OkHttp y Gson con un backend simulado. La reconciliación local/remoto está en una función pura.”

> **8:30–9:30**  
> “La suite tiene doce pruebas unitarias: geolocalización, filtros, DTO y sincronización. El comando es gradlew testDebugUnitTest y el resultado es cero fallos. Durante el desarrollo corregí un crash por el permiso ACCESS_NETWORK_STATE, validé la firma con apksigner y documenté la limitación de usar certificado de depuración.”

> **9:30–10:00**  
> “La APK release uno punto cero cero, su SHA-256 y el código están en el repositorio de GitHub. Como trabajo futuro integraría Room, una API real, Firebase, CameraX y pruebas de UI. Gracias.”

<div class="pagebreak"></div>

# 12. Enlaces y datos de entrega

- **Repositorio:** https://github.com/valdezvaldez9098-star/reportagls
- **APK:** `ReportaGLS-v1.0.0-final.apk`
- **Versión:** 1.0.0 (`versionCode 2`)
- **SHA-256:** `5619E99BCAFB041D4E1C639744985F65E3B86EAA0DBFFB72965F704C44856BC4`
- **Pruebas:** 12 unitarias, 0 fallos
- **Comando de pruebas:** `.\gradlew.bat :app:testDebugUnitTest`
- **Comando de release:** `.\gradlew.bat :app:assembleRelease`
- **Credenciales:** `ciudadano` / `1234` y `admin` / `admin123`

**Commits relevantes**

| Commit | Aporte |
|---|---|
| `a470ecc` | Monitoreo de WorkManager en UI y filtros probados. |
| `955da5c` | Sincronización periódica con WorkManager y pruebas unitarias. |
| `0ae7697` | Versión final 1.0.0 y APK release instalable. |
| `db5d252` | Corrección del crash por `ACCESS_NETWORK_STATE`. |
| `b0911c5` | Capa REST con Retrofit/OkHttp y sincronización offline. |

---

**Fin de la presentación.**
