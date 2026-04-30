package p184li11;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.Log;
import com.bumptech.glide.I1I;
import com.bumptech.glide.IL;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.RequestCoordinator;
import iI.Ll1;
import iIilII1.ILL;
import iIilII1.InterfaceC3360il;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import p005IIiI.L11I;
import p143l1IIi1.Ll1;
import p143l1IIi1.lL;
import p266.ILil;
import p266.lLi1LL;

/* JADX INFO: renamed from: l丨丨i11.iI丨LLL1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class iILLL1 implements ILil, InterfaceC3360il, lLi1LL {

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public static final boolean f17792LLlI1 = Log.isLoggable("GlideRequest", 2);

    /* JADX INFO: renamed from: I11L, reason: collision with root package name */
    public IL1Iii f31943I11L;

    /* JADX INFO: renamed from: I11li1, reason: collision with root package name */
    public long f31944I11li1;

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final Ll1 f31945I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public int f31946IL1Iii;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public final p184li11.IL1Iii f31947ILL;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final String f31948ILil;

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public final Priority f17793ILl;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final I1I f31949Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final Object f17794IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final IL f17795IiL;

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public RuntimeException f17796L111;

    /* JADX INFO: renamed from: LL1IL, reason: collision with root package name */
    public boolean f31950LL1IL;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public final ILL f31951Lil;

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public final List f31952LlLI1;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final int f17797Ll1;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final Object f17798L11I;

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public int f17799LlLLL;

    /* JADX INFO: renamed from: iIi1, reason: collision with root package name */
    public lL f31953iIi1;

    /* JADX INFO: renamed from: iIlLiL, reason: collision with root package name */
    public Ll1.IL f31954iIlLiL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final Context f17800iILLL1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final int f17801lIiI;

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public int f17802lIII;

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public final Executor f17803lIlii;

    /* JADX INFO: renamed from: llliI, reason: collision with root package name */
    public Drawable f31955llliI;

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public final i1.iILLL1 f17804llL1ii;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final RequestCoordinator f17805lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final Class f17806il;

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public volatile p143l1IIi1.Ll1 f17807lL;

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public Drawable f17808l;

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public Drawable f178091;

    /* JADX INFO: renamed from: l丨丨i11.iI丨LLL1$IL1Iii */
    public enum IL1Iii {
        PENDING,
        RUNNING,
        WAITING_FOR_SIZE,
        COMPLETE,
        FAILED,
        CLEARED
    }

    public iILLL1(Context context, IL il2, Object obj, Object obj2, Class cls, p184li11.IL1Iii iL1Iii, int i, int i2, Priority priority, ILL ill, I1I i1i, List list, RequestCoordinator requestCoordinator, p143l1IIi1.Ll1 ll1, i1.iILLL1 iilll1, Executor executor) {
        this.f31948ILil = f17792LLlI1 ? String.valueOf(super.hashCode()) : null;
        this.f31945I1I = iI.Ll1.IL1Iii();
        this.f17794IL = obj;
        this.f17800iILLL1 = context;
        this.f17795IiL = il2;
        this.f17798L11I = obj2;
        this.f17806il = cls;
        this.f31947ILL = iL1Iii;
        this.f17797Ll1 = i;
        this.f17801lIiI = i2;
        this.f17793ILl = priority;
        this.f31951Lil = ill;
        this.f31949Ilil = i1i;
        this.f31952LlLI1 = list;
        this.f17805lLi1LL = requestCoordinator;
        this.f17807lL = ll1;
        this.f17804llL1ii = iilll1;
        this.f17803lIlii = executor;
        this.f31943I11L = IL1Iii.PENDING;
        if (this.f17796L111 == null && il2.m4186iILLL1().IL1Iii(I1I.C0176I1I.class)) {
            this.f17796L111 = new RuntimeException("Glide request origin trace");
        }
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public static iILLL1 m14010l(Context context, IL il2, Object obj, Object obj2, Class cls, p184li11.IL1Iii iL1Iii, int i, int i2, Priority priority, ILL ill, I1I i1i, List list, RequestCoordinator requestCoordinator, p143l1IIi1.Ll1 ll1, i1.iILLL1 iilll1, Executor executor) {
        return new iILLL1(context, il2, obj, obj2, cls, iL1Iii, i, i2, priority, ill, i1i, list, requestCoordinator, ll1, iilll1, executor);
    }

    public final void I11li1(String str) {
    }

    @Override // p184li11.lLi1LL
    public void ILil(GlideException glideException) {
        m140201(glideException, 5);
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public static int m14009lL(int i, float f) {
        return i == Integer.MIN_VALUE ? i : Math.round(f * i);
    }

    public final void I11L() {
        RequestCoordinator requestCoordinator = this.f17805lLi1LL;
        if (requestCoordinator != null) {
            requestCoordinator.mo4312L11I(this);
        }
    }

    @Override // p184li11.lLi1LL
    public void I1I(lL lLVar, DataSource dataSource, boolean z) {
        this.f31945I1I.I1I();
        lL lLVar2 = null;
        try {
            synchronized (this.f17794IL) {
                try {
                    this.f31954iIlLiL = null;
                    if (lLVar == null) {
                        ILil(new GlideException("Expected to receive a Resource<R> with an object of " + this.f17806il + " inside, but instead got null."));
                        return;
                    }
                    Object obj = lLVar.get();
                    try {
                        if (obj == null || !this.f17806il.isAssignableFrom(obj.getClass())) {
                            this.f31953iIi1 = null;
                            StringBuilder sb = new StringBuilder();
                            sb.append("Expected to receive an object of ");
                            sb.append(this.f17806il);
                            sb.append(" but instead got ");
                            sb.append(obj != null ? obj.getClass() : "");
                            sb.append("{");
                            sb.append(obj);
                            sb.append("} inside Resource{");
                            sb.append(lLVar);
                            sb.append("}.");
                            sb.append(obj != null ? "" : " To indicate failure return a null Resource object, rather than a Resource object containing null data.");
                            ILil(new GlideException(sb.toString()));
                        } else if (m14016lIiI()) {
                            m14015LlLLL(lLVar, obj, dataSource, z);
                            return;
                        } else {
                            this.f31953iIi1 = null;
                            this.f31943I11L = IL1Iii.COMPLETE;
                            iI.ILL.m9995lLi1LL("GlideRequest", this.f31946IL1Iii);
                        }
                        this.f17807lL.ILL(lLVar);
                    } catch (Throwable th) {
                        lLVar2 = lLVar;
                        th = th;
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        } catch (Throwable th3) {
            if (lLVar2 != null) {
                this.f17807lL.ILL(lLVar2);
            }
            throw th3;
        }
    }

    @Override // p184li11.ILil
    public boolean IL1Iii() {
        boolean z;
        synchronized (this.f17794IL) {
            z = this.f31943I11L == IL1Iii.COMPLETE;
        }
        return z;
    }

    public final boolean ILL() {
        RequestCoordinator requestCoordinator = this.f17805lLi1LL;
        return requestCoordinator == null || requestCoordinator.mo4309IL(this);
    }

    @Override // p184li11.ILil
    public boolean Ilil(ILil iLil) {
        int i;
        int i2;
        Object obj;
        Class cls;
        p184li11.IL1Iii iL1Iii;
        Priority priority;
        int size;
        int i3;
        int i4;
        Object obj2;
        Class cls2;
        p184li11.IL1Iii iL1Iii2;
        Priority priority2;
        int size2;
        if (!(iLil instanceof iILLL1)) {
            return false;
        }
        synchronized (this.f17794IL) {
            try {
                i = this.f17797Ll1;
                i2 = this.f17801lIiI;
                obj = this.f17798L11I;
                cls = this.f17806il;
                iL1Iii = this.f31947ILL;
                priority = this.f17793ILl;
                List list = this.f31952LlLI1;
                size = list != null ? list.size() : 0;
            } finally {
            }
        }
        iILLL1 iilll1 = (iILLL1) iLil;
        synchronized (iilll1.f17794IL) {
            try {
                i3 = iilll1.f17797Ll1;
                i4 = iilll1.f17801lIiI;
                obj2 = iilll1.f17798L11I;
                cls2 = iilll1.f17806il;
                iL1Iii2 = iilll1.f31947ILL;
                priority2 = iilll1.f17793ILl;
                List list2 = iilll1.f31952LlLI1;
                size2 = list2 != null ? list2.size() : 0;
            } finally {
            }
        }
        return i == i3 && i2 == i4 && p048LIl.Ll1.I1I(obj, obj2) && cls.equals(cls2) && p048LIl.Ll1.ILil(iL1Iii, iL1Iii2) && priority == priority2 && size == size2;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // iIilII1.InterfaceC3360il
    /* JADX INFO: renamed from: I丨L */
    public void mo10157IL(int i, int i2) throws Throwable {
        Object obj;
        Priority priority;
        p143l1IIi1.ILL illIIi1;
        Map mapLLL;
        boolean zIll1LI1l;
        boolean zM13983iiIIi11;
        lLi1LL lli1llM13977LlLLL;
        boolean zM13974LlLiLL;
        boolean zM13968ILLIi;
        boolean zM13979iI1iI;
        boolean zM14004l;
        Executor executor;
        Object obj2;
        iILLL1 iilll1 = this;
        iilll1.f31945I1I.I1I();
        Object obj3 = iilll1.f17794IL;
        synchronized (obj3) {
            try {
                try {
                    boolean z = f17792LLlI1;
                    if (z) {
                        iilll1.I11li1("Got onSizeReady in " + p048LIl.iILLL1.IL1Iii(iilll1.f31944I11li1));
                    }
                    if (iilll1.f31943I11L == IL1Iii.WAITING_FOR_SIZE) {
                        IL1Iii iL1Iii = IL1Iii.RUNNING;
                        iilll1.f31943I11L = iL1Iii;
                        float fM13967IIiI = iilll1.f31947ILL.m13967IIiI();
                        iilll1.f17799LlLLL = m14009lL(i, fM13967IIiI);
                        iilll1.f17802lIII = m14009lL(i2, fM13967IIiI);
                        if (z) {
                            iilll1.I11li1("finished setup for calling load in " + p048LIl.iILLL1.IL1Iii(iilll1.f31944I11li1));
                        }
                        try {
                            p143l1IIi1.Ll1 ll1 = iilll1.f17807lL;
                            IL il2 = iilll1.f17795IiL;
                            try {
                                Object obj4 = iilll1.f17798L11I;
                                ILil iLilM14006 = iilll1.f31947ILL.m14006();
                                try {
                                    int i3 = iilll1.f17799LlLLL;
                                    int i4 = iilll1.f17802lIII;
                                    Class clsM13970IIi = iilll1.f31947ILL.m13970IIi();
                                    Class cls = iilll1.f17806il;
                                    try {
                                        priority = iilll1.f17793ILl;
                                        illIIi1 = iilll1.f31947ILL.iIi1();
                                        mapLLL = iilll1.f31947ILL.LLL();
                                        zIll1LI1l = iilll1.f31947ILL.ill1LI1l();
                                        zM13983iiIIi11 = iilll1.f31947ILL.m13983iiIIi11();
                                        lli1llM13977LlLLL = iilll1.f31947ILL.m13977LlLLL();
                                        zM13974LlLiLL = iilll1.f31947ILL.m13974LlLiLL();
                                        zM13968ILLIi = iilll1.f31947ILL.m13968ILLIi();
                                        zM13979iI1iI = iilll1.f31947ILL.m13979iI1iI();
                                        zM14004l = iilll1.f31947ILL.m14004l();
                                        executor = iilll1.f17803lIlii;
                                        obj2 = obj3;
                                    } catch (Throwable th) {
                                        th = th;
                                        obj = obj3;
                                    }
                                    try {
                                        iilll1.f31954iIlLiL = ll1.m12804lLi1LL(il2, obj4, iLilM14006, i3, i4, clsM13970IIi, cls, priority, illIIi1, mapLLL, zIll1LI1l, zM13983iiIIi11, lli1llM13977LlLLL, zM13974LlLiLL, zM13968ILLIi, zM13979iI1iI, zM14004l, iilll1, executor);
                                        if (iilll1.f31943I11L != iL1Iii) {
                                            iilll1.f31954iIlLiL = null;
                                        }
                                        if (z) {
                                            iilll1.I11li1("finished onSizeReady in " + p048LIl.iILLL1.IL1Iii(iilll1.f31944I11li1));
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        obj = obj2;
                                        throw th;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    obj = obj3;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                obj = obj3;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            obj = obj3;
                        }
                    }
                } catch (Throwable th6) {
                    th = th6;
                    obj = obj3;
                }
            } catch (Throwable th7) {
                th = th7;
                obj = iilll1;
            }
        }
    }

    @Override // p184li11.lLi1LL
    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public Object mo14012IiL() {
        this.f31945I1I.I1I();
        return this.f17794IL;
    }

    public final void Lil(Object obj) {
        List<I1I> list = this.f31952LlLI1;
        if (list == null) {
            return;
        }
        for (I1I i1i : list) {
        }
    }

    public final Drawable LlLI1() {
        if (this.f31955llliI == null) {
            Drawable drawableM14003lL = this.f31947ILL.m14003lL();
            this.f31955llliI = drawableM14003lL;
            if (drawableM14003lL == null && this.f31947ILL.I11li1() > 0) {
                this.f31955llliI = iIlLiL(this.f31947ILL.I11li1());
            }
        }
        return this.f31955llliI;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final boolean m14013Ll1() {
        RequestCoordinator requestCoordinator = this.f17805lLi1LL;
        return requestCoordinator == null || requestCoordinator.ILil(this);
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final void m14014L11I() {
        if (this.f31950LL1IL) {
            throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
        }
    }

    @Override // p184li11.ILil
    public void clear() {
        synchronized (this.f17794IL) {
            try {
                m14014L11I();
                this.f31945I1I.I1I();
                IL1Iii iL1Iii = this.f31943I11L;
                IL1Iii iL1Iii2 = IL1Iii.CLEARED;
                if (iL1Iii == iL1Iii2) {
                    return;
                }
                m14011ILl();
                lL lLVar = this.f31953iIi1;
                if (lLVar != null) {
                    this.f31953iIi1 = null;
                } else {
                    lLVar = null;
                }
                if (ILL()) {
                    this.f31951Lil.onLoadCleared(m14018lIlii());
                }
                iI.ILL.m9995lLi1LL("GlideRequest", this.f31946IL1Iii);
                this.f31943I11L = iL1Iii2;
                if (lLVar != null) {
                    this.f17807lL.ILL(lLVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean iIi1() {
        RequestCoordinator requestCoordinator = this.f17805lLi1LL;
        return requestCoordinator == null || !requestCoordinator.getRoot().IL1Iii();
    }

    public final Drawable iIlLiL(int i) {
        return L11I.IL1Iii(this.f17800iILLL1, i, this.f31947ILL.m13994lliiI1() != null ? this.f31947ILL.m13994lliiI1() : this.f17800iILLL1.getTheme());
    }

    @Override // p184li11.ILil
    /* JADX INFO: renamed from: iI丨LLL1 */
    public boolean mo4313iILLL1() {
        boolean z;
        synchronized (this.f17794IL) {
            z = this.f31943I11L == IL1Iii.COMPLETE;
        }
        return z;
    }

    @Override // p184li11.ILil
    public boolean isRunning() {
        boolean z;
        synchronized (this.f17794IL) {
            try {
                IL1Iii iL1Iii = this.f31943I11L;
                z = iL1Iii == IL1Iii.RUNNING || iL1Iii == IL1Iii.WAITING_FOR_SIZE;
            } finally {
            }
        }
        return z;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final boolean m14016lIiI() {
        RequestCoordinator requestCoordinator = this.f17805lLi1LL;
        return requestCoordinator == null || requestCoordinator.mo4310IiL(this);
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public final Drawable m14018lIlii() {
        if (this.f17808l == null) {
            Drawable drawableM13988l1IIi1 = this.f31947ILL.m13988l1IIi1();
            this.f17808l = drawableM13988l1IIi1;
            if (drawableM13988l1IIi1 == null && this.f31947ILL.m13975L1l() > 0) {
                this.f17808l = iIlLiL(this.f31947ILL.m13975L1l());
            }
        }
        return this.f17808l;
    }

    public final void llliI() {
        RequestCoordinator requestCoordinator = this.f17805lLi1LL;
        if (requestCoordinator != null) {
            requestCoordinator.I1I(this);
        }
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public final Drawable m14019llL1ii() {
        if (this.f178091 == null) {
            Drawable drawableI11L = this.f31947ILL.I11L();
            this.f178091 = drawableI11L;
            if (drawableI11L == null && this.f31947ILL.llliI() > 0) {
                this.f178091 = iIlLiL(this.f31947ILL.llliI());
            }
        }
        return this.f178091;
    }

    @Override // p184li11.ILil
    /* JADX INFO: renamed from: l丨Li1LL */
    public boolean mo4315lLi1LL() {
        boolean z;
        synchronized (this.f17794IL) {
            z = this.f31943I11L == IL1Iii.CLEARED;
        }
        return z;
    }

    @Override // p184li11.ILil
    public void pause() {
        synchronized (this.f17794IL) {
            try {
                if (isRunning()) {
                    clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public String toString() {
        Object obj;
        Class cls;
        synchronized (this.f17794IL) {
            obj = this.f17798L11I;
            cls = this.f17806il;
        }
        return super.toString() + "[model=" + obj + ", transcodeClass=" + cls + "]";
    }

    @Override // p184li11.ILil
    /* JADX INFO: renamed from: 丨il */
    public void mo4316il() {
        synchronized (this.f17794IL) {
            try {
                m14014L11I();
                this.f31945I1I.I1I();
                this.f31944I11li1 = p048LIl.iILLL1.ILil();
                Object obj = this.f17798L11I;
                if (obj == null) {
                    if (p048LIl.Ll1.I11li1(this.f17797Ll1, this.f17801lIiI)) {
                        this.f17799LlLLL = this.f17797Ll1;
                        this.f17802lIII = this.f17801lIiI;
                    }
                    m140201(new GlideException("Received null model"), m14019llL1ii() == null ? 5 : 3);
                    return;
                }
                IL1Iii iL1Iii = this.f31943I11L;
                IL1Iii iL1Iii2 = IL1Iii.RUNNING;
                if (iL1Iii == iL1Iii2) {
                    throw new IllegalArgumentException("Cannot restart a running request");
                }
                if (iL1Iii == IL1Iii.COMPLETE) {
                    I1I(this.f31953iIi1, DataSource.MEMORY_CACHE, false);
                    return;
                }
                Lil(obj);
                this.f31946IL1Iii = iI.ILL.ILil("GlideRequest");
                IL1Iii iL1Iii3 = IL1Iii.WAITING_FOR_SIZE;
                this.f31943I11L = iL1Iii3;
                if (p048LIl.Ll1.I11li1(this.f17797Ll1, this.f17801lIiI)) {
                    mo10157IL(this.f17797Ll1, this.f17801lIiI);
                } else {
                    this.f31951Lil.getSize(this);
                }
                IL1Iii iL1Iii4 = this.f31943I11L;
                if ((iL1Iii4 == iL1Iii2 || iL1Iii4 == iL1Iii3) && m14013Ll1()) {
                    this.f31951Lil.onLoadStarted(m14018lIlii());
                }
                if (f17792LLlI1) {
                    I11li1("finished run method in " + p048LIl.iILLL1.IL1Iii(this.f31944I11li1));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public final void m140201(GlideException glideException, int i) {
        boolean zILil;
        this.f31945I1I.I1I();
        synchronized (this.f17794IL) {
            try {
                glideException.setOrigin(this.f17796L111);
                int iM4184IiL = this.f17795IiL.m4184IiL();
                if (iM4184IiL <= i) {
                    Objects.toString(this.f17798L11I);
                    if (iM4184IiL <= 4) {
                        glideException.logRootCauses("Glide");
                    }
                }
                this.f31954iIlLiL = null;
                this.f31943I11L = IL1Iii.FAILED;
                I11L();
                boolean z = true;
                this.f31950LL1IL = true;
                try {
                    List list = this.f31952LlLI1;
                    if (list != null) {
                        Iterator it = list.iterator();
                        zILil = false;
                        while (it.hasNext()) {
                            zILil |= ((I1I) it.next()).ILil(glideException, this.f17798L11I, this.f31951Lil, iIi1());
                        }
                    } else {
                        zILil = false;
                    }
                    I1I i1i = this.f31949Ilil;
                    if (i1i == null || !i1i.ILil(glideException, this.f17798L11I, this.f31951Lil, iIi1())) {
                        z = false;
                    }
                    if (!(zILil | z)) {
                        m14017lIII();
                    }
                    this.f31950LL1IL = false;
                    iI.ILL.m9995lLi1LL("GlideRequest", this.f31946IL1Iii);
                } catch (Throwable th) {
                    this.f31950LL1IL = false;
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public final void m14011ILl() {
        m14014L11I();
        this.f31945I1I.I1I();
        this.f31951Lil.removeCallback(this);
        Ll1.IL il2 = this.f31954iIlLiL;
        if (il2 != null) {
            il2.IL1Iii();
            this.f31954iIlLiL = null;
        }
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public final void m14015LlLLL(lL lLVar, Object obj, DataSource dataSource, boolean z) {
        boolean zIL1Iii;
        boolean zIIi1 = iIi1();
        this.f31943I11L = IL1Iii.COMPLETE;
        this.f31953iIi1 = lLVar;
        if (this.f17795IiL.m4184IiL() <= 3) {
            obj.getClass();
            Objects.toString(dataSource);
            Objects.toString(this.f17798L11I);
            p048LIl.iILLL1.IL1Iii(this.f31944I11li1);
        }
        llliI();
        boolean z2 = true;
        this.f31950LL1IL = true;
        try {
            List list = this.f31952LlLI1;
            if (list != null) {
                Iterator it = list.iterator();
                zIL1Iii = false;
                while (it.hasNext()) {
                    Object obj2 = obj;
                    DataSource dataSource2 = dataSource;
                    zIL1Iii |= ((I1I) it.next()).IL1Iii(obj2, this.f17798L11I, this.f31951Lil, dataSource2, zIIi1);
                    obj = obj2;
                    dataSource = dataSource2;
                }
            } else {
                zIL1Iii = false;
            }
            Object obj3 = obj;
            DataSource dataSource3 = dataSource;
            I1I i1i = this.f31949Ilil;
            if (i1i == null || !i1i.IL1Iii(obj3, this.f17798L11I, this.f31951Lil, dataSource3, zIIi1)) {
                z2 = false;
            }
            if (!(z2 | zIL1Iii)) {
                this.f31951Lil.onResourceReady(obj3, this.f17804llL1ii.IL1Iii(dataSource3, zIIi1));
            }
            this.f31950LL1IL = false;
            iI.ILL.m9995lLi1LL("GlideRequest", this.f31946IL1Iii);
        } catch (Throwable th) {
            this.f31950LL1IL = false;
            throw th;
        }
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public final void m14017lIII() {
        Drawable drawableM14018lIlii;
        if (!m14013Ll1()) {
            return;
        }
        if (this.f17798L11I == null) {
            drawableM14018lIlii = m14019llL1ii();
        } else {
            drawableM14018lIlii = null;
        }
        if (drawableM14018lIlii == null) {
            drawableM14018lIlii = LlLI1();
        }
        if (drawableM14018lIlii == null) {
            drawableM14018lIlii = m14018lIlii();
        }
        this.f31951Lil.onLoadFailed(drawableM14018lIlii);
    }
}
