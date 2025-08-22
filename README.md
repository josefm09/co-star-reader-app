# Co-Star Reader App

Aplicación Android para extraer, estructurar e interpretar lecturas de la app Co-Star usando captura de pantalla, OCR (ML Kit) y procesamiento inteligente, comunicándose con una API de interpretación.

---

## Módulos principales

- **Captura de Pantalla** (`capture/`): Lógica de MediaProjection API para tomar capturas programáticas.
- **OCR** (`ocr/`): Reconocimiento de texto en imágenes usando ML Kit.
- **Lógica de Extracción** (`logic/`): Parsing y estructuración del texto leído.
- **Comunicación con API** (`api/`): Envío del JSON estructurado a un backend via Retrofit.
- **UI** (`ui/`): Interfaz de usuario basada en Jetpack Compose.

---

## Requisitos

- Android Studio (recomendado: última versión estable)
- SDK mínimo: 24 (Android 7.0)
- Dispositivo físico recomendado (algunas funciones de captura pueden no funcionar en emulador)
- Conexión a Internet para la comunicación con la API

---

## Instalación y uso

1. **Clona el repositorio:**
   ```bash
   git clone https://github.com/tu-usuario/co-star-reader-app.git
   cd co-star-reader-app
   ```

2. **Abre el proyecto en Android Studio.**

3. **Configura ML Kit**  
   No requiere credenciales, pero asegúrate de tener habilitado Google Play Services en el dispositivo.

4. **Actualiza la URL base de Retrofit**  
   En `api/RetrofitInstance.kt`, cambia `"https://tu-api.com/"` por la URL de la API real.

5. **Agrega los permisos necesarios**  
   Ya incluidos en el `AndroidManifest.xml`:
   - `FOREGROUND_SERVICE`
   - `WRITE_EXTERNAL_STORAGE`
   - `READ_EXTERNAL_STORAGE`
   - `INTERNET`

6. **Ejecuta la app en un dispositivo físico.**

7. **Uso básico:**  
   - Pulsa el botón principal para iniciar la captura.
   - Selecciona "Permitir" cuando se solicite permiso para grabar la pantalla.
   - Navega a la app Co-Star y realiza la captura.
   - El texto se analizará automáticamente, se estructurará y se enviará a la API.
   - La respuesta de interpretación se mostrará en la interfaz.

---

## Notas técnicas

- **MediaProjection API**: Solo se puede capturar la pantalla con permiso explícito del usuario y mientras la app esté en primer plano.
- **ML Kit**: Funciona offline y es rápido para OCR.
- **Retrofit**: Simplifica las llamadas a la API y el manejo de respuestas JSON.
- **UI**: Jetpack Compose para mayor flexibilidad y modernidad.

---

## Estructura de carpetas

```
app/
│
├── src/main/java/com/costar/reader/
│   ├── capture/      # Captura de pantalla
│   ├── ocr/          # OCR (ML Kit)
│   ├── logic/        # Lógica de extracción
│   ├── api/          # Llamadas a la API
│   └── ui/           # Interfaz de usuario
│
├── res/
├── AndroidManifest.xml
```

---

## Licencia

MIT

---

## Contacto

Para soporte, sugerencias o bugs, abre un issue en este repositorio.