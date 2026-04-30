package com.bumptech.glide;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.util.Log;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bumptech.glide.manager.Lil;
import iIilII1.iILLL1;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p048LIl.ILL;
import p073L1l.IL;
import p143l1IIi1.Ll1;
import p243iILLl.L11I;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class ILil implements ComponentCallbacks2 {

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public static volatile boolean f24853iIilII1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public static volatile ILil f4474li11;

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final IL1Iii f4475I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final p073L1l.ILil f4476IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final L11I f4478L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final com.bumptech.glide.manager.I1I f24854LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final IL f4479LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final Ll1 f4481ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final Lil f4482lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final IL f4483;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final List f4480iI1iI = new ArrayList();

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public MemoryCategory f4477ILLIi = MemoryCategory.NORMAL;

    public interface IL1Iii {
        @NonNull
        p184li11.IL build();
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static GeneratedAppGlideModule m4172IL(Context context) {
        try {
            return (GeneratedAppGlideModule) Class.forName("com.bumptech.glide.GeneratedAppGlideModuleImpl").getDeclaredConstructor(Context.class).newInstance(context.getApplicationContext());
        } catch (ClassNotFoundException unused) {
            Log.isLoggable("Glide", 5);
            return null;
        } catch (IllegalAccessException e) {
            m4175llL1ii(e);
            return null;
        } catch (InstantiationException e2) {
            m4175llL1ii(e2);
            return null;
        } catch (NoSuchMethodException e3) {
            m4175llL1ii(e3);
            return null;
        } catch (InvocationTargetException e4) {
            m4175llL1ii(e4);
            return null;
        }
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }

    public static ILil I1I(Context context) {
        if (f4474li11 == null) {
            GeneratedAppGlideModule generatedAppGlideModuleM4172IL = m4172IL(context.getApplicationContext());
            synchronized (ILil.class) {
                try {
                    if (f4474li11 == null) {
                        IL1Iii(context, generatedAppGlideModuleM4172IL);
                    }
                } finally {
                }
            }
        }
        return f4474li11;
    }

    public static void IL1Iii(Context context, GeneratedAppGlideModule generatedAppGlideModule) {
        if (f24853iIilII1) {
            throw new IllegalStateException("Glide has been called recursively, this is probably an internal library error!");
        }
        f24853iIilII1 = true;
        try {
            m4174lIiI(context, generatedAppGlideModule);
        } finally {
            f24853iIilII1 = false;
        }
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static Lil m4173Ll1(Context context) {
        ILL.Ilil(context, "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).");
        return I1I(context).ILL();
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static void m4174lIiI(Context context, GeneratedAppGlideModule generatedAppGlideModule) {
        m4171ILl(context, new I1I(), generatedAppGlideModule);
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public static void m4175llL1ii(Exception exc) {
        throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", exc);
    }

    public Lil ILL() {
        return this.f4482lliiI1;
    }

    public p073L1l.ILil Ilil() {
        return this.f4476IIiI;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public Context m4177IiL() {
        return this.f4479LlIl.getBaseContext();
    }

    public void Lil(L11I l11i) {
        synchronized (this.f4480iI1iI) {
            try {
                if (this.f4480iI1iI.contains(l11i)) {
                    throw new IllegalStateException("Cannot register already registered manager");
                }
                this.f4480iI1iI.add(l11i);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean LlLI1(iIilII1.ILL ill) {
        synchronized (this.f4480iI1iI) {
            try {
                Iterator it = this.f4480iI1iI.iterator();
                while (it.hasNext()) {
                    if (((L11I) it.next()).m4214lL(ill)) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public IL m4178L11I() {
        return this.f4479LlIl;
    }

    public void iIi1(L11I l11i) {
        synchronized (this.f4480iI1iI) {
            try {
                if (!this.f4480iI1iI.contains(l11i)) {
                    throw new IllegalStateException("Cannot unregister not yet registered manager");
                }
                this.f4480iI1iI.remove(l11i);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public com.bumptech.glide.manager.I1I m4179iILLL1() {
        return this.f24854LLL;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public IL m4181lLi1LL() {
        return this.f4483;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public Registry m4182il() {
        return this.f4479LlIl.m4185L11I();
    }

    public ILil(Context context, Ll1 ll1, L11I l11i, IL il2, p073L1l.ILil iLil, Lil lil, com.bumptech.glide.manager.I1I i1i, int i, IL1Iii iL1Iii, Map map, List list, List list2, p002I1L11L.IL1Iii iL1Iii2, lLi1LL lli1ll) {
        this.f4481ill = ll1;
        this.f4483 = il2;
        this.f4476IIiI = iLil;
        this.f4478L11 = l11i;
        this.f4482lliiI1 = lil;
        this.f24854LLL = i1i;
        this.f4475I1L11L = iL1Iii;
        this.f4479LlIl = new IL(context, iLil, iILLL1.m4226IL(this, list2, iL1Iii2), new iILLL1(), iL1Iii, map, list, ll1, lli1ll, i);
    }

    public static L11I I11L(Fragment fragment) {
        return m4173Ll1(fragment.getContext()).m4297IiL(fragment);
    }

    public static L11I I11li1(Context context) {
        return m4173Ll1(context).m4300lLi1LL(context);
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static void m4171ILl(Context context, I1I i1i, GeneratedAppGlideModule generatedAppGlideModule) {
        Lil.ILil Ilil2;
        Context applicationContext = context.getApplicationContext();
        List listILil = Collections.EMPTY_LIST;
        if (generatedAppGlideModule == null || generatedAppGlideModule.I1I()) {
            listILil = new p002I1L11L.IL(applicationContext).ILil();
        }
        if (generatedAppGlideModule != null && !generatedAppGlideModule.m4170IL().isEmpty()) {
            generatedAppGlideModule.m4170IL();
            Iterator it = listILil.iterator();
            if (it.hasNext()) {
                androidx.privacysandbox.ads.adservices.topics.IL1Iii.IL1Iii(it.next());
                throw null;
            }
        }
        if (Log.isLoggable("Glide", 3)) {
            Iterator it2 = listILil.iterator();
            if (it2.hasNext()) {
                androidx.privacysandbox.ads.adservices.topics.IL1Iii.IL1Iii(it2.next());
                throw null;
            }
        }
        if (generatedAppGlideModule != null) {
            Ilil2 = generatedAppGlideModule.Ilil();
        } else {
            Ilil2 = null;
        }
        i1i.ILil(Ilil2);
        Iterator it3 = listILil.iterator();
        if (!it3.hasNext()) {
            if (generatedAppGlideModule != null) {
                generatedAppGlideModule.ILil(applicationContext, i1i);
            }
            ILil iLilIL1Iii = i1i.IL1Iii(applicationContext, listILil, generatedAppGlideModule);
            applicationContext.registerComponentCallbacks(iLilIL1Iii);
            f4474li11 = iLilIL1Iii;
            return;
        }
        androidx.privacysandbox.ads.adservices.topics.IL1Iii.IL1Iii(it3.next());
        throw null;
    }

    public static L11I iIlLiL(Activity activity) {
        return I11li1(activity.getApplicationContext());
    }

    public static L11I llliI(FragmentActivity fragmentActivity) {
        return m4173Ll1(fragmentActivity).m4298L11I(fragmentActivity);
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public static L11I m4176lL(View view) {
        return m4173Ll1(view.getContext()).m4299iILLL1(view);
    }

    public void ILil() {
        p048LIl.Ll1.IL1Iii();
        this.f4478L11.ILil();
        this.f4483.ILil();
        this.f4476IIiI.ILil();
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public void m4180lIlii(int i) {
        p048LIl.Ll1.IL1Iii();
        synchronized (this.f4480iI1iI) {
            try {
                Iterator it = this.f4480iI1iI.iterator();
                while (it.hasNext()) {
                    ((L11I) it.next()).onTrimMemory(i);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f4478L11.IL1Iii(i);
        this.f4483.IL1Iii(i);
        this.f4476IIiI.IL1Iii(i);
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        ILil();
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i) {
        m4180lIlii(i);
    }
}
