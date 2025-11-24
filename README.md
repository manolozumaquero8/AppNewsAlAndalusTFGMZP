# APPNEWSALANDALUS

APPNEWSALANDALUS es una aplicación Android desarrollada como Proyecto Integrado (TFG) del Ciclo Superior de Desarrollo de Aplicaciones Multiplataforma (DAM).  
Integra múltiples módulos: noticias, clima, contactos, chat en tiempo real, mapas, sensores, multimedia, modo oscuro y notificaciones programadas.

---

# 📱 Descripción general

La aplicación ofrece:

- Noticias en tiempo real mediante API.
- Información meteorológica con datos actualizados vía API.
- Agenda completa de contactos almacenada en SQLite.
- Chat en tiempo real utilizando Firebase Realtime Database.
- Mapa interactivo con Google Maps y marcadores.
- Lectura de sensores del dispositivo.
- Reproductor de audio y vídeo.
- Notificación recordatorio diaria.
- Soporte para modo oscuro.

---

# ⭐ Funcionalidades principales

## 📰 Noticias en tiempo real
- Consumo de API REST.
- Lista de noticias con titular, imagen y descripción.
- Buscador incorporado.
- Detalle ampliado con enlace a la noticia original.

## 🌤️ Tiempo (Meteorología)
- Consulta del clima actual mediante API.
- Información rápida y visual sobre el estado del tiempo.

## 👥 Contactos
- Gestión CRUD completa en SQLite.
- RecyclerView con ViewHolder.
- Pantallas de alta, edición y detalle.

## 💬 Chat en tiempo real
- Firebase Realtime Database.
- Envío/recepción instantánea de mensajes.
- Autenticación mediante Firebase Auth.

## 🗺️ Eventos y mapas
- Integración con Google Maps API.
- Visualización de marcadores y ubicaciones.

## 📡 Sensores
- Lectura de sensores (proximidad, orientación, etc.).
- Interacción dentro de actividades o vistas.

## 🎵 Multimedia
- Reproducción de audio y vídeo dentro de la app.
- Controles básicos integrados.

## 🔔 Notificación recordatorio
- Notificación diaria programada mediante AlarmManager.
- Recordatorio para consultar las noticias más recientes.

## 🌙 Modo oscuro
- Implementación siguiendo Material Design.
- Adaptación automática al modo del sistema.

---

# 🛠️ Tecnologías utilizadas

- **Kotlin**
- **Firebase Realtime Database + Authentication**
- **SQLite**
- **Retrofit** (consumo de APIs REST)
- **Google Maps API**
- **Material Design**
- **AlarmManager + NotificationManager**
- **RecyclerView, Fragments, Activities**
- **Git + GitHub**
- **Android Studio**

---

# 📥 Instalación y ejecución

## 1️⃣ Clonar el repositorio

```bash
git clone https://github.com/manolozumaquero8/AppNewsAlAndalusTFGMPZP.git
cd AppNewsAlAndalusTFGMPZP
```

### 2️⃣ Abrir el proyecto en Android Studio

1. Abrir **Android Studio**.  
2. Clicar **Open an existing project**.  
3. Seleccionar la carpeta del repositorio clonado.  
4. Esperar la **sincronización de Gradle** y descarga de dependencias.

---

### 3️⃣ Configurar Firebase

APPNEWSALANDALUS utiliza Firebase para el chat y la autenticación.

**Pasos:**

1. Entrar a → https://console.firebase.google.com  
2. Crear un proyecto en Firebase.  
3. Añadir una app Android con el **mismo `applicationId`** del `build.gradle (app)`.  
4. Descargar **google-services.json**.  
5. Colocarlo en:

```text
/app/google-services.json
```

6. Confirmar sincronización en Android Studio.

---

### 4️⃣ Configurar la API de Noticias

1. Obtener una **API Key** del proveedor.  
2. Insertarla en `strings.xml` o en una clase de constantes.

Ejemplo:

```xml
<string name="NEWS_API_KEY">TU_API_KEY</string>
```

---

### 5️⃣ Configurar la API del Tiempo

1. Obtener la API Key del servicio meteorológico.  
2. Insertarla igual que la de noticias.

Ejemplo:

```xml
<string name="WEATHER_API_KEY">TU_API_KEY</string>
```

---

### 6️⃣ Configurar Google Maps

1. Obtener una API Key desde **Google Cloud Console**.  
2. Insertarla en:

```text
app/src/main/AndroidManifest.xml
```

Dentro de `<application>`:

```xml
<meta-data
    android:name="com.google.android.geo.API_KEY"
    android:value="TU_API_KEY" />
```

---

### 7️⃣ Ejecutar la aplicación

1. Conectar un dispositivo físico o emulador.  
2. Pulsar **Run ▶** en Android Studio.  
3. La aplicación se instalará correctamente.

---

## 📂 Estructura del proyecto

```text
app/
 ├─ java/com/.../appnewsalandalus/
 │   ├─ activities/
 │   ├─ fragments/
 │   ├─ adapters/
 │   ├─ models/
 │   ├─ services/
 │   └─ utils/
 ├─ res/
 │   ├─ layout/
 │   ├─ drawable/
 │   ├─ menu/
 │   └─ values/
 └─ AndroidManifest.xml
```

---

## Autor

Manuel Zumaquero – Ciclo DAM 

## Licencia

Este proyecto está bajo la licencia MIT - consulta el archivo [LICENSE](LICENSE) para más detalles.

