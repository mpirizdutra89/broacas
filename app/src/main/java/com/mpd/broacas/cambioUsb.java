package com.mpd.broacas;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.widget.Toast;

public class cambioUsb  extends BroadcastReceiver {
    @Override
    public void onReceive(Context context, Intent intent) {
        Boolean usbConectado=intent.getBooleanExtra("conectado",false);

       if(usbConectado){

       }
        Toast.makeText(context, "Usb conectado o desconectado", Toast.LENGTH_SHORT).show();
    }
}
