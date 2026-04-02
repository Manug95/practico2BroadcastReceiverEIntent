# Practico 2: Broadcast Receiver e Intent

Esta aplicación de Android demuestra el uso de **BroadcastReceivers** e **Intents** para reaccionar a eventos del sistema y realizar acciones automáticas.

## Descripción

La aplicación registra un receptor de anuncios (`BroadcastReceiver`) que escucha el evento de desbloqueo de pantalla del dispositivo (`ACTION_USER_PRESENT`). Cuando el usuario desbloquea su teléfono, la aplicación:
1. Muestra un mensaje `Toast` indicando que se detectó el desbloqueo.
2. Registra el evento en el Logcat.
3. Inicia automáticamente una llamada telefónica a un número predefinido utilizando un `Intent`.

## Características Principales

*   **Registro Dinámico:** El `BroadcastReceiver` se registra en el método `onResume()` de la `MainActivity` y se desregistra en `onStop()`.
*   **Permisos de Tiempo de Ejecución:** La aplicación solicita el permiso `CALL_PHONE` necesario para realizar llamadas directamente.
*   **Intents Implícitos:** Utiliza `Intent.ACTION_CALL` para interactuar con la aplicación de telefonía del sistema.
