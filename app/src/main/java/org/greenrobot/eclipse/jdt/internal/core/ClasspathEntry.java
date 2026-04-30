package org.greenrobot.eclipse.jdt.internal.core;

import iI1Lll.IiL;
import iiiL.iI1iI;
import iiiL.llL1ii;
import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.zip.CRC32;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.greenrobot.eclipse.core.runtime.CoreException;
import org.greenrobot.eclipse.jdt.core.AbstractC3728ILl;
import org.greenrobot.eclipse.jdt.core.C1;
import org.greenrobot.eclipse.jdt.core.I1L11L;
import org.greenrobot.eclipse.jdt.core.IL;
import org.greenrobot.eclipse.jdt.core.JavaModelException;
import org.greenrobot.eclipse.jdt.core.Ll1;
import org.greenrobot.eclipse.jdt.core.LlLLL;
import org.greenrobot.eclipse.jdt.core.lIiI;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import p165lil.InterfaceC1101;
import p165lil.LlIl;
import p172ll1lLI.L11I;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class ClasspathEntry implements org.greenrobot.eclipse.jdt.core.Lil {

    /* JADX INFO: renamed from: I11L, reason: collision with root package name */
    public static final Ll1[] f32610I11L = null;

    /* JADX INFO: renamed from: I11li1, reason: collision with root package name */
    public static final InterfaceC1101[] f32611I11li1 = null;

    /* JADX INFO: renamed from: llliI, reason: collision with root package name */
    public static final IL[] f32614llliI = null;

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public static final InterfaceC1101[] f18615lL = null;

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public InterfaceC1101 f32615I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public int f32616IL1Iii;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public InterfaceC1101 f32617ILL;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public int f32618ILil;

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public InterfaceC1101 f18616ILl;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public char[][] f32619Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public InterfaceC1101[] f18617IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public boolean f18618IiL;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public boolean f32620Lil;

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public Ll1[] f32621LlLI1;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public InterfaceC1101 f18619Ll1;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public String f18620L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public char[][] f18621iILLL1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public org.greenrobot.eclipse.jdt.core.Lil f18622lIiI;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public InterfaceC1101[] f18623lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public org.greenrobot.eclipse.jdt.internal.compiler.env.I1I f18624il;

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public static String f18614llL1ii = System.getProperty("jdt.core.sharedIndexLocation");

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public static final char[][] f18613lIlii = {"Non-initialized yet".toCharArray()};

    /* JADX INFO: renamed from: iIi1, reason: collision with root package name */
    public static final ClasspathEntry[] f32612iIi1 = new ClasspathEntry[0];

    /* JADX INFO: renamed from: iIlLiL, reason: collision with root package name */
    public static final InterfaceC1101[] f32613iIlLiL = new InterfaceC1101[0];

    public ClasspathEntry(int i, int i2, InterfaceC1101 interfaceC1101, InterfaceC1101[] interfaceC1101Arr, InterfaceC1101[] interfaceC1101Arr2, InterfaceC1101 interfaceC11012, InterfaceC1101 interfaceC11013, InterfaceC1101 interfaceC11014, boolean z, IL[] ilArr, boolean z2, Ll1[] ll1Arr) {
        this(i, i2, interfaceC1101, interfaceC1101Arr, interfaceC1101Arr2, interfaceC11012, interfaceC11013, interfaceC11014, null, z, ilArr, z2, ll1Arr);
    }

    public static NodeList I11L(String str, NodeList nodeList, boolean[] zArr) {
        int length = zArr.length;
        for (int i = 0; i < length; i++) {
            Node nodeItem = nodeList.item(i);
            if (str.equals(nodeItem.getNodeName())) {
                zArr[i] = true;
                return nodeItem.getChildNodes();
            }
        }
        return null;
    }

    public static IL[] Lil(NodeList nodeList) {
        int length;
        Element element;
        String attribute;
        if (nodeList == null || (length = nodeList.getLength()) == 0) {
            return null;
        }
        IL[] ilArr = new IL[length];
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            Node nodeItem = nodeList.item(i2);
            int i3 = 1;
            if (nodeItem.getNodeType() == 1 && (attribute = (element = (Element) nodeItem).getAttribute("pattern")) != null) {
                String attribute2 = element.getAttribute("kind");
                if ("accessible".equals(attribute2)) {
                    i3 = 0;
                } else if (!"nonaccessible".equals(attribute2)) {
                    if ("discouraged".equals(attribute2)) {
                        i3 = 2;
                    }
                }
                boolean zEquals = "true".equals(element.getAttribute("ignoreifbetter"));
                int i4 = i + 1;
                LlIl llIl2 = new LlIl(attribute);
                if (zEquals) {
                    i3 |= 256;
                }
                ilArr[i] = I1L11L.Lil(llIl2, i3);
                i = i4;
            }
        }
        if (i == length) {
            return ilArr;
        }
        IL[] ilArr2 = new IL[i];
        System.arraycopy(ilArr, 0, ilArr2, 0, i);
        return ilArr2;
    }

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public static InterfaceC1101 m14967L1l(InterfaceC1101 interfaceC1101, InterfaceC1101 interfaceC11012) {
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0072  */
    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.List m14973lL(p165lil.InterfaceC1101 r5) throws java.lang.Throwable {
        /*
            r0 = 1
            java.lang.Object r1 = iiiL.LlIl.m10397IlLLl(r5, r0)
            boolean r1 = r1 instanceof java.io.File
            r2 = 0
            if (r1 != 0) goto Lb
            return r2
        Lb:
            char[] r1 = m14968LlLLL(r5)     // Catch: java.io.IOException -> L6b org.greenrobot.eclipse.core.runtime.CoreException -> L6d
            if (r1 != 0) goto L12
            return r2
        L12:
            LlIII.丨lL r3 = new LlIII.丨lL     // Catch: java.io.IOException -> L6b org.greenrobot.eclipse.core.runtime.CoreException -> L6d
            r3.<init>()     // Catch: java.io.IOException -> L6b org.greenrobot.eclipse.core.runtime.CoreException -> L6d
            boolean r1 = r3.ILil(r1)     // Catch: java.io.IOException -> L6b org.greenrobot.eclipse.core.runtime.CoreException -> L6d
            java.util.List r4 = r3.I1I()     // Catch: java.io.IOException -> L6b org.greenrobot.eclipse.core.runtime.CoreException -> L6d
            if (r1 == 0) goto L51
            int r1 = r3.m2528IL()     // Catch: java.io.IOException -> L4a org.greenrobot.eclipse.core.runtime.CoreException -> L4d
            if (r1 != r0) goto L2a
            if (r4 != 0) goto L2a
            goto L51
        L2a:
            int r1 = r3.m2528IL()     // Catch: java.io.IOException -> L4a org.greenrobot.eclipse.core.runtime.CoreException -> L4d
            if (r1 <= r0) goto L50
            boolean r0 = org.greenrobot.eclipse.jdt.internal.core.JavaModelManager.f18680i11i     // Catch: java.io.IOException -> L4a org.greenrobot.eclipse.core.runtime.CoreException -> L4d
            if (r0 == 0) goto L4f
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.io.IOException -> L4a org.greenrobot.eclipse.core.runtime.CoreException -> L4d
            java.lang.String r1 = "Multiple Class-Path headers in manifest of jar file: "
            r0.<init>(r1)     // Catch: java.io.IOException -> L4a org.greenrobot.eclipse.core.runtime.CoreException -> L4d
            java.lang.String r1 = r5.mo13234LLlI1()     // Catch: java.io.IOException -> L4a org.greenrobot.eclipse.core.runtime.CoreException -> L4d
            r0.append(r1)     // Catch: java.io.IOException -> L4a org.greenrobot.eclipse.core.runtime.CoreException -> L4d
            java.lang.String r0 = r0.toString()     // Catch: java.io.IOException -> L4a org.greenrobot.eclipse.core.runtime.CoreException -> L4d
            p172ll1lLI.LlLI1.LLL(r0)     // Catch: java.io.IOException -> L4a org.greenrobot.eclipse.core.runtime.CoreException -> L4d
            goto L4f
        L4a:
            r0 = move-exception
        L4b:
            r2 = r4
            goto L6e
        L4d:
            r0 = move-exception
            goto L4b
        L4f:
            return r2
        L50:
            return r4
        L51:
            boolean r0 = org.greenrobot.eclipse.jdt.internal.core.JavaModelManager.f18680i11i     // Catch: java.io.IOException -> L4a org.greenrobot.eclipse.core.runtime.CoreException -> L4d
            if (r0 == 0) goto L6a
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.io.IOException -> L4a org.greenrobot.eclipse.core.runtime.CoreException -> L4d
            java.lang.String r1 = "Invalid Class-Path header in manifest of jar file: "
            r0.<init>(r1)     // Catch: java.io.IOException -> L4a org.greenrobot.eclipse.core.runtime.CoreException -> L4d
            java.lang.String r1 = r5.mo13234LLlI1()     // Catch: java.io.IOException -> L4a org.greenrobot.eclipse.core.runtime.CoreException -> L4d
            r0.append(r1)     // Catch: java.io.IOException -> L4a org.greenrobot.eclipse.core.runtime.CoreException -> L4d
            java.lang.String r0 = r0.toString()     // Catch: java.io.IOException -> L4a org.greenrobot.eclipse.core.runtime.CoreException -> L4d
            p172ll1lLI.LlLI1.LLL(r0)     // Catch: java.io.IOException -> L4a org.greenrobot.eclipse.core.runtime.CoreException -> L4d
        L6a:
            return r2
        L6b:
            r0 = move-exception
            goto L6e
        L6d:
            r0 = move-exception
        L6e:
            boolean r1 = org.greenrobot.eclipse.jdt.internal.core.JavaModelManager.f18680i11i
            if (r1 == 0) goto L8a
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "Could not read Class-Path header in manifest of jar file: "
            r1.<init>(r3)
            java.lang.String r5 = r5.mo13234LLlI1()
            r1.append(r5)
            java.lang.String r5 = r1.toString()
            p172ll1lLI.LlLI1.LLL(r5)
            r0.printStackTrace()
        L8a:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eclipse.jdt.internal.core.ClasspathEntry.m14973lL(li丨l.丨丨):java.util.List");
    }

    @Override // org.greenrobot.eclipse.jdt.core.Lil
    /* JADX INFO: renamed from: I丨L */
    public /* synthetic */ boolean mo14464IL() {
        return AbstractC3728ILl.IL1Iii(this);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ClasspathEntry)) {
            return false;
        }
        ClasspathEntry classpathEntry = (ClasspathEntry) obj;
        if (this.f32618ILil != classpathEntry.IL1Iii() || this.f32616IL1Iii != classpathEntry.mo14468lLi1LL() || this.f32620Lil != classpathEntry.mo14469il() || !this.f32615I1I.equals(classpathEntry.getPath())) {
            return false;
        }
        InterfaceC1101 interfaceC1101Mo14466L11I = classpathEntry.mo14466L11I();
        InterfaceC1101 interfaceC1101 = this.f32617ILL;
        if (interfaceC1101 == null) {
            if (interfaceC1101Mo14466L11I != null) {
                return false;
            }
        } else if (!interfaceC1101.equals(interfaceC1101Mo14466L11I)) {
            return false;
        }
        InterfaceC1101 interfaceC1101Mo14467iILLL1 = classpathEntry.mo14467iILLL1();
        InterfaceC1101 interfaceC11012 = this.f18619Ll1;
        if (interfaceC11012 == null) {
            if (interfaceC1101Mo14467iILLL1 != null) {
                return false;
            }
        } else if (!interfaceC11012.equals(interfaceC1101Mo14467iILLL1)) {
            return false;
        }
        if (!m14970lIlii(this.f18617IL, classpathEntry.ILL()) || !m14970lIlii(this.f18623lLi1LL, classpathEntry.ILil())) {
            return false;
        }
        org.greenrobot.eclipse.jdt.internal.compiler.env.I1I i1iI11li1 = classpathEntry.I11li1();
        if (I11li1() != null) {
            if (!I11li1().equals(i1iI11li1)) {
                return false;
            }
        } else if (i1iI11li1 != null) {
            return false;
        }
        if (this.f18618IiL != classpathEntry.m14983lIiI()) {
            return false;
        }
        InterfaceC1101 interfaceC1101Ilil = classpathEntry.Ilil();
        InterfaceC1101 interfaceC11013 = this.f18616ILl;
        if (interfaceC11013 == null) {
            if (interfaceC1101Ilil != null) {
                return false;
            }
        } else if (!interfaceC11013.equals(interfaceC1101Ilil)) {
            return false;
        }
        return m14971llL1ii(this.f32621LlLI1, classpathEntry.mo14465IiL());
    }

    public static class AssertionFailedException extends RuntimeException {
        private static final long serialVersionUID = -171699380721189572L;

        public AssertionFailedException(String str) {
            super(str);
        }
    }

    static {
        iI1Lll.Lil.I1I();
        throw null;
    }

    public ClasspathEntry(int i, int i2, InterfaceC1101 interfaceC1101, InterfaceC1101[] interfaceC1101Arr, InterfaceC1101[] interfaceC1101Arr2, InterfaceC1101 interfaceC11012, InterfaceC1101 interfaceC11013, InterfaceC1101 interfaceC11014, org.greenrobot.eclipse.jdt.core.Lil lil, boolean z, IL[] ilArr, boolean z2, Ll1[] ll1Arr) {
        int length;
        String strL1iI1;
        this.f32618ILil = i;
        this.f32616IL1Iii = i2;
        this.f32615I1I = interfaceC1101;
        this.f18617IL = interfaceC1101Arr;
        this.f18623lLi1LL = interfaceC1101Arr2;
        this.f18622lIiI = lil;
        if (ilArr != null && (length = ilArr.length) > 0) {
            org.greenrobot.eclipse.jdt.internal.compiler.env.ILil[] iLilArr = new org.greenrobot.eclipse.jdt.internal.compiler.env.ILil[length];
            System.arraycopy(ilArr, 0, iLilArr, 0, length);
            JavaModelManager javaModelManagerM15021 = JavaModelManager.m15021();
            int i3 = this.f32616IL1Iii;
            byte b = 2;
            if (i3 == 2 || i3 == 3) {
                strL1iI1 = javaModelManagerM15021.L1iI1(getPath().mo13227lIII(0));
                b = 1;
            } else {
                iiiL.LlIl.l1L(interfaceC1101);
                strL1iI1 = javaModelManagerM15021.L1iI1(interfaceC1101.mo13234LLlI1());
            }
            this.f18624il = new org.greenrobot.eclipse.jdt.internal.compiler.env.I1I(iLilArr, b, strL1iI1);
        }
        this.f18618IiL = z2;
        this.f32621LlLI1 = ll1Arr.length <= 0 ? f32610I11L : ll1Arr;
        if (interfaceC1101Arr != f32611I11li1 && interfaceC1101Arr.length > 0) {
            this.f32619Ilil = f18613lIlii;
        }
        if (interfaceC1101Arr2.length > 0) {
            this.f18621iILLL1 = f18613lIlii;
        }
        this.f32617ILL = interfaceC11012;
        this.f18619Ll1 = interfaceC11013;
        this.f18616ILl = interfaceC11014;
        this.f32620Lil = z;
    }

    /* JADX INFO: renamed from: I丨Ii, reason: contains not printable characters */
    public static InterfaceC1101[] m14963IIi(InterfaceC1101 interfaceC1101) throws Throwable {
        ArrayList arrayList = new ArrayList();
        m14972iILLl(interfaceC1101, new HashSet(), arrayList);
        return arrayList.size() == 0 ? f32613iIlLiL : (InterfaceC1101[]) arrayList.toArray(new InterfaceC1101[arrayList.size()]);
    }

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public static C1 m14964L11(LlLLL llLLL, org.greenrobot.eclipse.jdt.core.Lil lil, lIiI liii, boolean z, boolean z2) {
        String strM14426iILLL1;
        String strM14969lIII;
        InterfaceC1101 path = lil.getPath();
        String strIL1Iii = llLLL.IL1Iii();
        String string = strIL1Iii.equals(path.mo13227lIII(0)) ? path.mo13232i11i(1).l1Lll().toString() : path.toString();
        int iMo14468lLi1LL = lil.mo14468lLi1LL();
        C1 c1M14977IIiI = null;
        if (iMo14468lLi1LL == 1) {
            llLLL.L1iI1();
            throw null;
        }
        if (iMo14468lLi1LL == 2) {
            if (!path.ILL() || path.i1() != 1) {
                return new iI1iI(964, L11I.m13662L11I(L11I.f17469LIl, new String[]{path.toString(), strIL1Iii}));
            }
            path.mo13227lIII(0);
            throw null;
        }
        if (iMo14468lLi1LL == 3) {
            if (((lil.ILL() != null && lil.ILL().length > 0) || (lil.ILil() != null && lil.ILil().length > 0)) && "disabled".equals(llLLL.mo14477LlIl("org.greenrobot.eclipse.jdt.core.classpath.exclusionPatterns", true))) {
                return new iI1iI(1002, llLLL, path);
            }
            if (lil.Ilil() != null && "disabled".equals(llLLL.mo14477LlIl("org.greenrobot.eclipse.jdt.core.classpath.multipleOutputLocations", true))) {
                return new iI1iI(1003, llLLL, path);
            }
            if (!path.ILL() || path.isEmpty()) {
                return new iI1iI(964, L11I.m13662L11I(L11I.f31652iI, new String[]{string, strIL1Iii}));
            }
            llLLL.L1iI1();
            throw null;
        }
        if (iMo14468lLi1LL == 4) {
            if (path.i1() < 1) {
                return new iI1iI(964, L11I.m13662L11I(L11I.f17472LlLiLL, new String[]{string, strIL1Iii}));
            }
            try {
                org.greenrobot.eclipse.jdt.core.Lil lilM14427lIiI = I1L11L.m14427lIiI(lil);
                if (lilM14427lIiI == null) {
                    return new iI1iI(965, llLLL, path);
                }
                C1 c1M14964L11 = m14964L11(llLLL, lilM14427lIiI, null, z, false);
                return (c1M14964L11.I1I() && (strM14426iILLL1 = I1L11L.m14426iILLL1(path.mo13227lIII(0))) != null) ? new iI1iI(2, 1010, llLLL, path, strM14426iILLL1) : c1M14964L11;
            } catch (AssertionFailedException e) {
                return new iI1iI(979, e.getMessage());
            }
        }
        if (iMo14468lLi1LL == 5) {
            if (path.i1() < 1) {
                return new iI1iI(964, L11I.m13662L11I(L11I.f31651i1, new String[]{string, strIL1Iii}));
            }
            try {
                Ll1[] ll1ArrMo14465IiL = lil.mo14465IiL();
                if (ll1ArrMo14465IiL != null) {
                    int length = ll1ArrMo14465IiL.length;
                    HashSet hashSet = new HashSet(length);
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            break;
                        }
                        String name = ll1ArrMo14465IiL[i].getName();
                        if (!hashSet.add(name)) {
                            c1M14977IIiI = new iI1iI(977, L11I.m13662L11I(L11I.f31659lL, new String[]{name, string, strIL1Iii}));
                            break;
                        }
                        i++;
                    }
                    if (c1M14977IIiI == null && (strM14969lIII = m14969lIII(lil)) != null && (c1M14977IIiI = ((ClasspathEntry) lil).m14977IIiI(llLLL, new LlIl(strM14969lIII))) != null) {
                        return c1M14977IIiI;
                    }
                }
                lIiI liiiM15042LlLLL = JavaModelManager.m15021().m15042LlLLL(path, llLLL);
                if (liiiM15042LlLLL == null) {
                    return c1M14977IIiI != null ? c1M14977IIiI : new iI1iI(963, llLLL, path);
                }
                if (liiiM15042LlLLL == JavaModelManager.f18679li11) {
                    return iI1iI.f15617ILl;
                }
                org.greenrobot.eclipse.jdt.core.Lil[] lilArrIL1Iii = liiiM15042LlLLL.IL1Iii();
                if (lilArrIL1Iii != null) {
                    int length2 = lilArrIL1Iii.length;
                    for (int i2 = 0; i2 < length2; i2++) {
                        org.greenrobot.eclipse.jdt.core.Lil lil2 = lilArrIL1Iii[i2];
                        int iMo14468lLi1LL2 = lil2 == null ? 0 : lil2.mo14468lLi1LL();
                        if (lil2 != null && iMo14468lLi1LL2 != 3 && iMo14468lLi1LL2 != 4 && iMo14468lLi1LL2 != 5) {
                            C1 c1M14964L112 = m14964L11(llLLL, lil2, liiiM15042LlLLL, z, true);
                            if (!c1M14964L112.I1I()) {
                                return c1M14964L112;
                            }
                        }
                        return new iI1iI(962, llLLL, path);
                    }
                }
            } catch (JavaModelException e2) {
                return new iI1iI(e2);
            }
        }
        Ll1[] ll1ArrMo14465IiL2 = lil.mo14465IiL();
        if (ll1ArrMo14465IiL2 != null) {
            HashSet hashSet2 = new HashSet(ll1ArrMo14465IiL2.length);
            for (Ll1 ll1 : ll1ArrMo14465IiL2) {
                String name2 = ll1.getName();
                if (!hashSet2.add(name2)) {
                    return new iI1iI(977, L11I.m13662L11I(L11I.f31659lL, new String[]{name2, string, strIL1Iii}));
                }
            }
        }
        return iI1iI.f15617ILl;
    }

    public static Ll1[] LlLI1(NodeList nodeList) {
        Element element;
        String attribute;
        String attribute2;
        if (nodeList == null) {
            return f32610I11L;
        }
        int length = nodeList.getLength();
        if (length == 0) {
            return f32610I11L;
        }
        Ll1[] ll1Arr = new Ll1[length];
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            Node nodeItem = nodeList.item(i2);
            if (nodeItem.getNodeType() == 1 && (attribute = (element = (Element) nodeItem).getAttribute("name")) != null && (attribute2 = element.getAttribute("value")) != null) {
                ll1Arr[i] = new llL1ii(attribute, attribute2);
                i++;
            }
        }
        if (i == length) {
            return ll1Arr;
        }
        Ll1[] ll1Arr2 = new Ll1[i];
        System.arraycopy(ll1Arr, 0, ll1Arr2, 0, i);
        return ll1Arr2;
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public static String m14969lIII(org.greenrobot.eclipse.jdt.core.Lil lil) {
        return m14974l(lil, "annotationpath");
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public static boolean m14970lIlii(InterfaceC1101[] interfaceC1101Arr, InterfaceC1101[] interfaceC1101Arr2) {
        if (interfaceC1101Arr == interfaceC1101Arr2) {
            return true;
        }
        if (interfaceC1101Arr == null) {
            return false;
        }
        int length = interfaceC1101Arr.length;
        if (interfaceC1101Arr2 == null || interfaceC1101Arr2.length != length) {
            return false;
        }
        for (int i = 0; i < length; i++) {
            if (!interfaceC1101Arr[i].toString().equals(interfaceC1101Arr2[i].toString())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public static boolean m14971llL1ii(Ll1[] ll1Arr, Ll1[] ll1Arr2) {
        if (ll1Arr == ll1Arr2) {
            return true;
        }
        if (ll1Arr == null) {
            return false;
        }
        int length = ll1Arr.length;
        if (ll1Arr2 == null || ll1Arr2.length != length) {
            return false;
        }
        for (int i = 0; i < length; i++) {
            if (!ll1Arr[i].equals(ll1Arr2[i])) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public static void m14975(IiL iiL) {
        try {
            iI1Lll.IL[] ilArrIlil = iiL.Ilil("org.greenrobot.eclipse.jdt.core.buildpath_problem", false, 0);
            if (ilArrIlil.length <= 0) {
                new C3747il((lIlii) I1L11L.ILil(iiL)).IL1Iii();
            } else {
                iI1Lll.IL il2 = ilArrIlil[0];
                throw null;
            }
        } catch (CoreException unused) {
        }
    }

    public org.greenrobot.eclipse.jdt.internal.compiler.env.I1I I11li1() {
        return this.f18624il;
    }

    @Override // org.greenrobot.eclipse.jdt.core.Lil
    public IL[] I1I() {
        org.greenrobot.eclipse.jdt.internal.compiler.env.I1I i1i = this.f18624il;
        if (i1i == null) {
            return f32614llliI;
        }
        org.greenrobot.eclipse.jdt.internal.compiler.env.ILil[] iLilArrIL1Iii = i1i.IL1Iii();
        int length = iLilArrIL1Iii.length;
        if (length == 0) {
            return f32614llliI;
        }
        IL[] ilArr = new IL[length];
        System.arraycopy(iLilArrIL1Iii, 0, ilArr, 0, length);
        return ilArr;
    }

    @Override // org.greenrobot.eclipse.jdt.core.Lil
    public int IL1Iii() {
        return this.f32618ILil;
    }

    @Override // org.greenrobot.eclipse.jdt.core.Lil
    public InterfaceC1101[] ILL() {
        return this.f18617IL;
    }

    @Override // org.greenrobot.eclipse.jdt.core.Lil
    public InterfaceC1101[] ILil() {
        return this.f18623lLi1LL;
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public ClasspathEntry m14978ILl(ClasspathEntry classpathEntry) {
        Ll1[] ll1Arr;
        Ll1[] ll1Arr2;
        if (classpathEntry != null) {
            Ll1[] ll1ArrMo14465IiL = classpathEntry.mo14465IiL();
            if (classpathEntry.mo14469il() || classpathEntry.I11li1() != null || ll1ArrMo14465IiL.length > 0) {
                boolean z = this.f32616IL1Iii == 3 || classpathEntry.m14983lIiI();
                Ll1[] ll1Arr3 = this.f32621LlLI1;
                int length = ll1ArrMo14465IiL.length;
                if (length > 0) {
                    int length2 = ll1Arr3.length;
                    if (classpathEntry.f32615I1I.LlLI1(this.f32615I1I)) {
                        ll1Arr2 = new Ll1[length2 + length];
                        System.arraycopy(ll1Arr3, 0, ll1Arr2, 0, length2);
                        System.arraycopy(ll1ArrMo14465IiL, 0, ll1Arr2, length2, length);
                    } else {
                        ll1Arr2 = new Ll1[length2 + length];
                        System.arraycopy(ll1Arr3, 0, ll1Arr2, length, length2);
                        System.arraycopy(ll1ArrMo14465IiL, 0, ll1Arr2, 0, length);
                    }
                    ll1Arr = ll1Arr2;
                } else {
                    ll1Arr = ll1Arr3;
                }
                return new ClasspathEntry(IL1Iii(), mo14468lLi1LL(), getPath(), this.f18617IL, this.f18623lLi1LL, mo14466L11I(), mo14467iILLL1(), Ilil(), classpathEntry.mo14469il() || this.f32620Lil, m14980Ll1(classpathEntry.I1I(), I1I(), z), this.f18618IiL, ll1Arr);
            }
        }
        return this;
    }

    @Override // org.greenrobot.eclipse.jdt.core.Lil
    public InterfaceC1101 Ilil() {
        return this.f18616ILl;
    }

    @Override // org.greenrobot.eclipse.jdt.core.Lil
    /* JADX INFO: renamed from: I丨iL */
    public Ll1[] mo14465IiL() {
        return this.f32621LlLI1;
    }

    /* JADX INFO: renamed from: LI丨丨l丨l, reason: contains not printable characters */
    public ClasspathEntry[] m14979LIll() throws Throwable {
        ClasspathEntry classpathEntry = this;
        InterfaceC1101[] interfaceC1101ArrM14963IIi = m14963IIi(classpathEntry.getPath());
        int length = interfaceC1101ArrM14963IIi.length;
        if (length == 0) {
            return f32612iIi1;
        }
        ClasspathEntry[] classpathEntryArr = new ClasspathEntry[length];
        int i = 0;
        while (i < length) {
            ClasspathEntry[] classpathEntryArr2 = classpathEntryArr;
            int i2 = i;
            classpathEntryArr2[i2] = new ClasspathEntry(classpathEntry.IL1Iii(), classpathEntry.mo14468lLi1LL(), interfaceC1101ArrM14963IIi[i2], classpathEntry.f18617IL, classpathEntry.f18623lLi1LL, null, null, classpathEntry.Ilil(), classpathEntry, classpathEntry.f32620Lil, classpathEntry.I1I(), classpathEntry.f18618IiL, f32610I11L);
            i = i2 + 1;
            classpathEntry = this;
            classpathEntryArr = classpathEntryArr2;
        }
        return classpathEntryArr;
    }

    public String LL1IL() {
        int length = this.f32621LlLI1.length;
        for (int i = 0; i < length; i++) {
            Ll1 ll1 = this.f32621LlLI1[i];
            if ("source_encoding".equals(ll1.getName())) {
                return ll1.getValue();
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final IL[] m14980Ll1(IL[] ilArr, IL[] ilArr2, boolean z) {
        if (!z) {
            return ilArr2;
        }
        if (ilArr2 == null || ilArr2.length == 0) {
            return ilArr;
        }
        int length = ilArr.length;
        int length2 = ilArr2.length;
        IL[] ilArr3 = new IL[length + length2];
        System.arraycopy(ilArr, 0, ilArr3, 0, length);
        System.arraycopy(ilArr2, 0, ilArr3, length, length2);
        return ilArr3;
    }

    @Override // org.greenrobot.eclipse.jdt.core.Lil
    /* JADX INFO: renamed from: L丨1丨1丨I */
    public InterfaceC1101 mo14466L11I() {
        return this.f32617ILL;
    }

    @Override // org.greenrobot.eclipse.jdt.core.Lil
    public InterfaceC1101 getPath() {
        return this.f32615I1I;
    }

    public int hashCode() {
        return this.f32615I1I.hashCode();
    }

    public char[][] iIi1() {
        if (this.f18621iILLL1 == f18613lIlii) {
            int length = this.f18623lLi1LL.length;
            this.f18621iILLL1 = new char[length][];
            InterfaceC1101 interfaceC1101Mo13228lIlii = this.f32615I1I.mo13228lIlii();
            for (int i = 0; i < length; i++) {
                this.f18621iILLL1[i] = interfaceC1101Mo13228lIlii.llI(this.f18623lLi1LL[i]).toString().toCharArray();
            }
        }
        return this.f18621iILLL1;
    }

    public char[][] iIlLiL() {
        if (this.f32619Ilil == f18613lIlii) {
            int length = this.f18617IL.length;
            this.f32619Ilil = new char[length][];
            InterfaceC1101 interfaceC1101Mo13228lIlii = this.f32615I1I.mo13228lIlii();
            for (int i = 0; i < length; i++) {
                this.f32619Ilil[i] = interfaceC1101Mo13228lIlii.llI(this.f18617IL[i]).toString().toCharArray();
            }
        }
        return this.f32619Ilil;
    }

    @Override // org.greenrobot.eclipse.jdt.core.Lil
    /* JADX INFO: renamed from: iI丨LLL1 */
    public InterfaceC1101 mo14467iILLL1() {
        return this.f18619Ll1;
    }

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public String m14981ill() {
        if (this.f18620L11I == null) {
            int i = this.f32616IL1Iii;
            if (i == 1) {
                this.f18620L11I = "[LIB]" + this.f32615I1I;
            } else if (i == 2) {
                this.f18620L11I = "[PRJ]" + this.f32615I1I;
            } else if (i == 3) {
                this.f18620L11I = "[SRC]" + this.f32615I1I;
            } else if (i == 4) {
                this.f18620L11I = "[VAR]" + this.f32615I1I;
            } else if (i != 5) {
                this.f18620L11I = "";
            } else {
                this.f18620L11I = "[CON]" + this.f32615I1I;
            }
        }
        return this.f18620L11I;
    }

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public boolean m14982l1IIi1() {
        int length = this.f32621LlLI1.length;
        for (int i = 0; i < length; i++) {
            Ll1 ll1 = this.f32621LlLI1[i];
            if ("optional".equals(ll1.getName()) && "true".equals(ll1.getValue())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public boolean m14983lIiI() {
        return this.f18618IiL;
    }

    public boolean llI() {
        int length = this.f32621LlLI1.length;
        for (int i = 0; i < length; i++) {
            Ll1 ll1 = this.f32621LlLI1[i];
            if ("module".equals(ll1.getName()) && "true".equals(ll1.getValue())) {
                return true;
            }
        }
        return false;
    }

    @Override // org.greenrobot.eclipse.jdt.core.Lil
    /* JADX INFO: renamed from: l丨Li1LL */
    public int mo14468lLi1LL() {
        return this.f32616IL1Iii;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        if (iiiL.LlIl.m10397IlLLl(getPath(), true) instanceof File) {
            stringBuffer.append(getPath().mo13234LLlI1());
        } else {
            stringBuffer.append(String.valueOf(getPath()));
        }
        stringBuffer.append(AbstractJsonLexerKt.BEGIN_LIST);
        int iMo14468lLi1LL = mo14468lLi1LL();
        if (iMo14468lLi1LL == 1) {
            stringBuffer.append("CPE_LIBRARY");
        } else if (iMo14468lLi1LL == 2) {
            stringBuffer.append("CPE_PROJECT");
        } else if (iMo14468lLi1LL == 3) {
            stringBuffer.append("CPE_SOURCE");
        } else if (iMo14468lLi1LL == 4) {
            stringBuffer.append("CPE_VARIABLE");
        } else if (iMo14468lLi1LL == 5) {
            stringBuffer.append("CPE_CONTAINER");
        }
        stringBuffer.append("][");
        int iIL1Iii = IL1Iii();
        if (iIL1Iii == 1) {
            stringBuffer.append("K_SOURCE");
        } else if (iIL1Iii == 2) {
            stringBuffer.append("K_BINARY");
        } else if (iIL1Iii == 10) {
            stringBuffer.append("K_OUTPUT");
        }
        stringBuffer.append(AbstractJsonLexerKt.END_LIST);
        if (mo14466L11I() != null) {
            stringBuffer.append("[sourcePath:");
            stringBuffer.append(mo14466L11I());
            stringBuffer.append(AbstractJsonLexerKt.END_LIST);
        }
        if (mo14467iILLL1() != null) {
            stringBuffer.append("[rootPath:");
            stringBuffer.append(mo14467iILLL1());
            stringBuffer.append(AbstractJsonLexerKt.END_LIST);
        }
        stringBuffer.append("[isExported:");
        stringBuffer.append(this.f32620Lil);
        stringBuffer.append(AbstractJsonLexerKt.END_LIST);
        InterfaceC1101[] interfaceC1101Arr = this.f18617IL;
        int length = interfaceC1101Arr == null ? 0 : interfaceC1101Arr.length;
        if (length > 0) {
            stringBuffer.append("[including:");
            for (int i = 0; i < length; i++) {
                stringBuffer.append(interfaceC1101Arr[i]);
                if (i != length - 1) {
                    stringBuffer.append('|');
                }
            }
            stringBuffer.append(AbstractJsonLexerKt.END_LIST);
        }
        InterfaceC1101[] interfaceC1101Arr2 = this.f18623lLi1LL;
        int length2 = interfaceC1101Arr2 == null ? 0 : interfaceC1101Arr2.length;
        if (length2 > 0) {
            stringBuffer.append("[excluding:");
            for (int i2 = 0; i2 < length2; i2++) {
                stringBuffer.append(interfaceC1101Arr2[i2]);
                if (i2 != length2 - 1) {
                    stringBuffer.append('|');
                }
            }
            stringBuffer.append(AbstractJsonLexerKt.END_LIST);
        }
        if (this.f18624il != null) {
            stringBuffer.append(AbstractJsonLexerKt.BEGIN_LIST);
            stringBuffer.append(this.f18624il.m14691IL(false));
            stringBuffer.append(AbstractJsonLexerKt.END_LIST);
        }
        if (this.f32616IL1Iii == 2) {
            stringBuffer.append("[combine access rules:");
            stringBuffer.append(this.f18618IiL);
            stringBuffer.append(AbstractJsonLexerKt.END_LIST);
        }
        if (Ilil() != null) {
            stringBuffer.append("[output:");
            stringBuffer.append(Ilil());
            stringBuffer.append(AbstractJsonLexerKt.END_LIST);
        }
        Ll1[] ll1Arr = this.f32621LlLI1;
        int length3 = ll1Arr == null ? 0 : ll1Arr.length;
        if (length3 > 0) {
            stringBuffer.append("[attributes:");
            for (int i3 = 0; i3 < length3; i3++) {
                stringBuffer.append(this.f32621LlLI1[i3]);
                if (i3 != length3 - 1) {
                    stringBuffer.append(AbstractJsonLexerKt.COMMA);
                }
            }
            stringBuffer.append(AbstractJsonLexerKt.END_LIST);
        }
        return stringBuffer.toString();
    }

    @Override // org.greenrobot.eclipse.jdt.core.Lil
    /* JADX INFO: renamed from: 丨il */
    public boolean mo14469il() {
        return this.f32620Lil;
    }

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public boolean m14984LLlI1() {
        if (this.f32616IL1Iii == 3) {
            int i = 0;
            while (true) {
                Ll1[] ll1Arr = this.f32621LlLI1;
                if (i >= ll1Arr.length) {
                    break;
                }
                Ll1 ll1 = ll1Arr[i];
                if ("ignore_optional_problems".equals(ll1.getName())) {
                    return "true".equals(ll1.getValue());
                }
                i++;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public static boolean m14965L111(InterfaceC1101 interfaceC1101) {
        int iI1 = interfaceC1101.i1();
        for (int i = 0; i < iI1; i++) {
            if ("..".equals(interfaceC1101.mo13227lIII(i))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public static C1 m14966LlIl(LlLLL llLLL, org.greenrobot.eclipse.jdt.core.Lil lil, boolean z, boolean z2) {
        if (lil.mo14468lLi1LL() == 1) {
            JavaModelManager.m15021().m15054iILiiLl(lil.getPath());
        }
        C1 c1M14964L11 = m14964L11(llLLL, lil, null, z, z2);
        int code = c1M14964L11.getCode();
        if ((code == 964 || code == 963 || code == 965 || code == 979) && ((ClasspathEntry) lil).m14982l1IIi1()) {
            return iI1iI.f15617ILl;
        }
        return c1M14964L11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public static char[] m14968LlLLL(InterfaceC1101 interfaceC1101) throws Throwable {
        ZipFile zipFileM15028I;
        ?? inputStream = 0;
        inputStream = 0;
        if (LiiIll.ILil.ILL()) {
            LiiIll.ILil iLilM2330lLi1LL = LiiIll.ILil.m2330lLi1LL();
            String absolutePath = JavaModelManager.m15012L11(interfaceC1101).getAbsolutePath();
            try {
                p156lL1Ll.IL ilIL1Iii = iLilM2330lLi1LL.m2332L11I().IL1Iii();
                try {
                    LiiIll.LlLLL llLLLM2333il = iLilM2330lLi1LL.m2333il(absolutePath.toCharArray());
                    if (iLilM2330lLi1LL.m2331Ll1(llLLLM2333il)) {
                        char[] cArrMo316IL = llLLLM2333il.Ilil().mo316IL();
                        if (cArrMo316IL.length == 0) {
                            if (ilIL1Iii != null) {
                                ilIL1Iii.close();
                            }
                            return null;
                        }
                        if (ilIL1Iii != null) {
                            ilIL1Iii.close();
                        }
                        return cArrMo316IL;
                    }
                    if (ilIL1Iii != null) {
                        ilIL1Iii.close();
                    }
                } finally {
                }
            } finally {
            }
        }
        JavaModelManager javaModelManagerM15021 = JavaModelManager.m15021();
        try {
            zipFileM15028I = javaModelManagerM15021.m15028I(interfaceC1101);
        } catch (Throwable th) {
            th = th;
            zipFileM15028I = null;
        }
        try {
            ZipEntry entry = zipFileM15028I.getEntry("META-INF/MANIFEST.MF");
            if (entry == null) {
                javaModelManagerM15021.ILL(zipFileM15028I);
                return null;
            }
            inputStream = zipFileM15028I.getInputStream(entry);
            char[] cArrM2514lIiI = LlIII.llI.m2514lIiI(inputStream, -1, "UTF-8");
            if (inputStream != 0) {
                try {
                    inputStream.close();
                } catch (IOException unused) {
                }
            }
            javaModelManagerM15021.ILL(zipFileM15028I);
            return cArrM2514lIiI;
        } catch (Throwable th2) {
            th = th2;
            if (inputStream != 0) {
                try {
                    inputStream.close();
                } catch (IOException unused2) {
                }
            }
            javaModelManagerM15021.ILL(zipFileM15028I);
            throw th;
        }
    }

    public static InterfaceC1101 llliI(org.greenrobot.eclipse.jdt.core.Lil lil, IiL iiL, boolean z) {
        String strM14969lIII = m14969lIII(lil);
        if (strM14969lIII != null) {
            LlIl llIl2 = new LlIl(strM14969lIII);
            if (llIl2.ILL()) {
                if (!z) {
                    return llIl2;
                }
                iiL.m10087IL();
                throw null;
            }
            InterfaceC1101 interfaceC1101M14421ILl = I1L11L.m14421ILl(llIl2);
            if (interfaceC1101M14421ILl != null) {
                return interfaceC1101M14421ILl;
            }
            if (iiL != null) {
                if (z) {
                    iiL.m10084iILLL1(llIl2);
                    m14975(iiL);
                } else {
                    return new LlIl(iiL.getName()).llI(llIl2).mo132351();
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public static void m14972iILLl(InterfaceC1101 interfaceC1101, HashSet hashSet, ArrayList arrayList) throws Throwable {
        if (!hashSet.contains(interfaceC1101)) {
            hashSet.add(interfaceC1101);
            JavaModelManager javaModelManagerM15021 = JavaModelManager.m15021();
            if (!javaModelManagerM15021.m15044iIl1il(interfaceC1101)) {
                List<String> listM14973lL = m14973lL(interfaceC1101);
                if (listM14973lL == null) {
                    javaModelManagerM15021.m15062lLi1LL(interfaceC1101);
                    return;
                }
                InterfaceC1101 interfaceC1101IIlLiL = interfaceC1101.iIlLiL(1);
                for (String str : listM14973lL) {
                    if (!interfaceC1101IIlLiL.mo13220LIll(str)) {
                        if (JavaModelManager.f18680i11i) {
                            p172ll1lLI.LlLI1.LLL("Invalid Class-Path entry " + str + " in manifest of jar file: " + interfaceC1101.mo13234LLlI1());
                        }
                    } else {
                        InterfaceC1101 interfaceC1101LlI = interfaceC1101IIlLiL.llI(new LlIl(str));
                        if (interfaceC1101LlI.i1() == 0) {
                            if (JavaModelManager.f18680i11i) {
                                p172ll1lLI.LlLI1.LLL("Invalid Class-Path entry " + str + " in manifest of jar file: " + interfaceC1101.mo13234LLlI1());
                            }
                        } else {
                            m14972iILLl(interfaceC1101LlI, hashSet, arrayList);
                            arrayList.add(interfaceC1101LlI);
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public static String m14974l(org.greenrobot.eclipse.jdt.core.Lil lil, String str) {
        for (Ll1 ll1 : lil.mo14465IiL()) {
            if (str.equals(ll1.getName())) {
                return ll1.getValue();
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public static C1 m14976(LlLLL llLLL, org.greenrobot.eclipse.jdt.core.Lil[] lilArr, InterfaceC1101 interfaceC1101) {
        llLLL.L1iI1();
        throw null;
    }

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final C1 m14977IIiI(LlLLL llLLL, InterfaceC1101 interfaceC1101) {
        llLLL.L1iI1();
        if (!interfaceC1101.ILL()) {
            I1L11L.m14421ILl(interfaceC1101).getClass();
            return null;
        }
        throw null;
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public URL m149851() {
        int iMo14468lLi1LL = mo14468lLi1LL();
        if (iMo14468lLi1LL != 1) {
            if (iMo14468lLi1LL != 4) {
                return null;
            }
        } else if (f18614llL1ii != null) {
            try {
                String strLL1IL = getPath().LL1IL();
                CRC32 crc32 = new CRC32();
                crc32.update(strLL1IL.getBytes());
                return new URL("file", (String) null, Paths.get(f18614llL1ii, String.valueOf(Long.toString(crc32.getValue())) + ".index").toString());
            } catch (MalformedURLException e) {
                p172ll1lLI.LlLI1.m13658LLlI1(e);
            }
        }
        if (this.f32621LlLI1 == null) {
            return null;
        }
        int i = 0;
        while (true) {
            Ll1[] ll1Arr = this.f32621LlLI1;
            if (i >= ll1Arr.length) {
                return null;
            }
            Ll1 ll1 = ll1Arr[i];
            if ("index_location".equals(ll1.getName())) {
                try {
                    return new URL(ll1.getValue());
                } catch (MalformedURLException unused) {
                    return null;
                }
            }
            i++;
        }
    }
}
