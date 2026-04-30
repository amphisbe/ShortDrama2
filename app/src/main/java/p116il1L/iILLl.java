package p116il1L;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.crashlytics.internal.common.FirebaseInstallationId;
import com.google.firebase.crashlytics.internal.concurrency.CrashlyticsWorkers;
import java.util.Locale;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import lILi1lLl.iILLL1;
import p104iLiliI.IiL;
import p104iLiliI.Ll1;
import p116il1L.IIi;

/* JADX INFO: renamed from: il1L丨.丨iI丨丨LLl, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class iILLl implements IIi {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final String f30399I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final LIll f30400IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final Context f30401ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final llI f30402Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final IiL f15765IL;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public IIi.IL1Iii f15766lLi1LL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static final Pattern f15764iILLL1 = Pattern.compile("[^\\p{Alnum}]");

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static final String f15763IiL = Pattern.quote("/");

    @Override // p116il1L.IIi
    public synchronized IIi.IL1Iii IL1Iii() {
        if (!m10644ILl()) {
            return this.f15766lLi1LL;
        }
        iILLL1.m12885lLi1LL().m12889L11I("Determining Crashlytics installation ID...");
        SharedPreferences sharedPreferencesM10662llL1ii = AbstractC3393il.m10662llL1ii(this.f30401ILil);
        String string = sharedPreferencesM10662llL1ii.getString("firebase.installation.id", null);
        iILLL1.m12885lLi1LL().m12889L11I("Cached Firebase Installation ID: " + string);
        if (this.f30402Ilil.m10605IL()) {
            FirebaseInstallationId firebaseInstallationIdM10645IL = m10645IL(false);
            iILLL1.m12885lLi1LL().m12889L11I("Fetched Firebase Installation ID: " + firebaseInstallationIdM10645IL.getFid());
            if (firebaseInstallationIdM10645IL.getFid() == null) {
                firebaseInstallationIdM10645IL = new FirebaseInstallationId(string == null ? I1I() : string, null);
            }
            if (Objects.equals(firebaseInstallationIdM10645IL.getFid(), string)) {
                this.f15766lLi1LL = IIi.IL1Iii.IL1Iii(m10647Ll1(sharedPreferencesM10662llL1ii), firebaseInstallationIdM10645IL);
            } else {
                this.f15766lLi1LL = IIi.IL1Iii.IL1Iii(ILil(firebaseInstallationIdM10645IL.getFid(), sharedPreferencesM10662llL1ii), firebaseInstallationIdM10645IL);
            }
        } else if (ILL(string)) {
            this.f15766lLi1LL = IIi.IL1Iii.ILil(m10647Ll1(sharedPreferencesM10662llL1ii));
        } else {
            this.f15766lLi1LL = IIi.IL1Iii.ILil(ILil(I1I(), sharedPreferencesM10662llL1ii));
        }
        iILLL1.m12885lLi1LL().m12889L11I("Install IDs: " + this.f15766lLi1LL);
        return this.f15766lLi1LL;
    }

    public final synchronized String ILil(String str, SharedPreferences sharedPreferences) {
        String strIlil;
        strIlil = Ilil(UUID.randomUUID().toString());
        iILLL1.m12885lLi1LL().m12889L11I("Created new Crashlytics installation ID: " + strIlil + " for FID: " + str);
        sharedPreferences.edit().putString("crashlytics.installation.id", strIlil).putString("firebase.installation.id", str).apply();
        return strIlil;
    }

    public static String I1I() {
        return "SYN_" + UUID.randomUUID().toString();
    }

    public static boolean ILL(String str) {
        return str != null && str.startsWith("SYN_");
    }

    public static String Ilil(String str) {
        return f15764iILLL1.matcher(str).replaceAll("").toLowerCase(Locale.US);
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public final boolean m10644ILl() {
        IIi.IL1Iii iL1Iii = this.f15766lLi1LL;
        if (iL1Iii != null) {
            return iL1Iii.Ilil() == null && this.f30402Ilil.m10605IL();
        }
        return true;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public String m10646IiL() {
        return String.format(Locale.US, "%s/%s", m10650lIiI(Build.MANUFACTURER), m10650lIiI(Build.MODEL));
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final String m10647Ll1(SharedPreferences sharedPreferences) {
        return sharedPreferences.getString("crashlytics.installation.id", null);
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public String m10648L11I() {
        return m10650lIiI(Build.VERSION.INCREMENTAL);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public String m10649iILLL1() {
        return this.f30400IL1Iii.IL1Iii(this.f30401ILil);
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final String m10650lIiI(String str) {
        return str.replaceAll(f15763IiL, "");
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public String m10651lLi1LL() {
        return this.f30399I1I;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public String m10652il() {
        return m10650lIiI(Build.VERSION.RELEASE);
    }

    public iILLl(Context context, String str, IiL iiL, llI lli2) {
        if (context != null) {
            if (str != null) {
                this.f30401ILil = context;
                this.f30399I1I = str;
                this.f15765IL = iiL;
                this.f30402Ilil = lli2;
                this.f30400IL1Iii = new LIll();
                return;
            }
            throw new IllegalArgumentException("appIdentifier must not be null");
        }
        throw new IllegalArgumentException("appContext must not be null");
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public FirebaseInstallationId m10645IL(boolean z) {
        String strILil;
        CrashlyticsWorkers.checkNotMainThread();
        String str = null;
        if (z) {
            try {
                strILil = ((Ll1) Tasks.await(this.f15765IL.IL1Iii(false), 10000L, TimeUnit.MILLISECONDS)).ILil();
            } catch (Exception e) {
                iILLL1.m12885lLi1LL().m12888Ll1("Error getting Firebase authentication token.", e);
                strILil = null;
            }
        } else {
            strILil = null;
        }
        try {
            str = (String) Tasks.await(this.f15765IL.getId(), 10000L, TimeUnit.MILLISECONDS);
        } catch (Exception e2) {
            iILLL1.m12885lLi1LL().m12888Ll1("Error getting Firebase installation id.", e2);
        }
        return new FirebaseInstallationId(str, strILil);
    }
}
