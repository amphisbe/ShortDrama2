package org.greenrobot.eclipse.jdt.internal.core;

import LlIII.llI;
import iiiL.AbstractC3375ILl;
import org.greenrobot.eclipse.core.runtime.CoreException;
import org.greenrobot.eclipse.jdt.core.JavaModelException;
import org.greenrobot.eclipse.jdt.core.LlLLL;
import org.greenrobot.eclipse.jdt.core.lIiI;
import p165lil.InterfaceC1101;

/* JADX INFO: renamed from: org.greenrobot.eclipse.jdt.internal.core.lI丨II, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class C3746lIII extends AbstractC3375ILl {

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public lIiI[] f18776ILl;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public InterfaceC1101 f18777Ll1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public LlLLL[] f18778lIiI;

    /* JADX INFO: renamed from: org.greenrobot.eclipse.jdt.internal.core.lI丨II$IL1Iii */
    public class IL1Iii implements llI.ILil {
        public IL1Iii() {
        }

        @Override // LlIII.llI.ILil
        public String IL1Iii(Object obj) {
            return ((LlLLL) obj).IL1Iii();
        }
    }

    /* JADX INFO: renamed from: org.greenrobot.eclipse.jdt.internal.core.lI丨II$ILil */
    public class ILil implements llI.ILil {
        public ILil() {
        }

        @Override // LlIII.llI.ILil
        public String IL1Iii(Object obj) {
            StringBuffer stringBuffer = new StringBuffer("\t\t");
            if (obj == null) {
                stringBuffer.append("<null>");
                return stringBuffer.toString();
            }
            lIiI liii = (lIiI) obj;
            stringBuffer.append(liii.getDescription());
            stringBuffer.append(" {\n");
            org.greenrobot.eclipse.jdt.core.Lil[] lilArrIL1Iii = liii.IL1Iii();
            if (lilArrIL1Iii != null) {
                for (org.greenrobot.eclipse.jdt.core.Lil lil : lilArrIL1Iii) {
                    stringBuffer.append(" \t\t\t");
                    stringBuffer.append(lil);
                    stringBuffer.append('\n');
                }
            }
            stringBuffer.append(" \t\t}");
            return stringBuffer.toString();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // iiiL.LLL
    public void ILL() {
        m10373L11I();
        try {
            int i = 1;
            mo10372IL("", 1);
            if (JavaModelManager.f18676iILilI) {
                m15130LlLLL();
            }
            if (JavaModelManager.f32649I1) {
                m15131lIII();
            }
            JavaModelManager javaModelManagerM15021 = JavaModelManager.m15021();
            if (javaModelManagerM15021.iIi1(this.f18777Ll1, this.f18778lIiI, this.f18776ILl)) {
                done();
                return;
            }
            LlLLL[] llLLLArr = this.f18778lIiI;
            int length = llLLLArr.length;
            LlLLL[] llLLLArr2 = new LlLLL[length];
            int i2 = 0;
            System.arraycopy(llLLLArr, 0, llLLLArr2, 0, length);
            int i3 = 0;
            int i4 = 0;
            while (i3 < length) {
                if (isCanceled()) {
                    done();
                    return;
                }
                lIlii lilii = (lIlii) this.f18778lIiI[i3];
                lIiI liii = this.f18776ILl[i3];
                if (liii == null) {
                    liii = JavaModelManager.f18679li11;
                }
                lilii.L1iI1();
                if (lIlii.m15134lIiILl1(null)) {
                    for (org.greenrobot.eclipse.jdt.core.Lil lil : lilii.lILi1lLl()) {
                        if (lil.mo14468lLi1LL() == 5 && lil.getPath().equals(this.f18777Ll1)) {
                            lIiI liiiLil = javaModelManagerM15021.Lil(lilii, this.f18777Ll1);
                            if (liiiLil == JavaModelManager.f18679li11) {
                                liiiLil = null;
                            }
                            if ((liiiLil == null || !liiiLil.equals(this.f18776ILl[i3])) && liiiLil != this.f18776ILl[i3]) {
                                i4++;
                                javaModelManagerM15021.m15059lIlii(lilii, this.f18777Ll1, liii);
                            } else {
                                llLLLArr2[i3] = null;
                            }
                        }
                    }
                    llLLLArr2[i3] = null;
                    javaModelManagerM15021.m15059lIlii(lilii, this.f18777Ll1, liii);
                } else {
                    llLLLArr2[i3] = null;
                    javaModelManagerM15021.m15059lIlii(lilii, this.f18777Ll1, liii);
                }
                i3++;
                i = 1;
            }
            if (i4 == 0) {
                done();
                return;
            }
            int i5 = 0;
            while (i5 < length) {
                try {
                    try {
                        this.f15578iILLL1.m13245lIlii(length - i5);
                        if (isCanceled()) {
                            while (i2 < length) {
                                if (this.f18776ILl[i2] == null) {
                                    javaModelManagerM15021.m15059lIlii(this.f18778lIiI[i2], this.f18777Ll1, null);
                                }
                                i2++;
                            }
                            done();
                            return;
                        }
                        lIlii lilii2 = (lIlii) llLLLArr2[i5];
                        if (lilii2 != null) {
                            if (JavaModelManager.f32649I1) {
                                LL1IL(lilii2);
                            }
                            m10353l(lilii2.I1LilL().Ilil(), i5 == 0 ? i : 0);
                            if (this.f30207ILL) {
                                try {
                                    lilii2.L1iI1();
                                    this.f15578iILLL1.iIi1(i);
                                    throw null;
                                } catch (CoreException e) {
                                    if (!" ".equals(lilii2.IL1Iii())) {
                                        throw e;
                                    }
                                }
                            } else {
                                continue;
                            }
                        }
                        i5++;
                    } catch (CoreException e2) {
                        if (JavaModelManager.f18676iILilI || JavaModelManager.f18680i11i) {
                            m151321(e2);
                        }
                        if (!(e2 instanceof JavaModelException)) {
                            throw new JavaModelException(e2);
                        }
                        throw ((JavaModelException) e2);
                    }
                } catch (Throwable th) {
                    while (i2 < length) {
                        if (this.f18776ILl[i2] == null) {
                            javaModelManagerM15021.m15059lIlii(this.f18778lIiI[i2], this.f18777Ll1, null);
                        }
                        i2++;
                    }
                    throw th;
                }
            }
            while (i2 < length) {
                if (this.f18776ILl[i2] == null) {
                    javaModelManagerM15021.m15059lIlii(this.f18778lIiI[i2], this.f18777Ll1, null);
                }
                i2++;
            }
            done();
        } catch (Throwable th2) {
            done();
            throw th2;
        }
    }

    public final void LL1IL(lIlii lilii) {
        p172ll1lLI.LlLI1.LLL("CPContainer SET  - updating affected project due to setting container\n\tproject: " + lilii.IL1Iii() + "\n\tcontainer path: " + this.f18777Ll1);
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public final void m15130LlLLL() {
        p172ll1lLI.LlLI1.LLL("CPContainer SET  - setting container\n\tcontainer path: " + this.f18777Ll1 + "\n\tprojects: {" + LlIII.llI.m2507LIll(this.f18778lIiI, new IL1Iii()) + "}\n\tvalues: {\n" + LlIII.llI.m2507LIll(this.f18776ILl, new ILil()) + "\n\t}");
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public final void m15131lIII() {
        p172ll1lLI.LlLI1.LLL("CPContainer SET  - setting container\n\tinvocation stack trace:");
        new Exception("<Fake exception>").printStackTrace(System.out);
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public final void m151321(CoreException coreException) {
        p172ll1lLI.LlLI1.m13643iI1iI("CPContainer SET  - FAILED DUE TO EXCEPTION\n\tcontainer path: " + this.f18777Ll1, System.err);
        coreException.printStackTrace();
    }

    public C3746lIII(InterfaceC1101 interfaceC1101, LlLLL[] llLLLArr, lIiI[] liiiArr) {
        JavaModelManager.m15021().m15052ill();
        iI1Lll.Lil.I1I();
        throw null;
    }
}
