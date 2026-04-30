package I1i;

import I1i.L11I;
import android.content.Context;
import android.content.SharedPreferences;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.crashlytics.internal.common.DeliveryMechanism;
import com.google.firebase.crashlytics.internal.concurrency.CrashlyticsWorkers;
import ii1.lLi1LL;
import java.util.Locale;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;
import lILi1lLl.iILLL1;
import org.json.JSONObject;
import p116il1L.AbstractC3393il;
import p116il1L.I1L11L;
import p116il1L.InterfaceC1060;
import p116il1L.iILLl;
import p116il1L.llI;
import p270I11.IiL;

/* JADX INFO: renamed from: I1i.L丨1丨1丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class L11I implements Ll1 {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final C1160il f21152I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Context f21153IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final lIiI f21154ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final ILil f21155Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final InterfaceC1060 f126IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final AtomicReference f127IiL;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final AtomicReference f128L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final llI f129iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final InterfaceC1159ILl f130lLi1LL;

    /* JADX INFO: renamed from: I1i.L丨1丨1丨I$IL1Iii */
    public class IL1Iii implements SuccessContinuation {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ CrashlyticsWorkers f21156IL1Iii;

        public IL1Iii(CrashlyticsWorkers crashlyticsWorkers) {
            this.f21156IL1Iii = crashlyticsWorkers;
        }

        @Override // com.google.android.gms.tasks.SuccessContinuation
        /* JADX INFO: renamed from: ILil, reason: merged with bridge method [inline-methods] */
        public Task then(Void r5) throws Throwable {
            JSONObject jSONObject = (JSONObject) this.f21156IL1Iii.network.I1I().submit(new Callable() { // from class: I1i.I丨iL
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    L11I.IL1Iii iL1Iii = this.f125ill;
                    return L11I.this.f130lLi1LL.IL1Iii(L11I.this.f21154ILil, true);
                }
            }).get();
            if (jSONObject != null) {
                lLi1LL lli1llILil = L11I.this.f21152I1I.ILil(jSONObject);
                L11I.this.f21155Ilil.I1I(lli1llILil.f21162I1I, jSONObject);
                L11I.this.m196llL1ii(jSONObject, "Loaded settings: ");
                L11I l11i = L11I.this;
                l11i.m195lIlii(l11i.f21154ILil.f135lLi1LL);
                L11I.this.f127IiL.set(lli1llILil);
                ((TaskCompletionSource) L11I.this.f128L11I.get()).trySetResult(lli1llILil);
            }
            return Tasks.forResult(null);
        }
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final lLi1LL m194lIiI(iILLL1 iilll1) throws Throwable {
        lLi1LL lli1ll = null;
        try {
            if (!iILLL1.SKIP_CACHE_LOOKUP.equals(iilll1)) {
                JSONObject jSONObjectILil = this.f21155Ilil.ILil();
                if (jSONObjectILil != null) {
                    lLi1LL lli1llILil = this.f21152I1I.ILil(jSONObjectILil);
                    if (lli1llILil == null) {
                        iILLL1.m12885lLi1LL().Ilil("Failed to parse cached settings data.", null);
                        return null;
                    }
                    m196llL1ii(jSONObjectILil, "Loaded cached settings: ");
                    long jIL1Iii = this.f126IL.IL1Iii();
                    if (!iILLL1.IGNORE_CACHE_EXPIRATION.equals(iilll1) && lli1llILil.IL1Iii(jIL1Iii)) {
                        iILLL1.m12885lLi1LL().m12889L11I("Cached settings have expired.");
                        return null;
                    }
                    try {
                        iILLL1.m12885lLi1LL().m12889L11I("Returning cached settings.");
                        return lli1llILil;
                    } catch (Exception e) {
                        e = e;
                        lli1ll = lli1llILil;
                        iILLL1.m12885lLi1LL().Ilil("Failed to get cached settings", e);
                        return lli1ll;
                    }
                }
                iILLL1.m12885lLi1LL().ILil("No cached settings data found.");
            }
            return null;
        } catch (Exception e2) {
            e = e2;
        }
    }

    @Override // I1i.Ll1
    public lLi1LL IL1Iii() {
        return (lLi1LL) this.f127IiL.get();
    }

    @Override // I1i.Ll1
    public Task ILil() {
        return ((TaskCompletionSource) this.f128L11I.get()).getTask();
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public final String m193ILl() {
        return AbstractC3393il.m10662llL1ii(this.f21153IL1Iii).getString("existing_instance_identifier", "");
    }

    public Task LlLI1(CrashlyticsWorkers crashlyticsWorkers) {
        return Lil(iILLL1.USE_CACHE, crashlyticsWorkers);
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public final boolean m195lIlii(String str) {
        SharedPreferences.Editor editorEdit = AbstractC3393il.m10662llL1ii(this.f21153IL1Iii).edit();
        editorEdit.putString("existing_instance_identifier", str);
        editorEdit.apply();
        return true;
    }

    public L11I(Context context, lIiI liii, InterfaceC1060 interfaceC1060, C1160il c1160il, ILil iLil, InterfaceC1159ILl interfaceC1159ILl, llI lli2) {
        AtomicReference atomicReference = new AtomicReference();
        this.f127IiL = atomicReference;
        this.f128L11I = new AtomicReference(new TaskCompletionSource());
        this.f21153IL1Iii = context;
        this.f21154ILil = liii;
        this.f126IL = interfaceC1060;
        this.f21152I1I = c1160il;
        this.f21155Ilil = iLil;
        this.f130lLi1LL = interfaceC1159ILl;
        this.f129iILLL1 = lli2;
        atomicReference.set(I1I.ILil(interfaceC1060));
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static L11I m188Ll1(Context context, String str, iILLl iilll, lLi1LL lli1ll, String str2, String str3, IiL iiL, llI lli2) {
        String strM10649iILLL1 = iilll.m10649iILLL1();
        I1L11L i1l11l = new I1L11L();
        return new L11I(context, new lIiI(str, iilll.m10646IiL(), iilll.m10648L11I(), iilll.m10652il(), iilll, AbstractC3393il.m10655IiL(AbstractC3393il.m10660lIiI(context), str, str3, str2), str3, str2, DeliveryMechanism.determineFrom(strM10649iILLL1).getId()), i1l11l, new C1160il(i1l11l), new ILil(iiL), new IL(String.format(Locale.US, "https://firebase-settings.crashlytics.com/spi/v2/platforms/android/gmp/%s/settings", str), lli1ll), lli2);
    }

    public boolean ILL() {
        return !m193ILl().equals(this.f21154ILil.f135lLi1LL);
    }

    public Task Lil(iILLL1 iilll1, CrashlyticsWorkers crashlyticsWorkers) throws Throwable {
        lLi1LL lli1llM194lIiI;
        if (!ILL() && (lli1llM194lIiI = m194lIiI(iilll1)) != null) {
            this.f127IiL.set(lli1llM194lIiI);
            ((TaskCompletionSource) this.f128L11I.get()).trySetResult(lli1llM194lIiI);
            return Tasks.forResult(null);
        }
        lLi1LL lli1llM194lIiI2 = m194lIiI(iILLL1.IGNORE_CACHE_EXPIRATION);
        if (lli1llM194lIiI2 != null) {
            this.f127IiL.set(lli1llM194lIiI2);
            ((TaskCompletionSource) this.f128L11I.get()).trySetResult(lli1llM194lIiI2);
        }
        return this.f129iILLL1.m10607L11I().onSuccessTask(crashlyticsWorkers.common, new IL1Iii(crashlyticsWorkers));
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public final void m196llL1ii(JSONObject jSONObject, String str) {
        iILLL1.m12885lLi1LL().ILil(str + jSONObject.toString());
    }
}
