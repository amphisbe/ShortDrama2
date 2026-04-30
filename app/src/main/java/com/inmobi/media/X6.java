package com.inmobi.media;

import android.content.Context;
import android.location.Criteria;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Build;
import android.os.Bundle;
import android.os.HandlerThread;
import android.provider.Settings;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import com.inmobi.media.X6;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class X6 implements LocationListener {
    public static final X6 a = new X6();
    public static final LocationManager b;
    public static final HandlerThread c;
    public static GoogleApiClient d;
    public static final String e;
    public static boolean f;

    public static boolean c() {
        try {
            if (AbstractC2470wa.a(Uc.d(), "android.permission.ACCESS_FINE_LOCATION")) {
                return true;
            }
            return AbstractC2470wa.a(Uc.d(), "android.permission.ACCESS_COARSE_LOCATION");
        } catch (Exception unused) {
            String TAG = e;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            return false;
        }
    }

    public final void a() {
        LocationManager locationManager = b;
        if (locationManager != null) {
            Criteria criteria = new Criteria();
            criteria.setBearingAccuracy(2);
            criteria.setPowerRequirement(2);
            criteria.setCostAllowed(false);
            String bestProvider = locationManager.getBestProvider(criteria, true);
            if (bestProvider != null) {
                Intrinsics.checkNotNullExpressionValue(e, "TAG");
                locationManager.requestSingleUpdate(bestProvider, this, c.getLooper());
            } else {
                String TAG = e;
                Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            }
        }
        Unit unit = Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0083 A[PHI: r1
  0x0083: PHI (r1v4 android.location.Location) = (r1v3 android.location.Location), (r1v21 android.location.Location), (r1v21 android.location.Location) binds: [B:31:0x0089, B:23:0x006f, B:25:0x007b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0149 A[Catch: all -> 0x002e, TryCatch #4 {, blocks: (B:3:0x0001, B:5:0x0011, B:77:0x0149, B:79:0x0155, B:80:0x015a, B:82:0x0167, B:83:0x016f, B:85:0x0175, B:81:0x015f, B:11:0x0031, B:13:0x0037, B:15:0x003d, B:17:0x0041, B:22:0x006d, B:24:0x0071, B:26:0x007d, B:34:0x0095, B:36:0x009f, B:38:0x00ab, B:40:0x00b2, B:41:0x00c1, B:54:0x00e9, B:56:0x00f9, B:57:0x0107, B:73:0x012b, B:75:0x013a, B:31:0x0089, B:20:0x0062), top: B:97:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x015f A[Catch: all -> 0x002e, TryCatch #4 {, blocks: (B:3:0x0001, B:5:0x0011, B:77:0x0149, B:79:0x0155, B:80:0x015a, B:82:0x0167, B:83:0x016f, B:85:0x0175, B:81:0x015f, B:11:0x0031, B:13:0x0037, B:15:0x003d, B:17:0x0041, B:22:0x006d, B:24:0x0071, B:26:0x007d, B:34:0x0095, B:36:0x009f, B:38:0x00ab, B:40:0x00b2, B:41:0x00c1, B:54:0x00e9, B:56:0x00f9, B:57:0x0107, B:73:0x012b, B:75:0x013a, B:31:0x0089, B:20:0x0062), top: B:97:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0175 A[Catch: all -> 0x002e, LOOP:0: B:83:0x016f->B:85:0x0175, LOOP_END, TRY_LEAVE, TryCatch #4 {, blocks: (B:3:0x0001, B:5:0x0011, B:77:0x0149, B:79:0x0155, B:80:0x015a, B:82:0x0167, B:83:0x016f, B:85:0x0175, B:81:0x015f, B:11:0x0031, B:13:0x0037, B:15:0x003d, B:17:0x0041, B:22:0x006d, B:24:0x0071, B:26:0x007d, B:34:0x0095, B:36:0x009f, B:38:0x00ab, B:40:0x00b2, B:41:0x00c1, B:54:0x00e9, B:56:0x00f9, B:57:0x0107, B:73:0x012b, B:75:0x013a, B:31:0x0089, B:20:0x0062), top: B:97:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0031 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final synchronized java.util.HashMap b() {
        /*
            Method dump skipped, instruction units count: 401
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.X6.b():java.util.HashMap");
    }

    public final synchronized void d() {
        try {
            if (c() && e()) {
                a();
                try {
                    Reflection.getOrCreateKotlinClass(GoogleApiClient.class).getSimpleName();
                    Reflection.getOrCreateKotlinClass(FusedLocationProviderClient.class).getSimpleName();
                    Reflection.getOrCreateKotlinClass(LocationServices.class).getSimpleName();
                    a(Uc.d());
                } catch (NoClassDefFoundError unused) {
                }
            }
        } catch (Exception unused2) {
            String TAG = e;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        }
    }

    @Override // android.location.LocationListener
    public final void onProviderDisabled(String provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
    }

    @Override // android.location.LocationListener
    public final void onProviderEnabled(String provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
    }

    @Override // android.location.LocationListener
    public final void onStatusChanged(String str, int i, Bundle bundle) {
    }

    static {
        HandlerThread handlerThread = new HandlerThread("LThread");
        c = handlerThread;
        e = X6.class.getSimpleName();
        D4.a(handlerThread, "LThread");
        Context contextD = Uc.d();
        if (contextD != null) {
            Object systemService = contextD.getSystemService("location");
            b = systemService instanceof LocationManager ? (LocationManager) systemService : null;
        }
    }

    @Override // android.location.LocationListener
    public final void onLocationChanged(Location location) {
        LocationManager locationManager;
        Intrinsics.checkNotNullParameter(location, "location");
        try {
            String TAG = e;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            location.getTime();
            location.getLatitude();
            location.getLongitude();
            location.getAccuracy();
            if (!c() || (locationManager = b) == null) {
                return;
            }
            locationManager.removeUpdates(this);
        } catch (Exception e2) {
            S5 s5 = S5.a;
            S5.d.a(AbstractC2465w5.a(e2, "event"));
        }
    }

    public static boolean e() {
        int i;
        Context contextD = Uc.d();
        if (contextD == null) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            LocationManager locationManager = b;
            if (locationManager == null || !locationManager.isLocationEnabled()) {
                return false;
            }
            return true;
        }
        try {
            i = Settings.Secure.getInt(contextD.getContentResolver(), "location_mode");
        } catch (Settings.SettingNotFoundException unused) {
            i = 0;
        }
        if (i == 0) {
            return false;
        }
        return true;
    }

    public static void a(Context context) {
        try {
            GoogleApiClient googleApiClient = d;
            if (googleApiClient == null) {
                String TAG = e;
                Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                Intrinsics.checkNotNull(context);
                GoogleApiClient googleApiClientBuild = new GoogleApiClient.Builder(context).addConnectionCallbacks(new W6()).addOnConnectionFailedListener(new GoogleApiClient.OnConnectionFailedListener() { // from class: i丨l.丨lI
                    @Override // com.google.android.gms.common.api.internal.OnConnectionFailedListener
                    public final void onConnectionFailed(ConnectionResult connectionResult) {
                        X6.a(connectionResult);
                    }
                }).addApi(LocationServices.API).build();
                d = googleApiClientBuild;
                if (googleApiClientBuild != null) {
                    googleApiClientBuild.connect();
                    return;
                }
                return;
            }
            googleApiClient.connect();
        } catch (Exception unused) {
            String TAG2 = e;
            Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
        }
    }

    public static final void a(ConnectionResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        f = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0057 A[PHI: r1
  0x0057: PHI (r1v4 android.location.Location) = 
  (r1v3 android.location.Location)
  (r1v3 android.location.Location)
  (r1v3 android.location.Location)
  (r1v5 android.location.Location)
 binds: [B:31:0x0057, B:17:0x0047, B:19:0x004d, B:22:0x0054] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.location.Location a(int r5, int r6) {
        /*
            android.location.Criteria r0 = new android.location.Criteria
            r0.<init>()
            r0.setAccuracy(r5)
            r0.setPowerRequirement(r6)
            r6 = 0
            r0.setCostAllowed(r6)
            android.location.LocationManager r6 = com.inmobi.media.X6.b
            r1 = 0
            if (r6 == 0) goto L5d
            r2 = 1
            java.lang.String r0 = r6.getBestProvider(r0, r2)
            if (r0 == 0) goto L5d
            android.location.Location r6 = r6.getLastKnownLocation(r0)     // Catch: java.lang.Exception -> L20
            goto L21
        L20:
            r6 = r1
        L21:
            if (r6 != 0) goto L5c
            if (r5 == r2) goto L5c
            android.location.LocationManager r5 = com.inmobi.media.X6.b
            if (r5 == 0) goto L5d
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            java.util.List r5 = r5.getProviders(r2)
            java.lang.String r6 = "getProviders(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r6)
            int r6 = r5.size()
            int r6 = r6 + (-1)
            if (r6 < 0) goto L5d
        L3d:
            int r0 = r6 + (-1)
            java.lang.Object r6 = r5.get(r6)
            java.lang.String r6 = (java.lang.String) r6
            android.location.LocationManager r3 = com.inmobi.media.X6.b     // Catch: java.lang.Exception -> L57
            if (r3 == 0) goto L57
            boolean r4 = r3.isProviderEnabled(r6)     // Catch: java.lang.Exception -> L57
            if (r4 != r2) goto L57
            android.location.Location r6 = r3.getLastKnownLocation(r6)     // Catch: java.lang.SecurityException -> L54 java.lang.Exception -> L57
            r1 = r6
        L54:
            if (r1 == 0) goto L57
            goto L5d
        L57:
            if (r0 >= 0) goto L5a
            goto L5d
        L5a:
            r6 = r0
            goto L3d
        L5c:
            r1 = r6
        L5d:
            java.lang.String r5 = com.inmobi.media.X6.e
            java.lang.String r6 = "TAG"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r6)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.X6.a(int, int):android.location.Location");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x007d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.HashMap a(android.location.Location r7, boolean r8, android.location.Location r9) {
        /*
            Method dump skipped, instruction units count: 229
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.X6.a(android.location.Location, boolean, android.location.Location):java.util.HashMap");
    }
}
