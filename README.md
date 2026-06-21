# 🐦 Aves — App Android

Aplicación Android (Jetpack Compose) para explorar **zonas ornitológicas**, ver las **aves** de cada zona y leer/publicar **comentarios**. Los datos se consumen desde una API REST mediante Retrofit.

---

## ✨ Características

- 📍 Listado de zonas con **buscador**.
- 🗺️ Detalle de cada zona: localización, coordenadas, formaciones y presentación.
- 🐤 Listado de aves (recursos) por zona, con imagen.
- 💬 Detalle del ave con sus comentarios y opción de **publicar** uno nuevo.
- 👤 Login / registro de usuario.
- 🎨 Interfaz Material 3 con paleta natural y soporte de modo claro/oscuro.

---

## 🛠️ Tecnologías

- **Kotlin** + **Jetpack Compose** (Material 3)
- **Retrofit 2** + Gson + Coroutines (API REST)
- **Coil** (carga de imágenes)
- **Navigation Compose**
- Arquitectura con **ViewModel** + **LiveData**

---

## 🚀 Puesta en marcha

1. Clona el repositorio.
2. Crea el archivo `.env` en la raíz del proyecto a partir de la plantilla:

   ```bash
   cp .env.example .env
   ```

3. Edita `.env` con la URL real de la API:

   ```properties
   API_BASE_URL=http://tu-servidor/ruta-de-la-api/
   ```

   > El archivo `.env` está en `.gitignore`, por lo que **no se sube a GitHub**.
   > La URL se inyecta en tiempo de compilación a través de `BuildConfig.API_BASE_URL`.

4. Abre el proyecto en **Android Studio** y ejecuta la app (`Run ▶`) en un emulador o dispositivo.

---

## 📸 Capturas


| Zonas | Detalle de zona |
|:---:|:---:|
| ![Pantalla de zonas](docs/screenshots/01-zonas.png) | ![Detalle de zona](docs/screenshots/02-detalle-zona.png) |

| Lista de aves | Detalle del ave |
|:---:|:---:|
| ![Lista de aves](docs/screenshots/03-aves.png) | ![Detalle del ave](docs/screenshots/04-detalle-ave.png) |

| Comentarios | Login |
|:---:|:---:|
| ![Comentarios](docs/screenshots/05-comentarios.png) | ![Login](docs/screenshots/06-login.png) |

---

## 📁 Estructura del proyecto

```
app/src/main/java/net/azarquiel/avesretrofitjpc/
├── api/          # Retrofit, servicio y repositorio
├── model/        # Data classes (Zona, Recurso, Comentario, Usuario…)
├── navigation/   # Grafo de navegación
├── screens/      # Pantallas Compose
├── ui/theme/     # Colores, tipografía y tema Material 3
└── viewmodel/    # ViewModels
```
