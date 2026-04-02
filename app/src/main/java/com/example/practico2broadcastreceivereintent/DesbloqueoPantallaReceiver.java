package com.example.practico2broadcastreceivereintent;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.util.Log;
import android.widget.Toast;

public class DesbloqueoPantallaReceiver extends BroadcastReceiver {

    @Override
    public void onReceive(Context context, Intent intent) {
        Toast.makeText(context, "Pantalla desbloqueada detectada", Toast.LENGTH_SHORT).show();
        Log.d("salida", "Ocurrió el evento de desbloqueo de pantalla");

        Intent intentLlamadas = new Intent();
        intentLlamadas.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        intentLlamadas.setAction(Intent.ACTION_CALL);
        intentLlamadas.setData(Uri.parse("tel:2664553747"));
        context.startActivity(intentLlamadas);
    }
}