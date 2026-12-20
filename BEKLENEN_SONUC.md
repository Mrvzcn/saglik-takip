# saglik-takip
Nabız, antrenman rotası ve senkronizasyon: üç koku, üç ayrı dosya.

**Beklenen:** 3 bulgu, hepsi kesin (confirmed), önem yüksek:
- `HeartRateActivity.java`: Sensör, `SensorListenerNotUnregistered`
- `WorkoutService.kt`: Konum, `LocationUpdatesNotRemoved` (FusedLocationProviderClient)
- `SyncJob.java`: WakeLock, `WakeLockNotReleased`
