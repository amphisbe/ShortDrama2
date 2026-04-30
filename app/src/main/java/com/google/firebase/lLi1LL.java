package com.google.firebase;

import I1LilL.IiL;
import I1LilL.LlLI1;
import I1LilL.lL;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import androidx.collection.ArrayMap;
import androidx.core.os.UserManagerCompat;
import androidx.lifecycle.L11I;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.internal.BackgroundDetector;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Base64Utils;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.common.util.ProcessUtils;
import com.google.firebase.components.ComponentDiscoveryService;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import com.google.firebase.concurrent.UiExecutor;
import com.google.firebase.provider.FirebaseInitProvider;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.google.firebase.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class lLi1LL {

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public static final Object f27178ILL = new Object();

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static final Map f7540Ll1 = new ArrayMap();

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final Ll1 f27179I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Context f27180IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final String f27181ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final LlLI1 f7541IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final Ilii.I1I f7542IiL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final lL f7544iILLL1;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final AtomicBoolean f27182Ilil = new AtomicBoolean(false);

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final AtomicBoolean f7545lLi1LL = new AtomicBoolean();

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final List f7543L11I = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final List f7546il = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: com.google.firebase.l丨Li1LL$I1I */
    public static class I1I extends BroadcastReceiver {

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public static AtomicReference f27183ILil = new AtomicReference();

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final Context f27184IL1Iii;

        public static void ILil(Context context) {
            if (f27183ILil.get() == null) {
                I1I i1i = new I1I(context);
                if (L11I.IL1Iii(f27183ILil, null, i1i)) {
                    context.registerReceiver(i1i, new IntentFilter("android.intent.action.USER_UNLOCKED"));
                }
            }
        }

        public void I1I() {
            this.f27184IL1Iii.unregisterReceiver(this);
        }

        public I1I(Context context) {
            this.f27184IL1Iii = context;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            synchronized (lLi1LL.f27178ILL) {
                try {
                    Iterator it = lLi1LL.f7540Ll1.values().iterator();
                    while (it.hasNext()) {
                        ((lLi1LL) it.next()).m6754lIlii();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            I1I();
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.l丨Li1LL$IL1Iii */
    public interface IL1Iii {
        @KeepForSdk
        void onBackgroundStateChanged(boolean z);
    }

    /* JADX INFO: renamed from: com.google.firebase.l丨Li1LL$ILil */
    public static class ILil implements BackgroundDetector.BackgroundStateChangeListener {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public static AtomicReference f27185IL1Iii = new AtomicReference();

        public static void ILil(Context context) {
            if (PlatformVersion.isAtLeastIceCreamSandwich() && (context.getApplicationContext() instanceof Application)) {
                Application application = (Application) context.getApplicationContext();
                if (f27185IL1Iii.get() == null) {
                    ILil iLil = new ILil();
                    if (L11I.IL1Iii(f27185IL1Iii, null, iLil)) {
                        BackgroundDetector.initialize(application);
                        BackgroundDetector.getInstance().addListener(iLil);
                    }
                }
            }
        }

        @Override // com.google.android.gms.common.api.internal.BackgroundDetector.BackgroundStateChangeListener
        public void onBackgroundStateChanged(boolean z) {
            synchronized (lLi1LL.f27178ILL) {
                try {
                    for (lLi1LL lli1ll : new ArrayList(lLi1LL.f7540Ll1.values())) {
                        if (lli1ll.f27182Ilil.get()) {
                            lli1ll.m6758l(z);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static /* synthetic */ void IL1Iii(lLi1LL lli1ll, boolean z) {
        if (z) {
            lli1ll.getClass();
        } else {
            ((com.google.firebase.heartbeatinfo.IL1Iii) lli1ll.f7542IiL.get()).m6696IiL();
        }
    }

    public static List ILL() {
        ArrayList arrayList = new ArrayList();
        synchronized (f27178ILL) {
            try {
                Iterator it = f7540Ll1.values().iterator();
                while (it.hasNext()) {
                    arrayList.add(((lLi1LL) it.next()).Lil());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    public static /* synthetic */ p228LillIL.IL1Iii ILil(lLi1LL lli1ll, Context context) {
        return new p228LillIL.IL1Iii(context, lli1ll.m6755llL1ii(), (LLL1.I1I) lli1ll.f7541IL.IL1Iii(LLL1.I1I.class));
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static lLi1LL m6746ILl(String str) {
        lLi1LL lli1ll;
        String str2;
        synchronized (f27178ILL) {
            try {
                lli1ll = (lLi1LL) f7540Ll1.get(llliI(str));
                if (lli1ll == null) {
                    List listILL = ILL();
                    if (listILL.isEmpty()) {
                        str2 = "";
                    } else {
                        str2 = "Available app names: " + TextUtils.join(", ", listILL);
                    }
                    throw new IllegalStateException(String.format("FirebaseApp with name %s doesn't exist. %s", str, str2));
                }
                ((com.google.firebase.heartbeatinfo.IL1Iii) lli1ll.f7542IiL.get()).m6696IiL();
            } finally {
            }
        }
        return lli1ll;
    }

    public static lLi1LL iIi1(Context context) {
        synchronized (f27178ILL) {
            try {
                if (f7540Ll1.containsKey("[DEFAULT]")) {
                    return m6748lIiI();
                }
                Ll1 ll1IL1Iii = Ll1.IL1Iii(context);
                if (ll1IL1Iii == null) {
                    return null;
                }
                return iIlLiL(context, ll1IL1Iii);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static lLi1LL iIlLiL(Context context, Ll1 ll1) {
        return I11li1(context, ll1, "[DEFAULT]");
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static lLi1LL m6748lIiI() {
        lLi1LL lli1ll;
        synchronized (f27178ILL) {
            try {
                lli1ll = (lLi1LL) f7540Ll1.get("[DEFAULT]");
                if (lli1ll == null) {
                    throw new IllegalStateException("Default FirebaseApp is not initialized in this process " + ProcessUtils.getMyProcessName() + ". Make sure to call FirebaseApp.initializeApp(Context) first.");
                }
                ((com.google.firebase.heartbeatinfo.IL1Iii) lli1ll.f7542IiL.get()).m6696IiL();
            } catch (Throwable th) {
                throw th;
            }
        }
        return lli1ll;
    }

    public boolean I11L() {
        return "[DEFAULT]".equals(Lil());
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final void m6752L11I() {
        Preconditions.checkState(!this.f7545lLi1LL.get(), "FirebaseApp was deleted");
    }

    public boolean equals(Object obj) {
        if (obj instanceof lLi1LL) {
            return this.f27181ILil.equals(((lLi1LL) obj).Lil());
        }
        return false;
    }

    public int hashCode() {
        return this.f27181ILil.hashCode();
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public final void m6754lIlii() {
        if (!UserManagerCompat.isUserUnlocked(this.f27180IL1Iii)) {
            Lil();
            I1I.ILil(this.f27180IL1Iii);
        } else {
            Lil();
            this.f7541IL.LlLI1(I11L());
            ((com.google.firebase.heartbeatinfo.IL1Iii) this.f7542IiL.get()).m6696IiL();
        }
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public String m6755llL1ii() {
        return Base64Utils.encodeUrlSafeNoPadding(Lil().getBytes(Charset.defaultCharset())) + "+" + Base64Utils.encodeUrlSafeNoPadding(LlLI1().I1I().getBytes(Charset.defaultCharset()));
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public final void m6758l(boolean z) {
        Iterator it = this.f7543L11I.iterator();
        while (it.hasNext()) {
            ((IL1Iii) it.next()).onBackgroundStateChanged(z);
        }
    }

    public lLi1LL(final Context context, String str, Ll1 ll1) {
        this.f27180IL1Iii = (Context) Preconditions.checkNotNull(context);
        this.f27181ILil = Preconditions.checkNotEmpty(str);
        this.f27179I1I = (Ll1) Preconditions.checkNotNull(ll1);
        lIiI liiiILil = FirebaseInitProvider.ILil();
        Ii.L11I.ILil("Firebase");
        Ii.L11I.ILil("ComponentDiscovery");
        List listILil = IiL.I1I(context, ComponentDiscoveryService.class).ILil();
        Ii.L11I.IL1Iii();
        Ii.L11I.ILil("Runtime");
        LlLI1.ILil iLilM163lLi1LL = LlLI1.m157lIiI(UiExecutor.INSTANCE).m162IL(listILil).I1I(new FirebaseCommonRegistrar()).I1I(new ExecutorsRegistrar()).ILil(I1LilL.I1I.m134llL1ii(context, Context.class, new Class[0])).ILil(I1LilL.I1I.m134llL1ii(this, lLi1LL.class, new Class[0])).ILil(I1LilL.I1I.m134llL1ii(ll1, Ll1.class, new Class[0])).m163lLi1LL(new Ii.IiL());
        if (UserManagerCompat.isUserUnlocked(context) && FirebaseInitProvider.I1I()) {
            iLilM163lLi1LL.ILil(I1LilL.I1I.m134llL1ii(liiiILil, lIiI.class, new Class[0]));
        }
        LlLI1 llLI1Ilil = iLilM163lLi1LL.Ilil();
        this.f7541IL = llLI1Ilil;
        Ii.L11I.IL1Iii();
        this.f7544iILLL1 = new lL(new Ilii.I1I() { // from class: com.google.firebase.I1I
            @Override // Ilii.I1I
            public final Object get() {
                return lLi1LL.ILil(this.f26734IL1Iii, context);
            }
        });
        this.f7542IiL = llLI1Ilil.mo154iILLL1(com.google.firebase.heartbeatinfo.IL1Iii.class);
        m6753iILLL1(new IL1Iii() { // from class: com.google.firebase.I丨L
            @Override // com.google.firebase.lLi1LL.IL1Iii
            public final void onBackgroundStateChanged(boolean z) {
                lLi1LL.IL1Iii(this.f26739IL1Iii, z);
            }
        });
        Ii.L11I.IL1Iii();
    }

    public static lLi1LL I11li1(Context context, Ll1 ll1, String str) {
        lLi1LL lli1ll;
        ILil.ILil(context);
        String strLlliI = llliI(str);
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        synchronized (f27178ILL) {
            Map map = f7540Ll1;
            Preconditions.checkState(!map.containsKey(strLlliI), "FirebaseApp name " + strLlliI + " already exists!");
            Preconditions.checkNotNull(context, "Application context cannot be null.");
            lli1ll = new lLi1LL(context, strLlliI, ll1);
            map.put(strLlliI, lli1ll);
        }
        lli1ll.m6754lIlii();
        return lli1ll;
    }

    public static String llliI(String str) {
        return str.trim();
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public void m6750IiL(iILLL1 iilll1) {
        m6752L11I();
        Preconditions.checkNotNull(iilll1);
        this.f7546il.add(iilll1);
    }

    public String Lil() {
        m6752L11I();
        return this.f27181ILil;
    }

    public Ll1 LlLI1() {
        m6752L11I();
        return this.f27179I1I;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public Context m6751Ll1() {
        m6752L11I();
        return this.f27180IL1Iii;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m6753iILLL1(IL1Iii iL1Iii) {
        m6752L11I();
        if (this.f27182Ilil.get() && BackgroundDetector.getInstance().isInBackground()) {
            iL1Iii.onBackgroundStateChanged(true);
        }
        this.f7543L11I.add(iL1Iii);
    }

    public String toString() {
        return Objects.toStringHelper(this).add("name", this.f27181ILil).add("options", this.f27179I1I).toString();
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public Object m6756il(Class cls) {
        m6752L11I();
        return this.f7541IL.IL1Iii(cls);
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public boolean m6757lL() {
        m6752L11I();
        return ((p228LillIL.IL1Iii) this.f7544iILLL1.get()).ILil();
    }
}
