package p2841;

import LiLli.ILil;
import androidx.core.internal.view.SupportMenu;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: 丨丨丨1.I丨iL, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public abstract class AbstractC3824IiL {

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static final Map f20518L11I = Collections.unmodifiableMap(new HashMap(1));

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final p2841.IL1Iii f34162IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public AbstractC3824IiL f34163ILil = null;

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public Object f34161I1I = null;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public Object f20519IL = null;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public int f34164Ilil = -1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public int f20522lLi1LL = 0;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public int f20521iILLL1 = 0;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public IlLLl f20520IiL = null;

    /* JADX INFO: renamed from: 丨丨丨1.I丨iL$IL1Iii */
    public class IL1Iii extends AbstractList {

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public L1l f20526;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public ArrayList f20525ill = new ArrayList(0);

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public List f20523L11 = null;

        /* JADX INFO: renamed from: 丨丨丨1.I丨iL$IL1Iii$IL1Iii, reason: collision with other inner class name */
        public class C1150IL1Iii implements Iterator {

            /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
            public int f20527ill = 0;

            public C1150IL1Iii() {
            }

            public void IL1Iii(int i, int i2) {
                int i3 = this.f20527ill;
                if (i3 > i) {
                    this.f20527ill = i3 + i2;
                }
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f20527ill < IL1Iii.this.f20525ill.size();
            }

            @Override // java.util.Iterator
            public Object next() {
                Object obj = IL1Iii.this.f20525ill.get(this.f20527ill);
                this.f20527ill++;
                return obj;
            }

            @Override // java.util.Iterator
            public void remove() {
                throw new UnsupportedOperationException();
            }
        }

        public final synchronized void I1I(int i, int i2) {
            List list = this.f20523L11;
            if (list == null) {
                return;
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((C1150IL1Iii) it.next()).IL1Iii(i, i2);
            }
        }

        public C1150IL1Iii IL1Iii() {
            C1150IL1Iii c1150IL1Iii;
            synchronized (this) {
                try {
                    if (this.f20523L11 == null) {
                        this.f20523L11 = new ArrayList(1);
                    }
                    c1150IL1Iii = new C1150IL1Iii();
                    this.f20523L11.add(c1150IL1Iii);
                } catch (Throwable th) {
                    throw th;
                }
            }
            return c1150IL1Iii;
        }

        public void ILil(C1150IL1Iii c1150IL1Iii) {
            synchronized (this) {
                try {
                    this.f20523L11.remove(c1150IL1Iii);
                    if (this.f20523L11.isEmpty()) {
                        this.f20523L11 = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public IL1Iii(L1l l1l) {
            this.f20526 = l1l;
        }

        @Override // java.util.AbstractList, java.util.List
        public void add(int i, Object obj) {
            if (obj == null) {
                throw new IllegalArgumentException();
            }
            AbstractC3824IiL abstractC3824IiL = AbstractC3824IiL.this;
            if ((abstractC3824IiL.f20521iILLL1 & 4) != 0) {
                throw new IllegalArgumentException("AST node cannot be modified");
            }
            AbstractC3824IiL abstractC3824IiL2 = (AbstractC3824IiL) obj;
            L1l l1l = this.f20526;
            AbstractC3824IiL.m17298il(abstractC3824IiL, abstractC3824IiL2, l1l.f20619IL, l1l.f34238I1I);
            AbstractC3824IiL abstractC3824IiL3 = AbstractC3824IiL.this;
            abstractC3824IiL3.f34162IL1Iii.m17246LlIl(abstractC3824IiL3, abstractC3824IiL2, this.f20526);
            this.f20525ill.add(i, obj);
            I1I(i, 1);
            abstractC3824IiL2.m17326(AbstractC3824IiL.this, this.f20526);
            AbstractC3824IiL abstractC3824IiL4 = AbstractC3824IiL.this;
            abstractC3824IiL4.f34162IL1Iii.m17245LIll(abstractC3824IiL4, abstractC3824IiL2, this.f20526);
        }

        @Override // java.util.AbstractList, java.util.List
        public Object get(int i) {
            return this.f20525ill.get(i);
        }

        @Override // java.util.AbstractList, java.util.List
        public Object remove(int i) {
            if ((AbstractC3824IiL.this.f20521iILLL1 & 4) != 0) {
                throw new IllegalArgumentException("AST node cannot be modified");
            }
            AbstractC3824IiL abstractC3824IiL = (AbstractC3824IiL) this.f20525ill.get(i);
            if ((abstractC3824IiL.f20521iILLL1 & 4) != 0) {
                throw new IllegalArgumentException("AST node cannot be modified");
            }
            AbstractC3824IiL abstractC3824IiL2 = AbstractC3824IiL.this;
            abstractC3824IiL2.f34162IL1Iii.m17238IIiI(abstractC3824IiL2, abstractC3824IiL, this.f20526);
            abstractC3824IiL.m17326(null, null);
            Object objRemove = this.f20525ill.remove(i);
            I1I(i, -1);
            AbstractC3824IiL abstractC3824IiL3 = AbstractC3824IiL.this;
            abstractC3824IiL3.f34162IL1Iii.m17253ill(abstractC3824IiL3, abstractC3824IiL, this.f20526);
            return objRemove;
        }

        @Override // java.util.AbstractList, java.util.List
        public Object set(int i, Object obj) {
            if (obj == null) {
                throw new IllegalArgumentException();
            }
            if ((AbstractC3824IiL.this.f20521iILLL1 & 4) != 0) {
                throw new IllegalArgumentException("AST node cannot be modified");
            }
            AbstractC3824IiL abstractC3824IiL = (AbstractC3824IiL) obj;
            AbstractC3824IiL abstractC3824IiL2 = (AbstractC3824IiL) this.f20525ill.get(i);
            if (abstractC3824IiL2 == abstractC3824IiL) {
                return abstractC3824IiL2;
            }
            if ((abstractC3824IiL2.f20521iILLL1 & 4) != 0) {
                throw new IllegalArgumentException("AST node cannot be modified");
            }
            AbstractC3824IiL abstractC3824IiL3 = AbstractC3824IiL.this;
            L1l l1l = this.f20526;
            AbstractC3824IiL.m17298il(abstractC3824IiL3, abstractC3824IiL, l1l.f20619IL, l1l.f34238I1I);
            AbstractC3824IiL abstractC3824IiL4 = AbstractC3824IiL.this;
            abstractC3824IiL4.f34162IL1Iii.m17259lliiI1(abstractC3824IiL4, abstractC3824IiL2, abstractC3824IiL, this.f20526);
            Object obj2 = this.f20525ill.set(i, abstractC3824IiL);
            abstractC3824IiL2.m17326(null, null);
            abstractC3824IiL.m17326(AbstractC3824IiL.this, this.f20526);
            AbstractC3824IiL abstractC3824IiL5 = AbstractC3824IiL.this;
            abstractC3824IiL5.f34162IL1Iii.m17268(abstractC3824IiL5, abstractC3824IiL2, abstractC3824IiL, this.f20526);
            return obj2;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f20525ill.size();
        }
    }

    /* JADX INFO: renamed from: I丨Ii, reason: contains not printable characters */
    public static List m17295IIi(List list) {
        list.remove(0);
        ArrayList arrayList = new ArrayList(list.size());
        arrayList.addAll(list);
        return Collections.unmodifiableList(arrayList);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static void m17297lLi1LL(IlLLl ilLLl, List list) {
        if (ilLLl.ILil() != ((Class) list.get(0))) {
            throw new RuntimeException("Structural property descriptor has wrong node class!");
        }
        list.add(ilLLl);
    }

    public abstract void I1I(AbstractC3828Ll1 abstractC3828Ll1);

    public final AbstractC3824IiL iIlLiL() {
        AbstractC3824IiL abstractC3824IiL = this;
        while (true) {
            AbstractC3824IiL abstractC3824IiLM17318lIlii = abstractC3824IiL.m17318lIlii();
            if (abstractC3824IiLM17318lIlii == null) {
                return abstractC3824IiL;
            }
            abstractC3824IiL = abstractC3824IiLM17318lIlii;
        }
    }

    /* JADX INFO: renamed from: lI丨II */
    public abstract List mo17204lIII(int i);

    /* JADX INFO: renamed from: ll丨L1ii */
    public abstract int mo17205llL1ii();

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static void m17298il(AbstractC3824IiL abstractC3824IiL, AbstractC3824IiL abstractC3824IiL2, boolean z, Class cls) {
        if (abstractC3824IiL2.f34162IL1Iii != abstractC3824IiL.f34162IL1Iii) {
            throw new IllegalArgumentException();
        }
        if (abstractC3824IiL2.m17318lIlii() != null) {
            throw new IllegalArgumentException();
        }
        if (z && abstractC3824IiL2 == abstractC3824IiL.iIlLiL()) {
            throw new IllegalArgumentException();
        }
        Class<?> cls2 = abstractC3824IiL2.getClass();
        if (cls == null || cls.isAssignableFrom(cls2)) {
            if ((abstractC3824IiL2.f20521iILLL1 & 4) != 0) {
                throw new IllegalArgumentException("AST node cannot be modified");
            }
        } else {
            throw new ClassCastException(cls2 + " is not an instance of " + cls);
        }
    }

    public List I11L(L1l l1l) {
        throw new RuntimeException("Node does not have this property");
    }

    public final int I11li1() {
        return this.f34164Ilil;
    }

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final void m17299I1L11L() {
        if (this.f34162IL1Iii.f34137IL1Iii >= 8) {
            throw new UnsupportedOperationException("Operation only supported in JLS2, JLS3 and JLS4 ASTs");
        }
    }

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final List m17300IIiI() {
        p2841.IL1Iii iL1Iii = this.f34162IL1Iii;
        return LL1IL(iL1Iii.f34137IL1Iii, iL1Iii.m17262il());
    }

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final void m17301ILLIi() {
        if (this.f34162IL1Iii.f34137IL1Iii < 10) {
            throw new UnsupportedOperationException("Operation only supported in ASTs with level JLS10 and above");
        }
    }

    public final void ILil(AbstractC3828Ll1 abstractC3828Ll1) {
        if (abstractC3828Ll1 == null) {
            throw new IllegalArgumentException();
        }
        if (abstractC3828Ll1.preVisit2(this)) {
            I1I(abstractC3828Ll1);
        }
        abstractC3828Ll1.postVisit(this);
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public final int m17302ILl() {
        return this.f20522lLi1LL;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final void m17303IL(AbstractC3828Ll1 abstractC3828Ll1, AbstractC3824IiL abstractC3824IiL) {
        if (abstractC3824IiL == null) {
            return;
        }
        abstractC3824IiL.ILil(abstractC3828Ll1);
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final void m17304IiL(StringBuffer stringBuffer) {
        ILil iLil = new ILil();
        ILil(iLil);
        stringBuffer.append(iLil.ILil());
    }

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final void m17305L11(int i, int i2) {
        if (i >= 0 && i2 < 0) {
            throw new IllegalArgumentException();
        }
        if (i < 0 && i2 != 0) {
            throw new IllegalArgumentException();
        }
        m17311L11I();
        this.f34164Ilil = i;
        this.f20522lLi1LL = i2;
    }

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public final void m17306LIl() {
        if (!this.f34162IL1Iii.m17262il()) {
            throw new UnsupportedOperationException("Operation only supported in ASTs with previewEnabled flag as true");
        }
    }

    /* JADX INFO: renamed from: LI丨丨l丨l, reason: contains not printable characters */
    public final void m17307LIll(int i) {
        this.f34162IL1Iii.m17247Ll1();
        this.f20521iILLL1 = (i & 65535) | (this.f20521iILLL1 & SupportMenu.CATEGORY_MASK);
    }

    public final void LLL() {
        if (this.f34162IL1Iii.f34137IL1Iii != 13) {
            throw new UnsupportedOperationException("Operation only supported in JLS13 AST");
        }
    }

    public final IlLLl Lil() {
        return this.f20520IiL;
    }

    public final int LlLI1() {
        return this.f20521iILLL1 >>> 16;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final p2841.IL1Iii m17309Ll1() {
        return this.f34162IL1Iii;
    }

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public final void m17310L1l(AbstractC3824IiL abstractC3824IiL, AbstractC3824IiL abstractC3824IiL2, iILLl iilll) {
        if ((this.f20521iILLL1 & 4) != 0) {
            throw new IllegalArgumentException("AST node cannot be modified");
        }
        if (abstractC3824IiL2 != null) {
            m17298il(this, abstractC3824IiL2, iilll.f34436Ilil, null);
        }
        if (abstractC3824IiL != null) {
            if ((abstractC3824IiL.f20521iILLL1 & 4) != 0) {
                throw new IllegalArgumentException("AST node cannot be modified");
            }
            if (abstractC3824IiL2 != null) {
                this.f34162IL1Iii.m17259lliiI1(this, abstractC3824IiL, abstractC3824IiL2, iilll);
            } else {
                this.f34162IL1Iii.m17238IIiI(this, abstractC3824IiL, iilll);
            }
            abstractC3824IiL.m17326(null, null);
        } else if (abstractC3824IiL2 != null) {
            this.f34162IL1Iii.m17246LlIl(this, abstractC3824IiL2, iilll);
        }
        if (abstractC3824IiL2 != null) {
            abstractC3824IiL2.m17326(this, iilll);
        }
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final void m17311L11I() {
        if ((this.f20521iILLL1 & 4) != 0) {
            throw new IllegalArgumentException("AST node cannot be modified");
        }
        this.f34162IL1Iii.m17247Ll1();
    }

    /* JADX INFO: renamed from: L丨lLLL */
    public Object mo17229LlLLL(LilI lilI, boolean z, Object obj) {
        throw new RuntimeException("Node does not have this property");
    }

    public final boolean equals(Object obj) {
        return this == obj;
    }

    public final void i1() {
        if (this.f34162IL1Iii.f34137IL1Iii <= 3) {
            throw new UnsupportedOperationException("Operation only supported in JLS4 and later AST");
        }
    }

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final void m17312iI1iI() {
        if (this.f34162IL1Iii.f34137IL1Iii != 2) {
            throw new UnsupportedOperationException("Operation only supported in JLS2 AST");
        }
    }

    public final Object iIi1(String str) {
        if (str == null) {
            throw new IllegalArgumentException();
        }
        Object obj = this.f34161I1I;
        if (obj == null) {
            return null;
        }
        if (!(obj instanceof String)) {
            return ((Map) obj).get(str);
        }
        if (str.equals(obj)) {
            return this.f20519IL;
        }
        return null;
    }

    public final void iIilII1() {
        if (this.f34162IL1Iii.f34137IL1Iii == 2) {
            throw new UnsupportedOperationException("Operation not supported in JLS2 AST");
        }
    }

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public final void m17314ili11() {
        if (this.f34162IL1Iii.f34137IL1Iii < 8) {
            throw new UnsupportedOperationException("Operation only supported in JLS8 and later AST");
        }
    }

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final void m17315ill(int i) {
        this.f20521iILLL1 = (i << 16) | (this.f20521iILLL1 & SupportMenu.CATEGORY_MASK);
    }

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public final void m17316l1IIi1() {
        this.f34162IL1Iii.m17242IL();
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final int m17317lIiI() {
        return this.f20521iILLL1 & 65535;
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public final AbstractC3824IiL m17318lIlii() {
        return this.f34163ILil;
    }

    public final void llI(LilI lilI) {
        this.f34162IL1Iii.m17243L11(this, lilI);
    }

    public boolean llliI(LilI lilI, boolean z, boolean z2) {
        throw new RuntimeException("Node does not have this property");
    }

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final void m17319lliiI1() {
        if (this.f34162IL1Iii.f34137IL1Iii != 12) {
            throw new UnsupportedOperationException("Operation only supported in JLS12 AST");
        }
    }

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final void m17320li11() {
        if (this.f34162IL1Iii.f34137IL1Iii < 9) {
            throw new UnsupportedOperationException("Operation only supported in JLS9 and later AST");
        }
    }

    public final String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        int length = stringBuffer.length();
        try {
            m17313iILLL1(stringBuffer);
        } catch (RuntimeException unused) {
            stringBuffer.setLength(length);
            stringBuffer.append("!");
            stringBuffer.append(m17308LlIl());
        }
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public final void m17321iILLl(LilI lilI) {
        if ((this.f20521iILLL1 & 4) != 0) {
            throw new IllegalArgumentException("AST node cannot be modified");
        }
        this.f34162IL1Iii.LLL(this, lilI);
        this.f34162IL1Iii.m17247Ll1();
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public final Object m17322lL(IlLLl ilLLl) {
        if (ilLLl instanceof LilI) {
            LilI lilI = (LilI) ilLLl;
            return lilI.m17419lLi1LL() == Integer.TYPE ? Integer.valueOf(mo173251(lilI, true, 0)) : lilI.m17419lLi1LL() == Boolean.TYPE ? Boolean.valueOf(llliI(lilI, true, false)) : mo17229LlLLL(lilI, true, null);
        }
        if (ilLLl instanceof iILLl) {
            return mo17206l((iILLl) ilLLl, true, null);
        }
        if (ilLLl instanceof L1l) {
            return I11L((L1l) ilLLl);
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: renamed from: 丨l丨 */
    public AbstractC3824IiL mo17206l(iILLl iilll, boolean z, AbstractC3824IiL abstractC3824IiL) {
        throw new RuntimeException("Node does not have this property");
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public final void m17323(AbstractC3824IiL abstractC3824IiL, AbstractC3824IiL abstractC3824IiL2, iILLl iilll) {
        if (abstractC3824IiL2 == null) {
            this.f34162IL1Iii.m17253ill(this, abstractC3824IiL, iilll);
        } else if (abstractC3824IiL != null) {
            this.f34162IL1Iii.m17268(this, abstractC3824IiL, abstractC3824IiL2, iilll);
        } else {
            this.f34162IL1Iii.m17245LIll(this, abstractC3824IiL2, iilll);
        }
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public int mo173251(LilI lilI, boolean z, int i) {
        throw new RuntimeException("Node does not have this property");
    }

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final void m17326(AbstractC3824IiL abstractC3824IiL, IlLLl ilLLl) {
        this.f34162IL1Iii.m17247Ll1();
        this.f34163ILil = abstractC3824IiL;
        this.f20520IiL = ilLLl;
    }

    public AbstractC3824IiL(p2841.IL1Iii iL1Iii) {
        if (iL1Iii != null) {
            this.f34162IL1Iii = iL1Iii;
            m17315ill(mo17205llL1ii());
            m17307LIll(iL1Iii.m17252iILLL1());
            return;
        }
        throw new IllegalArgumentException();
    }

    public static void ILL(Class cls, List list) {
        list.add(cls);
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public static Class m17296L111(int i) {
        switch (i) {
            case 1:
                return iIi1.class;
            case 2:
                return iIlLiL.class;
            case 3:
                return I11li1.class;
            case 4:
                return C3847lL.class;
            case 5:
                return I11L.class;
            case 6:
                return llliI.class;
            case 7:
                return C3848l.class;
            case 8:
                return LlLLL.class;
            case 9:
                return L111.class;
            case 10:
                return C3852LLlI1.class;
            case 11:
                return C1151.class;
            case 12:
                return llI.class;
            case 13:
                return l1IIi1.class;
            case 14:
                return IIi.class;
            case 15:
                return C3832ill.class;
            case 16:
                return L11.class;
            case 17:
                return C3827LlIl.class;
            case 18:
                return IIiI.class;
            case 19:
                return C3839li11.class;
            case 20:
                return i1.class;
            case 21:
                return iILilI.class;
            case 22:
                return i11i.class;
            case 23:
                return L1iI1.class;
            case 24:
                return C3838lL.class;
            case 25:
                return i1I1I1l.class;
            case 26:
                return iI1LI.class;
            case 27:
                return C1.class;
            case 28:
                return iILiiLl.class;
            case 29:
                return C1iIl.class;
            case 30:
                return LII.class;
            case 31:
                return iI1L1Ll.class;
            case 32:
                return C3830iLiLI.class;
            case 33:
                return Ll1.class;
            case 34:
                return LIiiILi.class;
            case 35:
                return iIIi1.class;
            case 36:
                return LLil.class;
            case 37:
                return IlL1ll1.class;
            case 38:
                return C3841IiIi.class;
            case 39:
                return LIIlL.class;
            case 40:
                return C3842L.class;
            case 41:
                return iiLL.class;
            case 42:
                return iL11ll.class;
            case 43:
                return iIli1.class;
            case 44:
                return C3835l11.class;
            case 45:
                return i1iL1.class;
            case 46:
                return C3836l1L.class;
            case 47:
                return LIlIlIL.class;
            case 48:
                return illl.class;
            case 49:
                return C3829iIL.class;
            case 50:
                return IiILI.class;
            case 51:
                return C3850IiL.class;
            case 52:
                return IiL.class;
            case 53:
                return LIIIiI.class;
            case 54:
                return l1ILIl.class;
            case 55:
                return C3851I.class;
            case 56:
                return C3831il.class;
            case 57:
                return Lii1ii.class;
            case 58:
                return lILi1lLl.class;
            case 59:
                return lIiILl1.class;
            case 60:
                return il1L.class;
            case 61:
                return LI1l.class;
            case 62:
                return ILI1Ll.class;
            case 63:
                return lI1I1.class;
            case 64:
                return C3837lIII.class;
            case 65:
                return IlILil.class;
            case 66:
                return Ili.class;
            case 67:
                return IillIi.class;
            case 68:
                return C3846ili.class;
            case 69:
                return Li1IL1.class;
            case 70:
                return ili11.class;
            case 71:
                return iI.class;
            case 72:
                return LIl.class;
            case 73:
                return LLlIiil.class;
            case 74:
                return C3854l1L.class;
            case 75:
                return i1lL1l.class;
            case 76:
                return C38491.class;
            case 77:
                return IL1.class;
            case 78:
                return li.class;
            case 79:
                return IliI.class;
            case 80:
                return iil1.class;
            case 81:
                return llL1ii.class;
            case 82:
                return lIlii.class;
            case 83:
                return IIi1II.class;
            case 84:
                return IiLi.class;
            case 85:
                return ILLIi.class;
            case 86:
                return LIlLi.class;
            case 87:
                return l.class;
            case 88:
                return lI11lLL.class;
            case 89:
                return lliiI1.class;
            case 90:
                return iiIIi11.class;
            case 91:
                return I1i1LL1.class;
            case 92:
                return LLIIllII.class;
            case 93:
                return L1li1.class;
            case 94:
                return ii1.class;
            case 95:
                return LlLiLL.class;
            case 96:
                return lIlIl.class;
            case 97:
                return I1LilL.class;
            case 98:
                return IliLL1i.class;
            case 99:
                return C3825Li1l.class;
            case 100:
                return LI1.class;
            case 101:
                return C3843L1l.class;
            case 102:
                return LLii1I.class;
            default:
                throw new IllegalArgumentException();
        }
    }

    public final void Ilil(AbstractC3828Ll1 abstractC3828Ll1, IL1Iii iL1Iii) {
        IL1Iii.C1150IL1Iii c1150IL1IiiIL1Iii = iL1Iii.IL1Iii();
        while (c1150IL1IiiIL1Iii.hasNext()) {
            try {
                ((AbstractC3824IiL) c1150IL1IiiIL1Iii.next()).ILil(abstractC3828Ll1);
            } finally {
                iL1Iii.ILil(c1150IL1IiiIL1Iii);
            }
        }
    }

    public List LL1IL(int i, boolean z) {
        return mo17204lIII(i);
    }

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final String m17308LlIl() {
        return super.toString();
    }

    public final int hashCode() {
        return super.hashCode();
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m17313iILLL1(StringBuffer stringBuffer) {
        m17304IiL(stringBuffer);
    }

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public final void m17324LLlI1(AbstractC3824IiL abstractC3824IiL, iILLl iilll) {
        abstractC3824IiL.m17326(this, iilll);
        this.f34162IL1Iii.m17251iI1iI();
    }
}
