package org.greenrobot.eclipse.jdt.internal.core.nd.java.model;

import LiiIll.C1278ill;
import LiiIll.ILil;
import LlIII.InterfaceC0066;
import LlIII.llI;
import LlILli11.IiL;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import org.apache.commons.io.IOUtils;
import org.greenrobot.eclipse.core.runtime.CoreException;
import org.greenrobot.eclipse.jdt.core.JavaModelException;
import org.greenrobot.eclipse.jdt.core.L1l;
import org.greenrobot.eclipse.jdt.internal.core.C1;
import org.greenrobot.eclipse.jdt.internal.core.JavaModelManager;
import org.greenrobot.eclipse.jdt.internal.core.Lil;
import org.greenrobot.eclipse.jdt.internal.core.l;
import org.greenrobot.eclipse.jdt.internal.core.nd.db.IndexException;
import p117ilI1.I1I;
import p156lL1Ll.IL;
import p165lil.InterfaceC1101;
import p165lil.LlIl;
import p172ll1lLI.LlLI1;
import p220L1LLL.IL1Iii;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public abstract class BinaryTypeFactory {

    public static final class NotInIndexException extends Exception {
        private static final long serialVersionUID = 2859848007651528256L;
    }

    public static IiL I1I(I1I i1i, boolean z) throws JavaModelException {
        try {
            return m15194IL(i1i, z, true);
        } catch (FileNotFoundException e) {
            throw new JavaModelException(e, 985);
        }
    }

    public static I1I IL1Iii(L1l l1l) {
        return ILil((l) l1l.getParent(), (org.greenrobot.eclipse.jdt.internal.core.IiL) l1l);
    }

    public static I1I ILil(l lVar, org.greenrobot.eclipse.jdt.internal.core.IiL iiL) {
        C1 c1 = (C1) lVar.getParent();
        InterfaceC1101 interfaceC1101M2328IiL = ILil.m2328IiL(c1);
        if (interfaceC1101M2328IiL == null) {
            return null;
        }
        String strIlil = LlLI1.Ilil(lVar.f32770iIilII1, iiL.IL1Iii(), IOUtils.DIR_SEPARATOR_UNIX);
        String strIlil2 = LlLI1.Ilil(lVar.f32770iIilII1, iiL.LIlIlIL(), IOUtils.DIR_SEPARATOR_UNIX);
        String strI1i1LL1 = c1.I1i1LL1(strIlil);
        if (strI1i1LL1 != strIlil) {
            strIlil2 = String.valueOf(strI1i1LL1.substring(0, strI1i1LL1.indexOf(strI1i1LL1))) + strIlil2;
            strIlil = strI1i1LL1;
        }
        char[] cArrILil = IL1Iii.ILil(new char[]{'L'}, strIlil2.toCharArray(), new char[]{';'});
        InterfaceC1101 path = c1.getPath();
        if (c1 instanceof Lil) {
            return new I1I(interfaceC1101M2328IiL.toString().toCharArray(), cArrILil, path.toString().toCharArray(), (String.valueOf(c1.iIilII1()) + '|' + strIlil).toCharArray());
        }
        interfaceC1101M2328IiL.mo13224iILLL1(strIlil);
        path.mo13224iILLL1(strIlil).toString();
        iiL.lI11lLL();
        throw null;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static IiL m15194IL(I1I i1i, boolean z, boolean z2) throws Throwable {
        ZipFile zipFile = null;
        if (i1i == null) {
            return null;
        }
        if (!i1i.IL1Iii()) {
            iI1Lll.Lil.I1I();
            throw null;
        }
        if (p046LIIi.ILil.m1976("jrt-fs.jar".toCharArray(), i1i.f30410I1I, false) == -1) {
            try {
                try {
                    ZipFile zipFileM15048iiIIi11 = JavaModelManager.m15021().m15048iiIIi11(new LlIl(new String(i1i.f15777IL)), z2);
                    try {
                        ZipEntry entry = zipFileM15048iiIIi11.getEntry(new String(IL1Iii.IL1Iii(LiiIll.I1I.IL1Iii(i1i.f30412ILil), InterfaceC0066.f23174IL1Iii)));
                        if (entry != null) {
                            try {
                                IiL iiL = new IiL(llI.LlLI1(entry, zipFileM15048iiIIi11), i1i.f30411IL1Iii, z);
                                JavaModelManager.m15021().ILL(zipFileM15048iiIIi11);
                                return iiL;
                            } catch (IOException e) {
                                throw new JavaModelException(e, 985);
                            }
                        }
                        JavaModelManager.m15021().ILL(zipFileM15048iiIIi11);
                    } catch (CoreException e2) {
                        e = e2;
                        zipFile = zipFileM15048iiIIi11;
                        throw new JavaModelException(e);
                    } catch (Throwable th) {
                        th = th;
                        zipFile = zipFileM15048iiIIi11;
                        JavaModelManager.m15021().ILL(zipFile);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (CoreException e3) {
                e = e3;
            }
        }
        return null;
    }

    public static org.greenrobot.eclipse.jdt.internal.compiler.env.Lil Ilil(ILil iLil, I1I i1i, p165lil.llI lli2) throws NotInIndexException {
        char[] cArr = i1i.f30412ILil;
        p156lL1Ll.IiL iiLM2332L11I = iLil.m2332L11I();
        if (i1i.f30410I1I != null) {
            Throwable th = null;
            try {
                IL ilIL1Iii = iiLM2332L11I.IL1Iii();
                try {
                    try {
                        C1278ill.IL1Iii(iiLM2332L11I, i1i.f30410I1I, cArr).get();
                        if (!iLil.m2331Ll1(iLil.m2333il(i1i.f30410I1I))) {
                            throw new NotInIndexException();
                        }
                        if (ilIL1Iii != null) {
                            ilIL1Iii.close();
                        }
                        return null;
                    } catch (CoreException e) {
                        throw new JavaModelException(e);
                    }
                } finally {
                }
            } catch (Throwable th2) {
                if (0 == 0) {
                    throw th2;
                }
                if (null != th2) {
                    try {
                        th.addSuppressed(th2);
                    } catch (IndexException e2) {
                        p117ilI1.IiL.ILil("Index corruption detected. Rebuilding index.", e2);
                        p162lii.I1I.IL1Iii().ILil();
                    }
                }
                throw null;
            }
        }
        throw new NotInIndexException();
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static org.greenrobot.eclipse.jdt.internal.compiler.env.Lil m15195lLi1LL(I1I i1i, p165lil.llI lli2) {
        if (ILil.ILL()) {
            try {
                return Ilil(ILil.m2330lLi1LL(), i1i, lli2);
            } catch (NotInIndexException unused) {
            }
        }
        return I1I(i1i, true);
    }
}
