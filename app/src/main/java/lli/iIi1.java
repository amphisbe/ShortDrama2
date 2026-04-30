package lLi;

import LLL1.IL;
import LLL1.IL1Iii;
import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzdy;
import com.google.android.gms.measurement.AppMeasurement;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.firebase.ILil;
import com.google.firebase.lLi1LL;
import il.C3388ILl;
import il.L11I;
import il.Ll1;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import lLi.lIlii;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class iIi1 implements lIlii {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static volatile lIlii f31163I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final AppMeasurementSdk f31164IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final Map f31165ILil;

    public class IL1Iii implements lIlii.IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ String f31166IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ iIi1 f31167ILil;

        public IL1Iii(iIi1 iii1, String str) {
            this.f31166IL1Iii = str;
            this.f31167ILil = iii1;
        }
    }

    public static /* synthetic */ void Ilil(LLL1.IL1Iii iL1Iii) {
        throw null;
    }

    @Override // lLi.lIlii
    public void IL1Iii(String str, String str2, Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        if (L11I.m10552iILLL1(str) && L11I.I1I(str2, bundle) && L11I.Ilil(str, str2, bundle)) {
            L11I.ILil(str, str2, bundle);
            this.f31164IL1Iii.logEvent(str, str2, bundle);
        }
    }

    public iIi1(AppMeasurementSdk appMeasurementSdk) {
        Preconditions.checkNotNull(appMeasurementSdk);
        this.f31164IL1Iii = appMeasurementSdk;
        this.f31165ILil = new ConcurrentHashMap();
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static lIlii m13020IL(lLi1LL lli1ll, Context context, IL il2) {
        Preconditions.checkNotNull(lli1ll);
        Preconditions.checkNotNull(context);
        Preconditions.checkNotNull(il2);
        Preconditions.checkNotNull(context.getApplicationContext());
        if (f31163I1I == null) {
            synchronized (iIi1.class) {
                try {
                    if (f31163I1I == null) {
                        Bundle bundle = new Bundle(1);
                        if (lli1ll.I11L()) {
                            il2.IL1Iii(ILil.class, new Executor() { // from class: lLi.iIlLiL
                                @Override // java.util.concurrent.Executor
                                public final void execute(Runnable runnable) {
                                    runnable.run();
                                }
                            }, new LLL1.ILil() { // from class: lLi.I11li1
                                @Override // LLL1.ILil
                                public final void IL1Iii(IL1Iii iL1Iii) {
                                    iIi1.Ilil(iL1Iii);
                                }
                            });
                            bundle.putBoolean("dataCollectionDefaultEnabled", lli1ll.m6757lL());
                        }
                        f31163I1I = new iIi1(zzdy.zza(context, (String) null, (String) null, (String) null, bundle).zzb());
                    }
                } finally {
                }
            }
        }
        return f31163I1I;
    }

    @Override // lLi.lIlii
    public lIlii.IL1Iii I1I(String str, lIlii.ILil iLil) {
        Object c3388ILl;
        Preconditions.checkNotNull(iLil);
        if (!L11I.m10552iILLL1(str) || m13021lLi1LL(str)) {
            return null;
        }
        AppMeasurementSdk appMeasurementSdk = this.f31164IL1Iii;
        if (AppMeasurement.FIAM_ORIGIN.equals(str)) {
            c3388ILl = new Ll1(appMeasurementSdk, iLil);
        } else if ("clx".equals(str)) {
            c3388ILl = new C3388ILl(appMeasurementSdk, iLil);
        } else {
            c3388ILl = null;
        }
        if (c3388ILl == null) {
            return null;
        }
        this.f31165ILil.put(str, c3388ILl);
        return new IL1Iii(this, str);
    }

    @Override // lLi.lIlii
    public void ILil(String str, String str2, Object obj) {
        if (!L11I.m10552iILLL1(str) || !L11I.m10551IL(str, str2)) {
            return;
        }
        this.f31164IL1Iii.setUserProperty(str, str2, obj);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final boolean m13021lLi1LL(String str) {
        if (!str.isEmpty() && this.f31165ILil.containsKey(str) && this.f31165ILil.get(str) != null) {
            return true;
        }
        return false;
    }
}
