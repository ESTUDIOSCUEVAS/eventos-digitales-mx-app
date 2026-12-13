# Eventos Digitales Studio - Android V1

Aplicación privada de uso interno. WebView del panel https://eventos-digitales-mx.pages.dev/ y avisos FCM. El inicio de sesión se realiza en el panel existente. No contiene contraseña de administrador ni clave privada de Firebase. google-services.json es configuración del cliente Android, no una cuenta de servicio.

## GitHub: sin Android Studio
1. Crear repositorio PRIVADO `eventos-digitales-mx-app` en ESTUDIOSCUEVAS, rama main.
2. Subir todos los archivos de este ZIP a la raíz y confirmar.
3. En Add file > Create new file, escribir `.github/workflows/compilar-apk.yml` como nombre. Copiar el contenido del archivo `compilar-apk.yml` de la raíz y confirmar. GitHub crea las carpetas automáticamente. El archivo YAML de la raíz por sí solo no ejecuta nada.
4. Abrir Actions > Compilar APK Android; si no arrancó, Run workflow. Al finalizar correctamente, descargar el artefacto Eventos-Digitales-Studio-APK y descomprimir el APK.
5. Instalarlo en el Samsung y autorizar notificaciones. Es un APK debug firmado de prueba. Si una compilación posterior usa otra firma, habrá que desinstalar la versión anterior antes de instalarla; esto puede cambiar el token. Para actualizaciones estables se necesitará conservar una clave de firma.
6. Abrir el panel e iniciar sesión con la contraseña actual. En el menú ⋮ puedes copiar el identificador de notificaciones y abrir el panel en el navegador para descargar ZIP/PDF. La descarga dentro del WebView no está implementada.

## Activar avisos automáticos
Usar el ZIP separado de actualización del Formulario Express. Firebase Console permite probar un aviso al token de este teléfono antes de modificar el formulario. El permiso Android 13+ debe estar concedido; una app detenida a la fuerza o restricciones de batería pueden afectar la entrega. Si cambia el token al reinstalar, actualizar el secreto en Cloudflare.

No es aún un APK compilado: el build se ejecutará en GitHub Actions. No se ha probado en un dispositivo físico.
