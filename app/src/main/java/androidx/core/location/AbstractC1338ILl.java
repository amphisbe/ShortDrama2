package androidx.core.location;

import android.location.Location;
import android.os.Bundle;
import java.util.List;

/* JADX INFO: renamed from: androidx.core.location.IL丨丨l, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public abstract /* synthetic */ class AbstractC1338ILl {
    public static void I1I(LocationListenerCompat locationListenerCompat, String str) {
    }

    public static void IL1Iii(LocationListenerCompat locationListenerCompat, int i) {
    }

    public static void Ilil(LocationListenerCompat locationListenerCompat, String str, int i, Bundle bundle) {
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static void m2935IL(LocationListenerCompat locationListenerCompat, String str) {
    }

    public static void ILil(LocationListenerCompat locationListenerCompat, List list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            locationListenerCompat.onLocationChanged((Location) list.get(i));
        }
    }
}
