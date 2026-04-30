package p073L1l;

import android.util.Log;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import p048LIl.ILL;

/* JADX INFO: renamed from: L丨1l.丨il, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class C1304il implements p073L1l.ILil {

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final int f23357Ilil;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public int f2281lLi1LL;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final IiL f23355IL1Iii = new IiL();

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final ILil f23356ILil = new ILil();

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final Map f23354I1I = new HashMap();

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final Map f2280IL = new HashMap();

    /* JADX INFO: renamed from: L丨1l.丨il$IL1Iii */
    public static final class IL1Iii implements InterfaceC1303ILl {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public Class f23358I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final ILil f23359IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public int f23360ILil;

        @Override // p073L1l.InterfaceC1303ILl
        public void IL1Iii() {
            this.f23359IL1Iii.I1I(this);
        }

        public void ILil(int i, Class cls) {
            this.f23360ILil = i;
            this.f23358I1I = cls;
        }

        public boolean equals(Object obj) {
            if (obj instanceof IL1Iii) {
                IL1Iii iL1Iii = (IL1Iii) obj;
                if (this.f23360ILil == iL1Iii.f23360ILil && this.f23358I1I == iL1Iii.f23358I1I) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            int i = this.f23360ILil * 31;
            Class cls = this.f23358I1I;
            return i + (cls != null ? cls.hashCode() : 0);
        }

        public String toString() {
            return "Key{size=" + this.f23360ILil + "array=" + this.f23358I1I + AbstractJsonLexerKt.END_OBJ;
        }

        public IL1Iii(ILil iLil) {
            this.f23359IL1Iii = iLil;
        }
    }

    /* JADX INFO: renamed from: L丨1l.丨il$ILil */
    public static final class ILil extends I1I {
        @Override // p073L1l.I1I
        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public IL1Iii IL1Iii() {
            return new IL1Iii(this);
        }

        public IL1Iii Ilil(int i, Class cls) {
            IL1Iii iL1Iii = (IL1Iii) ILil();
            iL1Iii.ILil(i, cls);
            return iL1Iii;
        }
    }

    @Override // p073L1l.ILil
    public synchronized Object I1I(int i, Class cls) {
        Integer num;
        try {
            num = (Integer) m2747Ll1(cls).ceilingKey(Integer.valueOf(i));
        } catch (Throwable th) {
            throw th;
        }
        return ILL(Lil(i, num) ? this.f23356ILil.Ilil(num.intValue(), cls) : this.f23356ILil.Ilil(i, cls), cls);
    }

    @Override // p073L1l.ILil
    public synchronized void IL1Iii(int i) {
        try {
            if (i >= 40) {
                ILil();
            } else if (i >= 20 || i == 15) {
                m2749iILLL1(this.f23357Ilil / 2);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // p073L1l.ILil
    public synchronized void ILil() {
        m2749iILLL1(0);
    }

    @Override // p073L1l.ILil
    /* JADX INFO: renamed from: I丨L */
    public synchronized Object mo2722IL(int i, Class cls) {
        return ILL(this.f23356ILil.Ilil(i, cls), cls);
    }

    @Override // p073L1l.ILil
    public synchronized void put(Object obj) {
        Class<?> cls = obj.getClass();
        p073L1l.IL1Iii iL1IiiM2748L11I = m2748L11I(cls);
        int iIL1Iii = iL1IiiM2748L11I.IL1Iii(obj);
        int iILil = iL1IiiM2748L11I.ILil() * iIL1Iii;
        if (m2745ILl(iILil)) {
            IL1Iii iL1IiiIlil = this.f23356ILil.Ilil(iIL1Iii, cls);
            this.f23355IL1Iii.m2725IL(iL1IiiIlil, obj);
            NavigableMap navigableMapM2747Ll1 = m2747Ll1(cls);
            Integer num = (Integer) navigableMapM2747Ll1.get(Integer.valueOf(iL1IiiIlil.f23360ILil));
            Integer numValueOf = Integer.valueOf(iL1IiiIlil.f23360ILil);
            int iIntValue = 1;
            if (num != null) {
                iIntValue = 1 + num.intValue();
            }
            navigableMapM2747Ll1.put(numValueOf, Integer.valueOf(iIntValue));
            this.f2281lLi1LL += iILil;
            m2751lLi1LL();
        }
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public final boolean m2745ILl(int i) {
        return i <= this.f23357Ilil / 2;
    }

    public final boolean Lil(int i, Integer num) {
        if (num != null) {
            return m2750lIiI() || num.intValue() <= i * 8;
        }
        return false;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final NavigableMap m2747Ll1(Class cls) {
        NavigableMap navigableMap = (NavigableMap) this.f23354I1I.get(cls);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        this.f23354I1I.put(cls, treeMap);
        return treeMap;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final p073L1l.IL1Iii m2748L11I(Class cls) {
        p073L1l.IL1Iii iilll1;
        p073L1l.IL1Iii iL1Iii = (p073L1l.IL1Iii) this.f2280IL.get(cls);
        if (iL1Iii != null) {
            return iL1Iii;
        }
        if (cls.equals(int[].class)) {
            iilll1 = new L11I();
        } else {
            if (!cls.equals(byte[].class)) {
                throw new IllegalArgumentException("No array pool found for: " + cls.getSimpleName());
            }
            iilll1 = new iILLL1();
        }
        this.f2280IL.put(cls, iilll1);
        return iilll1;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final void m2749iILLL1(int i) {
        while (this.f2281lLi1LL > i) {
            Object objM2726lLi1LL = this.f23355IL1Iii.m2726lLi1LL();
            ILL.m2054IL(objM2726lLi1LL);
            p073L1l.IL1Iii iL1IiiM2746IiL = m2746IiL(objM2726lLi1LL);
            this.f2281lLi1LL -= iL1IiiM2746IiL.IL1Iii(objM2726lLi1LL) * iL1IiiM2746IiL.ILil();
            Ilil(iL1IiiM2746IiL.IL1Iii(objM2726lLi1LL), objM2726lLi1LL.getClass());
            if (Log.isLoggable(iL1IiiM2746IiL.getTag(), 2)) {
                iL1IiiM2746IiL.getTag();
                iL1IiiM2746IiL.IL1Iii(objM2726lLi1LL);
            }
        }
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final boolean m2750lIiI() {
        int i = this.f2281lLi1LL;
        return i == 0 || this.f23357Ilil / i >= 2;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final void m2751lLi1LL() {
        m2749iILLL1(this.f23357Ilil);
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final Object m2752il(IL1Iii iL1Iii) {
        return this.f23355IL1Iii.IL1Iii(iL1Iii);
    }

    public C1304il(int i) {
        this.f23357Ilil = i;
    }

    public final Object ILL(IL1Iii iL1Iii, Class cls) {
        p073L1l.IL1Iii iL1IiiM2748L11I = m2748L11I(cls);
        Object objM2752il = m2752il(iL1Iii);
        if (objM2752il != null) {
            this.f2281lLi1LL -= iL1IiiM2748L11I.IL1Iii(objM2752il) * iL1IiiM2748L11I.ILil();
            Ilil(iL1IiiM2748L11I.IL1Iii(objM2752il), cls);
        }
        if (objM2752il == null) {
            if (Log.isLoggable(iL1IiiM2748L11I.getTag(), 2)) {
                iL1IiiM2748L11I.getTag();
                int i = iL1Iii.f23360ILil;
            }
            return iL1IiiM2748L11I.newArray(iL1Iii.f23360ILil);
        }
        return objM2752il;
    }

    public final void Ilil(int i, Class cls) {
        NavigableMap navigableMapM2747Ll1 = m2747Ll1(cls);
        Integer num = (Integer) navigableMapM2747Ll1.get(Integer.valueOf(i));
        if (num != null) {
            if (num.intValue() == 1) {
                navigableMapM2747Ll1.remove(Integer.valueOf(i));
                return;
            } else {
                navigableMapM2747Ll1.put(Integer.valueOf(i), Integer.valueOf(num.intValue() - 1));
                return;
            }
        }
        throw new NullPointerException("Tried to decrement empty size, size: " + i + ", this: " + this);
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final p073L1l.IL1Iii m2746IiL(Object obj) {
        return m2748L11I(obj.getClass());
    }
}
