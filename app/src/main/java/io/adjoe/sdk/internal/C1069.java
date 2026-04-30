package io.adjoe.sdk.internal;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.graphics.Point;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.os.SystemClock;
import android.provider.Settings;
import com.applovin.sdk.AppLovinEventTypes;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentSkipListSet;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;
import p034Il.AbstractC1215lL;
import p034Il.iIlL1;
import p139il1Li.L111;
import p139il1Li.li11;

/* JADX INFO: renamed from: io.adjoe.sdk.internal.丨丨, reason: contains not printable characters */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class C1069 {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final C1069 f30665IL1Iii = new C1069();

    /* JADX INFO: renamed from: io.adjoe.sdk.internal.丨丨$IL1Iii */
    public static final class IL1Iii implements li11 {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final /* synthetic */ Point f30666I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ llI f30667IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ double f30668ILil;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public final /* synthetic */ String f30669Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final /* synthetic */ boolean f16020IL;

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public final /* synthetic */ String f16021IiL;

        /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public final /* synthetic */ CharSequence f16022L11I;

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public final /* synthetic */ String f16023iILLL1;

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public final /* synthetic */ boolean f16024lLi1LL;

        /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
        public final /* synthetic */ PackageInfo f16025il;

        @Override // p139il1Li.li11
        public final void C() {
        }

        @Override // p139il1Li.li11
        public final void E() {
        }

        @Override // p139il1Li.li11
        public final void F() {
        }

        @Override // p139il1Li.li11
        public final void G() {
        }

        @Override // p139il1Li.li11
        public final void ILL() {
        }

        @Override // p139il1Li.li11
        public final void ILil() {
        }

        @Override // p139il1Li.li11
        public final void Ilil() {
        }

        @Override // p139il1Li.li11
        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final void mo10963IL() {
        }

        @Override // p139il1Li.li11
        /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
        public final void mo10965Ll1() {
        }

        @Override // p139il1Li.li11
        public final void c() {
        }

        @Override // p139il1Li.li11
        public final void d() {
        }

        @Override // p139il1Li.li11
        public final void e() {
        }

        @Override // p139il1Li.li11
        public final void f() {
        }

        @Override // p139il1Li.li11
        public final void iIi1() {
        }

        @Override // p139il1Li.li11
        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public final void mo10967iILLL1() {
        }

        @Override // p139il1Li.li11
        public final void l() {
        }

        @Override // p139il1Li.li11
        /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
        public final void mo10969lIlii() {
        }

        @Override // p139il1Li.li11
        /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
        public final void mo10970llL1ii() {
        }

        @Override // p139il1Li.li11
        public final void q() {
        }

        @Override // p139il1Li.li11
        public final void v() {
        }

        @Override // p139il1Li.li11
        public final void z() {
        }

        @Override // p139il1Li.li11
        /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
        public final void mo10972il() {
        }

        public IL1Iii(llI lli2, double d, Point point, boolean z, String str, boolean z2, String str2, String str3, CharSequence charSequence, PackageInfo packageInfo) {
            this.f30667IL1Iii = lli2;
            this.f30668ILil = d;
            this.f30666I1I = point;
            this.f16020IL = z;
            this.f30669Ilil = str;
            this.f16024lLi1LL = z2;
            this.f16023iILLL1 = str2;
            this.f16021IiL = str3;
            this.f16022L11I = charSequence;
            this.f16025il = packageInfo;
        }

        @Override // p139il1Li.li11
        public final void I11li1() {
            DateTimeFormatter dateTimeFormatter = I11L.f30561IL1Iii;
            String str = Build.BRAND;
        }

        @Override // p139il1Li.li11
        public final int I1I() {
            return this.f30666I1I.y;
        }

        @Override // p139il1Li.li11
        public final String IL1Iii() {
            return Build.ID;
        }

        @Override // p139il1Li.li11
        /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
        public final String mo10962ILl() {
            return this.f16023iILLL1;
        }

        @Override // p139il1Li.li11
        /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public final void mo10966L11I() {
            DateTimeFormatter dateTimeFormatter = I11L.f30561IL1Iii;
            String str = Build.MODEL;
        }

        @Override // p139il1Li.li11
        public final String a() {
            StringBuilder sbIL1Iii = L111.IL1Iii("production");
            sbIL1Iii.append(AbstractC1215lL.IL1Iii());
            return sbIL1Iii.toString();
        }

        @Override // p139il1Li.li11
        public final int b() {
            return this.f30666I1I.x;
        }

        @Override // p139il1Li.li11
        public final String g() {
            return this.f16021IiL;
        }

        @Override // p139il1Li.li11
        public final String h() {
            SharedPreferences sharedPreferencesM10914L11I = this.f30667IL1Iii.m10914L11I();
            try {
                KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(String.class);
                if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String.class))) {
                    return sharedPreferencesM10914L11I.getString("c", "unknown");
                }
                if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                    return (String) Integer.valueOf(sharedPreferencesM10914L11I.getInt("c", -1));
                }
                if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                    return (String) Boolean.valueOf(sharedPreferencesM10914L11I.getBoolean("c", false));
                }
                if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                    return (String) Float.valueOf(sharedPreferencesM10914L11I.getFloat("c", -1.0f));
                }
                if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                    return (String) Long.valueOf(sharedPreferencesM10914L11I.getLong("c", -1L));
                }
                if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Set.class))) {
                    Set<String> setEmptySet = "unknown" instanceof Set ? (Set) "unknown" : null;
                    if (setEmptySet == null) {
                        setEmptySet = SetsKt.emptySet();
                    }
                    return (String) new ConcurrentSkipListSet(sharedPreferencesM10914L11I.getStringSet("c", setEmptySet));
                }
                throw new IllegalArgumentException("Unsupported type: " + Reflection.getOrCreateKotlinClass(String.class).getSimpleName());
            } catch (ClassCastException e) {
                e.printStackTrace();
                return "unknown";
            }
        }

        @Override // p139il1Li.li11
        public final Boolean i() {
            return Boolean.valueOf(this.f16024lLi1LL);
        }

        @Override // p139il1Li.li11
        public final String iIlLiL() {
            return iIlL1.class.getCanonicalName();
        }

        @Override // p139il1Li.li11
        public final String j() {
            StringBuilder sb = new StringBuilder();
            sb.append(this.f30666I1I.x);
            sb.append('x');
            sb.append(this.f30666I1I.y);
            return sb.toString();
        }

        @Override // p139il1Li.li11
        public final String k() {
            return this.f16022L11I.toString();
        }

        @Override // p139il1Li.li11
        /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
        public final String mo10968lIiI() {
            PackageInfo packageInfo = this.f16025il;
            if (packageInfo != null) {
                return packageInfo.versionName;
            }
            return null;
        }

        @Override // p139il1Li.li11
        public final Boolean m() {
            return Boolean.valueOf(this.f16020IL);
        }

        @Override // p139il1Li.li11
        public final void o() {
            String str = Build.CPU_ABI;
        }

        @Override // p139il1Li.li11
        public final void p() {
            String str = Build.MODEL;
        }

        @Override // p139il1Li.li11
        public final Double r() {
            return Double.valueOf(this.f30668ILil);
        }

        @Override // p139il1Li.li11
        public final String s() {
            SharedPreferences sharedPreferencesM10914L11I = this.f30667IL1Iii.m10914L11I();
            try {
                KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(String.class);
                if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String.class))) {
                    return sharedPreferencesM10914L11I.getString("f", "unknown");
                }
                if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                    return (String) Integer.valueOf(sharedPreferencesM10914L11I.getInt("f", -1));
                }
                if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                    return (String) Boolean.valueOf(sharedPreferencesM10914L11I.getBoolean("f", false));
                }
                if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                    return (String) Float.valueOf(sharedPreferencesM10914L11I.getFloat("f", -1.0f));
                }
                if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                    return (String) Long.valueOf(sharedPreferencesM10914L11I.getLong("f", -1L));
                }
                if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Set.class))) {
                    Set<String> setEmptySet = "unknown" instanceof Set ? (Set) "unknown" : null;
                    if (setEmptySet == null) {
                        setEmptySet = SetsKt.emptySet();
                    }
                    return (String) new ConcurrentSkipListSet(sharedPreferencesM10914L11I.getStringSet("f", setEmptySet));
                }
                throw new IllegalArgumentException("Unsupported type: " + Reflection.getOrCreateKotlinClass(String.class).getSimpleName());
            } catch (ClassCastException e) {
                e.printStackTrace();
                return "unknown";
            }
        }

        @Override // p139il1Li.li11
        public final Boolean y() {
            String FINGERPRINT = Build.FINGERPRINT;
            Intrinsics.checkNotNullExpressionValue(FINGERPRINT, "FINGERPRINT");
            return Boolean.valueOf(StringsKt.contains$default((CharSequence) FINGERPRINT, (CharSequence) "generic", false, 2, (Object) null));
        }

        @Override // p139il1Li.li11
        /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
        public final String mo10973lL() {
            return this.f30669Ilil;
        }

        @Override // p139il1Li.li11
        public final String A() {
            String string = Locale.getDefault().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }

        @Override // p139il1Li.li11
        public final Long B() {
            return C1069.Ilil();
        }

        @Override // p139il1Li.li11
        public final Long D() {
            return C1069.I1I();
        }

        @Override // p139il1Li.li11
        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public final Long mo10964IiL() {
            return C1069.m10959IL();
        }

        @Override // p139il1Li.li11
        public final void Lil() {
            I11L.m10807LlIl();
            String str = Build.MANUFACTURER;
        }

        @Override // p139il1Li.li11
        public final Long LlLI1() {
            return Long.valueOf(Runtime.getRuntime().freeMemory());
        }

        @Override // p139il1Li.li11
        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public final Integer mo10971lLi1LL() {
            return Integer.valueOf(Runtime.getRuntime().availableProcessors());
        }

        @Override // p139il1Li.li11
        public final Long n() {
            return C1069.ILil();
        }

        @Override // p139il1Li.li11
        public final String t() {
            return I11L.m10822lIiI(System.currentTimeMillis() - SystemClock.elapsedRealtime());
        }

        @Override // p139il1Li.li11
        public final Long u() {
            return Long.valueOf(Runtime.getRuntime().totalMemory());
        }

        @Override // p139il1Li.li11
        public final String w() {
            return TimeZone.getDefault().getID();
        }

        @Override // p139il1Li.li11
        public final Long x() {
            return Long.valueOf(Runtime.getRuntime().maxMemory());
        }
    }

    public static final /* synthetic */ Long I1I() {
        return f30665IL1Iii.m10961lLi1LL();
    }

    public static final li11 IL1Iii(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        PackageInfo packageInfo = null;
        Intent intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        int intExtra = intentRegisterReceiver != null ? intentRegisterReceiver.getIntExtra("status", -1) : -1;
        boolean z = intExtra == 2 || intExtra == 5;
        double intExtra2 = ((double) ((intentRegisterReceiver != null ? intentRegisterReceiver.getIntExtra(AppLovinEventTypes.USER_COMPLETED_LEVEL, -1) : -1) * 100)) / ((double) (intentRegisterReceiver != null ? intentRegisterReceiver.getIntExtra("scale", -1) : -1));
        String strM10797ILLIi = I11L.m10797ILLIi(context);
        Intrinsics.checkNotNullExpressionValue(strM10797ILLIi, "getDeviceType(...)");
        String packageName = context.getPackageName();
        try {
            packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
        } catch (Exception unused) {
        }
        PackageInfo packageInfo2 = packageInfo;
        CharSequence applicationLabel = context.getPackageManager().getApplicationLabel(context.getApplicationInfo());
        Intrinsics.checkNotNullExpressionValue(applicationLabel, "getApplicationLabel(...)");
        boolean zM10805LIl = I11L.m10805LIl();
        llI lliIL1Iii = llI.f30634ILil.IL1Iii(context);
        String string = Settings.Secure.getString(context.getContentResolver(), "android_id");
        Point pointI1 = I11L.I1(context);
        Intrinsics.checkNotNullExpressionValue(pointI1, "getScreenSize(...)");
        return new IL1Iii(lliIL1Iii, intExtra2, pointI1, z, strM10797ILLIi, zM10805LIl, string, packageName, applicationLabel, packageInfo2);
    }

    public static final Long ILil() {
        if (!Intrinsics.areEqual(Environment.getExternalStorageState(), "mounted")) {
            return null;
        }
        StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
        return Long.valueOf(statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong());
    }

    public static final Long Ilil() {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        return Long.valueOf(statFs.getBlockCountLong() * statFs.getBlockSizeLong());
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static final Long m10959IL() {
        if (!Intrinsics.areEqual(Environment.getExternalStorageState(), "mounted")) {
            return null;
        }
        StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
        return Long.valueOf(statFs.getBlockCountLong() * statFs.getBlockSizeLong());
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final boolean m10960iILLL1() {
        Long lM10961lLi1LL = m10961lLi1LL();
        if (lM10961lLi1LL == null || lM10961lLi1LL.longValue() < 524288000) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final Long m10961lLi1LL() {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        return Long.valueOf(statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong());
    }
}
