package p116il1L;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.applovin.sdk.AppLovinEventTypes;
import lILi1lLl.iILLL1;

/* JADX INFO: renamed from: il1L丨.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class lLi1LL {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Float f30396IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final boolean f30397ILil;

    public static lLi1LL IL1Iii(Context context) {
        boolean zIlil = false;
        Float fM10643IL = null;
        try {
            Intent intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            if (intentRegisterReceiver != null) {
                zIlil = Ilil(intentRegisterReceiver);
                fM10643IL = m10643IL(intentRegisterReceiver);
            }
        } catch (IllegalStateException e) {
            iILLL1.m12885lLi1LL().Ilil("An error occurred getting battery state.", e);
        }
        return new lLi1LL(fM10643IL, zIlil);
    }

    public static boolean Ilil(Intent intent) {
        int intExtra = intent.getIntExtra("status", -1);
        if (intExtra == -1) {
            return false;
        }
        return intExtra == 2 || intExtra == 5;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static Float m10643IL(Intent intent) {
        int intExtra = intent.getIntExtra(AppLovinEventTypes.USER_COMPLETED_LEVEL, -1);
        int intExtra2 = intent.getIntExtra("scale", -1);
        if (intExtra == -1 || intExtra2 == -1) {
            return null;
        }
        return Float.valueOf(intExtra / intExtra2);
    }

    public int I1I() {
        Float f;
        if (!this.f30397ILil || (f = this.f30396IL1Iii) == null) {
            return 1;
        }
        return ((double) f.floatValue()) < 0.99d ? 2 : 3;
    }

    public Float ILil() {
        return this.f30396IL1Iii;
    }

    public lLi1LL(Float f, boolean z) {
        this.f30397ILil = z;
        this.f30396IL1Iii = f;
    }
}
