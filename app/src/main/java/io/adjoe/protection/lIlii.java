package io.adjoe.protection;

import android.content.Intent;
import android.os.BatteryManager;
import android.os.Build;
import com.applovin.sdk.AppLovinEventTypes;
import com.facebook.appevents.integrity.IntegrityManager;
import com.smartdigimkt.o1.b;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: io.adjoe.protection.lI丨lii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class lIlii {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final String f30511I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final int f30512IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final int f30513ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final String f30514Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final double f15862IL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final String f15863iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final double f15864lLi1LL;

    /* JADX INFO: renamed from: io.adjoe.protection.lI丨lii$ILil */
    public static class ILil {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final int f30515I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final BatteryManager f30516IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final Intent f30517ILil;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public int f30518Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public int f15865IL;

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public String f15866IiL;

        /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public double f15867L11I;

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public double f15868iILLL1;

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public String f15869lLi1LL;

        /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
        public String f15870il;

        public ILil(BatteryManager batteryManager, Intent intent) {
            Objects.requireNonNull(batteryManager);
            this.f30516IL1Iii = batteryManager;
            this.f30517ILil = intent;
            if (Build.VERSION.SDK_INT >= 26) {
                this.f30515I1I = batteryManager.getIntProperty(6);
            } else if (intent != null) {
                this.f30515I1I = intent.getIntExtra("status", -1);
            } else {
                this.f30515I1I = -1;
            }
        }

        public static ILil I1I(ILil iLil) {
            Intent intent = iLil.f30517ILil;
            if (intent == null) {
                iLil.f15865IL = -1;
                return iLil;
            }
            iLil.f15865IL = intent.getIntExtra(AppLovinEventTypes.USER_COMPLETED_LEVEL, -1);
            return iLil;
        }

        public static ILil IL1Iii(ILil iLil) {
            iLil.f30518Ilil = Math.max(iLil.f30516IL1Iii.getIntProperty(4), 0);
            return iLil;
        }

        public static ILil ILil(ILil iLil) {
            int i = iLil.f30515I1I;
            if (i == 2) {
                iLil.f15869lLi1LL = "charging";
                return iLil;
            }
            if (i == 3) {
                iLil.f15869lLi1LL = "discharging";
                return iLil;
            }
            if (i == 4) {
                iLil.f15869lLi1LL = "not_charging";
                return iLil;
            }
            if (i != 5) {
                iLil.f15869lLi1LL = "unknown";
                return iLil;
            }
            iLil.f15869lLi1LL = b.x0;
            return iLil;
        }

        public static ILil Ilil(ILil iLil) {
            Intent intent = iLil.f30517ILil;
            if (intent == null) {
                iLil.f15867L11I = -1.0d;
                return iLil;
            }
            iLil.f15867L11I = ((double) intent.getIntExtra("temperature", -1)) / 10.0d;
            return iLil;
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public static ILil m10757IL(ILil iLil) {
            Intent intent = iLil.f30517ILil;
            if (intent == null) {
                iLil.f15868iILLL1 = -1.0d;
                return iLil;
            }
            iLil.f15868iILLL1 = ((double) (iLil.f15865IL * 100)) / ((double) intent.getIntExtra("scale", -1));
            return iLil;
        }

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public static lIlii m10758IiL(ILil iLil) {
            return new lIlii(iLil.f15865IL, iLil.f30518Ilil, iLil.f15869lLi1LL, iLil.f15868iILLL1, iLil.f15866IiL, iLil.f15867L11I, iLil.f15870il);
        }

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public static ILil m10759iILLL1(ILil iLil) {
            int i = iLil.f30515I1I;
            if (i != 2 && i != 5) {
                iLil.f15870il = "not_charging";
                return iLil;
            }
            Intent intent = iLil.f30517ILil;
            if (intent == null) {
                iLil.f15870il = "unknown";
                return iLil;
            }
            int intExtra = intent.getIntExtra("plugged", -1);
            if (intExtra == 1) {
                iLil.f15870il = "AC";
                return iLil;
            }
            if (intExtra == 2) {
                iLil.f15870il = "USB";
                return iLil;
            }
            if (intExtra == 4) {
                iLil.f15870il = "wireless";
                return iLil;
            }
            if (intExtra != 8) {
                iLil.f15870il = "unknown";
                return iLil;
            }
            iLil.f15870il = "dock";
            return iLil;
        }

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public static ILil m10760lLi1LL(ILil iLil) {
            Intent intent = iLil.f30517ILil;
            if (intent == null) {
                iLil.f15866IiL = "unknown";
                return iLil;
            }
            switch (intent.getIntExtra(IntegrityManager.INTEGRITY_TYPE_HEALTH, -1)) {
                case 2:
                    iLil.f15866IiL = "good";
                    break;
                case 3:
                    iLil.f15866IiL = "overheat";
                    break;
                case 4:
                    iLil.f15866IiL = "dead";
                    break;
                case 5:
                    iLil.f15866IiL = "over_voltage";
                    break;
                case 6:
                    iLil.f15866IiL = "unspecified_failure";
                    break;
                case 7:
                    iLil.f15866IiL = "cold";
                    break;
                default:
                    iLil.f15866IiL = "unknown";
                    break;
            }
            return iLil;
        }
    }

    public final JSONObject IL1Iii() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        int i = this.f30512IL1Iii;
        if (i > -1) {
            jSONObject.put(AppLovinEventTypes.USER_COMPLETED_LEVEL, i);
        }
        int i2 = this.f30513ILil;
        if (i2 > 0) {
            jSONObject.put("capacity", i2);
        }
        if (!"unknown".equals(this.f30511I1I)) {
            jSONObject.put("chargeState", this.f30511I1I);
        }
        double d = this.f15862IL;
        if (d > -1.0d) {
            jSONObject.put("percentage", d);
        }
        if (!"unknown".equals(this.f30514Ilil)) {
            jSONObject.put(IntegrityManager.INTEGRITY_TYPE_HEALTH, this.f30514Ilil);
        }
        double d2 = this.f15864lLi1LL;
        if (d2 > -1.0d) {
            jSONObject.put("temperature", d2);
        }
        if (!"unknown".equals(this.f15863iILLL1)) {
            jSONObject.put("plugType", this.f15863iILLL1);
        }
        if (jSONObject.length() > 0) {
            return jSONObject;
        }
        return null;
    }

    public lIlii(int i, int i2, String str, double d, String str2, double d2, String str3) {
        this.f30512IL1Iii = i;
        this.f30513ILil = i2;
        this.f30511I1I = str;
        this.f15862IL = d;
        this.f30514Ilil = str2;
        this.f15864lLi1LL = d2;
        this.f15863iILLL1 = str3;
    }
}
