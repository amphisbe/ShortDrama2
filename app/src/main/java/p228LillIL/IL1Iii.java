package p228LillIL;

import LLL1.I1I;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import androidx.core.content.ContextCompat;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class IL1Iii {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final I1I f33423I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Context f33424IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final SharedPreferences f33425ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public boolean f19690IL;

    public synchronized boolean ILil() {
        return this.f19690IL;
    }

    public static Context IL1Iii(Context context) {
        return Build.VERSION.SDK_INT < 24 ? context : ContextCompat.createDeviceProtectedStorageContext(context);
    }

    public final boolean I1I() {
        return this.f33425ILil.contains("firebase_data_collection_default_enabled") ? this.f33425ILil.getBoolean("firebase_data_collection_default_enabled", true) : m15806IL();
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final boolean m15806IL() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        try {
            PackageManager packageManager = this.f33424IL1Iii.getPackageManager();
            if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(this.f33424IL1Iii.getPackageName(), 128)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("firebase_data_collection_default_enabled")) {
                return true;
            }
            return applicationInfo.metaData.getBoolean("firebase_data_collection_default_enabled");
        } catch (PackageManager.NameNotFoundException unused) {
            return true;
        }
    }

    public IL1Iii(Context context, String str, I1I i1i) {
        Context contextIL1Iii = IL1Iii(context);
        this.f33424IL1Iii = contextIL1Iii;
        this.f33425ILil = contextIL1Iii.getSharedPreferences("com.google.firebase.common.prefs:" + str, 0);
        this.f33423I1I = i1i;
        this.f19690IL = I1I();
    }
}
