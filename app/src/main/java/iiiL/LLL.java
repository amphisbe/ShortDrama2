package iiiL;

import ili.lLi1LL;
import java.util.ArrayList;
import java.util.HashMap;
import org.greenrobot.eclipse.core.runtime.CoreException;
import org.greenrobot.eclipse.core.runtime.OperationCanceledException;
import org.greenrobot.eclipse.jdt.core.C1;
import org.greenrobot.eclipse.jdt.core.JavaModelException;
import org.greenrobot.eclipse.jdt.core.l;
import org.greenrobot.eclipse.jdt.internal.core.C3743ILl;
import org.greenrobot.eclipse.jdt.internal.core.JavaModelManager;
import p172ll1lLI.L11I;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class LLL implements p165lil.LL1IL, p165lil.llI {

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static boolean f15574IiL;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static final org.greenrobot.eclipse.jdt.core.I11L[] f15575L11I = new org.greenrobot.eclipse.jdt.core.I11L[0];

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static final ThreadLocal f15576il = new ThreadLocal();

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public int f30214I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public IL1Iii[] f30215IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public int f30216ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public org.greenrobot.eclipse.jdt.core.I11L[] f30217Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public HashMap f15577IL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public p165lil.iIilII1 f15578iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public org.greenrobot.eclipse.jdt.core.I11L[] f15579lLi1LL;

    public interface IL1Iii {
    }

    public abstract void ILL();

    /* JADX INFO: renamed from: I丨iL */
    public abstract boolean mo10351IiL();

    public abstract lLi1LL Lil();

    /* JADX INFO: renamed from: ll丨L1ii */
    public abstract boolean mo10352llL1ii();

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static ArrayList m10370lIiI() {
        ThreadLocal threadLocal = f15576il;
        ArrayList arrayList = (ArrayList) threadLocal.get();
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        threadLocal.set(arrayList2);
        return arrayList2;
    }

    @Override // p165lil.llI
    public void I1I(boolean z) {
        p165lil.iIilII1 iiilii1 = this.f15578iILLL1;
        if (iiilii1 != null) {
            iiilii1.I1I(z);
        }
    }

    @Override // p165lil.llI
    public void IL1Iii(String str) {
        p165lil.iIilII1 iiilii1 = this.f15578iILLL1;
        if (iiilii1 != null) {
            iiilii1.IL1Iii(str);
        }
    }

    @Override // p165lil.llI
    public void ILil(int i) {
        p165lil.iIilII1 iiilii1 = this.f15578iILLL1;
        if (iiilii1 != null) {
            iiilii1.ILil(i);
            m10373L11I();
        }
    }

    @Override // p165lil.llI
    public void Ilil(String str) {
        p165lil.iIilII1 iiilii1 = this.f15578iILLL1;
        if (iiilii1 != null) {
            iiilii1.Ilil(str);
        }
    }

    @Override // p165lil.llI
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public void mo10372IL(String str, int i) {
        p165lil.iIilII1 iiilii1 = this.f15578iILLL1;
        if (iiilii1 != null) {
            iiilii1.mo10372IL(str, i);
        }
    }

    @Override // p165lil.llI
    public void done() {
        p165lil.iIilII1 iiilii1 = this.f15578iILLL1;
        if (iiilii1 != null) {
            iiilii1.done();
        }
    }

    @Override // p165lil.llI
    public boolean isCanceled() {
        p165lil.iIilII1 iiilii1 = this.f15578iILLL1;
        if (iiilii1 != null) {
            return iiilii1.isCanceled();
        }
        return false;
    }

    /* JADX WARN: Finally extract failed */
    @Override // p165lil.LL1IL
    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public void mo10376lLi1LL(p165lil.llI lli2) {
        p165lil.iIilII1 iiilii1 = this.f15578iILLL1;
        try {
            JavaModelManager javaModelManagerM15021 = JavaModelManager.m15021();
            int size = javaModelManagerM15021.m15032L111().f32637I1I.size();
            try {
                this.f15578iILLL1 = p165lil.iIilII1.m13240L11I(lli2);
                iIlLiL(this);
                try {
                    if (mo10351IiL()) {
                        JavaModelManager.m15020LLlI1().ILL(false);
                    }
                    ILL();
                    if (m10375lIlii()) {
                        m10378lL();
                    }
                    try {
                        C3743ILl c3743ILlM15032L111 = javaModelManagerM15021.m15032L111();
                        int size2 = c3743ILlM15032L111.f32637I1I.size();
                        for (int i = size; i < size2; i++) {
                            c3743ILlM15032L111.m15001il((org.greenrobot.eclipse.jdt.core.llliI) c3743ILlM15032L111.f32637I1I.get(i));
                        }
                        int length = this.f15579lLi1LL.length;
                        for (int i2 = 0; i2 < length; i2++) {
                            org.greenrobot.eclipse.jdt.core.I11L i11l = this.f15579lLi1LL[i2];
                            iIl1il iil1il = (iIl1il) i11l.mo10460lIlii();
                            if (!(iil1il instanceof org.greenrobot.eclipse.jdt.internal.core.ILL) || !((org.greenrobot.eclipse.jdt.internal.core.ILL) iil1il).mo14473L1l()) {
                                ((org.greenrobot.eclipse.jdt.internal.core.LlLI1) iil1il.getParent()).close();
                            }
                            int iMo103301iIl = i11l.mo103301iIl();
                            if (iMo103301iIl == 3 || iMo103301iIl == 4) {
                                c3743ILlM15032L111.f18663iILLL1.add(i11l.mo14419i11LL());
                            }
                        }
                        c3743ILlM15032L111.m14998L11I();
                        if (m10375lIlii() && (c3743ILlM15032L111.f32637I1I.size() > size || !c3743ILlM15032L111.f18660IL.isEmpty())) {
                            if (!LlLI1()) {
                                c3743ILlM15032L111.ILil(null, 0);
                            }
                        }
                        iIi1();
                    } catch (Throwable th) {
                        iIi1();
                        throw th;
                    }
                } finally {
                    if (m10375lIlii()) {
                        m10378lL();
                    }
                }
            } catch (Throwable th2) {
                try {
                    C3743ILl c3743ILlM15032L1112 = javaModelManagerM15021.m15032L111();
                    int size3 = c3743ILlM15032L1112.f32637I1I.size();
                    for (int i3 = size; i3 < size3; i3++) {
                        c3743ILlM15032L1112.m15001il((org.greenrobot.eclipse.jdt.core.llliI) c3743ILlM15032L1112.f32637I1I.get(i3));
                    }
                    int length2 = this.f15579lLi1LL.length;
                    for (int i4 = 0; i4 < length2; i4++) {
                        org.greenrobot.eclipse.jdt.core.I11L i11l2 = this.f15579lLi1LL[i4];
                        iIl1il iil1il2 = (iIl1il) i11l2.mo10460lIlii();
                        if (!(iil1il2 instanceof org.greenrobot.eclipse.jdt.internal.core.ILL) || !((org.greenrobot.eclipse.jdt.internal.core.ILL) iil1il2).mo14473L1l()) {
                            ((org.greenrobot.eclipse.jdt.internal.core.LlLI1) iil1il2.getParent()).close();
                        }
                        int iMo103301iIl2 = i11l2.mo103301iIl();
                        if (iMo103301iIl2 == 3 || iMo103301iIl2 == 4) {
                            c3743ILlM15032L1112.f18663iILLL1.add(i11l2.mo14419i11LL());
                        }
                    }
                    c3743ILlM15032L1112.m14998L11I();
                    if (m10375lIlii() && (c3743ILlM15032L1112.f32637I1I.size() > size || !c3743ILlM15032L1112.f18660IL.isEmpty())) {
                        if (!LlLI1()) {
                            c3743ILlM15032L1112.ILil(null, 0);
                        }
                    }
                    iIi1();
                    throw th2;
                } catch (Throwable th3) {
                    iIi1();
                    throw th3;
                }
            }
        } finally {
            if (lli2 != null) {
                lli2.done();
            }
            this.f15578iILLL1 = iiilii1;
        }
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public C1 m10377il() {
        org.greenrobot.eclipse.jdt.core.I11L[] i11lArr = this.f30217Ilil;
        if (i11lArr == null || i11lArr.length == 0) {
            return new iI1iI(968);
        }
        int i = 0;
        while (true) {
            org.greenrobot.eclipse.jdt.core.I11L[] i11lArr2 = this.f30217Ilil;
            if (i >= i11lArr2.length) {
                return iI1iI.f15617ILl;
            }
            if (i11lArr2[i] == null) {
                return new iI1iI(968);
            }
            i++;
        }
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public void m10378lL() {
        int i = this.f30216ILil;
        if (i > this.f30214I1I) {
            return;
        }
        IL1Iii[] iL1IiiArr = this.f30215IL1Iii;
        this.f30216ILil = i + 1;
        IL1Iii iL1Iii = iL1IiiArr[i];
        if (!f15574IiL) {
            throw null;
        }
        StringBuilder sb = new StringBuilder("(");
        sb.append(Thread.currentThread());
        sb.append(") [JavaModelOperation.runPostActions()] Running action ");
        throw null;
    }

    public static void I11L(Object obj, Object obj2) {
        ArrayList arrayListM10370lIiI = m10370lIiI();
        if (arrayListM10370lIiI.size() == 0) {
            return;
        }
        LLL lll2 = (LLL) arrayListM10370lIiI.get(0);
        if (lll2.f15577IL == null) {
            lll2.f15577IL = new HashMap();
        }
        lll2.f15577IL.put(obj, obj2);
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static Object m10369Ll1(Object obj) {
        HashMap map;
        ArrayList arrayListM10370lIiI = m10370lIiI();
        if (arrayListM10370lIiI.size() == 0 || (map = ((LLL) arrayListM10370lIiI.get(0)).f15577IL) == null) {
            return null;
        }
        return map.get(obj);
    }

    public void I11li1(p165lil.llI lli2) {
        C1 c1LlliI = llliI();
        if (c1LlliI.I1I()) {
            try {
                if (mo10352llL1ii()) {
                    mo10376lLi1LL(lli2);
                    return;
                } else {
                    iI1Lll.Lil.I1I();
                    Lil();
                    throw null;
                }
            } catch (CoreException e) {
                if (!(e instanceof JavaModelException)) {
                    if (e.getStatus().getCode() == 76) {
                        Throwable thIL1Iii = e.getStatus().IL1Iii();
                        if (thIL1Iii instanceof JavaModelException) {
                            throw ((JavaModelException) thIL1Iii);
                        }
                    }
                    throw new JavaModelException(e);
                }
                throw ((JavaModelException) e);
            }
        }
        throw new JavaModelException(c1LlliI);
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public l m10371ILl() {
        return JavaModelManager.m15021().m15052ill();
    }

    public boolean LlLI1() {
        if (!mo10352llL1ii() && m10369Ll1("hasModifiedResource") == "true") {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public void m10373L11I() {
        if (!isCanceled()) {
        } else {
            throw new OperationCanceledException(L11I.f17493llL1ii);
        }
    }

    public LLL iIi1() {
        ArrayList arrayListM10370lIiI = m10370lIiI();
        int size = arrayListM10370lIiI.size();
        if (size <= 0) {
            return null;
        }
        if (size == 1) {
            f15576il.set(null);
        }
        return (LLL) arrayListM10370lIiI.remove(size - 1);
    }

    public void iIlLiL(LLL lll2) {
        m10370lIiI().add(lll2);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m10374iILLL1(org.greenrobot.eclipse.jdt.core.llliI lllii) {
        JavaModelManager.m15021().m15032L111().m14997IiL(lllii);
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public boolean m10375lIlii() {
        ArrayList arrayListM10370lIiI = m10370lIiI();
        if (arrayListM10370lIiI.size() <= 0 || arrayListM10370lIiI.get(0) != this) {
            return false;
        }
        return true;
    }

    public C1 llliI() {
        return m10377il();
    }
}
