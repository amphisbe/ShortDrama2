package org.greenrobot.eclipse.jdt.internal.core;

import LlIII.InterfaceC0066;
import LlIII.lIiI;
import iI1Lll.L11I;
import iiiL.C3376Lil;
import iiiL.iI1iI;
import iiiL.iIl1il;
import java.io.File;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import org.greenrobot.eclipse.core.runtime.OperationCanceledException;
import org.greenrobot.eclipse.jdt.core.IiL;
import org.greenrobot.eclipse.jdt.core.JavaModelException;
import org.greenrobot.eclipse.jdt.core.LlLLL;
import org.greenrobot.eclipse.jdt.internal.compiler.classfmt.ClassFormatException;
import p165lil.InterfaceC1101;
import p165lil.L1l;
import p165lil.LlIl;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class IL1Iii extends iIl1il implements org.greenrobot.eclipse.jdt.core.ILL, InterfaceC0066 {

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public String f32632iIilII1;

    @Override // iiiL.iIl1il
    /* JADX INFO: renamed from: i丨1lL1l */
    public boolean mo10458i1lL1l() {
        return true;
    }

    @Override // org.greenrobot.eclipse.jdt.core.I11L
    /* JADX INFO: renamed from: 丨1丨iIl */
    public int mo103301iIl() {
        return 6;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.LlLI1
    /* JADX INFO: renamed from: 丨ll丨I11I */
    public boolean mo10357llI11I() {
        return true;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.LlLI1, org.greenrobot.eclipse.jdt.core.I11L, org.greenrobot.eclipse.jdt.core.iILLl
    public String IL1Iii() {
        return String.valueOf(this.f32632iIilII1) + ".class";
    }

    @Override // iiiL.iIl1il
    /* JADX INFO: renamed from: Lil丨I丨 */
    public L11I mo10398LilI(C1 c1) {
        ((iIl1il) this.f18739ill).mo10398LilI(c1);
        new LlIl(IL1Iii());
        throw null;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.LlLI1
    public boolean equals(Object obj) {
        if (!(obj instanceof IL1Iii)) {
            return false;
        }
        IL1Iii iL1Iii = (IL1Iii) obj;
        return this.f32632iIilII1.equals(iL1Iii.f32632iIilII1) && this.f18739ill.equals(iL1Iii.f18739ill);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.LlLI1
    public int hashCode() {
        return p172ll1lLI.LlLI1.IL1Iii(this.f32632iIilII1.hashCode(), this.f18739ill.hashCode());
    }

    @Override // iiiL.iIl1il, org.greenrobot.eclipse.jdt.internal.core.LlLI1
    /* JADX INFO: renamed from: 丨ILI */
    public Object mo10355ILI() {
        return new C3376Lil();
    }

    public IL1Iii(l lVar, String str) {
        super(lVar);
        this.f32632iIilII1 = str;
    }

    public final L1l IlILI() {
        C1 c1M10462L = m10462L();
        try {
            if (c1M10462L.getKind() != 2) {
                return new iI1iI(967, c1M10462L);
            }
            LlLLL llLLLMo14419i11LL = mo14419i11LL();
            return org.greenrobot.eclipse.jdt.core.iI1iI.ILil(IL1Iii(), llLLLMo14419i11LL.mo14477LlIl("org.greenrobot.eclipse.jdt.core.compiler.source", true), llLLLMo14419i11LL.mo14477LlIl("org.greenrobot.eclipse.jdt.core.compiler.compliance", true));
        } catch (JavaModelException e) {
            return e.getJavaModelStatus();
        }
    }

    @Override // iiiL.iIl1il
    public L1l IliI(L11I l11i) {
        L1l l1lIlILI = IlILI();
        if (!l1lIlILI.I1I()) {
            return l1lIlILI;
        }
        if (l11i != null && !l11i.m10088lLi1LL()) {
            return m15091I11IIi();
        }
        return iI1iI.f15617ILl;
    }

    @Override // iiiL.iIl1il, org.greenrobot.eclipse.jdt.core.l1IIi1
    public IiL getBuffer() throws JavaModelException {
        L1l l1lIlILI = IlILI();
        if (l1lIlILI.I1I()) {
            return super.getBuffer();
        }
        int code = l1lIlILI.getCode();
        if (code != 967 && code != 1006) {
            throw new JavaModelException(l1lIlILI);
        }
        return null;
    }

    @Override // org.greenrobot.eclipse.jdt.core.I11L
    public InterfaceC1101 getPath() {
        C1 c1M10462L = m10462L();
        if (c1M10462L.mo14462iILilI()) {
            return c1M10462L.getPath();
        }
        return getParent().getPath().mo13224iILLL1(IL1Iii());
    }

    @Override // org.greenrobot.eclipse.jdt.core.LlIl
    public String getSource() throws JavaModelException {
        IiL buffer = getBuffer();
        if (buffer == null) {
            return null;
        }
        return buffer.Lil();
    }

    public byte[] l11(Lil lil, String str) {
        String strMo13234LLlI1 = lil.getPath().mo13234LLlI1();
        byte[] bArrILil = null;
        if (LlIII.llI.I11li1(strMo13234LLlI1)) {
            try {
                bArrILil = lIiI.ILil(new File(strMo13234LLlI1), str, lil.IL1Iii());
            } catch (ClassFormatException e) {
                e.printStackTrace();
            }
        } else {
            ZipFile zipFileM15090I = lil.m15090I();
            try {
                ZipEntry entry = zipFileM15090I.getEntry(str);
                if (entry != null) {
                    bArrILil = LlIII.llI.LlLI1(entry, zipFileM15090I);
                }
            } finally {
                JavaModelManager.m15021().ILL(zipFileM15090I);
            }
        }
        if (bArrILil == null && Thread.interrupted()) {
            throw new OperationCanceledException();
        }
        return bArrILil;
    }
}
