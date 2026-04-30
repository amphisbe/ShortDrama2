package com.bumptech.glide;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import com.bumptech.glide.manager.ILL;
import com.bumptech.glide.manager.ILil;
import com.bumptech.glide.manager.Ll1;
import com.bumptech.glide.manager.LlLI1;
import com.bumptech.glide.manager.iIi1;
import com.bumptech.glide.manager.llL1ii;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import p184li11.IL;

/* JADX INFO: renamed from: com.bumptech.glide.L丨1丨1丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class L11I implements ComponentCallbacks2, Ll1 {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final CopyOnWriteArrayList f4501I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final LlLI1 f4502IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public IL f4503ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final ILL f4504L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final Runnable f24869LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final llL1ii f4505LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final com.bumptech.glide.manager.ILil f4506iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public boolean f24870iIilII1;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final com.bumptech.glide.ILil f4507ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final iIi1 f4508lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public boolean f4509li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final Context f4510;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public static final IL f24868i1 = (IL) IL.m14007iliiL(Bitmap.class).m13980iIl1il();

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public static final IL f4500ili11 = (IL) IL.m14007iliiL(GifDrawable.class).m13980iIl1il();

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public static final IL f4499LIl = (IL) ((IL) IL.IIi1II(p143l1IIi1.ILL.f30918I1I).ILI1Ll(Priority.LOW)).m13984iil1(true);

    /* JADX INFO: renamed from: com.bumptech.glide.L丨1丨1丨I$IL1Iii */
    public class IL1Iii implements Runnable {
        public IL1Iii() {
        }

        @Override // java.lang.Runnable
        public void run() {
            L11I l11i = L11I.this;
            l11i.f4504L11.ILil(l11i);
        }
    }

    /* JADX INFO: renamed from: com.bumptech.glide.L丨1丨1丨I$ILil */
    public class ILil implements ILil.IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final llL1ii f24871IL1Iii;

        public ILil(llL1ii lll1ii) {
            this.f24871IL1Iii = lll1ii;
        }

        @Override // com.bumptech.glide.manager.ILil.IL1Iii
        public void IL1Iii(boolean z) {
            if (z) {
                synchronized (L11I.this) {
                    this.f24871IL1Iii.Ilil();
                }
            }
        }
    }

    public L11I(com.bumptech.glide.ILil iLil, ILL ill, LlLI1 llLI1, Context context) {
        this(iLil, ill, llLI1, new llL1ii(), iLil.m4179iILLL1(), context);
    }

    public synchronized void I11li1(iIilII1.ILL ill, p184li11.ILil iLil) {
        this.f4508lliiI1.I1I(ill);
        this.f4505LlIl.m4306iILLL1(iLil);
    }

    public synchronized void Lil() {
        this.f4505LlIl.I1I();
    }

    public synchronized void LlLI1() {
        Lil();
        Iterator<L11I> it = this.f4502IIiI.getDescendants().iterator();
        while (it.hasNext()) {
            it.next().Lil();
        }
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public synchronized IL m4207L11I() {
        return this.f4503ILLIi;
    }

    public synchronized L11I iIi1(IL il2) {
        iIlLiL(il2);
        return this;
    }

    public synchronized void iIlLiL(IL il2) {
        this.f4503ILLIi = (IL) ((IL) il2.clone()).ILil();
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public synchronized void m4210lIlii() {
        this.f4505LlIl.m4307lLi1LL();
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public synchronized void m4211llL1ii() {
        this.f4505LlIl.m4305IL();
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final synchronized void m4212lLi1LL() {
        try {
            Iterator it = this.f4508lliiI1.ILil().iterator();
            while (it.hasNext()) {
                Ilil((iIilII1.ILL) it.next());
            }
            this.f4508lliiI1.IL1Iii();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }

    @Override // com.bumptech.glide.manager.Ll1
    public synchronized void onDestroy() {
        this.f4508lliiI1.onDestroy();
        m4212lLi1LL();
        this.f4505LlIl.ILil();
        this.f4504L11.IL1Iii(this);
        this.f4504L11.IL1Iii(this.f4506iI1iI);
        p048LIl.Ll1.I11L(this.f24869LLL);
        this.f4507ill.iIi1(this);
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
    }

    @Override // com.bumptech.glide.manager.Ll1
    public synchronized void onStart() {
        m4210lIlii();
        this.f4508lliiI1.onStart();
    }

    @Override // com.bumptech.glide.manager.Ll1
    public synchronized void onStop() {
        try {
            this.f4508lliiI1.onStop();
            if (this.f24870iIilII1) {
                m4212lLi1LL();
            } else {
                m4211llL1ii();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized String toString() {
        return super.toString() + "{tracker=" + this.f4505LlIl + ", treeNode=" + this.f4502IIiI + "}";
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public synchronized boolean m4214lL(iIilII1.ILL ill) {
        p184li11.ILil request = ill.getRequest();
        if (request == null) {
            return true;
        }
        if (!this.f4505LlIl.IL1Iii(request)) {
            return false;
        }
        this.f4508lliiI1.m4302IL(ill);
        ill.setRequest(null);
        return true;
    }

    public IiL I1I() {
        return IL1Iii(Drawable.class);
    }

    public IiL IL1Iii(Class cls) {
        return new IiL(this.f4507ill, this, cls, this.f4510);
    }

    public IiL ILil() {
        return IL1Iii(Bitmap.class).IL1Iii(f24868i1);
    }

    public void Ilil(iIilII1.ILL ill) {
        if (ill == null) {
            return;
        }
        I11L(ill);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public IiL m4204IL() {
        return IL1Iii(GifDrawable.class).IL1Iii(f4500ili11);
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public List m4205IiL() {
        return this.f4501I1L11L;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public IiL m4208iILLL1() {
        return IL1Iii(File.class).IL1Iii(f4499LIl);
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i) {
        if (i == 60 && this.f4509li11) {
            LlLI1();
        }
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public AbstractC1844il m4213il(Class cls) {
        return this.f4507ill.m4178L11I().Ilil(cls);
    }

    public final void I11L(iIilII1.ILL ill) {
        boolean zM4214lL = m4214lL(ill);
        p184li11.ILil request = ill.getRequest();
        if (!zM4214lL && !this.f4507ill.LlLI1(ill) && request != null) {
            ill.setRequest(null);
            request.clear();
        }
    }

    public IiL ILL(File file) {
        return I1I().LIiiILi(file);
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public IiL m4203ILl(String str) {
        return I1I().m4202l1L(str);
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public IiL m4206Ll1(Integer num) {
        return I1I().lIlIl(num);
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public IiL m4209lIiI(Object obj) {
        return I1I().m4199iIIi1(obj);
    }

    public L11I(com.bumptech.glide.ILil iLil, ILL ill, LlLI1 llLI1, llL1ii lll1ii, com.bumptech.glide.manager.I1I i1i, Context context) {
        this.f4508lliiI1 = new iIi1();
        IL1Iii iL1Iii = new IL1Iii();
        this.f24869LLL = iL1Iii;
        this.f4507ill = iLil;
        this.f4504L11 = ill;
        this.f4502IIiI = llLI1;
        this.f4505LlIl = lll1ii;
        this.f4510 = context;
        com.bumptech.glide.manager.ILil iLilIL1Iii = i1i.IL1Iii(context.getApplicationContext(), new ILil(lll1ii));
        this.f4506iI1iI = iLilIL1Iii;
        iLil.Lil(this);
        if (p048LIl.Ll1.m2069lIlii()) {
            p048LIl.Ll1.m2073lL(iL1Iii);
        } else {
            ill.ILil(this);
        }
        ill.ILil(iLilIL1Iii);
        this.f4501I1L11L = new CopyOnWriteArrayList(iLil.m4178L11I().I1I());
        iIlLiL(iLil.m4178L11I().m4183IL());
    }
}
