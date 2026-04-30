package p111iil1;

import com.google.android.gms.ads.AdError;
import com.mbridge.msdk.out.MBConfiguration;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class IL1Iii {
    public static AdError IL1Iii(int i, String str) {
        return new AdError(i, str, "com.google.ads.mediation.mintegral");
    }

    public static AdError ILil(int i, String str) {
        return new AdError(i, str, MBConfiguration.LOG_TAG);
    }
}
