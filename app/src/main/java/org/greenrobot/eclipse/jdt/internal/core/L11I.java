package org.greenrobot.eclipse.jdt.internal.core;

import iiiL.C1058;
import java.net.URL;
import java.util.ArrayList;
import org.greenrobot.eclipse.jdt.core.JavaModelException;
import org.greenrobot.eclipse.jdt.core.LIll;
import p135ii1LI1.C3408il;
import p165lil.InterfaceC1101;

/* JADX INFO: renamed from: org.greenrobot.eclipse.jdt.internal.core.L丨1丨1丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class L11I {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public InterfaceC1101 f32708I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public lIlii f32709IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public org.greenrobot.eclipse.jdt.core.Lil[] f32710ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public org.greenrobot.eclipse.jdt.core.Lil[] f18743IL;

    public final void IL1Iii(C1058 c1058, LIll[] lIllArr, int i) {
        for (LIll lIll : lIllArr) {
            c1058.m10503Ll1(lIll, i);
            if ((i & 128) != 0 || (i & 4096) != 0 || (i & 8192) != 0) {
                try {
                    lIll.close();
                } catch (JavaModelException unused) {
                }
            }
        }
    }

    public final int Ilil(InterfaceC1101 interfaceC1101, InterfaceC1101 interfaceC11012) {
        if (interfaceC1101 == null) {
            return interfaceC11012 != null ? 4096 : 0;
        }
        if (interfaceC11012 == null) {
            return 8192;
        }
        return !interfaceC1101.equals(interfaceC11012) ? 12288 : 0;
    }

    public final ArrayList I1I(InterfaceC1101 interfaceC1101) {
        ArrayList arrayList = new ArrayList();
        iI1Lll.Lil.I1I();
        if (interfaceC1101 == null) {
            return arrayList;
        }
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:163:0x0054 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0097  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int m15104IL(iiiL.C1058 r26, boolean r27) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 741
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eclipse.jdt.internal.core.L11I.m15104IL(iiiL.丨丨丨丨, boolean):int");
    }

    public boolean equals(Object obj) {
        if (obj instanceof L11I) {
            return this.f32709IL1Iii.equals(((L11I) obj).f32709IL1Iii);
        }
        return false;
    }

    public int hashCode() {
        return this.f32709IL1Iii.hashCode();
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m15105lLi1LL() {
        boolean z;
        try {
            org.greenrobot.eclipse.jdt.core.Lil[] lilArrLLI = this.f32709IL1Iii.LLI();
            JavaModelManager javaModelManagerM15021 = JavaModelManager.m15021();
            C3408il c3408il = javaModelManagerM15021.f18708;
            if (c3408il == null) {
                return;
            }
            lIiI liii = javaModelManagerM15021.f18709LLlI1;
            int length = lilArrLLI.length;
            org.greenrobot.eclipse.jdt.core.Lil[] lilArr = this.f18743IL;
            int length2 = lilArr == null ? 0 : lilArr.length;
            for (int i = 0; i < length2; i++) {
                if (ILil(lilArrLLI, this.f18743IL[i]) == -1 && this.f18743IL[i].mo14468lLi1LL() != 2) {
                    org.greenrobot.eclipse.jdt.core.Lil lil = this.f18743IL[i];
                    InterfaceC1101 path = lil.getPath();
                    int iMo14468lLi1LL = this.f18743IL[i].mo14468lLi1LL();
                    if (iMo14468lLi1LL != 1) {
                        if (iMo14468lLi1LL == 3) {
                            ClasspathEntry classpathEntry = (ClasspathEntry) lil;
                            c3408il.m11053iI1iI(this.f32709IL1Iii, path, classpathEntry.iIlLiL(), classpathEntry.iIi1());
                        }
                    } else if (liii.f18767L11I.get(path) == null) {
                        c3408il.Ilil(path.toString());
                        c3408il.LLL(path);
                    }
                }
            }
            for (int i2 = 0; i2 < length; i2++) {
                if ((ILil(this.f18743IL, lilArrLLI[i2]) == -1 || lilArrLLI[i2].mo14468lLi1LL() == 1) && lilArrLLI[i2].mo14468lLi1LL() != 2) {
                    int iMo14468lLi1LL2 = lilArrLLI[i2].mo14468lLi1LL();
                    URL urlM149851 = ((ClasspathEntry) lilArrLLI[i2]).m149851();
                    if (iMo14468lLi1LL2 == 1) {
                        InterfaceC1101 path2 = lilArrLLI[i2].getPath();
                        int i3 = 0;
                        while (true) {
                            if (i3 >= length2) {
                                break;
                            }
                            org.greenrobot.eclipse.jdt.core.Lil lil2 = this.f18743IL[i3];
                            if (lil2.getPath().equals(path2)) {
                                URL urlM1498512 = ((ClasspathEntry) lil2).m149851();
                                if (urlM1498512 == null && urlM149851 == null) {
                                    z = false;
                                } else if (urlM1498512 != null && urlM149851 != null) {
                                    z = !urlM149851.equals(urlM1498512);
                                } else if (urlM1498512 != null) {
                                    c3408il.LLL(path2);
                                }
                            } else {
                                i3++;
                            }
                        }
                        z = true;
                        if (z) {
                            this.f32709IL1Iii.L1iI1();
                            c3408il.llI(path2, null, urlM149851);
                        }
                    } else if (iMo14468lLi1LL2 == 3) {
                        org.greenrobot.eclipse.jdt.core.Lil lil3 = lilArrLLI[i2];
                        InterfaceC1101 path3 = lil3.getPath();
                        ClasspathEntry classpathEntry2 = (ClasspathEntry) lil3;
                        c3408il.m11050L1l(this.f32709IL1Iii, path3, classpathEntry2.iIlLiL(), classpathEntry2.iIi1());
                    }
                }
            }
        } catch (JavaModelException unused) {
        }
    }

    public String toString() {
        return "ClasspathChange: " + this.f32709IL1Iii.IL1Iii();
    }

    public L11I(lIlii lilii, org.greenrobot.eclipse.jdt.core.Lil[] lilArr, InterfaceC1101 interfaceC1101, org.greenrobot.eclipse.jdt.core.Lil[] lilArr2) {
        this.f32709IL1Iii = lilii;
        this.f32710ILil = lilArr;
        this.f32708I1I = interfaceC1101;
        this.f18743IL = lilArr2;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00d5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int ILil(org.greenrobot.eclipse.jdt.core.Lil[] r12, org.greenrobot.eclipse.jdt.core.Lil r13) {
        /*
            Method dump skipped, instruction units count: 234
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eclipse.jdt.internal.core.L11I.ILil(org.greenrobot.eclipse.jdt.core.Lil[], org.greenrobot.eclipse.jdt.core.Lil):int");
    }
}
