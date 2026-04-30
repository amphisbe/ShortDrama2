package com.google.firebase.installations;

import I1LilL.lL;
import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.installations.FirebaseInstallationsException;
import com.google.firebase.installations.IL1Iii;
import com.google.firebase.installations.local.PersistedInstallation;
import com.google.firebase.installations.remote.I1I;
import com.google.firebase.installations.remote.InstallationResponse;
import com.google.firebase.installations.remote.TokenResult;
import com.google.firebase.lLi1LL;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import p104iLiliI.C3372il;
import p104iLiliI.ILL;
import p104iLiliI.IiL;
import p104iLiliI.InterfaceC3371ILl;
import p104iLiliI.Lil;
import p104iLiliI.lIiI;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class IL1Iii implements IiL {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final PersistedInstallation f27142I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final lLi1LL f27143IL1Iii;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public Set f27144ILL;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final I1I f27145ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final lL f27146Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final Lil f7522IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final ExecutorService f7523IiL;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final List f7524Ll1;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final Executor f7525L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final Object f7526iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final lIiI f7527lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public String f7528il;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static final Object f7521lIiI = new Object();

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static final ThreadFactory f7520ILl = new ThreadFactoryC0460IL1Iii();

    /* JADX INFO: renamed from: com.google.firebase.installations.IL1Iii$IL1Iii, reason: collision with other inner class name */
    public class ThreadFactoryC0460IL1Iii implements ThreadFactory {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final AtomicInteger f7529ill = new AtomicInteger(1);

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, String.format("firebase-installations-executor-%d", Integer.valueOf(this.f7529ill.getAndIncrement())));
        }
    }

    public IL1Iii(final lLi1LL lli1ll, Ilii.I1I i1i, ExecutorService executorService, Executor executor) {
        this(executorService, executor, lli1ll, new I1I(lli1ll.m6751Ll1(), i1i), new PersistedInstallation(lli1ll), Lil.I1I(), new lL(new Ilii.I1I() { // from class: iLiliI丨.I1I
            @Override // Ilii.I1I
            public final Object get() {
                return IL1Iii.Ilil(lli1ll);
            }
        }), new lIiI());
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public final synchronized String m6699ILl() {
        return this.f7528il;
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public final synchronized void m6703LlLLL(String str) {
        this.f7528il = str;
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public final synchronized void m6706lIII(com.google.firebase.installations.local.ILil iLil, com.google.firebase.installations.local.ILil iLil2) {
        if (this.f27144ILL.size() != 0 && !TextUtils.equals(iLil.mo6714IL(), iLil2.mo6714IL())) {
            Iterator it = this.f27144ILL.iterator();
            if (it.hasNext()) {
                androidx.privacysandbox.ads.adservices.topics.IL1Iii.IL1Iii(it.next());
                iLil2.mo6714IL();
                throw null;
            }
        }
    }

    public static /* synthetic */ class ILil {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public static final /* synthetic */ int[] f27147IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public static final /* synthetic */ int[] f27148ILil;

        static {
            int[] iArr = new int[TokenResult.ResponseCode.values().length];
            f27148ILil = iArr;
            try {
                iArr[TokenResult.ResponseCode.OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f27148ILil[TokenResult.ResponseCode.BAD_CONFIG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f27148ILil[TokenResult.ResponseCode.AUTH_ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[InstallationResponse.ResponseCode.values().length];
            f27147IL1Iii = iArr2;
            try {
                iArr2[InstallationResponse.ResponseCode.OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f27147IL1Iii[InstallationResponse.ResponseCode.BAD_CONFIG.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public static /* synthetic */ p257lilI.IL1Iii Ilil(lLi1LL lli1ll) {
        return new p257lilI.IL1Iii(lli1ll);
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public static IL1Iii m6698llL1ii(lLi1LL lli1ll) {
        Preconditions.checkArgument(lli1ll != null, "Null is not a valid value of FirebaseApp.");
        return (IL1Iii) lli1ll.m6756il(IiL.class);
    }

    public final String I11L(com.google.firebase.installations.local.ILil iLil) {
        if ((!this.f27143IL1Iii.Lil().equals("CHIME_ANDROID_SDK") && !this.f27143IL1Iii.I11L()) || !iLil.m6724lIiI()) {
            return this.f7527lLi1LL.IL1Iii();
        }
        String strM16503lLi1LL = Lil().m16503lLi1LL();
        return TextUtils.isEmpty(strM16503lLi1LL) ? this.f7527lLi1LL.IL1Iii() : strM16503lLi1LL;
    }

    /* JADX WARN: Finally extract failed */
    public final void I11li1(com.google.firebase.installations.local.ILil iLil) {
        synchronized (f7521lIiI) {
            try {
                p104iLiliI.ILil iLilIL1Iii = p104iLiliI.ILil.IL1Iii(this.f27143IL1Iii.m6751Ll1(), "generatefid.lock");
                try {
                    this.f27142I1I.ILil(iLil);
                    if (iLilIL1Iii != null) {
                        iLilIL1Iii.ILil();
                    }
                } catch (Throwable th) {
                    if (iLilIL1Iii != null) {
                        iLilIL1Iii.ILil();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final com.google.firebase.installations.local.ILil ILL(com.google.firebase.installations.local.ILil iLil) throws FirebaseInstallationsException {
        TokenResult tokenResultIlil = this.f27145ILil.Ilil(m6701Ll1(), iLil.mo6714IL(), iIlLiL(), iLil.mo6717lLi1LL());
        int i = ILil.f27148ILil[tokenResultIlil.ILil().ordinal()];
        if (i == 1) {
            return iLil.Lil(tokenResultIlil.I1I(), tokenResultIlil.mo6744IL(), this.f7522IL.ILil());
        }
        if (i == 2) {
            return iLil.m6726llL1ii("BAD CONFIG");
        }
        if (i != 3) {
            throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", FirebaseInstallationsException.Status.UNAVAILABLE);
        }
        m6703LlLLL(null);
        return iLil.m6725lIlii();
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final void m6700IiL(InterfaceC3371ILl interfaceC3371ILl) {
        synchronized (this.f7526iILLL1) {
            this.f7524Ll1.add(interfaceC3371ILl);
        }
    }

    public final p257lilI.IL1Iii Lil() {
        return (p257lilI.IL1Iii) this.f27146Ilil.get();
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public String m6701Ll1() {
        return this.f27143IL1Iii.LlLI1().ILil();
    }

    /* JADX WARN: Finally extract failed */
    public final com.google.firebase.installations.local.ILil iIi1() {
        com.google.firebase.installations.local.ILil iLilM6728IL;
        synchronized (f7521lIiI) {
            try {
                p104iLiliI.ILil iLilIL1Iii = p104iLiliI.ILil.IL1Iii(this.f27143IL1Iii.m6751Ll1(), "generatefid.lock");
                try {
                    iLilM6728IL = this.f27142I1I.m6728IL();
                    if (iLilM6728IL.m6727il()) {
                        iLilM6728IL = this.f27142I1I.ILil(iLilM6728IL.iIlLiL(I11L(iLilM6728IL)));
                    }
                    if (iLilIL1Iii != null) {
                        iLilIL1Iii.ILil();
                    }
                } catch (Throwable th) {
                    if (iLilIL1Iii != null) {
                        iLilIL1Iii.ILil();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return iLilM6728IL;
    }

    public String iIlLiL() {
        return this.f27143IL1Iii.LlLI1().Ilil();
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final Task m6704iILLL1() {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        m6700IiL(new ILL(taskCompletionSource));
        return taskCompletionSource.getTask();
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public String m6705lIiI() {
        return this.f27143IL1Iii.LlLI1().I1I();
    }

    /* JADX WARN: Finally extract failed */
    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public final com.google.firebase.installations.local.ILil m6707lIlii() {
        com.google.firebase.installations.local.ILil iLilM6728IL;
        synchronized (f7521lIiI) {
            try {
                p104iLiliI.ILil iLilIL1Iii = p104iLiliI.ILil.IL1Iii(this.f27143IL1Iii.m6751Ll1(), "generatefid.lock");
                try {
                    iLilM6728IL = this.f27142I1I.m6728IL();
                    if (iLilIL1Iii != null) {
                        iLilIL1Iii.ILil();
                    }
                } catch (Throwable th) {
                    if (iLilIL1Iii != null) {
                        iLilIL1Iii.ILil();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return iLilM6728IL;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final Task m6708lLi1LL() {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        m6700IiL(new C3372il(this.f7522IL, taskCompletionSource));
        return taskCompletionSource.getTask();
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public final void m6711l(Exception exc) {
        synchronized (this.f7526iILLL1) {
            try {
                Iterator it = this.f7524Ll1.iterator();
                while (it.hasNext()) {
                    if (((InterfaceC3371ILl) it.next()).IL1Iii(exc)) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public final void m67121(com.google.firebase.installations.local.ILil iLil) {
        synchronized (this.f7526iILLL1) {
            try {
                Iterator it = this.f7524Ll1.iterator();
                while (it.hasNext()) {
                    if (((InterfaceC3371ILl) it.next()).ILil(iLil)) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static IL1Iii LlLI1() {
        return m6698llL1ii(lLi1LL.m6748lIiI());
    }

    @Override // p104iLiliI.IiL
    public Task IL1Iii(final boolean z) {
        m6710lL();
        Task taskM6708lLi1LL = m6708lLi1LL();
        this.f7523IiL.execute(new Runnable() { // from class: iLiliI丨.l丨Li1LL
            @Override // java.lang.Runnable
            public final void run() {
                this.f15460ill.m6709il(z);
            }
        });
        return taskM6708lLi1LL;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final void m6702L11I(boolean z) {
        com.google.firebase.installations.local.ILil iLilLlliI;
        com.google.firebase.installations.local.ILil iLilM6707lIlii = m6707lIlii();
        try {
            if (!iLilM6707lIlii.m6723L11I() && !iLilM6707lIlii.m6722Ll1()) {
                if (!z && !this.f7522IL.m10290lLi1LL(iLilM6707lIlii)) {
                    return;
                }
                iLilLlliI = ILL(iLilM6707lIlii);
            } else {
                iLilLlliI = llliI(iLilM6707lIlii);
            }
            I11li1(iLilLlliI);
            m6706lIII(iLilM6707lIlii, iLilLlliI);
            if (iLilLlliI.ILL()) {
                m6703LlLLL(iLilLlliI.mo6714IL());
            }
            if (iLilLlliI.m6723L11I()) {
                m6711l(new FirebaseInstallationsException(FirebaseInstallationsException.Status.BAD_CONFIG));
            } else if (iLilLlliI.m6727il()) {
                m6711l(new IOException("Installation ID could not be validated with the Firebase servers (maybe it was deleted). Firebase Installations will need to create a new Installation ID and auth token. Please retry your last request."));
            } else {
                m67121(iLilLlliI);
            }
        } catch (FirebaseInstallationsException e) {
            m6711l(e);
        }
    }

    @Override // p104iLiliI.IiL
    public Task getId() {
        m6710lL();
        String strM6699ILl = m6699ILl();
        if (strM6699ILl != null) {
            return Tasks.forResult(strM6699ILl);
        }
        Task taskM6704iILLL1 = m6704iILLL1();
        this.f7523IiL.execute(new Runnable() { // from class: iLiliI丨.I丨L
            @Override // java.lang.Runnable
            public final void run() {
                this.f15456ill.m6709il(false);
            }
        });
        return taskM6704iILLL1;
    }

    public final com.google.firebase.installations.local.ILil llliI(com.google.firebase.installations.local.ILil iLil) throws FirebaseInstallationsException {
        String strM16501L11I;
        if (iLil.mo6714IL() != null && iLil.mo6714IL().length() == 11) {
            strM16501L11I = Lil().m16501L11I();
        } else {
            strM16501L11I = null;
        }
        InstallationResponse installationResponseM6734IL = this.f27145ILil.m6734IL(m6701Ll1(), iLil.mo6714IL(), iIlLiL(), m6705lIiI(), strM16501L11I);
        int i = ILil.f27147IL1Iii[installationResponseM6734IL.Ilil().ordinal()];
        if (i != 1) {
            if (i == 2) {
                return iLil.m6726llL1ii("BAD CONFIG");
            }
            throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", FirebaseInstallationsException.Status.UNAVAILABLE);
        }
        return iLil.iIi1(installationResponseM6734IL.I1I(), installationResponseM6734IL.mo6740IL(), this.f7522IL.ILil(), installationResponseM6734IL.ILil().I1I(), installationResponseM6734IL.ILil().mo6744IL());
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final void m6709il(final boolean z) {
        com.google.firebase.installations.local.ILil iLilIIi1 = iIi1();
        if (z) {
            iLilIIi1 = iLilIIi1.LlLI1();
        }
        m67121(iLilIIi1);
        this.f7525L11I.execute(new Runnable() { // from class: iLiliI丨.iI丨LLL1
            @Override // java.lang.Runnable
            public final void run() {
                this.f15458ill.m6702L11I(z);
            }
        });
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public final void m6710lL() {
        Preconditions.checkNotEmpty(m6705lIiI(), "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        Preconditions.checkNotEmpty(iIlLiL(), "Please set your Project ID. A valid Firebase Project ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        Preconditions.checkNotEmpty(m6701Ll1(), "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
        Preconditions.checkArgument(Lil.m10288IiL(m6705lIiI()), "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        Preconditions.checkArgument(Lil.m10289iILLL1(m6701Ll1()), "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
    }

    public IL1Iii(ExecutorService executorService, Executor executor, lLi1LL lli1ll, I1I i1i, PersistedInstallation persistedInstallation, Lil lil, lL lLVar, lIiI liii) {
        this.f7526iILLL1 = new Object();
        this.f27144ILL = new HashSet();
        this.f7524Ll1 = new ArrayList();
        this.f27143IL1Iii = lli1ll;
        this.f27145ILil = i1i;
        this.f27142I1I = persistedInstallation;
        this.f7522IL = lil;
        this.f27146Ilil = lLVar;
        this.f7527lLi1LL = liii;
        this.f7523IiL = executorService;
        this.f7525L11I = executor;
    }
}
