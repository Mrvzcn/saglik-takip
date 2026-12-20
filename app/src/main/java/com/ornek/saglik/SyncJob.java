package com.ornek.saglik;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.PowerManager;

public class SyncJob extends Service {

    private PowerManager.WakeLock syncLock;

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        PowerManager pm = (PowerManager) getSystemService(Context.POWER_SERVICE);
        syncLock = pm.newWakeLock(PowerManager.PARTIAL_WAKE_LOCK, "Saglik:senkron");
        syncLock.acquire();
        new Thread(this::uploadMeasurements).start();
        return START_NOT_STICKY;
    }

    private void uploadMeasurements() {
        // ölçümler sunucuya gönderilir
    }

    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }
}
