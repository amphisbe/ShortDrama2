package Il1iLLi;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.C3742il;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.IiL;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.lIiI;

/* JADX INFO: renamed from: Il1iLLi.ll丨L1ii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class llL1ii {

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static boolean f458IiL = true;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static final llL1ii f459L11I;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static final llL1ii f460il;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public HashMap f21658IL1Iii = new HashMap();

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public HashMap f21659ILil = new HashMap();

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public Set f21657I1I = new HashSet();

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public iIIi1[] f461IL = new iIIi1[0];

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public iIIi1[] f21660Ilil = new iIIi1[1024];

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public int f463lLi1LL = 0;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public iIIi1[] f462iILLL1 = new iIIi1[4];

    /* JADX INFO: renamed from: Il1iLLi.ll丨L1ii$IL1Iii */
    public class IL1Iii extends IIi {

        /* JADX INFO: renamed from: I1LI11, reason: collision with root package name */
        public final /* synthetic */ org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1[] f21661I1LI11;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public IL1Iii(C3742il c3742il, LIll[] lIllArr, InterfaceC1178LlIl interfaceC1178LlIl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1[] llLI1Arr) {
            super(c3742il, lIllArr, interfaceC1178LlIl);
            this.f21661I1LI11 = llLI1Arr;
        }

        @Override // Il1iLLi.IIi
        /* JADX INFO: renamed from: L丨1丨1丨I */
        public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil mo602L11I(int i) {
            return this.f21661I1LI11[i];
        }
    }

    /* JADX INFO: renamed from: Il1iLLi.ll丨L1ii$ILil */
    public class ILil {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public Set f21662I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public Set f21663IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public Set f21664ILil;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public Map f21665Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil f465IL;

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public Set f467lLi1LL;

        public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] ILL(boolean z, LIll lIll) {
            int size = this.f21662I1I.size();
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr = new org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[size];
            Iterator it = this.f21662I1I.iterator();
            long j = lIll.f399I1IL;
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil = null;
            int i = 0;
            while (it.hasNext()) {
                org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil2 = ((iIIi1) it.next()).f21626IL1Iii;
                if (!z || lil2.mo579iliiL(true)) {
                    if (lil2 instanceof AbstractC3741ILl) {
                        lilArr[i] = lil2;
                        j |= lil2.f18424ILlLl & 108086391056891904L;
                        i++;
                    } else {
                        if (lil != null) {
                            return org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f18369Li;
                        }
                        lil = lil2;
                    }
                }
            }
            if (i == 0) {
                return lil != null ? new org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[]{lil} : org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f18369Li;
            }
            if (i == 1 && lil != null) {
                return new org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[]{lil};
            }
            if (i < size) {
                org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr2 = new org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[i];
                System.arraycopy(lilArr, 0, lilArr2, 0, i);
                lilArr = lilArr2;
            }
            m816Ll1(j, lilArr, lIll.f18432lilli);
            IiL.m14805i1I1I1l(lilArr);
            return lilArr;
        }

        public ILil() {
        }

        public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil I1I(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil, long j, C3742il c3742il) {
            Set set = this.f21664ILil;
            if (set != null) {
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    j |= ((iIIi1) it.next()).f481iILLL1;
                }
            }
            Set set2 = this.f21663IL1Iii;
            if (set2 != null) {
                Iterator it2 = set2.iterator();
                while (it2.hasNext()) {
                    j |= ((iIIi1) it2.next()).f481iILLL1;
                }
            }
            Set set3 = this.f21662I1I;
            if (set3 != null) {
                Iterator it3 = set3.iterator();
                while (it3.hasNext()) {
                    j |= ((iIIi1) it3.next()).f481iILLL1;
                }
            }
            if (j == 108086391056891904L) {
                return lil.IlILI();
            }
            Il1iLLi.ILil[] iLilArrM14933iil1 = c3742il.m14933iil1(j);
            return iLilArrM14933iil1 != null ? c3742il.m14957lL(lil, iLilArrM14933iil1) : lil;
        }

        public final boolean ILil(iIIi1 iiii1) {
            int i = iiii1.f21627ILil;
            if (i == 2) {
                if (this.f21662I1I == null) {
                    this.f21662I1I = new HashSet();
                }
                return this.f21662I1I.add(iiii1);
            }
            if (i == 3) {
                if (this.f21663IL1Iii == null) {
                    this.f21663IL1Iii = new HashSet();
                }
                return this.f21663IL1Iii.add(iiii1);
            }
            if (i == 4) {
                if (this.f21664ILil == null) {
                    this.f21664ILil = new HashSet();
                }
                return this.f21664ILil.add(iiii1);
            }
            throw new IllegalArgumentException("Unexpected bound relation in : " + iiii1);
        }

        public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil Ilil() {
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil = this.f465IL;
            if (lil != null && lil.mo579iliiL(true)) {
                org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil2 = this.f465IL;
                switch (lil2.f18423lilIL) {
                    case 26:
                    case 27:
                    case 28:
                    case 29:
                    case 30:
                    case 31:
                    case 32:
                    case 33:
                        return lil2;
                }
            }
            Set set = this.f21662I1I;
            if (set != null) {
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil3 = ((iIIi1) it.next()).f21626IL1Iii;
                    if (lil3.mo579iliiL(true)) {
                        switch (lil3.f18423lilIL) {
                            case 26:
                            case 27:
                            case 28:
                            case 29:
                            case 30:
                            case 31:
                            case 32:
                            case 33:
                                return lil3;
                        }
                    }
                }
            }
            Set set2 = this.f21663IL1Iii;
            if (set2 == null) {
                return null;
            }
            Iterator it2 = set2.iterator();
            while (it2.hasNext()) {
                org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil4 = ((iIIi1) it2.next()).f21626IL1Iii;
                if (lil4.mo579iliiL(true)) {
                    switch (lil4.f18423lilIL) {
                        case 26:
                        case 27:
                        case 28:
                        case 29:
                        case 30:
                        case 31:
                        case 32:
                        case 33:
                            return lil4;
                    }
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public ILil m814IL() {
            ILil iLil = llL1ii.this.new ILil();
            if (this.f21663IL1Iii != null) {
                iLil.f21663IL1Iii = new HashSet(this.f21663IL1Iii);
            }
            if (this.f21664ILil != null) {
                iLil.f21664ILil = new HashSet(this.f21664ILil);
            }
            if (this.f21662I1I != null) {
                iLil.f21662I1I = new HashSet(this.f21662I1I);
            }
            iLil.f465IL = this.f465IL;
            if (this.f467lLi1LL != null) {
                iLil.f467lLi1LL = new HashSet(this.f467lLi1LL);
            }
            return iLil;
        }

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] m815IiL(boolean z, LIll lIll) {
            int size = this.f21663IL1Iii.size();
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr = new org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[size];
            long j = lIll.f399I1IL;
            int i = 0;
            for (iIIi1 iiii1 : this.f21663IL1Iii) {
                org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil = iiii1.f21626IL1Iii;
                if (!z || lil.mo579iliiL(true)) {
                    lilArr[i] = lil;
                    j |= iiii1.f481iILLL1;
                    i++;
                }
            }
            if (i == 0) {
                return org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f18369Li;
            }
            if (i < size) {
                org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr2 = new org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[i];
                System.arraycopy(lilArr, 0, lilArr2, 0, i);
                lilArr = lilArr2;
            }
            m816Ll1(j, lilArr, lIll.f18432lilli);
            IiL.m14805i1I1I1l(lilArr);
            return lilArr;
        }

        /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
        public final void m816Ll1(long j, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr, C3742il c3742il) {
            int i = 0;
            if (j == 108086391056891904L) {
                while (i < lilArr.length) {
                    lilArr[i] = lilArr[i].IlILI();
                    i++;
                }
            } else {
                Il1iLLi.ILil[] iLilArrM14933iil1 = c3742il.m14933iil1(j);
                if (iLilArrM14933iil1 != null) {
                    while (i < lilArr.length) {
                        lilArr[i] = c3742il.m14957lL(lilArr[i], iLilArrM14933iil1);
                        i++;
                    }
                }
            }
        }

        /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public void m817L11I(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil, LIll lIll, C3742il c3742il) {
            if (c3742il.f18600i1i.f19117iiIIi11) {
                long j = lIll.f18424ILlLl & 108086391056891904L;
                long j2 = lil.f18424ILlLl;
                long j3 = j2 | j;
                org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil2 = this.f465IL;
                if (lil2 != null) {
                    j3 |= lil2.f18424ILlLl;
                }
                long j4 = j3 & 108086391056891904L;
                if (j4 != 108086391056891904L) {
                    j = j4;
                }
                if (j != (108086391056891904L & j2)) {
                    Il1iLLi.ILil[] iLilArrM14933iil1 = c3742il.m14933iil1(j);
                    if (iLilArrM14933iil1 != null) {
                        lil = c3742il.m14957lL(lil.IlILI(), iLilArrM14933iil1);
                    } else if (lil.I1()) {
                        lil = lil.IlILI();
                    }
                }
            }
            this.f465IL = lil;
        }

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public boolean m818iILLL1(LIll lIll) {
            Set set = this.f467lLi1LL;
            if (set != null && set.contains(lIll)) {
                return true;
            }
            Map map = this.f21665Ilil;
            return map != null && map.containsKey(lIll);
        }

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public int m819lLi1LL(iIIi1[] iiii1Arr, int i) {
            Set set = this.f21663IL1Iii;
            if (set != null) {
                int size = set.size();
                System.arraycopy(this.f21663IL1Iii.toArray(), 0, iiii1Arr, i, size);
                i += size;
            }
            Set set2 = this.f21664ILil;
            if (set2 != null) {
                int size2 = set2.size();
                System.arraycopy(this.f21664ILil.toArray(), 0, iiii1Arr, i, size2);
                i += size2;
            }
            Set set3 = this.f21662I1I;
            if (set3 == null) {
                return i;
            }
            int size3 = set3.size();
            System.arraycopy(this.f21662I1I.toArray(), 0, iiii1Arr, i, size3);
            return i + size3;
        }

        /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
        public int m820il() {
            Set set = this.f21663IL1Iii;
            int size = set != null ? set.size() : 0;
            Set set2 = this.f21664ILil;
            if (set2 != null) {
                size += set2.size();
            }
            Set set3 = this.f21662I1I;
            return set3 != null ? size + set3.size() : size;
        }

        public boolean IL1Iii(iIIi1 iiii1) {
            boolean zILil = ILil(iiii1);
            if (zILil) {
                Set hashSet = this.f467lLi1LL;
                if (hashSet == null) {
                    hashSet = new HashSet();
                }
                iiii1.f21626IL1Iii.mo584l1IIi1(hashSet);
                if (this.f467lLi1LL == null && hashSet.size() > 0) {
                    this.f467lLi1LL = hashSet;
                }
            }
            return zILil;
        }
    }

    public static /* synthetic */ iIIi1 I1I(iIIi1 iiii1, iIIi1 iiii12) {
        return iiii1;
    }

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] m785IIiI(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil2) {
        if (lil != null && lil.f18423lilIL != 1 && lil2 != null && lil2.f18423lilIL != 1) {
            if (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(lil.m14868l1L(), lil2.m14868l1L())) {
                return new org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[]{lil, lil2};
            }
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lilIIilII1 = lil2.iIilII1(lil);
            if (lilIIilII1 != null) {
                return new org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[]{lil, lilIIilII1};
            }
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArrM785IIiI = m785IIiI(lil.mo581i1lL1l(), lil2);
            if (lilArrM785IIiI != null) {
                return lilArrM785IIiI;
            }
            AbstractC3741ILl[] abstractC3741ILlArrMo589L = lil.mo589L();
            if (abstractC3741ILlArrMo589L != null) {
                for (AbstractC3741ILl abstractC3741ILl : abstractC3741ILlArrMo589L) {
                    org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArrM785IIiI2 = m785IIiI(abstractC3741ILl, lil2);
                    if (lilArrM785IIiI2 != null) {
                        return lilArrM785IIiI2;
                    }
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public void m788IiL(IiL iiL, org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1[] llLI1Arr, LIll[] lIllArr) {
        int length = llLI1Arr.length;
        for (int i = 0; i < length; i++) {
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1 llLI1 = llLI1Arr[i];
            LIll lIll = lIllArr[i];
            iIIi1[] iiii1ArrM14872LLi = llLI1.m14872LLi(lIll, new IIi(iiL));
            if (!(iiii1ArrM14872LLi.length > 0 ? m797iILLL1(iiii1ArrM14872LLi, iiL.f18405ILl) : false)) {
                Ilil(new iIIi1(lIll, iiL.f32442Lil, 2), iiL.f18405ILl);
            }
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final boolean m797iILLL1(iIIi1[] iiii1Arr, C3742il c3742il) {
        boolean zI1I = false;
        for (int i = 0; i < iiii1Arr.length; i++) {
            Ilil(iiii1Arr[i], c3742il);
            zI1I |= iiii1Arr[i].I1I();
        }
        return zI1I;
    }

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public int m798ill(LIll[] lIllArr) {
        int i = 0;
        for (LIll lIll : lIllArr) {
            if (!m806iILLl(lIll)) {
                i++;
            }
        }
        return i;
    }

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final C1190l[] m805lliiI1(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil2, boolean z) {
        if (lil == null || lil.mo507llL1ii() != 260 || lil2 == null || lil2.mo507llL1ii() != 260 || org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(lil, lil2)) {
            return null;
        }
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArrMo14858ii1 = lil.mo14858ii1();
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArrMo14858ii12 = lil2.mo14858ii1();
        if (lilArrMo14858ii1 != null && lilArrMo14858ii12 != null && lilArrMo14858ii1.length == lilArrMo14858ii12.length) {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < lilArrMo14858ii1.length; i++) {
                org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil3 = lilArrMo14858ii1[i];
                org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil4 = lilArrMo14858ii12[i];
                if (!lil3.mo574LllI11() && !lil4.mo574LllI11() && !org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(lil3, lil4)) {
                    arrayList.add(C1190l.m945il(lil3, lil4, 4, z));
                }
            }
            if (arrayList.size() > 0) {
                return (C1190l[]) arrayList.toArray(new C1190l[arrayList.size()]);
            }
            return null;
        }
        return null;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public void m807il(IiL iiL, IIi iIi, int i, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil2, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil3) {
        C1190l c1190lM944L11I;
        if (i == 1) {
            c1190lM944L11I = lil3.f18423lilIL == 1 ? C1190l.m944L11I(lil, lil2, 2) : null;
            if (lil.f18423lilIL == 1) {
                c1190lM944L11I = C1190l.m944L11I(iIi.I1I(iIi, lil3), lil2, 2);
            }
        } else {
            c1190lM944L11I = C1190l.m944L11I(iIi.I1I(iIi, lil3), lil2, 2);
        }
        if (c1190lM944L11I != null) {
            m789L11(iiL, c1190lM944L11I);
        }
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public boolean m808lL(LIll lIll, LIll lIll2) {
        LIll lIllMo609LLil = lIll.mo609LLil();
        LIll lIllMo609LLil2 = lIll2.mo609LLil();
        if (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(lIllMo609LLil, lIllMo609LLil2)) {
            return true;
        }
        boolean z = false;
        for (Map.Entry entry : this.f21659ILil.entrySet()) {
            lIiI liii = (lIiI) entry.getKey();
            int i = 0;
            while (true) {
                org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr = liii.f18586LlI1;
                if (i >= lilArr.length) {
                    break;
                }
                if (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(lilArr[i], lIllMo609LLil)) {
                    if (((lIiI) entry.getValue()).Ll1(new org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[]{lIllMo609LLil2}, -1) || liii.Ll1(new org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[]{lIllMo609LLil2}, i)) {
                        return true;
                    }
                } else if (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(liii.f18586LlI1[i], lIllMo609LLil2)) {
                    z = true;
                }
                i++;
            }
        }
        if (z) {
            ILil iLil = (ILil) this.f21658IL1Iii.get(lIllMo609LLil2);
            if (iLil != null && iLil.m818iILLL1(lIllMo609LLil)) {
                return true;
            }
        } else {
            ILil iLil2 = (ILil) this.f21658IL1Iii.get(lIllMo609LLil);
            if (iLil2 != null && iLil2.m818iILLL1(lIllMo609LLil2)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public boolean m810(LIll lIll, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr) {
        if (lilArr != null) {
            for (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil : lilArr) {
                int i = lil.f18423lilIL;
                if (i != 1 && i != 21 && i != 25) {
                    return false;
                }
            }
        }
        return true;
    }

    static {
        String property = System.getProperty("enableOptimizationForBug543480");
        if (property != null) {
            f458IiL = property.equalsIgnoreCase("true");
        }
        f459L11I = new llL1ii();
        f460il = new llL1ii();
    }

    public static /* synthetic */ boolean IL1Iii(iIIi1 iiii1) {
        return iiii1.f21627ILil == 4;
    }

    public final C1190l[] I11L(iIIi1 iiii1, iIIi1 iiii12) {
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArrM785IIiI = m785IIiI(iiii1.f21626IL1Iii, iiii12.f21626IL1Iii);
        if (lilArrM785IIiI != null) {
            return m805lliiI1(lilArrM785IIiI[0], lilArrM785IIiI[1], iiii1.f482lLi1LL || iiii12.f482lLi1LL);
        }
        return null;
    }

    public llL1ii I11li1() {
        llL1ii lll1ii = new llL1ii();
        for (Map.Entry entry : this.f21658IL1Iii.entrySet()) {
            lll1ii.f21658IL1Iii.put((LIll) entry.getKey(), ((ILil) entry.getValue()).m814IL());
        }
        lll1ii.f21657I1I.addAll(this.f21657I1I);
        lll1ii.f21659ILil.putAll(this.f21659ILil);
        iIIi1[] iiii1Arr = this.f461IL;
        iIIi1[] iiii1Arr2 = new iIIi1[iiii1Arr.length];
        lll1ii.f461IL = iiii1Arr2;
        System.arraycopy(iiii1Arr, 0, iiii1Arr2, 0, this.f461IL.length);
        iIIi1[] iiii1Arr3 = this.f21660Ilil;
        iIIi1[] iiii1Arr4 = new iIIi1[iiii1Arr3.length];
        lll1ii.f21660Ilil = iiii1Arr4;
        System.arraycopy(iiii1Arr3, 0, iiii1Arr4, 0, this.f21660Ilil.length);
        lll1ii.f463lLi1LL = this.f463lLi1LL;
        return lll1ii;
    }

    public final C1190l ILL(iIIi1 iiii1, iIIi1 iiii12) {
        boolean z = true;
        if (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(iiii1.f21674Ilil, iiii12.f21626IL1Iii)) {
            LIll lIll = iiii12.f21674Ilil;
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil = iiii1.f21626IL1Iii;
            int i = iiii1.f21627ILil;
            if (!iiii12.f482lLi1LL && !iiii1.f482lLi1LL) {
                z = false;
            }
            return C1190l.m945il(lIll, lil, i, z);
        }
        if (!org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(iiii1.f21626IL1Iii, iiii12.f21674Ilil)) {
            return null;
        }
        LIll lIll2 = iiii1.f21674Ilil;
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil2 = iiii12.f21626IL1Iii;
        int i2 = iiii1.f21627ILil;
        if (!iiii12.f482lLi1LL && !iiii1.f482lLi1LL) {
            z = false;
        }
        return C1190l.m945il(lIll2, lil2, i2, z);
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public final C1190l m786ILl(iIIi1 iiii1, iIIi1 iiii12, iIIi1[] iiii1Arr, iIIi1[] iiii1Arr2) {
        LIll lIll = iiii1.f21674Ilil;
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil = iiii1.f21626IL1Iii;
        boolean z = true;
        if (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(lIll, iiii12.f21674Ilil)) {
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil2 = iiii12.f21626IL1Iii;
            int i = iiii12.f21627ILil;
            if (!iiii12.f482lLi1LL && !iiii1.f482lLi1LL) {
                z = false;
            }
            return C1190l.m945il(lil, lil2, i, z);
        }
        if (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(lIll, iiii12.f21626IL1Iii)) {
            LIll lIll2 = iiii12.f21674Ilil;
            int i2 = iiii12.f21627ILil;
            if (!iiii12.f482lLi1LL && !iiii1.f482lLi1LL) {
                z = false;
            }
            return C1190l.m945il(lIll2, lil, i2, z);
        }
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil3 = iiii1.f21626IL1Iii;
        if (lil3 instanceof LIll) {
            lIll = (LIll) lil3;
            LIll lIll3 = iiii1.f21674Ilil;
            if (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(lIll, iiii12.f21674Ilil)) {
                org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil4 = iiii12.f21626IL1Iii;
                int i3 = iiii12.f21627ILil;
                if (!iiii12.f482lLi1LL && !iiii1.f482lLi1LL) {
                    z = false;
                }
                return C1190l.m945il(lIll3, lil4, i3, z);
            }
            if (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(lIll, iiii12.f21626IL1Iii)) {
                LIll lIll4 = iiii12.f21674Ilil;
                int i4 = iiii12.f21627ILil;
                if (!iiii12.f482lLi1LL && !iiii1.f482lLi1LL) {
                    z = false;
                }
                return C1190l.m945il(lIll4, lIll3, i4, z);
            }
        }
        return Lil(iiii1, iiii12, lIll, iiii1Arr, iiii1Arr2);
    }

    public void Ilil(iIIi1 iiii1, C3742il c3742il) {
        if ((iiii1.f21627ILil == 2 && iiii1.f21626IL1Iii.f18423lilIL == 1) || iiii1.f21674Ilil == iiii1.f21626IL1Iii) {
            return;
        }
        for (int i = 0; i < 4; i++) {
            if (iiii1.equals(this.f462iILLL1[i])) {
                if (c3742il.f18600i1i.f19117iiIIi11) {
                    iIIi1 iiii12 = this.f462iILLL1[i];
                    org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil = iiii1.f21626IL1Iii;
                    long j = lil.f18424ILlLl & 108086391056891904L;
                    org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil2 = iiii12.f21626IL1Iii;
                    long j2 = 108086391056891904L & lil2.f18424ILlLl;
                    if (j != j2) {
                        if (j2 == 0) {
                            iiii12.f21626IL1Iii = lil;
                            return;
                        } else {
                            if (j != 0) {
                                iiii12.f21626IL1Iii = c3742il.m14957lL(lil2, c3742il.m14933iil1(j));
                                return;
                            }
                            return;
                        }
                    }
                    return;
                }
                return;
            }
        }
        iIIi1[] iiii1Arr = this.f462iILLL1;
        iiii1Arr[3] = iiii1Arr[2];
        iiii1Arr[2] = iiii1Arr[1];
        iiii1Arr[1] = iiii1Arr[0];
        iiii1Arr[0] = iiii1;
        LIll lIllMo609LLil = iiii1.f21674Ilil.mo609LLil();
        ILil iLil = (ILil) this.f21658IL1Iii.get(lIllMo609LLil);
        if (iLil == null) {
            HashMap map = this.f21658IL1Iii;
            ILil iLil2 = new ILil();
            map.put(lIllMo609LLil, iLil2);
            iLil = iLil2;
        }
        if (iLil.IL1Iii(iiii1)) {
            iIIi1[] iiii1Arr2 = this.f21660Ilil;
            int length = iiii1Arr2.length;
            if (this.f463lLi1LL >= length) {
                iIIi1[] iiii1Arr3 = new iIIi1[length * 2];
                this.f21660Ilil = iiii1Arr3;
                System.arraycopy(iiii1Arr2, 0, iiii1Arr3, 0, length);
            }
            iIIi1[] iiii1Arr4 = this.f21660Ilil;
            int i2 = this.f463lLi1LL;
            this.f463lLi1LL = i2 + 1;
            iiii1Arr4[i2] = iiii1;
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil3 = iiii1.f21626IL1Iii;
            if (iiii1.f21627ILil == 4 && lil3.mo579iliiL(true)) {
                iLil.m817L11I(lil3, lIllMo609LLil, c3742il);
            }
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil4 = iiii1.f21626IL1Iii;
            if (lil4 instanceof LIll) {
                LIll lIll = (LIll) lil4.mo609LLil();
                ILil iLil3 = (ILil) this.f21658IL1Iii.get(lIll);
                if (iLil3 == null) {
                    HashMap map2 = this.f21658IL1Iii;
                    ILil iLil4 = new ILil();
                    map2.put(lIll, iLil4);
                    iLil3 = iLil4;
                }
                if (iLil3.f21665Ilil == null) {
                    iLil3.f21665Ilil = new HashMap();
                }
                iLil3.f21665Ilil.put(lIll, iiii1);
            }
        }
    }

    /* JADX INFO: renamed from: I丨Ii, reason: contains not printable characters */
    public final boolean m787IIi(iIIi1 iiii1) {
        return iiii1.f21626IL1Iii.mo507llL1ii() == 260 && !iiii1.f21626IL1Iii.mo579iliiL(true) && iiii1.f21626IL1Iii.m14864ILI();
    }

    /* JADX INFO: renamed from: LI丨丨l丨l, reason: contains not printable characters */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] m791LIll(LIll lIll, boolean z) {
        ILil iLil = (ILil) this.f21658IL1Iii.get(lIll.mo609LLil());
        return (iLil == null || iLil.f21663IL1Iii == null) ? org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f18369Li : iLil.m815IiL(z, lIll);
    }

    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil LL1IL(LIll lIll, C3742il c3742il) {
        ILil iLil = (ILil) this.f21658IL1Iii.get(lIll.mo609LLil());
        if (iLil == null) {
            return null;
        }
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil = iLil.f465IL;
        return (c3742il == null || !c3742il.f18600i1i.f19117iiIIi11 || lil == null || (lil.f18424ILlLl & 108086391056891904L) != 0) ? lil : iLil.I1I(lil, lIll.f399I1IL, c3742il);
    }

    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] LLL(LIll lIll, boolean z) {
        ILil iLil = (ILil) this.f21658IL1Iii.get(lIll.mo609LLil());
        return (iLil == null || iLil.f21662I1I == null) ? org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f18369Li : iLil.ILL(z, lIll);
    }

    public final C1190l Lil(iIIi1 iiii1, iIIi1 iiii12, LIll lIll, iIIi1[] iiii1Arr, iIIi1[] iiii1Arr2) {
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil = iiii1.f21626IL1Iii;
        if (f458IiL && m787IIi(iiii12)) {
            return m794L1l(iiii12, iiii1Arr, iiii1Arr2);
        }
        boolean z = true;
        if (!lil.mo579iliiL(true)) {
            return null;
        }
        boolean zM14849iI1iI = org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(lIll, iiii12.f21674Ilil);
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil2 = zM14849iI1iI ? lil : iiii12.f21674Ilil;
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lilMo571IliLL1i = iiii12.f21626IL1Iii.mo571IliLL1i(lIll, lil);
        if (!zM14849iI1iI && !org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.lIlIl(lilMo571IliLL1i, iiii12.f21626IL1Iii)) {
            return null;
        }
        int i = iiii12.f21627ILil;
        if (!iiii12.f482lLi1LL && !iiii1.f482lLi1LL) {
            z = false;
        }
        return C1190l.m945il(lil2, lilMo571IliLL1i, i, z);
    }

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final boolean m792LlIl(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil2, C3742il c3742il) {
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lilIIilII1;
        if ((lil2 instanceof LIll) || (lilIIilII1 = lil2.iIilII1(lil)) == null || lilIIilII1.iIlL1()) {
            return false;
        }
        return lil2.Liil1L1l(c3742il.m14942lIlii(lil, false));
    }

    public final C1190l LlLI1(iIIi1 iiii1, iIIi1 iiii12) {
        boolean z = true;
        if (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(iiii1.f21674Ilil, iiii12.f21674Ilil)) {
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil = iiii1.f21626IL1Iii;
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil2 = iiii12.f21626IL1Iii;
            if (!iiii12.f482lLi1LL && !iiii1.f482lLi1LL) {
                z = false;
            }
            return C1190l.m945il(lil, lil2, 2, z);
        }
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil3 = iiii1.f21626IL1Iii;
        if (!(lil3 instanceof LIll) || !org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI((LIll) lil3, iiii12.f21626IL1Iii)) {
            return null;
        }
        LIll lIll = iiii1.f21674Ilil;
        LIll lIll2 = iiii12.f21674Ilil;
        if (!iiii12.f482lLi1LL && !iiii1.f482lLi1LL) {
            z = false;
        }
        return C1190l.m945il(lIll, lIll2, 3, z);
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final C1190l m793Ll1(iIIi1 iiii1, iIIi1 iiii12, iIIi1[] iiii1Arr, iIIi1[] iiii1Arr2) {
        if (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(iiii1.f21674Ilil, iiii12.f21674Ilil)) {
            return C1190l.m945il(iiii1.f21626IL1Iii, iiii12.f21626IL1Iii, 4, iiii1.f482lLi1LL || iiii12.f482lLi1LL);
        }
        C1190l c1190lM800lIiI = m800lIiI(iiii1, iiii12, iiii1Arr, iiii1Arr2);
        if (c1190lM800lIiI != null) {
            return c1190lM800lIiI;
        }
        C1190l c1190lM800lIiI2 = m800lIiI(iiii12, iiii1, iiii1Arr, iiii1Arr2);
        if (c1190lM800lIiI2 != null) {
            return c1190lM800lIiI2;
        }
        return null;
    }

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public final C1190l m794L1l(iIIi1 iiii1, iIIi1[] iiii1Arr, iIIi1[] iiii1Arr2) {
        Collection collectionM790L111 = m790L111((lIiI) iiii1.f21626IL1Iii, iiii1Arr, iiii1Arr2);
        if (collectionM790L111 != null) {
            return m803llL1ii(collectionM790L111, iiii1);
        }
        return null;
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil m796LlLLL(LIll lIll, LIll[] lIllArr) {
        Set set;
        ILil iLil = (ILil) this.f21658IL1Iii.get(lIll);
        if (iLil != null) {
            for (iIIi1 iiii1 : iLil.f21664ILil) {
                for (LIll lIll2 : lIllArr) {
                    if (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(iiii1.f21626IL1Iii, lIll2)) {
                        return lIll2;
                    }
                }
            }
        }
        for (LIll lIll3 : lIllArr) {
            ILil iLil2 = (ILil) this.f21658IL1Iii.get(lIll3);
            if (iLil2 != null && (set = iLil2.f21664ILil) != null) {
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    if (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(((iIIi1) it.next()).f21626IL1Iii, lIll)) {
                        return lIll3;
                    }
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:162:0x02d6, code lost:
    
        r10 = r11;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x02d6 A[ADDED_TO_REGION, EDGE_INSN: B:170:0x02d6->B:162:0x02d6 BREAK  A[LOOP:2: B:67:0x0186->B:161:0x02cf], REMOVE, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01b8  */
    /* JADX WARN: Type inference failed for: r18v0 */
    /* JADX WARN: Type inference failed for: r18v2 */
    /* JADX WARN: Type inference failed for: r18v3 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean m799l1IIi1(org.greenrobot.eclipse.jdt.internal.compiler.lookup.IiL r26, Il1iLLi.iIIi1[] r27, Il1iLLi.iIIi1[] r28) {
        /*
            Method dump skipped, instruction units count: 735
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: Il1iLLi.llL1ii.m799l1IIi1(org.greenrobot.eclipse.jdt.internal.compiler.lookup.I丨iL, Il1iLLi.丨iI丨Ii丨1[], Il1iLLi.丨iI丨Ii丨1[]):boolean");
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final C1190l m800lIiI(iIIi1 iiii1, iIIi1 iiii12, iIIi1[] iiii1Arr, iIIi1[] iiii1Arr2) {
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil = iiii1.f21626IL1Iii;
        if (f458IiL && m787IIi(iiii12)) {
            return m794L1l(iiii12, iiii1Arr, iiii1Arr2);
        }
        boolean z = true;
        if (!lil.mo579iliiL(true)) {
            return null;
        }
        LIll lIll = iiii1.f21674Ilil;
        LIll lIll2 = iiii12.f21674Ilil;
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lilMo571IliLL1i = iiii12.f21626IL1Iii.mo571IliLL1i(lIll, lil);
        if (!iiii1.f482lLi1LL && !iiii12.f482lLi1LL) {
            z = false;
        }
        return C1190l.m945il(lIll2, lilMo571IliLL1i, 4, z);
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public final Set m801lIII(lIiI liii) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil : liii.f18586LlI1) {
            lil.mo584l1IIi1(linkedHashSet);
        }
        return linkedHashSet;
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public List m802lIlii(LIll[] lIllArr) {
        HashMap map = new HashMap();
        for (int i = 0; i < lIllArr.length; i++) {
            LIll lIll = lIllArr[i];
            HashSet hashSet = new HashSet();
            map.put(lIll, hashSet);
            for (int i2 = 0; i2 < i; i2++) {
                LIll lIll2 = lIllArr[i2];
                if (m808lL(lIll, lIll2) || m808lL(lIll2, lIll)) {
                    hashSet.add(lIll2);
                    ((Set) map.get(lIll2)).add(lIll);
                }
            }
        }
        HashSet hashSet2 = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (LIll lIll3 : lIllArr) {
            HashSet hashSet3 = new HashSet();
            m795L11I(hashSet3, lIll3, map, hashSet2);
            if (!hashSet3.isEmpty()) {
                arrayList.add(hashSet3);
            }
        }
        return arrayList;
    }

    public boolean llI(IiL iiL) {
        if (this.f463lLi1LL == 0 && this.f21659ILil.size() == 0) {
            return true;
        }
        do {
            iIIi1[] iiii1Arr = this.f21660Ilil;
            int i = this.f463lLi1LL;
            iIIi1[] iiii1Arr2 = new iIIi1[i];
            System.arraycopy(iiii1Arr, 0, iiii1Arr2, 0, i);
            this.f463lLi1LL = 0;
            if (!m799l1IIi1(iiL, this.f461IL, iiii1Arr2) || !m799l1IIi1(iiL, iiii1Arr2, iiii1Arr2)) {
                return false;
            }
            iIIi1[] iiii1Arr3 = this.f461IL;
            int length = iiii1Arr3.length;
            iIIi1[] iiii1Arr4 = new iIIi1[length + i];
            System.arraycopy(iiii1Arr3, 0, iiii1Arr4, 0, length);
            System.arraycopy(iiii1Arr2, 0, iiii1Arr4, length, i);
            this.f461IL = iiii1Arr4;
        } while (this.f463lLi1LL > 0);
        return true;
    }

    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil llliI(LIll lIll) {
        ILil iLil = (ILil) this.f21658IL1Iii.get(lIll.mo609LLil());
        if (iLil == null) {
            return null;
        }
        return iLil.Ilil();
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m804lLi1LL(llL1ii lll1ii, C3742il c3742il) {
        if (lll1ii == null || c3742il == null) {
            return;
        }
        m797iILLL1(lll1ii.m809l(), c3742il);
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer("Type Bounds:\n");
        for (iIIi1 iiii1 : m809l()) {
            stringBuffer.append('\t');
            stringBuffer.append(iiii1.toString());
            stringBuffer.append('\n');
        }
        stringBuffer.append("Capture Bounds:\n");
        for (Map.Entry entry : this.f21659ILil.entrySet()) {
            String strValueOf = String.valueOf(((org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil) entry.getKey()).mo520lL());
            String strValueOf2 = String.valueOf(((org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil) entry.getValue()).mo520lL());
            stringBuffer.append('\t');
            stringBuffer.append(strValueOf);
            stringBuffer.append(" = capt(");
            stringBuffer.append(strValueOf2);
            stringBuffer.append(")\n");
        }
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public boolean m806iILLl(LIll lIll) {
        ILil iLil = (ILil) this.f21658IL1Iii.get(lIll.mo609LLil());
        return (iLil == null || iLil.f465IL == null) ? false : true;
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public iIIi1[] m809l() {
        Iterator it = this.f21658IL1Iii.values().iterator();
        int iM819lLi1LL = 0;
        int iM820il = 0;
        while (it.hasNext()) {
            iM820il += ((ILil) it.next()).m820il();
        }
        iIIi1[] iiii1Arr = new iIIi1[iM820il];
        if (iM820il != 0) {
            Iterator it2 = this.f21658IL1Iii.values().iterator();
            while (it2.hasNext()) {
                iM819lLi1LL = ((ILil) it2.next()).m819lLi1LL(iiii1Arr, iM819lLi1LL);
            }
        }
        return iiii1Arr;
    }

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public boolean m811LLlI1(Set set) {
        Iterator it = this.f21659ILil.keySet().iterator();
        while (true) {
            int i = 0;
            if (!it.hasNext()) {
                return false;
            }
            lIiI liii = (lIiI) it.next();
            while (true) {
                org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr = liii.f18586LlI1;
                if (i >= lilArr.length) {
                    break;
                }
                if (set.contains(lilArr[i])) {
                    return true;
                }
                i++;
            }
        }
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public final Stream m8121(iIIi1[] iiii1Arr, iIIi1[] iiii1Arr2) {
        return iiii1Arr == iiii1Arr2 ? Arrays.stream(iiii1Arr) : Stream.concat(Arrays.stream(iiii1Arr2), Arrays.stream(iiii1Arr));
    }

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public boolean m789L11(IiL iiL, llliI lllii) {
        Object objMo474lLi1LL = lllii.mo474lLi1LL(iiL);
        if (objMo474lLi1LL == iIlL1.f447IL) {
            return false;
        }
        if (objMo474lLi1LL == iIlL1.f21625I1I) {
            return true;
        }
        if (objMo474lLi1LL != lllii) {
            if (objMo474lLi1LL != null) {
                if (objMo474lLi1LL instanceof llliI) {
                    if (!m789L11(iiL, (llliI) objMo474lLi1LL)) {
                        return false;
                    }
                } else if (objMo474lLi1LL instanceof llliI[]) {
                    llliI[] llliiArr = (llliI[]) objMo474lLi1LL;
                    for (llliI lllii2 : llliiArr) {
                        if (!m789L11(iiL, lllii2)) {
                            return false;
                        }
                    }
                } else {
                    Ilil((iIIi1) objMo474lLi1LL, iiL.f18405ILl);
                }
            }
            return true;
        }
        throw new IllegalStateException("Failed to reduce constraint formula");
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public final Collection m790L111(lIiI liii, iIIi1[] iiii1Arr, iIIi1[] iiii1Arr2) {
        Map mapM813 = m813(iiii1Arr, iiii1Arr2);
        if (mapM813.size() == 0) {
            return null;
        }
        if (!mapM813.keySet().containsAll(m801lIII(liii))) {
            return null;
        }
        return mapM813.values();
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final void m795L11I(Set set, LIll lIll, Map map, Set set2) {
        if (set2.add(lIll)) {
            set.add(lIll);
            Iterator it = ((Set) map.get(lIll)).iterator();
            while (it.hasNext()) {
                m795L11I(set, (LIll) it.next(), map, set2);
            }
        }
    }

    public boolean iIi1(LIll lIll, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil) {
        ILil iLil;
        if (lil.ill1LI1l() || IiL.m14804LlLiLL(lil) != null || (iLil = (ILil) this.f21658IL1Iii.get(lIll.mo609LLil())) == null) {
            return false;
        }
        Set set = iLil.f21664ILil;
        if (set != null) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                if (IiL.m14804LlLiLL(((iIIi1) it.next()).f21626IL1Iii) != null) {
                    return true;
                }
            }
        }
        Set set2 = iLil.f21663IL1Iii;
        if (set2 != null) {
            Iterator it2 = set2.iterator();
            while (it2.hasNext()) {
                if (IiL.m14804LlLiLL(((iIIi1) it2.next()).f21626IL1Iii) != null) {
                    return true;
                }
            }
        }
        if (iLil.f21663IL1Iii != null) {
            ArrayList arrayList = new ArrayList(iLil.f21663IL1Iii);
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil2 = ((iIIi1) arrayList.get(i)).f21626IL1Iii;
                i++;
                for (int i2 = i; i2 < size; i2++) {
                    org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArrM785IIiI = m785IIiI(lil2, ((iIIi1) arrayList.get(i2)).f21626IL1Iii);
                    if (lilArrM785IIiI != null && lilArrM785IIiI[0].mo579iliiL(true) && lilArrM785IIiI[1].mo579iliiL(true) && !org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(lilArrM785IIiI[0], lilArrM785IIiI[1])) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public boolean iIlLiL(LIll lIll, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil, IiL iiL) {
        if (!lil.iIlL1()) {
            return false;
        }
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lilM14868l1L = lil.m14868l1L();
        ILil iLil = (ILil) this.f21658IL1Iii.get(lIll.mo609LLil());
        if (iLil == null) {
            return false;
        }
        Set set = iLil.f21664ILil;
        if (set != null) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                if (m792LlIl(lilM14868l1L, ((iIIi1) it.next()).f21626IL1Iii, iiL.f18405ILl)) {
                    return true;
                }
            }
        }
        Set set2 = iLil.f21663IL1Iii;
        if (set2 != null) {
            Iterator it2 = set2.iterator();
            while (it2.hasNext()) {
                if (m792LlIl(lilM14868l1L, ((iIIi1) it2.next()).f21626IL1Iii, iiL.f18405ILl)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public final C1190l m803llL1ii(Collection collection, iIIi1 iiii1) {
        if (collection.size() == 0) {
            return null;
        }
        LIll lIll = iiii1.f21674Ilil;
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lilMo571IliLL1i = iiii1.f21626IL1Iii;
        Iterator it = collection.iterator();
        boolean z = false;
        boolean z2 = false;
        while (it.hasNext()) {
            iIIi1 iiii12 = (iIIi1) it.next();
            LIll lIll2 = iiii12.f21674Ilil;
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil = iiii12.f21626IL1Iii;
            z2 |= iiii12.f482lLi1LL;
            lilMo571IliLL1i = lilMo571IliLL1i.mo571IliLL1i(lIll2, lil);
        }
        int i = iiii1.f21627ILil;
        if (z2 || iiii1.f482lLi1LL) {
            z = true;
        }
        return C1190l.m945il(lIll, lilMo571IliLL1i, i, z);
    }

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final Map m813(iIIi1[] iiii1Arr, iIIi1[] iiii1Arr2) {
        return (Map) m8121(iiii1Arr, iiii1Arr2).filter(new Predicate() { // from class: Il1iLLi.lIi丨I
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return llL1ii.IL1Iii((iIIi1) obj);
            }
        }).filter(new Predicate() { // from class: Il1iLLi.IL丨丨l
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((iIIi1) obj).f21626IL1Iii.mo579iliiL(true);
            }
        }).collect(Collectors.toMap(new Function() { // from class: Il1iLLi.Lil
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((iIIi1) obj).f21674Ilil;
            }
        }, Function.identity(), new BinaryOperator() { // from class: Il1iLLi.LlLI1
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return llL1ii.I1I((iIIi1) obj, (iIIi1) obj2);
            }
        }));
    }
}
