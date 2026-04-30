package p079LilIi;

import android.util.Log;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: renamed from: L丨ilI丨i.L丨1丨1丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public final class L11I {

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final int f23485Ilil;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public int f2422lLi1LL;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final iILLL1 f23483IL1Iii = new iILLL1();

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final ILil f23484ILil = new ILil();

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final Map f23482I1I = new HashMap();

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final Map f2421IL = new HashMap();

    /* JADX INFO: renamed from: L丨ilI丨i.L丨1丨1丨I$IL1Iii */
    public static final class IL1Iii implements InterfaceC1311il {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public Class f23486I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final ILil f23487IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public int f23488ILil;

        @Override // p079LilIi.InterfaceC1311il
        public void IL1Iii() {
            this.f23487IL1Iii.m2828IL(this);
        }

        public void ILil(int i, Class cls) {
            this.f23488ILil = i;
            this.f23486I1I = cls;
        }

        public boolean equals(Object obj) {
            if (obj instanceof IL1Iii) {
                IL1Iii iL1Iii = (IL1Iii) obj;
                if (this.f23488ILil == iL1Iii.f23488ILil && this.f23486I1I == iL1Iii.f23486I1I) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            int i = this.f23488ILil * 31;
            Class cls = this.f23486I1I;
            return i + (cls != null ? cls.hashCode() : 0);
        }

        public String toString() {
            return "Key{size=" + this.f23488ILil + "array=" + this.f23486I1I + AbstractJsonLexerKt.END_OBJ;
        }

        public IL1Iii(ILil iLil) {
            this.f23487IL1Iii = iLil;
        }
    }

    /* JADX INFO: renamed from: L丨ilI丨i.L丨1丨1丨I$ILil */
    public static final class ILil extends I1I {
        @Override // p079LilIi.I1I
        /* JADX INFO: renamed from: Ilil, reason: merged with bridge method [inline-methods] */
        public IL1Iii IL1Iii() {
            return new IL1Iii(this);
        }

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public IL1Iii m2844lLi1LL(int i, Class cls) {
            IL1Iii iL1Iii = (IL1Iii) I1I();
            iL1Iii.ILil(i, cls);
            return iL1Iii;
        }
    }

    public synchronized void IL1Iii() {
        m2836IL(0);
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public synchronized void m2835ILl(Object obj) {
        Class<?> cls = obj.getClass();
        p079LilIi.IL1Iii iL1IiiM2840iILLL1 = m2840iILLL1(cls);
        int iIL1Iii = iL1IiiM2840iILLL1.IL1Iii(obj);
        int iILil = iL1IiiM2840iILLL1.ILil() * iIL1Iii;
        if (m2838Ll1(iILil)) {
            IL1Iii iL1IiiM2844lLi1LL = this.f23484ILil.m2844lLi1LL(iIL1Iii, cls);
            this.f23483IL1Iii.m2846IL(iL1IiiM2844lLi1LL, obj);
            NavigableMap navigableMapM2843il = m2843il(cls);
            Integer num = (Integer) navigableMapM2843il.get(Integer.valueOf(iL1IiiM2844lLi1LL.f23488ILil));
            Integer numValueOf = Integer.valueOf(iL1IiiM2844lLi1LL.f23488ILil);
            int iIntValue = 1;
            if (num != null) {
                iIntValue = 1 + num.intValue();
            }
            navigableMapM2843il.put(numValueOf, Integer.valueOf(iIntValue));
            this.f2422lLi1LL += iILil;
            I1I();
        }
    }

    public synchronized Object Ilil(int i, Class cls) {
        Integer num;
        try {
            num = (Integer) m2843il(cls).ceilingKey(Integer.valueOf(i));
        } catch (Throwable th) {
            throw th;
        }
        return m2839L11I(m2841lIiI(i, num) ? this.f23484ILil.m2844lLi1LL(num.intValue(), cls) : this.f23484ILil.m2844lLi1LL(i, cls), cls);
    }

    public final void I1I() {
        m2836IL(this.f23485Ilil);
    }

    public final boolean ILL() {
        int i = this.f2422lLi1LL;
        return i == 0 || this.f23485Ilil / i >= 2;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final void m2836IL(int i) {
        while (this.f2422lLi1LL > i) {
            Object objM2847lLi1LL = this.f23483IL1Iii.m2847lLi1LL();
            p079LilIi.IL1Iii iL1IiiM2842lLi1LL = m2842lLi1LL(objM2847lLi1LL);
            this.f2422lLi1LL -= iL1IiiM2842lLi1LL.IL1Iii(objM2847lLi1LL) * iL1IiiM2842lLi1LL.ILil();
            ILil(iL1IiiM2842lLi1LL.IL1Iii(objM2847lLi1LL), objM2847lLi1LL.getClass());
            if (Log.isLoggable(iL1IiiM2842lLi1LL.getTag(), 2)) {
                iL1IiiM2842lLi1LL.getTag();
                iL1IiiM2842lLi1LL.IL1Iii(objM2847lLi1LL);
            }
        }
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final Object m2837IiL(IL1Iii iL1Iii) {
        return this.f23483IL1Iii.IL1Iii(iL1Iii);
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final boolean m2838Ll1(int i) {
        return i <= this.f23485Ilil / 2;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final p079LilIi.IL1Iii m2840iILLL1(Class cls) {
        p079LilIi.IL1Iii lli1ll;
        p079LilIi.IL1Iii iL1Iii = (p079LilIi.IL1Iii) this.f2421IL.get(cls);
        if (iL1Iii != null) {
            return iL1Iii;
        }
        if (cls.equals(int[].class)) {
            lli1ll = new IiL();
        } else {
            if (!cls.equals(byte[].class)) {
                throw new IllegalArgumentException("No array pool found for: " + cls.getSimpleName());
            }
            lli1ll = new lLi1LL();
        }
        this.f2421IL.put(cls, lli1ll);
        return lli1ll;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final boolean m2841lIiI(int i, Integer num) {
        if (num != null) {
            return ILL() || num.intValue() <= i * 8;
        }
        return false;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final NavigableMap m2843il(Class cls) {
        NavigableMap navigableMap = (NavigableMap) this.f23482I1I.get(cls);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        this.f23482I1I.put(cls, treeMap);
        return treeMap;
    }

    public L11I(int i) {
        this.f23485Ilil = i;
    }

    public final void ILil(int i, Class cls) {
        NavigableMap navigableMapM2843il = m2843il(cls);
        Integer num = (Integer) navigableMapM2843il.get(Integer.valueOf(i));
        if (num != null) {
            if (num.intValue() == 1) {
                navigableMapM2843il.remove(Integer.valueOf(i));
                return;
            } else {
                navigableMapM2843il.put(Integer.valueOf(i), Integer.valueOf(num.intValue() - 1));
                return;
            }
        }
        throw new NullPointerException("Tried to decrement empty size, size: " + i + ", this: " + this);
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final Object m2839L11I(IL1Iii iL1Iii, Class cls) {
        p079LilIi.IL1Iii iL1IiiM2840iILLL1 = m2840iILLL1(cls);
        Object objM2837IiL = m2837IiL(iL1Iii);
        if (objM2837IiL != null) {
            this.f2422lLi1LL -= iL1IiiM2840iILLL1.IL1Iii(objM2837IiL) * iL1IiiM2840iILLL1.ILil();
            ILil(iL1IiiM2840iILLL1.IL1Iii(objM2837IiL), cls);
        }
        if (objM2837IiL == null) {
            if (Log.isLoggable(iL1IiiM2840iILLL1.getTag(), 2)) {
                iL1IiiM2840iILLL1.getTag();
                int i = iL1Iii.f23488ILil;
            }
            return iL1IiiM2840iILLL1.newArray(iL1Iii.f23488ILil);
        }
        return objM2837IiL;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final p079LilIi.IL1Iii m2842lLi1LL(Object obj) {
        return m2840iILLL1(obj.getClass());
    }
}
