package p117ilI1;

import LlILli11.IiL;
import iI1Lll.Lil;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import org.greenrobot.eclipse.core.runtime.CoreException;
import org.greenrobot.eclipse.jdt.core.JavaModelException;
import org.greenrobot.eclipse.jdt.internal.compiler.env.lIiI;
import org.greenrobot.eclipse.jdt.internal.core.C1;
import org.greenrobot.eclipse.jdt.internal.core.JavaModelManager;
import org.greenrobot.eclipse.jdt.internal.core.iIlLiL;
import org.greenrobot.eclipse.jdt.internal.core.lL;
import p165lil.InterfaceC1101;
import p165lil.LlIl;
import p165lil.llI;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public abstract class ILil {
    public static lIiI I1I(IL1Iii iL1Iii, boolean z) throws JavaModelException {
        try {
            return m10669IL(iL1Iii, z, true);
        } catch (FileNotFoundException e) {
            throw new JavaModelException(e, 985);
        }
    }

    public static lIiI Ilil(IL1Iii iL1Iii, llI lli2) {
        return I1I(iL1Iii, true);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static lIiI m10669IL(IL1Iii iL1Iii, boolean z, boolean z2) throws Throwable {
        ZipFile zipFile = null;
        if (iL1Iii == null) {
            return null;
        }
        try {
            if (!iL1Iii.IL1Iii()) {
                Lil.I1I();
                throw null;
            }
            try {
                ZipFile zipFileM15048iiIIi11 = JavaModelManager.m15021().m15048iiIIi11(new LlIl(new String(iL1Iii.f15778IL)), z2);
                try {
                    ZipEntry entry = zipFileM15048iiIIi11.getEntry("module-info.class");
                    if (entry == null) {
                        JavaModelManager.m15021().ILL(zipFileM15048iiIIi11);
                        return null;
                    }
                    try {
                        lIiI liiiM2584LIl = new IiL(LlIII.llI.LlLI1(entry, zipFileM15048iiIIi11), iL1Iii.f30414IL1Iii, z).m2584LIl();
                        JavaModelManager.m15021().ILL(zipFileM15048iiIIi11);
                        return liiiM2584LIl;
                    } catch (IOException e) {
                        throw new JavaModelException(e, 985);
                    }
                } catch (CoreException e2) {
                    e = e2;
                    throw new JavaModelException(e);
                } catch (Throwable th) {
                    th = th;
                    zipFile = zipFileM15048iiIIi11;
                    JavaModelManager.m15021().ILL(zipFile);
                    throw th;
                }
            } catch (CoreException e3) {
                e = e3;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static IL1Iii IL1Iii(lL lLVar) {
        return ILil(lLVar.m10462L(), lLVar);
    }

    public static IL1Iii ILil(C1 c1, lL lLVar) {
        InterfaceC1101 interfaceC1101M2328IiL = LiiIll.ILil.m2328IiL(c1);
        char[] charArray = null;
        if (interfaceC1101M2328IiL == null) {
            return null;
        }
        InterfaceC1101 path = c1.getPath();
        if (c1 instanceof org.greenrobot.eclipse.jdt.internal.core.Lil) {
            String str = String.valueOf(c1.iIilII1()) + '|' + ((org.greenrobot.eclipse.jdt.internal.core.Lil) c1).I1i1LL1("module-info.class");
            if (c1 instanceof iIlLiL) {
                charArray = c1.IL1Iii().toCharArray();
            }
            return new IL1Iii(interfaceC1101M2328IiL.toString().toCharArray(), charArray, path.toString().toCharArray(), str.toCharArray());
        }
        interfaceC1101M2328IiL.mo13224iILLL1("module-info.class");
        path.mo13224iILLL1("module-info.class").toString();
        lLVar.lI11lLL();
        throw null;
    }
}
