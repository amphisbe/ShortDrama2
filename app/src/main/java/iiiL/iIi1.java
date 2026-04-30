package iiiL;

import L1IIlli.lIiI;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Stack;
import org.apache.commons.io.FilenameUtils;
import org.greenrobot.eclipse.jdt.core.ILLIi;
import org.greenrobot.eclipse.jdt.core.JavaModelException;
import org.greenrobot.eclipse.jdt.core.L111;
import org.greenrobot.eclipse.jdt.core.lliiI1;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.Annotation;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.l;
import org.greenrobot.eclipse.jdt.internal.core.C1121;
import org.greenrobot.eclipse.jdt.internal.core.C3748LLlI1;
import org.greenrobot.eclipse.jdt.internal.core.JavaModelManager;
import org.greenrobot.eclipse.jdt.internal.core.Ll1;
import org.greenrobot.eclipse.jdt.internal.core.lIlii;
import org.greenrobot.eclipse.jdt.internal.core.llL1ii;
import p165lil.LlLLL;
import p185lil.IIi;
import p185lil.iiIIi11;
import p185lil.lLi1LL;
import p259llii.C3812lIII;
import p259llii.iILLL1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class iIi1 extends p172ll1lLI.ILL implements lIiI {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public HashMap f15622I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public Map f15623IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public Stack f15624ILLIi;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public C33861 f15626LlIl;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public iILLL1 f30259i1;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public Stack f15627iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public org.greenrobot.eclipse.jdt.core.LlLI1 f15628ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public Ll1 f15631;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public LlLLL f15625L11 = null;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public int f15630li11 = 0;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public boolean f30260iIilII1 = false;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public HashMap f15629lliiI1 = new HashMap();

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public HashMap f30258LLL = new HashMap(5);

    public class IL1Iii extends C3748LLlI1 {
        @Override // org.greenrobot.eclipse.jdt.internal.core.C3748LLlI1
        public boolean iIlL1() {
            return true;
        }

        public IL1Iii() {
        }
    }

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public L111[] m10434ILLIi(iiIIi11[] iiiii11Arr) {
        int length = iiiii11Arr.length;
        L111[] l111Arr = new L111[length];
        for (int i = 0; i < length; i++) {
            l111Arr[i] = m10432I1L11L(iiiii11Arr[i]);
        }
        return l111Arr;
    }

    @Override // L1IIlli.lIiI
    public void iIlLiL(int[] iArr) {
    }

    @Override // L1IIlli.lIiI
    /* JADX INFO: renamed from: lI丨lii */
    public void mo1625lIlii(int i) {
        I11li1(i, null);
    }

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public static String[] m10431LLlI1(char[][] cArr) {
        if (cArr == null) {
            return p046LIIi.ILil.f22450I1I;
        }
        int length = cArr.length;
        if (length == 0) {
            return p046LIIi.ILil.f22450I1I;
        }
        JavaModelManager javaModelManagerM15021 = JavaModelManager.m15021();
        String[] strArr = new String[length];
        for (int i = 0; i < length; i++) {
            strArr[i] = javaModelManagerM15021.L1iI1(ILLIi.m14448lIlii(cArr[i], false));
        }
        return strArr;
    }

    @Override // L1IIlli.lIiI
    public void I11L(int i) {
        lIiI.L11I l11i = (lIiI.L11I) this.f15627iI1iI.peek();
        C3748LLlI1 c3748LLlI1M10433IIiI = m10433IIiI(l11i, (IL11L) this.f15624ILLIi.peek());
        c3748LLlI1M10433IIiI.m10363lIIiIlL(i);
        c3748LLlI1M10433IIiI.f18826iI1iI = LLL(l11i);
        this.f15624ILLIi.pop();
        this.f15627iI1iI.pop();
    }

    @Override // L1IIlli.lIiI
    public void I11li1(int i, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL ill) {
        AbstractC3382ili abstractC3382iliM10438LIll = m10438LIll((lIiI.ILil) this.f15627iI1iI.peek(), (iLiLI) this.f15624ILLIi.peek());
        abstractC3382iliM10438LIll.m10363lIIiIlL(i);
        if (abstractC3382iliM10438LIll.LII() && ill != null) {
            IillIi iillIi = (IillIi) abstractC3382iliM10438LIll;
            iillIi.f30280i1 = ill.f32219ilIlIiI;
            iillIi.f15651ili11 = ill.f32218ILiL;
            i1 i1Var = new i1(((org.greenrobot.eclipse.jdt.internal.core.LlLI1) this.f15624ILLIi.peek()).IL1Iii());
            i1Var.f30236ILil = m10442iI1iI(i1Var, ill);
            iillIi.f15650LIl = i1Var;
        }
        this.f15624ILLIi.pop();
        this.f15627iI1iI.pop();
    }

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public L111 m10432I1L11L(iiIIi11 iiiii11) {
        i1 i1Var = new i1(new String(iiiii11.f32071I1LI11));
        i1Var.f30236ILil = m10442iI1iI(i1Var, iiiii11.f32074liliiL1);
        return i1Var;
    }

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final C3748LLlI1 m10433IIiI(lIiI.L11I l11i, IL11L il11l) {
        C3748LLlI1 iL1Iii = l11i.f1058Ll1 ? new IL1Iii() : new C3748LLlI1();
        iL1Iii.m15204ILI(il11l);
        iL1Iii.m10364i11LL(l11i.f22140ILil);
        iL1Iii.m10451iIl1il(l11i.f22137I1I);
        iL1Iii.m10350i1I1I1l(l11i.f22141Ilil);
        iL1Iii.LL(l11i.f1062lLi1LL);
        JavaModelManager javaModelManagerM15021 = JavaModelManager.m15021();
        char[] cArr = l11i.f1060iILLL1;
        iL1Iii.m15199iI1L1Ll(cArr == null ? null : javaModelManagerM15021.lL(cArr));
        char[][] cArr2 = l11i.f1057IiL;
        int length = cArr2 == null ? 0 : cArr2.length;
        for (int i = 0; i < length; i++) {
            cArr2[i] = javaModelManagerM15021.lL(cArr2[i]);
        }
        iL1Iii.lLIL1(cArr2);
        iL1Iii.m15200iI1LI(il11l, l11i.f1063il);
        this.f15623IIiI.put(il11l, iL1Iii);
        lIiI.C1229il[] c1229ilArr = l11i.f1059L11I;
        if (c1229ilArr != null) {
            int length2 = c1229ilArr.length;
            for (int i2 = 0; i2 < length2; i2++) {
                LL1IL(l11i.f1059L11I[i2], iL1Iii);
            }
        }
        Annotation[] annotationArr = l11i.f1061lIiI;
        if (annotationArr != null) {
            int length3 = annotationArr.length;
            this.f15631.f32707LLL += length3;
            for (int i3 = 0; i3 < length3; i3++) {
                m10441LlLLL(l11i.f1061lIiI[i3], iL1Iii, il11l);
            }
        }
        HashMap map = l11i.f22143LlLI1;
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                iL1Iii.m15200iI1LI((org.greenrobot.eclipse.jdt.core.I11L) entry.getKey(), (char[][]) entry.getValue());
            }
        }
        if (l11i.f22138IL1Iii) {
            this.f15631.f32707LLL = Ll1.f18740I1L11L;
        }
        return iL1Iii;
    }

    @Override // L1IIlli.lIiI
    public void IL1Iii() {
        this.f15627iI1iI = new Stack();
        this.f15622I1L11L = new HashMap();
        this.f15624ILLIi = new Stack();
        this.f15627iI1iI.push(this.f15631);
        this.f15624ILLIi.push(this.f15628ill);
    }

    @Override // L1IIlli.lIiI
    public void ILL(lIiI.IL1Iii iL1Iii) {
        iIlL1 iill1LlI;
        lIiI.L11I l11i = (lIiI.L11I) this.f15627iI1iI.peek();
        org.greenrobot.eclipse.jdt.internal.core.LlLI1 llLI1 = (org.greenrobot.eclipse.jdt.internal.core.LlLI1) this.f15624ILLIi.peek();
        if (llLI1.mo103301iIl() == 7) {
            iill1LlI = llI(llLI1, iL1Iii);
        } else {
            LlLLL.Ilil(false);
            iill1LlI = null;
        }
        m10447li11(iill1LlI);
        m10437L111(l11i, iill1LlI);
        l11i.f22143LlLI1.put(iill1LlI, iL1Iii.f1039IiL);
        this.f15627iI1iI.push(iL1Iii);
        this.f15624ILLIi.push(iill1LlI);
    }

    @Override // L1IIlli.lIiI
    /* JADX INFO: renamed from: IL丨丨l */
    public void mo1618ILl(int i, int i2, int i3, int i4, char[][] cArr, boolean z, int i5) {
        org.greenrobot.eclipse.jdt.core.I11L i11l = (org.greenrobot.eclipse.jdt.internal.core.LlLI1) this.f15624ILLIi.peek();
        if (i11l.mo103301iIl() != 5) {
            LlLLL.Ilil(false);
        }
        org.greenrobot.eclipse.jdt.core.LlLI1 llLI1 = (org.greenrobot.eclipse.jdt.core.LlLI1) i11l;
        if (this.f15626LlIl == null) {
            this.f15626LlIl = m10444l1IIi1(llLI1);
            this.f15625L11 = new LlLLL();
            m10437L111(this.f15627iI1iI.peek(), this.f15626LlIl);
            this.f15623IIiI.put(this.f15626LlIl, this.f15625L11);
        }
        C3378lIII c3378lIIIM10440L1l = m10440L1l(this.f15626LlIl, JavaModelManager.m15021().L1iI1(new String(p046LIIi.ILil.Lil(cArr, FilenameUtils.EXTENSION_SEPARATOR))), z);
        m10447li11(c3378lIIIM10440L1l);
        LL1IL ll1il = new LL1IL();
        ll1il.m10364i11LL(i);
        ll1il.m10363lIIiIlL(i2);
        ll1il.Liil1L1l(i3);
        ll1il.LiL1(i4);
        ll1il.m10451iIl1il(i5);
        m10437L111(this.f15625L11, c3378lIIIM10440L1l);
        this.f15623IIiI.put(c3378lIIIM10440L1l, ll1il);
    }

    @Override // L1IIlli.lIiI
    public void Ilil(int i) {
        LlLLL llLLL = this.f15625L11;
        if (llLLL != null) {
            llLLL.f15592 = LLL(llLLL);
        }
        Ll1 ll1 = this.f15631;
        ll1.f15571 = LLL(ll1);
        this.f15631.m15103iI1LI(i + 1);
        this.f15631.Liil1L1l(!this.f30260iIilII1);
    }

    @Override // L1IIlli.lIiI
    /* JADX INFO: renamed from: I丨L */
    public void mo1619IL(int i, int i2) {
        L111 l111M10448iILLl;
        Object objPeek = this.f15627iI1iI.peek();
        org.greenrobot.eclipse.jdt.internal.core.LlLI1 llLI1 = (org.greenrobot.eclipse.jdt.internal.core.LlLI1) this.f15624ILLIi.peek();
        if (llLI1.mo103301iIl() == 7) {
            l111M10448iILLl = m10448iILLl(llLI1);
        } else {
            LlLLL.Ilil(false);
            l111M10448iILLl = null;
        }
        m10447li11(l111M10448iILLl);
        m10437L111(objPeek, l111M10448iILLl);
        this.f15627iI1iI.push(new int[]{i, i2});
        this.f15624ILLIi.push(l111M10448iILLl);
    }

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public Liil1L1l m10436L11(org.greenrobot.eclipse.jdt.internal.core.LlLI1 llLI1, String str) {
        return new Liil1L1l((org.greenrobot.eclipse.jdt.internal.core.ILL) llLI1, str);
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public final void m10437L111(Object obj, org.greenrobot.eclipse.jdt.internal.core.LlLI1 llLI1) {
        ArrayList arrayList = (ArrayList) this.f15622I1L11L.get(obj);
        if (arrayList == null) {
            HashMap map = this.f15622I1L11L;
            ArrayList arrayList2 = new ArrayList();
            map.put(obj, arrayList2);
            arrayList = arrayList2;
        }
        arrayList.add(llLI1);
    }

    public void LL1IL(lIiI.C1229il c1229il, llL1ii lll1ii) {
        C1121 c1121M10446lliiI1 = m10446lliiI1((org.greenrobot.eclipse.jdt.internal.core.LlLI1) this.f15624ILLIi.peek(), new String(c1229il.f1066IL));
        m10447li11(c1121M10446lliiI1);
        Li1l li1l = new Li1l();
        li1l.m10364i11LL(c1229il.f22152ILil);
        li1l.f15581LlIl = c1229il.f22153Ilil;
        li1l.f15580IIiI = c1229il.f1068lLi1LL;
        li1l.f15582lliiI1 = c1229il.f1067iILLL1;
        if (lll1ii instanceof C3748LLlI1) {
            C3748LLlI1 c3748LLlI1 = (C3748LLlI1) lll1ii;
            lliiI1[] lliii1Arr = c3748LLlI1.f32774iIilII1;
            int length = lliii1Arr.length;
            lliiI1[] lliii1Arr2 = new lliiI1[length + 1];
            System.arraycopy(lliii1Arr, 0, lliii1Arr2, 0, length);
            lliii1Arr2[length] = c1121M10446lliiI1;
            c3748LLlI1.f32774iIilII1 = lliii1Arr2;
        } else {
            AbstractC3382ili abstractC3382ili = (AbstractC3382ili) lll1ii;
            lliiI1[] lliii1Arr3 = abstractC3382ili.f15658li11;
            int length2 = lliii1Arr3.length;
            lliiI1[] lliii1Arr4 = new lliiI1[length2 + 1];
            System.arraycopy(lliii1Arr3, 0, lliii1Arr4, 0, length2);
            lliii1Arr4[length2] = c1121M10446lliiI1;
            abstractC3382ili.f15658li11 = lliii1Arr4;
        }
        this.f15623IIiI.put(c1121M10446lliiI1, li1l);
        li1l.m10363lIIiIlL(c1229il.f22150I1I);
        if (c1229il.f22151IL1Iii) {
            this.f15631.f32707LLL = Ll1.f18740I1L11L;
        }
    }

    public final org.greenrobot.eclipse.jdt.core.I11L[] LLL(Object obj) {
        ArrayList arrayList = (ArrayList) this.f15622I1L11L.get(obj);
        return arrayList != null ? (org.greenrobot.eclipse.jdt.core.I11L[]) arrayList.toArray(new org.greenrobot.eclipse.jdt.core.I11L[arrayList.size()]) : org.greenrobot.eclipse.jdt.internal.core.LlLI1.f18735iI1iI;
    }

    @Override // L1IIlli.lIiI
    public void Lil(lIiI.ILil iLil) {
        iLiLI ililiM10435IIi;
        lIiI.L11I l11i = (lIiI.L11I) this.f15627iI1iI.peek();
        org.greenrobot.eclipse.jdt.internal.core.LlLI1 llLI1 = (org.greenrobot.eclipse.jdt.internal.core.LlLI1) this.f15624ILLIi.peek();
        if (iLil.f1054il == null) {
            iLil.f1054il = p046LIIi.ILil.f22452ILil;
        }
        if (iLil.f22126ILL == null) {
            iLil.f22126ILL = p046LIIi.ILil.f22452ILil;
        }
        if (iLil.f1047Ll1 == null) {
            iLil.f1047Ll1 = p046LIIi.ILil.f22452ILil;
        }
        if (llLI1.mo103301iIl() == 7) {
            ililiM10435IIi = m10435IIi(llLI1, iLil);
        } else {
            LlLLL.Ilil(false);
            ililiM10435IIi = null;
        }
        m10447li11(ililiM10435IIi);
        this.f15627iI1iI.push(iLil);
        this.f15624ILLIi.push(ililiM10435IIi);
        m10437L111(l11i, ililiM10435IIi);
        l11i.f22143LlLI1.put(ililiM10435IIi, iLil.f1044ILl);
    }

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public IL11L m10439LlIl(org.greenrobot.eclipse.jdt.internal.core.LlLI1 llLI1, lIiI.L11I l11i) {
        return new IL11L(llLI1, new String(l11i.f1056IL));
    }

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public C3378lIII m10440L1l(C33861 c33861, String str, boolean z) {
        return new C3378lIII(c33861, str, z);
    }

    @Override // L1IIlli.lIiI
    /* JADX INFO: renamed from: L丨1丨1丨I */
    public void mo1622L11I(lIiI.I1I i1i) {
        Object objPeek = this.f15627iI1iI.peek();
        IIi1II iIi1IIM10443ill = m10443ill((org.greenrobot.eclipse.jdt.internal.core.LlLI1) this.f15624ILLIi.peek(), i1i);
        this.f15627iI1iI.push(i1i);
        this.f15624ILLIi.push(iIi1IIM10443ill);
        m10437L111(objPeek, iIi1IIM10443ill);
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public org.greenrobot.eclipse.jdt.core.iILLL1 m10441LlLLL(Annotation annotation, ILil iLil, org.greenrobot.eclipse.jdt.internal.core.LlLI1 llLI1) {
        org.greenrobot.eclipse.jdt.internal.core.I1I i1iM10449 = m10449(llLI1, new String(p046LIIi.ILil.Lil(annotation.f18144i1i.lILIlI(), FilenameUtils.EXTENSION_SEPARATOR)));
        m10447li11(i1iM10449);
        I1I i1i = new I1I();
        this.f15623IIiI.put(i1iM10449, i1i);
        this.f15624ILLIi.push(i1iM10449);
        i1i.m10364i11LL(annotation.I1I());
        i1i.f15544LlIl = annotation.f18144i1i.I1I();
        i1i.f15543IIiI = annotation.f18144i1i.m145241();
        iiIIi11[] iiiii11ArrMo14095Lii1ii = annotation.mo14095Lii1ii();
        if (iiiii11ArrMo14095Lii1ii.length == 0) {
            i1i.f15545lliiI1 = org.greenrobot.eclipse.jdt.internal.core.I1I.f32630iI;
        } else {
            i1i.f15545lliiI1 = m10434ILLIi(iiiii11ArrMo14095Lii1ii);
        }
        if (iLil != null) {
            org.greenrobot.eclipse.jdt.core.iILLL1[] iilll1Arr = iLil.f15549IIiI;
            int length = iilll1Arr.length;
            org.greenrobot.eclipse.jdt.core.iILLL1[] iilll1Arr2 = new org.greenrobot.eclipse.jdt.core.iILLL1[length + 1];
            System.arraycopy(iilll1Arr, 0, iilll1Arr2, 0, length);
            iilll1Arr2[length] = i1iM10449;
            iLil.f15549IIiI = iilll1Arr2;
        }
        i1i.m10363lIIiIlL(annotation.f18145iI1II);
        this.f15624ILLIi.pop();
        return i1iM10449;
    }

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public Object m10442iI1iI(i1 i1Var, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL ill) {
        if (ill instanceof l) {
            return null;
        }
        if (ill instanceof p185lil.iI) {
            ((p185lil.iI) ill).mo14139iiLL();
            return p172ll1lLI.LlLI1.m13639Ll1(i1Var, ill.f32221I1LI11);
        }
        if (ill instanceof Annotation) {
            org.greenrobot.eclipse.jdt.core.iILLL1 iilll1M10441LlLLL = m10441LlLLL((Annotation) ill, null, (org.greenrobot.eclipse.jdt.internal.core.LlLI1) this.f15624ILLIi.peek());
            i1Var.f30234I1I = 10;
            return iilll1M10441LlLLL;
        }
        if (ill instanceof p185lil.iIlLiL) {
            char[] cArrLil = p046LIIi.ILil.Lil(((p185lil.iIlLiL) ill).f17898I1l.lILIlI(), FilenameUtils.EXTENSION_SEPARATOR);
            i1Var.f30234I1I = 11;
            return new String(cArrLil);
        }
        if (ill instanceof p185lil.ILI1Ll) {
            char[] cArrLil2 = p046LIIi.ILil.Lil(((p185lil.ILI1Ll) ill).f31983LIL, FilenameUtils.EXTENSION_SEPARATOR);
            i1Var.f30234I1I = 12;
            return new String(cArrLil2);
        }
        if (ill instanceof p185lil.iIlL1) {
            char[] cArr = ((p185lil.iIlL1) ill).f32058LIL;
            if (cArr == C3812lIII.f20246li1Ii1i) {
                i1Var.f30234I1I = 14;
                return null;
            }
            i1Var.f30234I1I = 13;
            return new String(cArr);
        }
        if (!(ill instanceof lLi1LL)) {
            if (!(ill instanceof p185lil.Li1l)) {
                i1Var.f30234I1I = 14;
                return null;
            }
            p185lil.Li1l li1l = (p185lil.Li1l) ill;
            if (((li1l.f18149lILiL & 4032) >> 6) == 13) {
                org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL ill2 = li1l.f17886iI1II;
                if (ill2 instanceof p185lil.iI) {
                    p185lil.iI iIVar = (p185lil.iI) ill2;
                    iIVar.mo14139iiLL();
                    return p172ll1lLI.LlLI1.m13650llL1ii(i1Var, iIVar.f32221I1LI11);
                }
            }
            i1Var.f30234I1I = 14;
            return null;
        }
        i1Var.f30234I1I = -1;
        org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL[] illArr = ((lLi1LL) ill).f17944I1l;
        int length = illArr == null ? 0 : illArr.length;
        Object[] objArr = new Object[length];
        for (int i = 0; i < length; i++) {
            int i2 = i1Var.f30234I1I;
            Object objM10442iI1iI = m10442iI1iI(i1Var, illArr[i]);
            if (i2 != -1 && i1Var.f30234I1I != i2) {
                i1Var.f30234I1I = 14;
            }
            objArr[i] = objM10442iI1iI;
        }
        if (i1Var.f30234I1I == -1) {
            i1Var.f30234I1I = 14;
        }
        return objArr;
    }

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public IIi1II m10443ill(org.greenrobot.eclipse.jdt.internal.core.LlLI1 llLI1, lIiI.I1I i1i) {
        return new IIi1II(llLI1, new String(i1i.f1036lLi1LL));
    }

    @Override // L1IIlli.lIiI
    /* JADX INFO: renamed from: lIi丨I */
    public void mo1624lIiI(lIiI.L11I l11i) {
        Object objPeek = this.f15627iI1iI.peek();
        org.greenrobot.eclipse.jdt.internal.core.LlLI1 llLI1 = (org.greenrobot.eclipse.jdt.internal.core.LlLI1) this.f15624ILLIi.peek();
        IL11L il11lM10439LlIl = m10439LlIl(llLI1, l11i);
        m10447li11(il11lM10439LlIl);
        this.f15627iI1iI.push(l11i);
        this.f15624ILLIi.push(il11lM10439LlIl);
        if (llLI1.mo103301iIl() == 7) {
            ((lIiI.L11I) objPeek).f22143LlLI1.put(il11lM10439LlIl, l11i.f1063il);
        }
        m10437L111(objPeek, il11lM10439LlIl);
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public final org.greenrobot.eclipse.jdt.internal.core.I11li1[] m10445lIII(org.greenrobot.eclipse.jdt.internal.compiler.ast.I1I[] i1iArr, org.greenrobot.eclipse.jdt.internal.core.LlLI1 llLI1, lIiI.ILil iLil) {
        if (i1iArr == null) {
            return null;
        }
        org.greenrobot.eclipse.jdt.internal.core.I11li1[] i11li1Arr = new org.greenrobot.eclipse.jdt.internal.core.I11li1[i1iArr.length];
        org.greenrobot.eclipse.jdt.internal.core.I1I[][] i1iArr2 = new org.greenrobot.eclipse.jdt.internal.core.I1I[i1iArr.length][];
        boolean z = false;
        int i = 0;
        while (i < i1iArr.length) {
            org.greenrobot.eclipse.jdt.internal.compiler.ast.I1I i1i = i1iArr[i];
            ILil iLil2 = new ILil();
            iLil2.m10364i11LL(i1i.f31993LIIiL);
            iLil2.m10363lIIiIlL(i1i.f31993LIIiL);
            iLil2.m10350i1I1I1l(i1i.f32219ilIlIiI);
            iLil2.LL(i1i.f32218ILiL);
            org.greenrobot.eclipse.jdt.internal.core.I11li1 i11li1 = new org.greenrobot.eclipse.jdt.internal.core.I11li1(llLI1, new String(i1i.f17851i1i), i1i.f31993LIIiL, i1i.f31997liliiL1, i1i.f32219ilIlIiI, i1i.f32218ILiL, JavaModelManager.m15021().L1iI1(ILLIi.m14448lIlii(iLil.f1054il[i], z)), i1i.f31994LIL, i1i.f17849I1l, true);
            i11li1Arr[i] = i11li1;
            this.f15623IIiI.put(i11li1, iLil2);
            this.f15627iI1iI.push(iLil2);
            this.f15624ILLIi.push(i11li1Arr[i]);
            Annotation[] annotationArr = i1i.f31994LIL;
            if (annotationArr != null) {
                i1iArr2[i] = new org.greenrobot.eclipse.jdt.internal.core.I1I[annotationArr.length];
                int i2 = 0;
                while (true) {
                    Annotation[] annotationArr2 = i1i.f31994LIL;
                    if (i2 >= annotationArr2.length) {
                        break;
                    }
                    m10441LlLLL(annotationArr2[i2], iLil2, i11li1Arr[i]);
                    i2++;
                }
            }
            this.f15627iI1iI.pop();
            this.f15624ILLIi.pop();
            i++;
            z = false;
        }
        return i11li1Arr;
    }

    @Override // L1IIlli.lIiI
    public void llliI(int i) {
        lIiI.I1I i1i = (lIiI.I1I) this.f15627iI1iI.peek();
        IIi1II iIi1II = (IIi1II) this.f15624ILLIi.peek();
        lIlii lilii = (lIlii) iIi1II.llliI(2);
        if (lilii != null) {
            try {
                org.greenrobot.eclipse.jdt.internal.core.I11L i11lM10450 = m10450(i1i, iIi1II);
                i11lM10450.m10363lIIiIlL(i);
                i11lM10450.f18632iI1iI = LLL(i11lM10450);
                this.f15631.LL(iIi1II);
                lilii.m15146lilI1(iIi1II);
            } catch (JavaModelException unused) {
            }
        }
        this.f15624ILLIi.pop();
        this.f15627iI1iI.pop();
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0090  */
    @Override // L1IIlli.lIiI
    /* JADX INFO: renamed from: ll丨L1ii */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo1626llL1ii(int r8, int r9, int r10) {
        /*
            r7 = this;
            java.util.Stack r0 = r7.f15624ILLIi
            java.lang.Object r0 = r0.peek()
            org.greenrobot.eclipse.jdt.internal.core.LlLI1 r0 = (org.greenrobot.eclipse.jdt.internal.core.LlLI1) r0
            java.util.Stack r1 = r7.f15627iI1iI
            java.lang.Object r1 = r1.peek()
            L1IIlli.lIi丨I$IL1Iii r1 = (L1IIlli.lIiI.IL1Iii) r1
            org.greenrobot.eclipse.jdt.core.I11L[] r2 = r7.LLL(r1)
            int r3 = r2.length
            if (r3 != 0) goto L1d
            iiiL.丨ILI r2 = new iiiL.丨ILI
            r2.<init>()
            goto L23
        L1d:
            iiiL.lLIL1 r3 = new iiiL.lLIL1
            r3.<init>(r2)
            r2 = r3
        L23:
            int r3 = r1.f1042lLi1LL
            r2.m10350i1I1I1l(r3)
            int r3 = r1.f1041iILLL1
            r2.LL(r3)
            int r3 = r1.f22121ILil
            r2.m10364i11LL(r3)
            int r3 = r1.f22119I1I
            r2.m10451iIl1il(r3)
            org.greenrobot.eclipse.jdt.internal.core.JavaModelManager r3 = org.greenrobot.eclipse.jdt.internal.core.JavaModelManager.m15021()
            char[] r4 = r1.f1038IL
            char[] r3 = r3.lL(r4)
            r2.m104921iIl(r3)
            java.util.Map r3 = r7.f15623IIiI
            r3.put(r0, r2)
            org.greenrobot.eclipse.jdt.internal.compiler.ast.Annotation[] r3 = r1.f1040L11I
            r4 = 0
            if (r3 == 0) goto L64
            int r3 = r3.length
            org.greenrobot.eclipse.jdt.internal.core.Ll丨1 r5 = r7.f15631
            int r6 = r5.f32707LLL
            int r6 = r6 + r3
            r5.f32707LLL = r6
            r5 = r4
        L57:
            if (r5 < r3) goto L5a
            goto L64
        L5a:
            org.greenrobot.eclipse.jdt.internal.compiler.ast.Annotation[] r6 = r1.f1040L11I
            r6 = r6[r5]
            r7.m10441LlLLL(r6, r2, r0)
            int r5 = r5 + 1
            goto L57
        L64:
            r2.m10363lIIiIlL(r10)
            java.util.Stack r10 = r7.f15624ILLIi
            r10.pop()
            java.util.Stack r10 = r7.f15627iI1iI
            r10.pop()
            r10 = -1
            if (r8 == r10) goto La0
            int r10 = r2.f15633LlIl
            boolean r10 = org.greenrobot.eclipse.jdt.core.I1I.IL1Iii(r10)
            if (r10 != 0) goto L90
            java.util.Stack r10 = r7.f15627iI1iI
            java.lang.Object r10 = r10.peek()
            boolean r0 = r10 instanceof L1IIlli.lIiI.L11I
            if (r0 == 0) goto La0
            L1IIlli.lIi丨I$L丨1丨1丨I r10 = (L1IIlli.lIiI.L11I) r10
            int r10 = r10.f22137I1I
            boolean r10 = org.greenrobot.eclipse.jdt.core.I1I.ILil(r10)
            if (r10 == 0) goto La0
        L90:
            int r9 = r9 - r8
            if (r9 <= 0) goto La0
            char[] r10 = new char[r9]
            丨llii丨.iI丨LLL1 r0 = r7.f30259i1
            丨llii丨.L11丨丨丨1 r0 = r0.f33865IL1Iii
            char[] r0 = r0.f33814LlLI1
            java.lang.System.arraycopy(r0, r8, r10, r4, r9)
            r2.f15648I1L11L = r10
        La0:
            boolean r8 = r1.f22120IL1Iii
            if (r8 == 0) goto Laa
            org.greenrobot.eclipse.jdt.internal.core.Ll丨1 r8 = r7.f15631
            int r9 = org.greenrobot.eclipse.jdt.internal.core.Ll1.f18740I1L11L
            r8.f32707LLL = r9
        Laa:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: iiiL.iIi1.mo1626llL1ii(int, int, int):void");
    }

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public C1121 m10446lliiI1(org.greenrobot.eclipse.jdt.internal.core.LlLI1 llLI1, String str) {
        return new C1121(llLI1, str);
    }

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public void m10447li11(AbstractC3380i abstractC3380i) {
        Integer num = (Integer) this.f15629lliiI1.get(abstractC3380i);
        if (num == null) {
            this.f15629lliiI1.put(abstractC3380i, 1);
        } else {
            this.f15629lliiI1.put(abstractC3380i, Integer.valueOf(num.intValue() + 1));
            abstractC3380i.f30281iIilII1 = num.intValue() + 1;
        }
        if (abstractC3380i instanceof IL11L) {
            IL11L il11l = (IL11L) abstractC3380i;
            if (il11l.Ilil()) {
                org.greenrobot.eclipse.jdt.core.I11L i11lLlliI = abstractC3380i.getParent().llliI(7);
                Integer num2 = (Integer) this.f30258LLL.get(i11lLlliI);
                if (num2 == null) {
                    this.f30258LLL.put(i11lLlliI, 1);
                } else {
                    this.f30258LLL.put(i11lLlliI, Integer.valueOf(num2.intValue() + 1));
                    il11l.f15547ili11 = num2.intValue() + 1;
                }
            }
        }
    }

    /* JADX INFO: renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public L111 m10448iILLl(org.greenrobot.eclipse.jdt.internal.core.LlLI1 llLI1) {
        return new L111(llLI1, 1);
    }

    @Override // L1IIlli.lIiI
    /* JADX INFO: renamed from: 丨lL */
    public void mo1629lL(IIi iIi) {
        Liil1L1l liil1L1lM10436L11;
        Object objPeek = this.f15627iI1iI.peek();
        org.greenrobot.eclipse.jdt.internal.core.LlLI1 llLI1 = (org.greenrobot.eclipse.jdt.internal.core.LlLI1) this.f15624ILLIi.peek();
        if (llLI1.mo103301iIl() == 5) {
            liil1L1lM10436L11 = m10436L11(llLI1, new String(p046LIIi.ILil.Lil(iIi.m14096I(), FilenameUtils.EXTENSION_SEPARATOR)));
        } else {
            LlLLL.Ilil(false);
            liil1L1lM10436L11 = null;
        }
        m10447li11(liil1L1lM10436L11);
        ILil iLil = new ILil();
        iLil.m10364i11LL(iIi.f32004LlIILI);
        iLil.m10363lIIiIlL(iIi.f32005ii1IlLLL);
        iLil.m10350i1I1I1l(iIi.f32219ilIlIiI);
        iLil.LL(iIi.f32218ILiL);
        m10437L111(objPeek, liil1L1lM10436L11);
        this.f15623IIiI.put(liil1L1lM10436L11, iLil);
        Annotation[] annotationArr = iIi.f17854iI1II;
        if (annotationArr != null) {
            int length = annotationArr.length;
            for (int i = 0; i < length; i++) {
                m10441LlLLL(iIi.f17854iI1II[i], iLil, liil1L1lM10436L11);
            }
        }
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public org.greenrobot.eclipse.jdt.internal.core.I1I m10449(org.greenrobot.eclipse.jdt.internal.core.LlLI1 llLI1, String str) {
        return new org.greenrobot.eclipse.jdt.internal.core.I1I(llLI1, str);
    }

    @Override // L1IIlli.lIiI
    /* JADX INFO: renamed from: 丨丨丨1丨 */
    public void mo16311(int i) {
        org.greenrobot.eclipse.jdt.internal.core.LlLI1 llLI1 = (org.greenrobot.eclipse.jdt.internal.core.LlLI1) this.f15624ILLIi.peek();
        int[] iArr = (int[]) this.f15627iI1iI.peek();
        org.greenrobot.eclipse.jdt.core.I11L[] i11lArrLLL = LLL(iArr);
        C3385LLlI1 c3385LLlI1 = i11lArrLLL.length == 0 ? new C3385LLlI1() : new C1057(i11lArrLLL);
        c3385LLlI1.m10364i11LL(iArr[0]);
        c3385LLlI1.m10451iIl1il(iArr[1]);
        c3385LLlI1.m10363lIIiIlL(i);
        this.f15623IIiI.put(llLI1, c3385LLlI1);
        this.f15624ILLIi.pop();
        this.f15627iI1iI.pop();
    }

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final org.greenrobot.eclipse.jdt.internal.core.I11L m10450(lIiI.I1I i1i, IIi1II iIi1II) {
        org.greenrobot.eclipse.jdt.internal.core.I11L i11lILI1Ll = org.greenrobot.eclipse.jdt.internal.core.I11L.ILI1Ll(i1i.f1035lIiI);
        i11lILI1Ll.m14989iil1(iIi1II);
        i11lILI1Ll.m10364i11LL(i1i.f22115IL1Iii);
        i11lILI1Ll.m10451iIl1il(i1i.f22117ILil);
        i11lILI1Ll.m10350i1I1I1l(i1i.f1030IL);
        i11lILI1Ll.LL(i1i.f22118Ilil);
        i11lILI1Ll.m14988iI1LI(iIi1II, i1i.f1029ILl);
        Annotation[] annotationArr = i1i.f1032Ll1;
        if (annotationArr != null) {
            int length = annotationArr.length;
            for (int i = 0; i < length; i++) {
                m10441LlLLL(i1i.f1032Ll1[i], i11lILI1Ll, iIi1II);
            }
        }
        this.f15623IIiI.put(iIi1II, i11lILI1Ll);
        return i11lILI1Ll;
    }

    public iIi1(org.greenrobot.eclipse.jdt.core.LlLI1 llLI1, Ll1 ll1, Map map) {
        this.f15628ill = llLI1;
        this.f15631 = ll1;
        this.f15623IIiI = map;
    }

    /* JADX INFO: renamed from: I丨Ii, reason: contains not printable characters */
    public iLiLI m10435IIi(org.greenrobot.eclipse.jdt.internal.core.LlLI1 llLI1, lIiI.ILil iLil) {
        return new iLiLI(llLI1, JavaModelManager.m15021().L1iI1(new String(iLil.f1049iILLL1)), m10431LLlI1(iLil.f1054il));
    }

    /* JADX INFO: renamed from: LI丨丨l丨l, reason: contains not printable characters */
    public final AbstractC3382ili m10438LIll(lIiI.ILil iLil, iLiLI ilili) {
        AbstractC3382ili iliil;
        AbstractC3382ili li1IL1;
        org.greenrobot.eclipse.jdt.internal.compiler.ast.I1I[] i1iArr;
        org.greenrobot.eclipse.jdt.core.I11L[] i11lArrLLL = LLL(iLil);
        if (iLil.f22127ILil) {
            if (i11lArrLLL.length == 0) {
                li1IL1 = new org.greenrobot.eclipse.jdt.internal.core.L111();
            } else {
                iliil = new iil1(i11lArrLLL);
                li1IL1 = iliil;
            }
        } else if (iLil.f22124I1I) {
            li1IL1 = new IillIi();
        } else if (i11lArrLLL.length == 0) {
            li1IL1 = new Li1IL1();
        } else {
            iliil = new iliiL(i11lArrLLL);
            li1IL1 = iliil;
        }
        li1IL1.m10364i11LL(iLil.f1045IL);
        int i = iLil.f22128Ilil;
        li1IL1.m10350i1I1I1l(iLil.f1046IiL);
        li1IL1.LL(iLil.f1048L11I);
        li1IL1.m10451iIl1il(i);
        JavaModelManager javaModelManagerM15021 = JavaModelManager.m15021();
        char[][] cArr = iLil.f22126ILL;
        int length = cArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            cArr[i2] = javaModelManagerM15021.lL(cArr[i2]);
        }
        li1IL1.LIlLi(cArr);
        char[] cArr2 = iLil.f1053lLi1LL;
        if (cArr2 == null) {
            cArr2 = new char[]{'v', 'o', 'i', 'd'};
        }
        li1IL1.mo10380IillIi(javaModelManagerM15021.lL(cArr2));
        char[][] cArr3 = iLil.f1047Ll1;
        li1IL1.li(cArr3);
        int length2 = cArr3.length;
        for (int i3 = 0; i3 < length2; i3++) {
            cArr3[i3] = javaModelManagerM15021.lL(cArr3[i3]);
        }
        this.f15623IIiI.put(ilili, li1IL1);
        lIiI.C1229il[] c1229ilArr = iLil.f1050lIiI;
        if (c1229ilArr != null) {
            int length3 = c1229ilArr.length;
            for (int i4 = 0; i4 < length3; i4++) {
                LL1IL(iLil.f1050lIiI[i4], li1IL1);
            }
        }
        Annotation[] annotationArr = iLil.f22129Lil;
        if (annotationArr != null) {
            int length4 = annotationArr.length;
            this.f15631.f32707LLL += length4;
            for (int i5 = 0; i5 < length4; i5++) {
                m10441LlLLL(iLil.f22129Lil[i5], li1IL1, ilili);
            }
        }
        org.greenrobot.eclipse.jdt.internal.compiler.ast.ILil iLil2 = iLil.f22131iIi1;
        if (iLil2 != null && (i1iArr = iLil2.f32227LIL) != null) {
            li1IL1.f15656ILLIi = m10445lIII(i1iArr, ilili, iLil);
        }
        if (iLil.f22125IL1Iii) {
            this.f15631.f32707LLL = Ll1.f18740I1L11L;
        }
        return li1IL1;
    }

    @Override // L1IIlli.lIiI
    /* JADX INFO: renamed from: Ll丨1 */
    public void mo1621Ll1(p046LIIi.IL1Iii iL1Iii) {
        if ((iL1Iii.ILil() & 1073741824) != 0) {
            this.f30260iIilII1 = true;
        }
    }

    @Override // L1IIlli.lIiI
    /* JADX INFO: renamed from: iI丨LLL1 */
    public void mo1623iILLL1(lIiI.ILil iLil) {
        Lil(iLil);
    }

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public C33861 m10444l1IIi1(org.greenrobot.eclipse.jdt.core.LlLI1 llLI1) {
        return (C33861) llLI1.mo14472LIl();
    }

    public iIlL1 llI(org.greenrobot.eclipse.jdt.internal.core.LlLI1 llLI1, lIiI.IL1Iii iL1Iii) {
        return new iIlL1(llLI1, JavaModelManager.m15021().L1iI1(new String(iL1Iii.f22122Ilil)));
    }
}
