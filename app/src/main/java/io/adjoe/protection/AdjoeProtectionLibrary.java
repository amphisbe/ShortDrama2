package io.adjoe.protection;

import android.content.Context;
import com.google.android.gms.fido.u2f.api.common.ClientData;
import com.safedk.android.analytics.events.a;
import iLiIi.C1;
import io.adjoe.protection.AdjoeProtectionLibrary;
import io.adjoe.protection.DeviceUtils;
import io.adjoe.protection.LlLI1;
import io.adjoe.protection.LlLLL;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public abstract class AdjoeProtectionLibrary {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static String f30462I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static LlLI1 f30463IL1Iii;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public static volatile boolean f30464ILL;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static String f30465ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public static String f30466Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static String f15836IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static IL1Iii f15837IiL;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static LlLLL f15838L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static CampaignType f15839iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static C1 f15840lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static volatile boolean f15841il;

    public enum CampaignType {
        ORGANIC("organic"),
        AFFILIATE("affiliate"),
        INCENT("incent"),
        NETWORK(a.d),
        NONE("none");

        private String a;

        CampaignType(String str) {
            this.a = str;
        }
    }

    public class I1I extends LlLLL.ILil {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ ILil f30467IL1Iii;

        public I1I(ILil iLil) {
            this.f30467IL1Iii = iLil;
        }

        @Override // io.adjoe.protection.LlLLL.ILil
        public final void IL1Iii(Exception exc) {
            ILil iLil = this.f30467IL1Iii;
            if (iLil != null) {
                iLil.onError(new AdjoeProtectionException("request verification error"));
            }
        }

        @Override // io.adjoe.protection.LlLLL.ILil
        public final void ILil(String str) {
            ILil iLil = this.f30467IL1Iii;
            if (iLil != null) {
                iLil.onSuccess(str);
            }
        }
    }

    public interface IL1Iii {
        void onError(Exception exc);

        void onFinished();
    }

    public interface ILil {
        void onError(Exception exc);

        void onSuccess(String str);
    }

    /* JADX INFO: renamed from: io.adjoe.protection.AdjoeProtectionLibrary$I丨L, reason: invalid class name */
    public class IL extends LlLI1.IL {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final /* synthetic */ String f30468I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ Context f30469IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ boolean f30470ILil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final /* synthetic */ C3399lIII f15842IL;

        public IL(Context context, boolean z, String str, C3399lIII c3399lIII) {
            this.f30469IL1Iii = context;
            this.f30470ILil = z;
            this.f30468I1I = str;
            this.f15842IL = c3399lIII;
        }

        public static /* synthetic */ void Ilil(JSONObject jSONObject, Context context, boolean z, String str, C3399lIII c3399lIII) {
            try {
                Long lValueOf = Long.valueOf(jSONObject.getLong(ClientData.KEY_CHALLENGE));
                RegisterTokenExtra registerTokenExtra = new RegisterTokenExtra();
                DeviceUtils.iILLL1 iilll1IL1Iii = DeviceUtils.IL1Iii(context, String.valueOf(lValueOf), registerTokenExtra, z);
                AdjoeProtectionLibrary.Ilil(context, str, new C3401LLlI1(lValueOf, iilll1IL1Iii.IL1Iii(), iilll1IL1Iii.ILil(), registerTokenExtra.udsNames), z);
            } catch (Throwable th) {
                if (th instanceof UnsatisfiedLinkError) {
                    AdjoeProtectionLibrary.f30463IL1Iii.Ilil("register_token_error", c3399lIII, th);
                } else {
                    AdjoeProtectionLibrary.f30463IL1Iii.Ilil("challenge_error", c3399lIII, th);
                }
                AdjoeProtectionLibrary.m10726lIiI(new AdjoeProtectionException("Prepare create error", th));
                AdjoeProtectionLibrary.f15841il = false;
            }
        }

        @Override // io.adjoe.protection.LlLI1.IL
        public final void I1I(final JSONObject jSONObject) {
            iLiIi.IL ilM10251IL = iLiIi.IL.m10251IL();
            final Context context = this.f30469IL1Iii;
            final boolean z = this.f30470ILil;
            final String str = this.f30468I1I;
            final C3399lIII c3399lIII = this.f15842IL;
            ilM10251IL.Ilil(new Runnable() { // from class: io.adjoe.protection.I丨L
                @Override // java.lang.Runnable
                public final void run() {
                    AdjoeProtectionLibrary.IL.Ilil(jSONObject, context, z, str, c3399lIII);
                }
            });
        }

        @Override // io.adjoe.protection.LlLI1.I1I
        public final void ILil(Exception exc) {
            AdjoeProtectionLibrary.f30463IL1Iii.Ilil("challenge_error", this.f15842IL, exc);
            AdjoeProtectionLibrary.m10726lIiI(new AdjoeProtectionException("Could not get register challenge", exc));
            AdjoeProtectionLibrary.f15841il = false;
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static void m10729lLi1LL(Context context, String str, boolean z) {
        f15841il = false;
        f30464ILL = true;
        if (f30464ILL && str != null && !str.isEmpty()) {
            String string = context.getSharedPreferences("adjoe-protection", 0).getString("uuid", "uuid");
            String packageName = context.getPackageName();
            f30466Ilil = packageName;
            f15838L11I = LlLLL.m10748iILLL1(context, f30463IL1Iii, new llI(string, f30462I1I, f30465ILil, f15836IL, packageName), f15840lLi1LL, Long.parseLong(str));
        }
        LlLLL llLLL = f15838L11I;
        if (llLLL == null) {
            return;
        }
        llLLL.ILL(context, z);
    }

    public static /* synthetic */ void ILL(Exception exc) {
        f15837IiL.onError(exc);
    }

    public static void Ilil(Context context, String str, C3401LLlI1 c3401LLlI1, boolean z) {
        f30463IL1Iii.ILil();
        if (f30464ILL) {
            String string = llL1ii.m10762IL(context, f30462I1I, f15836IL, str, c3401LLlI1, f15839iILLL1.a, f15840lLi1LL, z).toString();
            C3399lIII c3399lIIIIL1Iii = LL1IL.IL1Iii(context, new llI(context.getSharedPreferences("adjoe-protection", 0).getString("uuid", "uuid"), f30462I1I, f30465ILil, f15836IL, f30466Ilil), f15840lLi1LL);
            c3399lIIIIL1Iii.IL1Iii("event", "update");
            f30463IL1Iii.m10743L11I(string, new C3398ILl(c3399lIIIIL1Iii, context, z));
            return;
        }
        String string2 = llL1ii.ILil(context, f30462I1I, f15836IL, str, c3401LLlI1, f15839iILLL1.a, f15840lLi1LL, z).toString();
        C3399lIII c3399lIIIIL1Iii2 = LL1IL.IL1Iii(context, new llI("", f30462I1I, f30465ILil, f15836IL, f30466Ilil), f15840lLi1LL);
        c3399lIIIIL1Iii2.IL1Iii("event", "create");
        f30463IL1Iii.m10742IiL(string2, new Lil(c3399lIIIIL1Iii2, context, z));
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static /* synthetic */ void m10722IiL(Context context, boolean z, C3399lIII c3399lIII, String str) {
        f30465ILil = str;
        try {
            m10730il(context, str, z);
        } catch (Exception e) {
            f30463IL1Iii.Ilil("register_token_error", c3399lIII, e);
            m10726lIiI(new AdjoeProtectionException("Prepare advertisingId error", e));
            f15841il = false;
        }
    }

    public static /* synthetic */ void Lil() {
        f15837IiL.onFinished();
    }

    public static void LlLI1() {
        if (f15837IiL != null) {
            iLiIi.IL.m10251IL().Lil(new Runnable() { // from class: io.adjoe.protection.I1I
                @Override // java.lang.Runnable
                public final void run() {
                    AdjoeProtectionLibrary.Lil();
                }
            });
        }
    }

    public static void iIi1(String str) {
        f15836IL = str;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static void m10725iILLL1(final Context context, final boolean z) {
        final C3399lIII c3399lIIIIL1Iii = LL1IL.IL1Iii(context, new llI(context.getSharedPreferences("adjoe-protection", 0).getString("uuid", "uuid"), f30462I1I, f30465ILil, f15836IL, f30466Ilil), f15840lLi1LL);
        String str = f30465ILil;
        if (str == null) {
            DeviceUtils.m10733iILLL1(context, new DeviceUtils.ILil() { // from class: io.adjoe.protection.IL1Iii
                @Override // io.adjoe.protection.DeviceUtils.ILil
                public final void a(String str2) {
                    AdjoeProtectionLibrary.m10722IiL(context, z, c3399lIIIIL1Iii, str2);
                }
            });
            return;
        }
        try {
            m10730il(context, str, z);
        } catch (Exception e) {
            f30463IL1Iii.Ilil("register_token_error", c3399lIIIIL1Iii, e);
            m10726lIiI(new AdjoeProtectionException("Prepare advertisingId error", e));
            f15841il = false;
        }
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static void m10726lIiI(final Exception exc) {
        if (f15837IiL != null) {
            iLiIi.IL.m10251IL().Lil(new Runnable() { // from class: io.adjoe.protection.ILil
                @Override // java.lang.Runnable
                public final void run() {
                    AdjoeProtectionLibrary.ILL(exc);
                }
            });
        }
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public static void m10727lIlii(Context context, String str, ILil iLil) {
        LlLLL llLLL = f15838L11I;
        if (llLLL != null) {
            llLLL.m10756il(context, str, new I1I(iLil));
        } else if (iLil != null) {
            iLil.onError(new AdjoeProtectionException("not initialized"));
        }
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public static synchronized void m10728llL1ii(Context context, String str, String str2, String str3, CampaignType campaignType, boolean z, IL1Iii iL1Iii) {
        String str4;
        Throwable thI1I;
        if (f15841il) {
            if (iL1Iii != null) {
                iL1Iii.onError(new AdjoeProtectionException("already initializing"));
            }
            return;
        }
        f30462I1I = str2;
        f30463IL1Iii = LlLI1.IL1Iii(str);
        f15839iILLL1 = campaignType;
        f15837IiL = iL1Iii;
        String string = context.getSharedPreferences("adjoe-protection", 0).getString("uuid", "uuid");
        String packageName = context.getPackageName();
        f30466Ilil = packageName;
        llI lli2 = new llI(string, f30462I1I, f30465ILil, f15836IL, packageName);
        Throwable th = DeviceUtils.f30471IL1Iii;
        try {
            str4 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (Throwable unused) {
            str4 = null;
        }
        C1 c1 = new C1(str3, str4);
        f15840lLi1LL = c1;
        C3399lIII c3399lIIIIL1Iii = LL1IL.IL1Iii(context, lli2, c1);
        f30463IL1Iii.m10741IL("init_started", c3399lIIIIL1Iii);
        f15841il = true;
        try {
            thI1I = DeviceUtils.I1I();
        } catch (Exception e) {
            f30463IL1Iii.Ilil("init_error", c3399lIIIIL1Iii, e);
            f15841il = false;
            if (e instanceof AdjoeProtectionNativeException) {
                throw e;
            }
            if (iL1Iii != null) {
                iL1Iii.onError(new AdjoeProtectionException("Init error", e));
            }
        }
        if (thI1I == null) {
            m10725iILLL1(context, z);
        } else {
            f30463IL1Iii.Ilil("init_error", c3399lIIIIL1Iii, thI1I);
            f15841il = false;
            throw new AdjoeProtectionNativeException(thI1I);
        }
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static void m10730il(Context context, String str, boolean z) {
        f30463IL1Iii.I1I(new IL(context, z, str, LL1IL.IL1Iii(context, new llI(context.getSharedPreferences("adjoe-protection", 0).getString("uuid", "uuid"), f30462I1I, str, f15836IL, f30466Ilil), f15840lLi1LL)));
    }

    public static void iIlLiL(Context context, boolean z) {
        AbstractC1067.IL1Iii(context, z);
    }
}
