package p017IiLi;

import androidx.webkit.ProxyConfig;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.p086firebaseauthapi.zzag;
import com.google.android.gms.internal.p086firebaseauthapi.zzagm;
import com.google.android.gms.tasks.Task;
import com.google.android.recaptcha.RecaptchaAction;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.lLi1LL;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: Ii丨丨Li.I丨Ii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class IIi {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public zzagm f21464I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Object f21465IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final Map f21466ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public FirebaseAuth f21467Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public lLi1LL f326IL;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public iILLl f327lLi1LL;

    public IIi(lLi1LL lli1ll, FirebaseAuth firebaseAuth) {
        this(lli1ll, firebaseAuth, new L1l());
    }

    public IIi(lLi1LL lli1ll, FirebaseAuth firebaseAuth, iILLl iilll) {
        this.f21465IL1Iii = new Object();
        this.f21466ILil = new HashMap();
        this.f326IL = lli1ll;
        this.f21467Ilil = firebaseAuth;
        this.f327lLi1LL = iilll;
    }

    public static /* synthetic */ void I1I(IIi iIi, zzagm zzagmVar, Task task, String str) {
        synchronized (iIi.f21465IL1Iii) {
            iIi.f21464I1I = zzagmVar;
            iIi.f21466ILil.put(str, task);
        }
    }

    public final boolean Ilil(String str) {
        boolean z;
        synchronized (this.f21465IL1Iii) {
            try {
                zzagm zzagmVar = this.f21464I1I;
                z = zzagmVar != null && zzagmVar.zzc(str);
            } finally {
            }
        }
        return z;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final Task m448lLi1LL(String str) {
        Task task;
        synchronized (this.f21465IL1Iii) {
            task = (Task) this.f21466ILil.get(str);
        }
        return task;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static String m446iILLL1(String str) {
        if (zzag.zzc(str)) {
            return ProxyConfig.MATCH_ALL_SCHEMES;
        }
        return str;
    }

    public final Task IL1Iii(String str, Boolean bool) {
        Task taskM448lLi1LL;
        String strM446iILLL1 = m446iILLL1(str);
        if (!bool.booleanValue() && (taskM448lLi1LL = m448lLi1LL(strM446iILLL1)) != null) {
            return taskM448lLi1LL;
        }
        return this.f21467Ilil.iIi1("RECAPTCHA_ENTERPRISE").continueWithTask(new C1171ill(this, strM446iILLL1));
    }

    public final Task ILil(String str, Boolean bool, RecaptchaAction recaptchaAction) {
        String strM446iILLL1 = m446iILLL1(str);
        Task taskM448lLi1LL = m448lLi1LL(strM446iILLL1);
        if (bool.booleanValue() || taskM448lLi1LL == null) {
            taskM448lLi1LL = IL1Iii(strM446iILLL1, bool);
        }
        return taskM448lLi1LL.continueWithTask(new LIll(this, recaptchaAction));
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final boolean m447IL(String str) {
        String strZzb;
        Preconditions.checkNotNull(str);
        zzagm zzagmVar = this.f21464I1I;
        if (zzagmVar == null || (strZzb = zzagmVar.zzb(str)) == null) {
            return false;
        }
        return strZzb.equals("AUDIT");
    }
}
