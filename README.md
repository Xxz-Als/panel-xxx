# F R 3 D E T E N D O Trainer — compilación automática

Este proyecto genera una APK Android mediante GitHub Actions. No necesitas Android Studio ni una PC potente para compilarlo.

## Qué incluye
- Panel Android independiente.
- Simulador local de práctica de puntería y puntuación.
- Botón para abrir Free Fire oficial si está instalado.
- Sin root, Shizuku, ADB ni permisos especiales.

**Importante:** los interruptores y el simulador no modifican Free Fire ni actúan dentro de sus partidas. No incluyen aimbot, disparo automático ni evasión de anti-cheat.

## Cómo obtener la APK desde el teléfono

1. Descarga y descomprime este ZIP.
2. Crea un repositorio nuevo en GitHub.
3. Sube todos los archivos y carpetas de este proyecto a la raíz del repositorio. Asegúrate de que también se suba `.github/workflows/build-apk.yml`.
4. Abre el repositorio en GitHub y entra en **Actions**.
5. Selecciona **Build Android APK** y pulsa **Run workflow**. También se compila automáticamente al subir cambios a la rama `main`.
6. Cuando el trabajo termine en verde, abre la ejecución y baja a **Artifacts**.
7. Descarga `Fredetendo-Trainer-APK`, descomprime el ZIP del artefacto y encontrarás `app-debug.apk`.
8. Abre la APK en tu Android y acepta la instalación si el sistema te lo solicita.

## Requisitos
GitHub account y conexión a Internet. GitHub Actions debe estar habilitado para el repositorio.
