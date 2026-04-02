package com.example.practico2broadcastreceivereintent;

import android.Manifest;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    private DesbloqueoPantallaReceiver desbloqueoPantallaReceiver;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        this.desbloqueoPantallaReceiver = new DesbloqueoPantallaReceiver();

        pedirPermisoLlamadas();
    }

    @Override
    protected void onResume() {
        super.onResume();
        registerReceiver(this.desbloqueoPantallaReceiver, new IntentFilter(Intent.ACTION_USER_PRESENT));
    }

    @Override
    protected void onStop() {
        unregisterReceiver(this.desbloqueoPantallaReceiver);
        super.onStop();
    }

    private void pedirPermisoLlamadas(){
        if(Build.VERSION.SDK_INT >= Build.VERSION_CODES.M &&
                checkSelfPermission(Manifest.permission.CALL_PHONE) != PackageManager.PERMISSION_GRANTED)
        {
            requestPermissions(new String[]{Manifest.permission.CALL_PHONE},1000);
        }
    }
}