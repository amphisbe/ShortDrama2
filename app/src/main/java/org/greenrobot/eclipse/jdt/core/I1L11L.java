package org.greenrobot.eclipse.jdt.core;

import com.smartdigimkt.f3.b;
import iI1Lll.IiL;
import iI1Lll.L11I;
import java.util.Arrays;
import java.util.Collections;
import java.util.Hashtable;
import java.util.List;
import org.greenrobot.eclipse.core.runtime.CoreException;
import org.greenrobot.eclipse.jdt.internal.core.ClasspathEntry;
import org.greenrobot.eclipse.jdt.internal.core.JavaModelManager;
import org.greenrobot.eclipse.jdt.internal.core.lIlii;
import p165lil.InterfaceC1101;
import p165lil.iI1iI;

/* JADX INFO: renamed from: org.greenrobot.eclipse.jdt.core.I1L丨11L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class I1L11L extends iI1iI {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final L11I[] f32186IL1Iii = new L11I[0];

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static List f32187ILil = Collections.unmodifiableList(Arrays.asList("cldc1.1", "1.1", "1.2", "1.3", "1.4", "1.5", "1.6", "1.7", "1.8", b.j, "10", "11", "12", "13"));

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static iI1iI m14424Ll1() {
        return null;
    }

    public static List I1I() {
        return f32187ILil;
    }

    public static LlLLL ILil(IiL iiL) {
        if (iiL == null) {
            return null;
        }
        return JavaModelManager.m15021().m15052ill().i1iL1(iiL);
    }

    public static Lil LlLI1(InterfaceC1101 interfaceC1101, InterfaceC1101 interfaceC11012, InterfaceC1101 interfaceC11013, IL[] ilArr, Ll1[] ll1Arr, boolean z) {
        InterfaceC1101 interfaceC1101M15133IlLLl = interfaceC1101;
        InterfaceC1101 interfaceC11014 = interfaceC11012;
        IL[] ilArr2 = ilArr;
        if (interfaceC1101M15133IlLLl == null) {
            throw new ClasspathEntry.AssertionFailedException("Library path cannot be null");
        }
        if (ilArr2 == null || ilArr2.length == 0) {
            ilArr2 = ClasspathEntry.f32614llliI;
        }
        IL[] ilArr3 = ilArr2;
        Ll1[] ll1Arr2 = (ll1Arr == null || ll1Arr.length == 0) ? ClasspathEntry.f32610I11L : ll1Arr;
        boolean zM14965L111 = ClasspathEntry.m14965L111(interfaceC1101M15133IlLLl);
        if (!zM14965L111 && !interfaceC1101M15133IlLLl.ILL()) {
            throw new ClasspathEntry.AssertionFailedException("Path for IClasspathEntry must be absolute: " + interfaceC1101M15133IlLLl);
        }
        if (interfaceC11014 != null) {
            if (interfaceC11014.isEmpty()) {
                interfaceC11014 = null;
            } else if (!interfaceC11014.ILL()) {
                throw new ClasspathEntry.AssertionFailedException("Source attachment path '" + interfaceC11014 + "' for IClasspathEntry must be absolute");
            }
        }
        InterfaceC1101 interfaceC11015 = interfaceC11014;
        if (!zM14965L111) {
            interfaceC1101M15133IlLLl = lIlii.m15133IlLLl(interfaceC1101M15133IlLLl);
        }
        return new ClasspathEntry(2, 1, interfaceC1101M15133IlLLl, ClasspathEntry.f32611I11li1, ClasspathEntry.f18615lL, interfaceC11015, interfaceC11013, null, z, ilArr3, false, ll1Arr2);
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public static void m14428llL1ii(String str) {
        p172ll1lLI.LlLI1.LLL("CPVariable INIT - no initializer found\n\tvariable: " + str);
    }

    public static IL1Iii IL1Iii(String str) {
        m14424Ll1();
        return null;
    }

    public static Hashtable ILL() {
        return JavaModelManager.m15021().m15043iI1iI();
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static InterfaceC1101 m14421ILl(InterfaceC1101 interfaceC1101) {
        return JavaModelManager.m15021().m15050ili11(interfaceC1101, false);
    }

    public static IL1Iii Ilil(String str) {
        Hashtable hashtable = JavaModelManager.m15021().f32667Lil;
        IL1Iii IL1Iii2 = (IL1Iii) hashtable.get(str);
        if (IL1Iii2 == null) {
            IL1Iii2 = IL1Iii(str);
            if (IL1Iii2 == null) {
                return null;
            }
            hashtable.put(str, IL1Iii2);
        }
        return IL1Iii2;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static lIiI m14422IL(InterfaceC1101 interfaceC1101, LlLLL llLLL) {
        JavaModelManager javaModelManagerM15021 = JavaModelManager.m15021();
        lIiI liiiM15042LlLLL = javaModelManagerM15021.m15042LlLLL(interfaceC1101, llLLL);
        if (liiiM15042LlLLL == JavaModelManager.f18679li11) {
            return javaModelManagerM15021.iIilII1(interfaceC1101, llLLL);
        }
        return liiiM15042LlLLL;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static ILil m14423IiL(String str) {
        m14424Ll1();
        return null;
    }

    public static IL Lil(InterfaceC1101 interfaceC1101, int i) {
        return JavaModelManager.m15021().llliI(interfaceC1101, i);
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static String m14425L11I() {
        try {
            iI1Lll.Lil.I1I();
            throw null;
        } catch (IllegalStateException unused) {
            return System.getProperty("file.encoding");
        } catch (CoreException unused2) {
            return iI1Lll.Lil.IL1Iii();
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static String m14426iILLL1(String str) {
        JavaModelManager javaModelManagerM15021 = JavaModelManager.m15021();
        String str2 = (String) javaModelManagerM15021.f18684IL.get(str);
        if (str2 != null) {
            return str2;
        }
        InterfaceC1101 interfaceC1101M15051iliiL = javaModelManagerM15021.m15051iliiL(str);
        if (interfaceC1101M15051iliiL != null && interfaceC1101M15051iliiL != JavaModelManager.f18672ILLIi) {
            return null;
        }
        m14424Ll1();
        return null;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static Lil m14427lIiI(Lil lil) {
        return JavaModelManager.m15021().m15068IillIi(lil, false);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static InterfaceC1101 m14429lLi1LL(String str) {
        JavaModelManager javaModelManagerM15021 = JavaModelManager.m15021();
        InterfaceC1101 interfaceC1101M15051iliiL = javaModelManagerM15021.m15051iliiL(str);
        if (interfaceC1101M15051iliiL == JavaModelManager.f18672ILLIi) {
            return javaModelManagerM15021.i1(str);
        }
        if (interfaceC1101M15051iliiL != null) {
            if (interfaceC1101M15051iliiL == JavaModelManager.f18671I1L11L) {
                return null;
            }
            return interfaceC1101M15051iliiL;
        }
        m14423IiL(str);
        if (!JavaModelManager.f32649I1 && !JavaModelManager.f18680i11i) {
            return interfaceC1101M15051iliiL;
        }
        m14428llL1ii(str);
        return interfaceC1101M15051iliiL;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static String m14430il(String str) {
        return JavaModelManager.m15021().m15024IIiI(str);
    }
}
