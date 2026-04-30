package il;

import android.os.Bundle;
import com.google.android.gms.measurement.AppMeasurement;
import com.google.android.gms.measurement.internal.zzji;
import com.google.android.gms.measurement.internal.zzjj;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;

/* JADX INFO: renamed from: il.L丨1丨1丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class L11I {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final ImmutableSet f30321IL1Iii = ImmutableSet.of("_in", "_xa", "_xu", "_aq", "_aa", "_ai", "_ac", "campaign_details", "_ug", "_iapx", "_exp_set", "_exp_clear", "_exp_activate", "_exp_timeout", "_exp_expire");

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final ImmutableList f30322ILil = ImmutableList.of("_e", "_f", "_iap", "_s", "_au", "_ui", "_cd");

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static final ImmutableList f30320I1I = ImmutableList.of("auto", "app", "am");

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static final ImmutableList f15692IL = ImmutableList.of("_r", "_dbg");

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public static final ImmutableList f30323Ilil = new ImmutableList.IL1Iii().ILL(zzjj.zza).ILL(zzjj.zzb).Ilil();

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static final ImmutableList f15693lLi1LL = ImmutableList.of("^_ltv_[A-Z]{3}$", "^_cc[1-5]{1}$");

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean Ilil(String str, String str2, Bundle bundle) {
        if (!"_cmp".equals(str2)) {
            return true;
        }
        if (!m10552iILLL1(str) || bundle == null) {
            return false;
        }
        ImmutableList immutableList = f15692IL;
        int size = immutableList.size();
        int i = 0;
        while (i < size) {
            E e = immutableList.get(i);
            i++;
            if (bundle.containsKey((String) e)) {
                return false;
            }
        }
        str.getClass();
        switch (str) {
            case "fcm":
                bundle.putString("_cis", "fcm_integration");
                return true;
            case "fdl":
                bundle.putString("_cis", "fdl_integration");
                return true;
            case "fiam":
                bundle.putString("_cis", "fiam_integration");
                return true;
            default:
                return false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean I1I(String str, Bundle bundle) {
        if (f30322ILil.contains(str)) {
            return false;
        }
        if (bundle == null) {
            return true;
        }
        ImmutableList immutableList = f15692IL;
        int size = immutableList.size();
        int i = 0;
        while (i < size) {
            E e = immutableList.get(i);
            i++;
            if (bundle.containsKey((String) e)) {
                return false;
            }
        }
        return true;
    }

    public static void ILil(String str, String str2, Bundle bundle) {
        if ("clx".equals(str) && "_ae".equals(str2)) {
            bundle.putLong("_r", 1L);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static boolean m10551IL(String str, String str2) {
        if ("_ce1".equals(str2) || "_ce2".equals(str2)) {
            return str.equals(AppMeasurement.FCM_ORIGIN) || str.equals("frc");
        }
        if ("_ln".equals(str2)) {
            return str.equals(AppMeasurement.FCM_ORIGIN) || str.equals(AppMeasurement.FIAM_ORIGIN);
        }
        if (f30323Ilil.contains(str2)) {
            return false;
        }
        ImmutableList immutableList = f15693lLi1LL;
        int size = immutableList.size();
        int i = 0;
        while (i < size) {
            E e = immutableList.get(i);
            i++;
            if (str2.matches((String) e)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static boolean m10552iILLL1(String str) {
        return !f30320I1I.contains(str);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static boolean m10553lLi1LL(String str) {
        return !f30321IL1Iii.contains(str);
    }

    public static String IL1Iii(String str) {
        String strZza = zzji.zza(str);
        if (strZza != null) {
            return strZza;
        }
        return str;
    }
}
