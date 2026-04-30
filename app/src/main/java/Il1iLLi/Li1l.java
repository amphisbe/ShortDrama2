package Il1iLLi;

import LlIII.l;
import java.util.Collection;
import java.util.HashMap;
import java.util.function.IntFunction;
import java.util.stream.Stream;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.C3742il;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class Li1l extends org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL {

    /* JADX INFO: renamed from: LLLlI11丨, reason: contains not printable characters */
    public final C1189lL f420LLLlI11;

    /* JADX INFO: renamed from: i丨1I1I1l, reason: contains not printable characters */
    public final Object[] m667i1I1I1l(Object[] objArr, Object[] objArr2, Object obj, IntFunction intFunction) {
        if (objArr.length == 0 && obj == null) {
            return objArr2.length > 0 ? objArr2 : objArr;
        }
        int i = obj == null ? 0 : 1;
        int length = objArr.length;
        int length2 = objArr2.length;
        int i2 = i + length;
        Object[] objArr3 = (Object[]) intFunction.apply(i2 + length2);
        if (obj != null) {
            objArr3[0] = obj;
        }
        System.arraycopy(objArr, 0, objArr3, i, length);
        System.arraycopy(objArr2, 0, objArr3, i2, length2);
        return objArr3;
    }

    public static /* synthetic */ org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] LiL1(int i) {
        return new org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[i];
    }

    public static /* synthetic */ org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL[] Liil1L1l(int i) {
        return new org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL[i];
    }

    public void ILI1Ll(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr) {
        this.f32419Il1 = (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[]) m667i1I1I1l(this.f32419Il1, lilArr, null, new L1li1());
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL
    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public Stream mo664ILLIi(boolean z) {
        C1189lL c1189lL = this.f420LLLlI11;
        c1189lL.f505iILLL1.f32307LlIILI.m14115i11LL(c1189lL);
        return super.mo664ILLIi(z);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL
    public l LI11(boolean z, boolean z2) {
        if (this.f420LLLlI11 == null) {
            return null;
        }
        l lVarLI11 = super.LI11(z, z2);
        if (lVarLI11 != null) {
            this.f420LLLlI11.Li().f18235Ill.f1010L11I = true;
        }
        return lVarLI11;
    }

    public void LL() {
        C1189lL c1189lL;
        if ((this.f32426l1 & 8589934592L) != 0 || (c1189lL = this.f420LLLlI11) == null) {
            return;
        }
        p185lil.L1iI1 l1iI1 = c1189lL.f505iILLL1.f32307LlIILI;
        org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii.iIilII1(l1iI1.f17868lilIL, l1iI1.f17862I1l, this);
        long j = this.f32426l1;
        if ((70368744177664L & j) != 0) {
            this.f32423iIiII |= 1048576;
            this.f32426l1 = j | 17179869184L;
        }
        this.f32426l1 |= 8589934592L;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL
    public C1[] LLL() {
        C1189lL c1189lL = this.f420LLLlI11;
        c1189lL.f505iILLL1.f32307LlIILI.m14110iIl1il(c1189lL);
        return super.LLL();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL
    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL[] mo665LlIl() {
        C1189lL c1189lL = this.f420LLLlI11;
        c1189lL.f505iILLL1.f32307LlIILI.m14115i11LL(c1189lL);
        return super.mo665LlIl();
    }

    /* JADX INFO: renamed from: iI丨1LI, reason: contains not printable characters */
    public void m666iI1LI(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil, Collection collection) {
        if (this.f18384ilILI == null) {
            this.f18384ilILI = new HashMap();
        }
        this.f18384ilILI.put(lil, (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[]) collection.toArray(new org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[collection.size()]));
    }

    /* JADX INFO: renamed from: i丨ILiiLl, reason: contains not printable characters */
    public void m668iILiiLl(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr) {
        this.f32424iLl = (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[]) m667i1I1I1l(this.f32424iLl, lilArr, null, new L1li1());
    }

    /* JADX INFO: renamed from: 丨1, reason: contains not printable characters */
    public void m6691(org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL[] illArr, org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL[] illArr2) {
        this.f18387ILlLl = (org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL[]) m667i1I1I1l(this.f18387ILlLl, illArr, this.f18379Il1Ll1.LIlLi(), new IntFunction() { // from class: Il1iLLi.IL11L丨
            @Override // java.util.function.IntFunction
            public final Object apply(int i) {
                return Li1l.Liil1L1l(i);
            }
        });
        this.f18388II = (org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL[]) m667i1I1I1l(this.f18388II, illArr2, null, new IntFunction() { // from class: Il1iLLi.IL11L丨
            @Override // java.util.function.IntFunction
            public final Object apply(int i) {
                return Li1l.Liil1L1l(i);
            }
        });
    }

    public Li1l(char[] cArr, C1189lL c1189lL, C3742il c3742il) {
        super(cArr);
        c3742il.f18602lilIL.ILil(cArr, this);
        C3742il c3742il2 = new C3742il(c3742il, this);
        this.f18379Il1Ll1 = c3742il2;
        this.f420LLLlI11 = c1189lL;
        c1189lL.f509lLi1LL = c3742il2;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I
    /* JADX INFO: renamed from: L丨1丨1丨I */
    public long mo490L11I() {
        LL();
        return this.f32426l1;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I
    /* JADX INFO: renamed from: 丨il */
    public ILil[] mo518il() {
        LL();
        return m14754lIIiIlL(this);
    }
}
