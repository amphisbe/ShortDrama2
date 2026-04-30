package com.google.firebase.auth;

import LLlIiil.IL;
import LLlIiil.L1l;
import LLlIiil.Lil;
import LLlIiil.iILLL1;
import LLlIiil.iILLl;
import LLlIiil.l1IIi1;
import LLlIiil.llI;
import android.text.TextUtils;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.p086firebaseauthapi.zzabj;
import com.google.android.gms.internal.p086firebaseauthapi.zzadg;
import com.google.android.gms.internal.p086firebaseauthapi.zzadn;
import com.google.android.gms.internal.p086firebaseauthapi.zzadx;
import com.google.android.gms.internal.p086firebaseauthapi.zzaer;
import com.google.android.gms.internal.p086firebaseauthapi.zzag;
import com.google.android.gms.internal.p086firebaseauthapi.zzagl;
import com.google.android.gms.internal.p086firebaseauthapi.zzagz;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.android.recaptcha.RecaptchaAction;
import com.google.firebase.FirebaseException;
import com.google.firebase.auth.PhoneAuthProvider;
import com.google.firebase.auth.internal.zzao;
import com.google.firebase.lLi1LL;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import p017IiLi.C0015;
import p017IiLi.I11li1;
import p017IiLi.IIi;
import p017IiLi.IiL;
import p017IiLi.LIl;
import p017IiLi.LLL;
import p017IiLi.LlIl;
import p017IiLi.i1;
import p017IiLi.iI1iI;
import p017IiLi.l;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class FirebaseAuth implements p017IiLi.ILil {

    /* JADX INFO: renamed from: I11L, reason: collision with root package name */
    public final Ilii.I1I f26752I11L;

    /* JADX INFO: renamed from: I11li1, reason: collision with root package name */
    public final p017IiLi.I1I f26753I11li1;

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final List f26754I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final lLi1LL f26755IL1Iii;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public String f26756ILL;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final List f26757ILil;

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public final RecaptchaAction f7216ILl;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final zzabj f26758Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final List f7217IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final Object f7218IiL;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public final RecaptchaAction f26759Lil;

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public final RecaptchaAction f26760LlLI1;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public IIi f7219Ll1;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public String f7220L11I;

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public final Executor f7221LlLLL;

    /* JADX INFO: renamed from: iIi1, reason: collision with root package name */
    public final LlIl f26761iIi1;

    /* JADX INFO: renamed from: iIlLiL, reason: collision with root package name */
    public final iI1iI f26762iIlLiL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final IiL f7222iILLL1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final RecaptchaAction f7223lIiI;

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public String f7224lIII;

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public final RecaptchaAction f7225lIlii;

    /* JADX INFO: renamed from: llliI, reason: collision with root package name */
    public C0015 f26763llliI;

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public final RecaptchaAction f7226llL1ii;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public FirebaseUser f7227lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final Object f7228il;

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public final Ilii.I1I f7229lL;

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public final Executor f7230l;

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public final Executor f72311;

    public class IL1Iii implements LIl {
        public IL1Iii() {
        }

        @Override // p017IiLi.LIl
        public final void IL1Iii(zzagl zzaglVar, FirebaseUser firebaseUser) {
            Preconditions.checkNotNull(zzaglVar);
            Preconditions.checkNotNull(firebaseUser);
            firebaseUser.ill1LI1l(zzaglVar);
            FirebaseAuth.this.LL1IL(firebaseUser, zzaglVar, true);
        }
    }

    public class ILil implements I11li1, LIl {
        public ILil() {
        }

        @Override // p017IiLi.LIl
        public final void IL1Iii(zzagl zzaglVar, FirebaseUser firebaseUser) {
            Preconditions.checkNotNull(zzaglVar);
            Preconditions.checkNotNull(firebaseUser);
            firebaseUser.ill1LI1l(zzaglVar);
            FirebaseAuth.this.m6461L111(firebaseUser, zzaglVar, true, true);
        }

        @Override // p017IiLi.I11li1
        public final void zza(Status status) {
            if (status.getStatusCode() != 17011 && status.getStatusCode() != 17021 && status.getStatusCode() != 17005 && status.getStatusCode() != 17091) {
                return;
            }
            FirebaseAuth.this.m6468lIiI();
        }
    }

    public FirebaseAuth(lLi1LL lli1ll, Ilii.I1I i1i, Ilii.I1I i1i2, Executor executor, Executor executor2, Executor executor3, ScheduledExecutorService scheduledExecutorService, Executor executor4) {
        this(lli1ll, new zzabj(lli1ll, executor2, scheduledExecutorService), new LlIl(lli1ll.m6751Ll1(), lli1ll.m6755llL1ii()), iI1iI.m464IL(), p017IiLi.I1I.IL1Iii(), i1i, i1i2, executor, executor2, executor3, executor4);
    }

    @NonNull
    @Keep
    public static FirebaseAuth getInstance() {
        return (FirebaseAuth) lLi1LL.m6748lIiI().m6756il(FirebaseAuth.class);
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public final void m6461L111(FirebaseUser firebaseUser, zzagl zzaglVar, boolean z, boolean z2) {
        m6451lIII(this, firebaseUser, zzaglVar, true, z2);
    }

    public final void LL1IL(FirebaseUser firebaseUser, zzagl zzaglVar, boolean z) {
        m6461L111(firebaseUser, zzaglVar, true, false);
    }

    public final synchronized C0015 iIilII1() {
        return i1(this);
    }

    public final synchronized IIi llI() {
        return this.f7219Ll1;
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public final synchronized void m6475l(IIi iIi) {
        this.f7219Ll1 = iIi;
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public static void m6447LlLLL(FirebaseAuth firebaseAuth, FirebaseUser firebaseUser) {
        if (firebaseUser != null) {
            firebaseUser.mo6481iiIIi11();
        }
        firebaseAuth.f7221LlLLL.execute(new iILLl(firebaseAuth));
    }

    public static C0015 i1(FirebaseAuth firebaseAuth) {
        if (firebaseAuth.f26763llliI == null) {
            firebaseAuth.f26763llliI = new C0015((lLi1LL) Preconditions.checkNotNull(firebaseAuth.f26755IL1Iii));
        }
        return firebaseAuth.f26763llliI;
    }

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public static void m6450l1IIi1(FirebaseAuth firebaseAuth, FirebaseUser firebaseUser) {
        if (firebaseUser != null) {
            firebaseUser.mo6481iiIIi11();
        }
        firebaseAuth.f7221LlLLL.execute(new l1IIi1(firebaseAuth, new p228LillIL.ILil(firebaseUser != null ? firebaseUser.zzd() : null)));
    }

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public static void m6454LLlI1(com.google.firebase.auth.ILil iLil) {
        String strCheckNotEmpty;
        String phoneNumber;
        if (!iLil.LlLI1()) {
            FirebaseAuth firebaseAuthM6488IL = iLil.m6488IL();
            String strCheckNotEmpty2 = Preconditions.checkNotEmpty(iLil.ILL());
            if (iLil.m6492iILLL1() == null && zzaer.zza(strCheckNotEmpty2, iLil.m6489IiL(), iLil.ILil(), iLil.m6490Ll1())) {
                return;
            }
            firebaseAuthM6488IL.f26753I11li1.ILil(firebaseAuthM6488IL, strCheckNotEmpty2, iLil.ILil(), firebaseAuthM6488IL.m6472li11(), iLil.m6493lIiI(), iLil.Lil(), firebaseAuthM6488IL.f26760LlLI1).addOnCompleteListener(new llI(firebaseAuthM6488IL, iLil, strCheckNotEmpty2));
            return;
        }
        FirebaseAuth firebaseAuthM6488IL2 = iLil.m6488IL();
        zzao zzaoVar = (zzao) Preconditions.checkNotNull(iLil.m6494lLi1LL());
        if (zzaoVar.zzd()) {
            phoneNumber = Preconditions.checkNotEmpty(iLil.ILL());
            strCheckNotEmpty = phoneNumber;
        } else {
            PhoneMultiFactorInfo phoneMultiFactorInfo = (PhoneMultiFactorInfo) Preconditions.checkNotNull(iLil.m6491L11I());
            strCheckNotEmpty = Preconditions.checkNotEmpty(phoneMultiFactorInfo.mo6497LlLiLL());
            phoneNumber = phoneMultiFactorInfo.getPhoneNumber();
        }
        if (iLil.m6492iILLL1() == null || !zzaer.zza(strCheckNotEmpty, iLil.m6489IiL(), iLil.ILil(), iLil.m6490Ll1())) {
            firebaseAuthM6488IL2.f26753I11li1.ILil(firebaseAuthM6488IL2, phoneNumber, iLil.ILil(), firebaseAuthM6488IL2.m6472li11(), iLil.m6493lIiI(), iLil.Lil(), zzaoVar.zzd() ? firebaseAuthM6488IL2.f7226llL1ii : firebaseAuthM6488IL2.f7225lIlii).addOnCompleteListener(new lLi1LL(firebaseAuthM6488IL2, iLil, strCheckNotEmpty));
        }
    }

    public lLi1LL I1I() {
        return this.f26755IL1Iii;
    }

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final void m6456I1L11L() {
        Preconditions.checkNotNull(this.f26761iIi1);
        FirebaseUser firebaseUser = this.f7227lLi1LL;
        if (firebaseUser != null) {
            LlIl llIl2 = this.f26761iIi1;
            Preconditions.checkNotNull(firebaseUser);
            llIl2.Ilil(String.format("com.google.firebase.auth.GET_TOKEN_RESPONSE.%s", firebaseUser.mo6481iiIIi11()));
            this.f7227lLi1LL = null;
        }
        this.f26761iIi1.Ilil("com.google.firebase.auth.FIREBASE_USER");
        m6450l1IIi1(this, null);
        m6447LlLLL(this, null);
    }

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final Executor m6457IIiI() {
        return this.f72311;
    }

    public Task ILil(boolean z) {
        return m6469lIlii(this.f7227lLi1LL, z);
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public void m6458ILl() {
        synchronized (this.f7218IiL) {
            this.f7220L11I = zzadx.zza();
        }
    }

    public String Ilil() {
        return this.f7224lIII;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public FirebaseUser m6459IL() {
        return this.f7227lLi1LL;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public String m6460IiL() {
        String str;
        synchronized (this.f7228il) {
            str = this.f26756ILL;
        }
        return str;
    }

    public final Executor LLL() {
        return this.f7221LlLLL;
    }

    public final Task Lil() {
        return this.f26758Ilil.zza();
    }

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final Executor m6463LlIl() {
        return this.f7230l;
    }

    public final Task LlLI1(EmailAuthCredential emailAuthCredential, FirebaseUser firebaseUser, boolean z) {
        return new I1I(this, z, firebaseUser, emailAuthCredential).I1I(this, this.f26756ILL, this.f7223lIiI, "EMAIL_PASSWORD_PROVIDER");
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public String m6466L11I() {
        FirebaseUser firebaseUser = this.f7227lLi1LL;
        if (firebaseUser == null) {
            return null;
        }
        return firebaseUser.mo6481iiIIi11();
    }

    public final Task iIi1(String str) {
        return this.f26758Ilil.zza(this.f26756ILL, str);
    }

    public final Task iIlLiL(String str, String str2, String str3, FirebaseUser firebaseUser, boolean z) {
        return new C2059il(this, str, z, firebaseUser, str2, str3).I1I(this, str3, this.f7216ILl, "EMAIL_PASSWORD_PROVIDER");
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public String m6467iILLL1() {
        String str;
        synchronized (this.f7218IiL) {
            str = this.f7220L11I;
        }
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [Ii丨丨Li.LLL, LLlIiil.L丨1l] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public final Task m6469lIlii(FirebaseUser firebaseUser, boolean z) {
        if (firebaseUser == null) {
            return Tasks.forException(zzadg.zza(new Status(17495)));
        }
        zzagl zzaglVarMo6480iIl1il = firebaseUser.mo6480iIl1il();
        return (!zzaglVarMo6480iIl1il.zzg() || z) ? this.f26758Ilil.zza(this.f26755IL1Iii, firebaseUser, zzaglVarMo6480iIl1il.zzd(), (LLL) new L1l(this)) : Tasks.forResult(l.IL1Iii(zzaglVarMo6480iIl1il.zzc()));
    }

    public final PhoneAuthProvider.IL1Iii llliI(String str, PhoneAuthProvider.IL1Iii iL1Iii) {
        return (this.f7222iILLL1.m449IL() && str != null && str.equals(this.f7222iILLL1.IL1Iii())) ? new IiL(this, iL1Iii) : iL1Iii;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public iILLL1 m6471lLi1LL() {
        return this.f7222iILLL1;
    }

    /* JADX INFO: renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public final Ilii.I1I m6473iILLl() {
        return this.f7229lL;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public Task m6474il() {
        if (this.f7219Ll1 == null) {
            this.f7219Ll1 = new IIi(this.f26755IL1Iii, this);
        }
        return this.f7219Ll1.IL1Iii(this.f26756ILL, Boolean.FALSE).continueWithTask(new Lil(this));
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public final void m6476(com.google.firebase.auth.ILil iLil, i1 i1Var) {
        com.google.firebase.auth.ILil iLil2;
        long jLongValue = iLil.m6495il().longValue();
        if (jLongValue < 0 || jLongValue > 120) {
            throw new IllegalArgumentException("We only support 0-120 seconds for sms-auto-retrieval timeout");
        }
        String strCheckNotEmpty = Preconditions.checkNotEmpty(iLil.ILL());
        String strI1I = i1Var.I1I();
        String strILil = i1Var.ILil();
        String strMo461IL = i1Var.mo461IL();
        if (zzag.zzc(strI1I) && llI() != null && llI().m447IL("PHONE_PROVIDER")) {
            strI1I = "NO_RECAPTCHA";
        }
        String str = strI1I;
        zzagz zzagzVar = new zzagz(strCheckNotEmpty, jLongValue, iLil.m6492iILLL1() != null, this.f7220L11I, this.f26756ILL, strMo461IL, strILil, str, m6472li11());
        PhoneAuthProvider.IL1Iii iL1IiiLlliI = llliI(strCheckNotEmpty, iLil.m6489IiL());
        if (TextUtils.isEmpty(i1Var.mo461IL())) {
            iLil2 = iLil;
            iL1IiiLlliI = I11L(iLil2, iL1IiiLlliI, i1.IL1Iii().mo463IL(strMo461IL).I1I(str).ILil(strILil).IL1Iii());
        } else {
            iLil2 = iLil;
        }
        this.f26758Ilil.zza(this.f26755IL1Iii, zzagzVar, iL1IiiLlliI, iLil2.ILil(), iLil2.m6490Ll1());
    }

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final Ilii.I1I m6477() {
        return this.f26752I11L;
    }

    @NonNull
    @Keep
    public static FirebaseAuth getInstance(@NonNull lLi1LL lli1ll) {
        return (FirebaseAuth) lli1ll.m6756il(FirebaseAuth.class);
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public static void m6451lIII(FirebaseAuth firebaseAuth, FirebaseUser firebaseUser, zzagl zzaglVar, boolean z, boolean z2) {
        boolean z3;
        boolean z4;
        Preconditions.checkNotNull(firebaseUser);
        Preconditions.checkNotNull(zzaglVar);
        boolean z5 = false;
        boolean z6 = true;
        if (firebaseAuth.f7227lLi1LL != null && firebaseUser.mo6481iiIIi11().equals(firebaseAuth.f7227lLi1LL.mo6481iiIIi11())) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3 || !z2) {
            FirebaseUser firebaseUser2 = firebaseAuth.f7227lLi1LL;
            if (firebaseUser2 == null) {
                z5 = true;
            } else {
                boolean zEquals = firebaseUser2.mo6480iIl1il().zzc().equals(zzaglVar.zzc());
                if (z3 && zEquals) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                if (!z3) {
                    z5 = true;
                }
                z6 = z4;
            }
            Preconditions.checkNotNull(firebaseUser);
            if (firebaseAuth.f7227lLi1LL != null && firebaseUser.mo6481iiIIi11().equals(firebaseAuth.m6466L11I())) {
                firebaseAuth.f7227lLi1LL.I1IILIIL(firebaseUser.mo6479LlLiLL());
                if (!firebaseUser.I1()) {
                    firebaseAuth.f7227lLi1LL.mo6483lIIiIlL();
                }
                List listIL1Iii = firebaseUser.iI().IL1Iii();
                List listLiL1 = firebaseUser.LiL1();
                firebaseAuth.f7227lLi1LL.LI11(listIL1Iii);
                firebaseAuth.f7227lLi1LL.mo6484i11LL(listLiL1);
            } else {
                firebaseAuth.f7227lLi1LL = firebaseUser;
            }
            if (z) {
                firebaseAuth.f26761iIi1.m460lLi1LL(firebaseAuth.f7227lLi1LL);
            }
            if (z6) {
                FirebaseUser firebaseUser3 = firebaseAuth.f7227lLi1LL;
                if (firebaseUser3 != null) {
                    firebaseUser3.ill1LI1l(zzaglVar);
                }
                m6450l1IIi1(firebaseAuth, firebaseAuth.f7227lLi1LL);
            }
            if (z5) {
                m6447LlLLL(firebaseAuth, firebaseAuth.f7227lLi1LL);
            }
            if (z) {
                firebaseAuth.f26761iIi1.m458IL(firebaseUser, zzaglVar);
            }
            FirebaseUser firebaseUser4 = firebaseAuth.f7227lLi1LL;
            if (firebaseUser4 != null) {
                i1(firebaseAuth).Ilil(firebaseUser4.mo6480iIl1il());
            }
        }
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public static void m64551(final FirebaseException firebaseException, com.google.firebase.auth.ILil iLil, String str) {
        final PhoneAuthProvider.IL1Iii iL1IiiZza = zzaer.zza(str, iLil.m6489IiL(), null);
        iLil.m6490Ll1().execute(new Runnable() { // from class: LLlIiil.丨丨
            @Override // java.lang.Runnable
            public final void run() {
                iL1IiiZza.onVerificationFailed(firebaseException);
            }
        });
    }

    public final PhoneAuthProvider.IL1Iii I11L(com.google.firebase.auth.ILil iLil, PhoneAuthProvider.IL1Iii iL1Iii, i1 i1Var) {
        if (iLil.m6493lIiI()) {
            return iL1Iii;
        }
        return new iILLL1(this, iLil, i1Var, iL1Iii);
    }

    @Override // p017IiLi.ILil
    public void IL1Iii(p017IiLi.IL1Iii iL1Iii) {
        Preconditions.checkNotNull(iL1Iii);
        this.f26754I1I.add(iL1Iii);
        iIilII1().I1I(this.f26754I1I.size());
    }

    public void ILL(String str) {
        Preconditions.checkNotEmpty(str);
        synchronized (this.f7228il) {
            this.f26756ILL = str;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [Ii丨丨Li.LLL, com.google.firebase.auth.FirebaseAuth$ILil] */
    /* JADX WARN: Type inference failed for: r5v1, types: [Ii丨丨Li.LLL, com.google.firebase.auth.FirebaseAuth$ILil] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: LI丨丨l丨l, reason: contains not printable characters */
    public final Task m6462LIll(FirebaseUser firebaseUser, AuthCredential authCredential) {
        Preconditions.checkNotNull(firebaseUser);
        Preconditions.checkNotNull(authCredential);
        AuthCredential authCredentialMo6439LlLiLL = authCredential.mo6439LlLiLL();
        if (authCredentialMo6439LlLiLL instanceof EmailAuthCredential) {
            EmailAuthCredential emailAuthCredential = (EmailAuthCredential) authCredentialMo6439LlLiLL;
            if ("password".equals(emailAuthCredential.iI())) {
                return iIlLiL(emailAuthCredential.zzc(), Preconditions.checkNotEmpty(emailAuthCredential.zzd()), firebaseUser.mo6478I(), firebaseUser, true);
            }
            if (m6465L1l(Preconditions.checkNotEmpty(emailAuthCredential.zze()))) {
                return Tasks.forException(zzadg.zza(new Status(17072)));
            }
            return LlLI1(emailAuthCredential, firebaseUser, true);
        }
        if (authCredentialMo6439LlLiLL instanceof PhoneAuthCredential) {
            return this.f26758Ilil.zzb(this.f26755IL1Iii, firebaseUser, (PhoneAuthCredential) authCredentialMo6439LlLiLL, this.f26756ILL, (LLL) new ILil());
        }
        return this.f26758Ilil.zzc(this.f26755IL1Iii, firebaseUser, authCredentialMo6439LlLiLL, firebaseUser.mo6478I(), new ILil());
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public Task m6464Ll1(AuthCredential authCredential) {
        Preconditions.checkNotNull(authCredential);
        AuthCredential authCredentialMo6439LlLiLL = authCredential.mo6439LlLiLL();
        if (authCredentialMo6439LlLiLL instanceof EmailAuthCredential) {
            EmailAuthCredential emailAuthCredential = (EmailAuthCredential) authCredentialMo6439LlLiLL;
            if (!emailAuthCredential.zzf()) {
                return iIlLiL(emailAuthCredential.zzc(), (String) Preconditions.checkNotNull(emailAuthCredential.zzd()), this.f26756ILL, null, false);
            }
            if (m6465L1l(Preconditions.checkNotEmpty(emailAuthCredential.zze()))) {
                return Tasks.forException(zzadg.zza(new Status(17072)));
            }
            return LlLI1(emailAuthCredential, null, false);
        }
        if (authCredentialMo6439LlLiLL instanceof PhoneAuthCredential) {
            return this.f26758Ilil.zza(this.f26755IL1Iii, (PhoneAuthCredential) authCredentialMo6439LlLiLL, this.f26756ILL, (LIl) new IL1Iii());
        }
        return this.f26758Ilil.zza(this.f26755IL1Iii, authCredentialMo6439LlLiLL, this.f26756ILL, new IL1Iii());
    }

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public final boolean m6465L1l(String str) {
        IL ilILil = IL.ILil(str);
        if (ilILil != null && !TextUtils.equals(this.f26756ILL, ilILil.I1I())) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public void m6468lIiI() {
        m6456I1L11L();
        C0015 c0015 = this.f26763llliI;
        if (c0015 != null) {
            c0015.ILil();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [Ii丨丨Li.LLL, com.google.firebase.auth.FirebaseAuth$ILil] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public final Task m6470llL1ii(FirebaseUser firebaseUser, AuthCredential authCredential) {
        Preconditions.checkNotNull(authCredential);
        Preconditions.checkNotNull(firebaseUser);
        if (authCredential instanceof EmailAuthCredential) {
            return new L11I(this, firebaseUser, (EmailAuthCredential) authCredential.mo6439LlLiLL()).I1I(this, firebaseUser.mo6478I(), this.f26759Lil, "EMAIL_PASSWORD_PROVIDER");
        }
        return this.f26758Ilil.zza(this.f26755IL1Iii, firebaseUser, authCredential.mo6439LlLiLL(), (String) null, (LLL) new ILil());
    }

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final boolean m6472li11() {
        return zzadn.zza(I1I().m6751Ll1());
    }

    public FirebaseAuth(lLi1LL lli1ll, zzabj zzabjVar, LlIl llIl2, iI1iI ii1ii, p017IiLi.I1I i1i, Ilii.I1I i1i2, Ilii.I1I i1i3, Executor executor, Executor executor2, Executor executor3, Executor executor4) {
        zzagl zzaglVarIL1Iii;
        this.f26757ILil = new CopyOnWriteArrayList();
        this.f26754I1I = new CopyOnWriteArrayList();
        this.f7217IL = new CopyOnWriteArrayList();
        this.f7218IiL = new Object();
        this.f7228il = new Object();
        this.f7223lIiI = RecaptchaAction.custom("getOobCode");
        this.f7216ILl = RecaptchaAction.custom("signInWithPassword");
        this.f26759Lil = RecaptchaAction.custom("signUpPassword");
        this.f26760LlLI1 = RecaptchaAction.custom("sendVerificationCode");
        this.f7226llL1ii = RecaptchaAction.custom("mfaSmsEnrollment");
        this.f7225lIlii = RecaptchaAction.custom("mfaSmsSignIn");
        this.f26755IL1Iii = (lLi1LL) Preconditions.checkNotNull(lli1ll);
        this.f26758Ilil = (zzabj) Preconditions.checkNotNull(zzabjVar);
        LlIl llIl3 = (LlIl) Preconditions.checkNotNull(llIl2);
        this.f26761iIi1 = llIl3;
        this.f7222iILLL1 = new IiL();
        iI1iI ii1ii2 = (iI1iI) Preconditions.checkNotNull(ii1ii);
        this.f26762iIlLiL = ii1ii2;
        this.f26753I11li1 = (p017IiLi.I1I) Preconditions.checkNotNull(i1i);
        this.f7229lL = i1i2;
        this.f26752I11L = i1i3;
        this.f7230l = executor2;
        this.f72311 = executor3;
        this.f7221LlLLL = executor4;
        FirebaseUser firebaseUserILil = llIl3.ILil();
        this.f7227lLi1LL = firebaseUserILil;
        if (firebaseUserILil != null && (zzaglVarIL1Iii = llIl3.IL1Iii(firebaseUserILil)) != null) {
            m6451lIII(this, this.f7227lLi1LL, zzaglVarIL1Iii, false, false);
        }
        ii1ii2.ILil(this);
    }
}
