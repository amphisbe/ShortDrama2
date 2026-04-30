package org.greenrobot.eclipse.jdt.internal.core;

import LlIII.InterfaceC0066;
import iI1Lll.L11I;
import iiiL.iI1iI;
import iiiL.iIl1il;
import kotlin.text.Typography;
import org.apache.commons.io.FilenameUtils;
import org.greenrobot.eclipse.jdt.core.IIi;
import org.greenrobot.eclipse.jdt.core.InterfaceC1115;
import org.greenrobot.eclipse.jdt.core.JavaModelException;
import org.greenrobot.eclipse.jdt.core.L1l;
import org.greenrobot.eclipse.jdt.core.LIll;
import p165lil.InterfaceC1101;
import p165lil.LlIl;

/* JADX INFO: renamed from: org.greenrobot.eclipse.jdt.internal.core.丨l丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class l extends iIl1il implements IIi, InterfaceC0066 {

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public boolean f32769i1;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public String[] f32770iIilII1;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public static final org.greenrobot.eclipse.jdt.core.ILL[] f18818ili11 = new org.greenrobot.eclipse.jdt.core.ILL[0];

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public static final L1l[] f18817LIl = new L1l[0];

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public static final org.greenrobot.eclipse.jdt.core.LlLI1[] f32768iI = new org.greenrobot.eclipse.jdt.core.LlLI1[0];

    @Override // org.greenrobot.eclipse.jdt.internal.core.LlLI1
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return p172ll1lLI.LlLI1.m13634IiL(this.f32770iIilII1, lVar.f32770iIilII1) && this.f18739ill.equals(lVar.f18739ill);
    }

    public abstract boolean l11();

    @Override // org.greenrobot.eclipse.jdt.core.I11L
    /* JADX INFO: renamed from: 丨1丨iIl */
    public int mo103301iIl() {
        return 4;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.LlLI1
    /* JADX INFO: renamed from: 丨i */
    public char mo10331i() {
        return Typography.less;
    }

    @Override // org.greenrobot.eclipse.jdt.core.IIi
    public boolean I1IILIIL() {
        return this.f32770iIilII1.length == 0;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.LlLI1, org.greenrobot.eclipse.jdt.core.I11L, org.greenrobot.eclipse.jdt.core.iILLl
    public String IL1Iii() {
        String[] strArr = this.f32770iIilII1;
        return strArr.length == 0 ? "" : p172ll1lLI.LlLI1.m13633IL(strArr, FilenameUtils.EXTENSION_SEPARATOR);
    }

    public final boolean IlILI() {
        return this.f32769i1;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.LlLI1
    public void LIiiILi(int i, StringBuffer stringBuffer, Object obj) {
        if (i == 0) {
            super.LIiiILi(i, stringBuffer, obj);
        }
    }

    @Override // iiiL.iIl1il, org.greenrobot.eclipse.jdt.core.I11L
    public L11I LIlLi() throws JavaModelException {
        this.f18739ill.LIlLi();
        return null;
    }

    @Override // iiiL.iIl1il
    /* JADX INFO: renamed from: Lil丨I丨 */
    public L11I mo10398LilI(C1 c1) {
        int length = this.f32770iIilII1.length;
        if (length == 0) {
            c1.mo10398LilI(c1);
            return null;
        }
        InterfaceC1101 llIl2 = new LlIl(this.f32770iIilII1[0]);
        for (int i = 1; i < length; i++) {
            llIl2 = llIl2.mo13224iILLL1(this.f32770iIilII1[i]);
        }
        c1.mo10398LilI(c1);
        throw null;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.LlLI1
    public int hashCode() {
        int iHashCode = this.f18739ill.hashCode();
        int length = this.f32770iIilII1.length;
        for (int i = 0; i < length; i++) {
            iHashCode = p172ll1lLI.LlLI1.IL1Iii(this.f32770iIilII1[i].hashCode(), iHashCode);
        }
        return iHashCode;
    }

    @Override // org.greenrobot.eclipse.jdt.core.IIi
    public org.greenrobot.eclipse.jdt.core.ILL ill1LI1l(String str) {
        return "module-info.class".equals(str) ? mo14459i11i() : LL(str);
    }

    @Override // org.greenrobot.eclipse.jdt.core.IIi
    /* JADX INFO: renamed from: 丨i1丨1i */
    public InterfaceC1115 mo14459i11i() {
        return new lL(this);
    }

    public l(C1 c1, String[] strArr) {
        super(c1);
        this.f32770iIilII1 = strArr;
        this.f32769i1 = l11();
    }

    @Override // iiiL.iIl1il
    public p165lil.L1l IliI(L11I l11i) {
        if (!IlILI()) {
            return m15091I11IIi();
        }
        if (l11i != null && !mo10463iIli1(l11i)) {
            return m15091I11IIi();
        }
        try {
            if (getKind() == 1 && p172ll1lLI.LlLI1.m136591(this)) {
                return m15091I11IIi();
            }
            return iI1iI.f15617ILl;
        } catch (JavaModelException e) {
            return e.getStatus();
        }
    }

    @Override // org.greenrobot.eclipse.jdt.core.IIi
    public L1l LL(String str) {
        if (LlIII.llI.m2516lIlii(str)) {
            if (!"module-info.class".equals(str)) {
                int length = str.length() - 6;
                char[] cArr = new char[length];
                str.getChars(0, length, cArr, 0);
                return new IiL(this, new String(cArr));
            }
            throw new IllegalArgumentException(p172ll1lLI.L11I.f17475L11I);
        }
        throw new IllegalArgumentException(p172ll1lLI.L11I.IL1Iii(p172ll1lLI.L11I.f17480iILLL1, str));
    }

    @Override // iiiL.iIl1il, org.greenrobot.eclipse.jdt.internal.core.LlLI1, org.greenrobot.eclipse.jdt.core.I11L
    public boolean exists() {
        if (super.exists() && !p172ll1lLI.LlLI1.m136591(this) && IlILI()) {
            return true;
        }
        return false;
    }

    public int getKind() {
        return ((LIll) getParent()).getKind();
    }

    @Override // org.greenrobot.eclipse.jdt.core.I11L
    public InterfaceC1101 getPath() {
        C1 c1M10462L = m10462L();
        if (c1M10462L.mo14462iILilI()) {
            return c1M10462L.getPath();
        }
        InterfaceC1101 path = c1M10462L.getPath();
        int length = this.f32770iIilII1.length;
        for (int i = 0; i < length; i++) {
            path = path.mo13224iILLL1(this.f32770iIilII1[i]);
        }
        return path;
    }

    @Override // org.greenrobot.eclipse.jdt.core.IIi
    public org.greenrobot.eclipse.jdt.core.LlLI1 iIlLiL(String str) {
        if (p172ll1lLI.LlLI1.m13642LlLLL(str)) {
            return new ILL(this, str, iiiL.iIlLiL.f30261ILil);
        }
        throw new IllegalArgumentException(p172ll1lLI.L11I.f31648Liil1L1l);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.LlLI1
    /* JADX INFO: renamed from: 丨iI丨Ii丨1 */
    public void mo10343iIIi1(int i, StringBuffer stringBuffer, Object obj, boolean z) {
        stringBuffer.append(m15099iLI(i));
        if (this.f32770iIilII1.length == 0) {
            stringBuffer.append("<default>");
        } else {
            mo10473l1L(stringBuffer);
        }
        if (obj == null) {
            stringBuffer.append(" (not open)");
        } else if (i > 0) {
            stringBuffer.append(" (...)");
        }
    }
}
