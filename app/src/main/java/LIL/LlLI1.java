package LIl;

import android.os.Looper;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import org.greenrobot.eventbus.EventBusException;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class LlLI1 {

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public static volatile LlLI1 f1398llL1ii;

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final Map f22499I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Map f22500IL1Iii;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public final boolean f22501ILL;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final Map f22502ILil;

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public final boolean f1399ILl;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final lIlii f22503Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final ThreadLocal f1400IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final llliI f1401IiL;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public final boolean f22504Lil;

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public final int f22505LlLI1;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final boolean f1402Ll1;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final ExecutorService f1403L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final RunnableC1257ILl f1404iILLL1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final boolean f1405lIiI;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final Lil f1406lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final boolean f1407il;

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public static final llL1ii f1397lIlii = new llL1ii();

    /* JADX INFO: renamed from: iIi1, reason: collision with root package name */
    public static final Map f22498iIi1 = new HashMap();

    public static final class I1I {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public boolean f22506I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final List f22507IL1Iii = new ArrayList();

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public boolean f22508ILil;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public Object f22509Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public l f1408IL;

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public boolean f1409lLi1LL;
    }

    public class IL1Iii extends ThreadLocal {
        public IL1Iii() {
        }

        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public I1I initialValue() {
            return new I1I();
        }
    }

    public LlLI1() {
        this(f1397lIlii);
    }

    public static void IL1Iii(List list, Class[] clsArr) {
        for (Class cls : clsArr) {
            if (!list.contains(cls)) {
                list.add(cls);
                IL1Iii(list, cls.getInterfaces());
            }
        }
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public synchronized void m2029Ll1(Object obj) {
        try {
            List list = (List) this.f22502ILil.get(obj);
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    m2031lIiI(obj, (Class) it.next());
                }
                this.f22502ILil.remove(obj);
            } else {
                obj.getClass().toString();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final boolean m2033il(Object obj, I1I i1i, Class cls) {
        CopyOnWriteArrayList<l> copyOnWriteArrayList;
        synchronized (this) {
            copyOnWriteArrayList = (CopyOnWriteArrayList) this.f22500IL1Iii.get(cls);
        }
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.isEmpty()) {
            return false;
        }
        for (l lVar : copyOnWriteArrayList) {
            i1i.f22509Ilil = obj;
            i1i.f1408IL = lVar;
            try {
                ILL(lVar, obj, i1i.f22506I1I);
                if (i1i.f1409lLi1LL) {
                    return true;
                }
            } finally {
                i1i.f22509Ilil = null;
                i1i.f1408IL = null;
                i1i.f1409lLi1LL = false;
            }
        }
        return true;
    }

    public static /* synthetic */ class ILil {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public static final /* synthetic */ int[] f22511IL1Iii;

        static {
            int[] iArr = new int[ThreadMode.values().length];
            f22511IL1Iii = iArr;
            try {
                iArr[ThreadMode.POSTING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f22511IL1Iii[ThreadMode.MAIN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f22511IL1Iii[ThreadMode.BACKGROUND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f22511IL1Iii[ThreadMode.ASYNC.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public LlLI1(llL1ii lll1ii) {
        this.f1400IL = new IL1Iii();
        this.f22500IL1Iii = new HashMap();
        this.f22502ILil = new HashMap();
        this.f22499I1I = new ConcurrentHashMap();
        this.f22503Ilil = new lIlii(this, Looper.getMainLooper(), 10);
        this.f1406lLi1LL = new Lil(this);
        this.f1404iILLL1 = new RunnableC1257ILl(this);
        List list = lll1ii.f1418il;
        this.f22505LlLI1 = list != null ? list.size() : 0;
        this.f1401IiL = new llliI(lll1ii.f1418il, lll1ii.f1414IiL, lll1ii.f1416iILLL1);
        this.f22501ILL = lll1ii.f22526IL1Iii;
        this.f1402Ll1 = lll1ii.f22527ILil;
        this.f1405lIiI = lll1ii.f22525I1I;
        this.f1399ILl = lll1ii.f1413IL;
        this.f1407il = lll1ii.f22528Ilil;
        this.f22504Lil = lll1ii.f1417lLi1LL;
        this.f1403L11I = lll1ii.f1415L11I;
    }

    public static LlLI1 ILil() {
        if (f1398llL1ii == null) {
            synchronized (LlLI1.class) {
                try {
                    if (f1398llL1ii == null) {
                        f1398llL1ii = new LlLI1();
                    }
                } finally {
                }
            }
        }
        return f1398llL1ii;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static List m2026iILLL1(Class cls) {
        List arrayList;
        Map map = f22498iIi1;
        synchronized (map) {
            try {
                arrayList = (List) map.get(cls);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    for (Class superclass = cls; superclass != null; superclass = superclass.getSuperclass()) {
                        arrayList.add(superclass);
                        IL1Iii(arrayList, superclass.getInterfaces());
                    }
                    f22498iIi1.put(cls, arrayList);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayList;
    }

    public ExecutorService I1I() {
        return this.f1403L11I;
    }

    public final void ILL(l lVar, Object obj, boolean z) {
        int i = ILil.f22511IL1Iii[lVar.f22534ILil.f22495ILil.ordinal()];
        if (i == 1) {
            m2032lLi1LL(lVar, obj);
            return;
        }
        if (i == 2) {
            if (z) {
                m2032lLi1LL(lVar, obj);
                return;
            } else {
                this.f22503Ilil.IL1Iii(lVar, obj);
                return;
            }
        }
        if (i == 3) {
            if (z) {
                this.f1406lLi1LL.IL1Iii(lVar, obj);
                return;
            } else {
                m2032lLi1LL(lVar, obj);
                return;
            }
        }
        if (i == 4) {
            this.f1404iILLL1.IL1Iii(lVar, obj);
            return;
        }
        throw new IllegalStateException("Unknown thread mode: " + lVar.f22534ILil.f22495ILil);
    }

    public void Ilil(iIlLiL iillil) {
        Object obj = iillil.f22515IL1Iii;
        l lVar = iillil.f22516ILil;
        iIlLiL.ILil(iillil);
        if (lVar.f22532I1I) {
            m2032lLi1LL(lVar, obj);
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final void m2027IL(l lVar, Object obj, Throwable th) {
        if (obj instanceof lL) {
            if (this.f22501ILL) {
                lVar.f22533IL1Iii.getClass().toString();
                lL lLVar = (lL) obj;
                Objects.toString(lLVar.f22529I1I);
                Objects.toString(lLVar.f1419IL);
                return;
            }
            return;
        }
        if (this.f1407il) {
            throw new EventBusException("Invoking subscriber failed", th);
        }
        if (this.f22501ILL) {
            obj.getClass().toString();
            lVar.f22533IL1Iii.getClass().toString();
        }
        if (this.f1405lIiI) {
            m2028IiL(new lL(this, th, obj, lVar.f22533IL1Iii));
        }
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public void m2028IiL(Object obj) {
        I1I i1i = (I1I) this.f1400IL.get();
        List list = i1i.f22507IL1Iii;
        list.add(obj);
        if (i1i.f22508ILil) {
            return;
        }
        i1i.f22506I1I = Looper.getMainLooper() == Looper.myLooper();
        i1i.f22508ILil = true;
        if (i1i.f1409lLi1LL) {
            throw new EventBusException("Internal error. Abort state was not reset");
        }
        while (!list.isEmpty()) {
            try {
                m2030L11I(list.remove(0), i1i);
            } finally {
                i1i.f22508ILil = false;
                i1i.f22506I1I = false;
            }
        }
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final void m2031lIiI(Object obj, Class cls) {
        List list = (List) this.f22500IL1Iii.get(cls);
        if (list != null) {
            int size = list.size();
            int i = 0;
            while (i < size) {
                l lVar = (l) list.get(i);
                if (lVar.f22533IL1Iii == obj) {
                    lVar.f22532I1I = false;
                    list.remove(i);
                    i--;
                    size--;
                }
                i++;
            }
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m2032lLi1LL(l lVar, Object obj) {
        try {
            lVar.f22534ILil.f22494IL1Iii.invoke(lVar.f22533IL1Iii, obj);
        } catch (IllegalAccessException e) {
            throw new IllegalStateException("Unexpected exception", e);
        } catch (InvocationTargetException e2) {
            m2027IL(lVar, obj, e2.getCause());
        }
    }

    public String toString() {
        return "EventBus[indexCount=" + this.f22505LlLI1 + ", eventInheritance=" + this.f22504Lil + "]";
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final void m2030L11I(Object obj, I1I i1i) {
        boolean zM2033il;
        Class<?> cls = obj.getClass();
        if (this.f22504Lil) {
            List listM2026iILLL1 = m2026iILLL1(cls);
            int size = listM2026iILLL1.size();
            zM2033il = false;
            for (int i = 0; i < size; i++) {
                zM2033il |= m2033il(obj, i1i, (Class) listM2026iILLL1.get(i));
            }
        } else {
            zM2033il = m2033il(obj, i1i, cls);
        }
        if (!zM2033il) {
            if (this.f1402Ll1) {
                cls.toString();
            }
            if (this.f1399ILl && cls != iIi1.class && cls != lL.class) {
                m2028IiL(new iIi1(this, obj));
            }
        }
    }
}
