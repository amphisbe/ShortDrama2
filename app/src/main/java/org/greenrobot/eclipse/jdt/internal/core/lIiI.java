package org.greenrobot.eclipse.jdt.internal.core;

import iI1Lll.IiL;
import iI1Lll.InterfaceC3356il;
import iiiL.C3383lL;
import iiiL.LlIl;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.greenrobot.eclipse.jdt.core.I1L11L;
import org.greenrobot.eclipse.jdt.core.JavaModelException;
import org.greenrobot.eclipse.jdt.core.LlLLL;
import org.greenrobot.eclipse.jdt.core.llL1ii;
import org.greenrobot.eclipse.jdt.internal.core.C3743ILl;
import org.greenrobot.eclipse.jdt.internal.core.JavaModelManager;
import p165lil.InterfaceC1101;

/* JADX INFO: renamed from: org.greenrobot.eclipse.jdt.internal.core.lIi丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class lIiI implements InterfaceC3356il {

    /* JADX INFO: renamed from: I11li1, reason: collision with root package name */
    public Set f32723I11li1;

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public Hashtable f32730LlLI1;

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public Set f18774lL;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public llL1ii[] f32725IL1Iii = new llL1ii[5];

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public int[] f32727ILil = new int[5];

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public int f32724I1I = 0;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public InterfaceC3356il[] f18764IL = new InterfaceC3356il[1];

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public int[] f32728Ilil = new int[1];

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public int f18772lLi1LL = 0;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public ThreadLocal f18768iILLL1 = new ThreadLocal();

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public Map f18765IiL = new LinkedHashMap();

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public Map f18767L11I = new HashMap();

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public Map f18773il = new LinkedHashMap();

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public Map f32726ILL = new HashMap();

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public Map f18766Ll1 = new HashMap();

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public Map f18769lIiI = new HashMap();

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public boolean f18763ILl = true;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public Set f32729Lil = Collections.synchronizedSet(new HashSet());

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public Map f18771llL1ii = new LinkedHashMap();

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public Map f18770lIlii = new LinkedHashMap();

    /* JADX INFO: renamed from: iIi1, reason: collision with root package name */
    public Set f32731iIi1 = new LinkedHashSet();

    /* JADX INFO: renamed from: iIlLiL, reason: collision with root package name */
    public Map f32732iIlLiL = new LinkedHashMap();

    /* JADX INFO: renamed from: org.greenrobot.eclipse.jdt.internal.core.lIi丨I$IL1Iii */
    public static final class IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final Map f32734IL1Iii = new LinkedHashMap();

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final Map f32735ILil = new HashMap();

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final Map f32733I1I = new HashMap();

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final Map f18775IL = new HashMap();
    }

    public synchronized void I1I(lIlii lilii, org.greenrobot.eclipse.jdt.core.Lil[] lilArr) {
        if (((C3383lL) this.f32732iIlLiL.get(lilii)) == null) {
            this.f32732iIlLiL.put(lilii, new C3383lL(lilii, lilArr));
        }
    }

    public synchronized C3747il ILil(lIlii lilii) {
        C3747il c3747il;
        c3747il = (C3747il) this.f18770lIlii.get(lilii);
        if (c3747il == null) {
            c3747il = new C3747il(lilii);
            this.f18770lIlii.put(lilii, c3747il);
        }
        return c3747il;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public synchronized void m15124IL(org.greenrobot.eclipse.jdt.core.I11L i11l) {
        try {
            if (this.f18774lL == null) {
                this.f18774lL = new LinkedHashSet();
            }
            this.f18774lL.add(i11l);
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public synchronized Set m15125IiL() {
        Set set = this.f32723I11li1;
        if (set != null) {
            return set;
        }
        try {
            LlLLL[] llLLLArrMo10399iI1LI = JavaModelManager.m15021().m15052ill().mo10399iI1LI();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            for (LlLLL llLLL : llLLLArrMo10399iI1LI) {
                linkedHashSet.add(llLLL.IL1Iii());
            }
            this.f32723I11li1 = linkedHashSet;
            return linkedHashSet;
        } catch (JavaModelException unused) {
            return this.f32723I11li1;
        }
    }

    public L11I IL1Iii(IiL iiL, org.greenrobot.eclipse.jdt.core.Lil[] lilArr, InterfaceC1101 interfaceC1101, org.greenrobot.eclipse.jdt.core.Lil[] lilArr2) {
        L11I l11i;
        synchronized (this.f18771llL1ii) {
            try {
                l11i = (L11I) this.f18771llL1ii.get(iiL);
                if (l11i == null) {
                    l11i = new L11I((lIlii) JavaModelManager.m15021().m15052ill().i1iL1(iiL), lilArr, interfaceC1101, lilArr2);
                    this.f18771llL1ii.put(iiL, l11i);
                } else {
                    if (l11i.f32710ILil == null) {
                        l11i.f32710ILil = lilArr;
                    }
                    if (l11i.f32708I1I == null) {
                        l11i.f32708I1I = interfaceC1101;
                    }
                    if (l11i.f18743IL == null) {
                        l11i.f18743IL = lilArr2;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return l11i;
    }

    public void ILL(boolean z) throws Throwable {
        IL1Iii iL1IiiM15126L11I;
        boolean z2 = false;
        if (this.f18763ILl) {
            Thread threadCurrentThread = Thread.currentThread();
            try {
                if (!this.f32729Lil.add(threadCurrentThread)) {
                    return;
                }
                try {
                    JavaModelManager.m15021().I11L(z);
                    iL1IiiM15126L11I = m15126L11I(false);
                    this.f32729Lil.remove(threadCurrentThread);
                } catch (Throwable th) {
                    th = th;
                    z2 = true;
                    if (z2) {
                        this.f32729Lil.remove(threadCurrentThread);
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } else {
            iL1IiiM15126L11I = null;
        }
        synchronized (this) {
            try {
                this.f18773il = this.f18765IiL;
                this.f32726ILL = this.f18767L11I;
                if (this.f18763ILl && iL1IiiM15126L11I != null) {
                    this.f18765IiL = iL1IiiM15126L11I.f32734IL1Iii;
                    this.f18767L11I = iL1IiiM15126L11I.f32735ILil;
                    this.f18766Ll1 = iL1IiiM15126L11I.f32733I1I;
                    this.f18769lIiI = iL1IiiM15126L11I.f18775IL;
                    this.f18763ILl = false;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final IL1Iii m15126L11I(boolean z) {
        org.greenrobot.eclipse.jdt.core.Lil[] lilArrLLI;
        int i;
        int i2;
        String strI11li1;
        InterfaceC1101 interfaceC1101Mo14466L11I;
        LlLLL[] llLLLArr;
        IL1Iii iL1Iii = new IL1Iii();
        LlIl llIlM15052ill = JavaModelManager.m15021().m15052ill();
        try {
            for (LlLLL llLLL : llIlM15052ill.mo10399iI1LI()) {
                lIlii lilii = (lIlii) llLLL;
                if (z) {
                    try {
                        JavaModelManager.LlLI1 llLI1I1LilL = lilii.I1LilL();
                        lilii.I1i(llLI1I1LilL, true, false);
                        lilArrLLI = llLI1I1LilL.f18717IiL;
                    } catch (JavaModelException unused) {
                    }
                } else {
                    lilArrLLI = lilii.LLI();
                }
                org.greenrobot.eclipse.jdt.core.Lil[] lilArr = lilArrLLI;
                int i3 = 0;
                for (int length = lilArr.length; i3 < length; length = i) {
                    org.greenrobot.eclipse.jdt.core.Lil lil = lilArr[i3];
                    if (lil.mo14468lLi1LL() == 2) {
                        LlLLL llLLLI11L = llIlM15052ill.I11L(lil.getPath().mo13227lIII(0));
                        LlLLL[] llLLLArr2 = (LlLLL[]) iL1Iii.f18775IL.get(llLLLI11L);
                        if (llLLLArr2 == null) {
                            llLLLArr = new LlLLL[]{lilii};
                        } else {
                            int length2 = llLLLArr2.length;
                            LlLLL[] llLLLArr3 = new LlLLL[length2 + 1];
                            System.arraycopy(llLLLArr2, 0, llLLLArr3, 0, length2);
                            llLLLArr3[length2] = lilii;
                            llLLLArr = llLLLArr3;
                        }
                        iL1Iii.f18775IL.put(llLLLI11L, llLLLArr);
                        i = length;
                        i2 = i3;
                    } else {
                        int i4 = i3;
                        InterfaceC1101 path = lil.getPath();
                        if (iL1Iii.f32734IL1Iii.get(path) == null) {
                            Map map = iL1Iii.f32734IL1Iii;
                            ClasspathEntry classpathEntry = (ClasspathEntry) lil;
                            i2 = i4;
                            char[][] cArrIIlLiL = classpathEntry.iIlLiL();
                            char[][] cArrIIi1 = classpathEntry.iIi1();
                            i = length;
                            map.put(path, new C3743ILl.ILil(lilii, path, cArrIIlLiL, cArrIIi1, lil));
                        } else {
                            i = length;
                            i2 = i4;
                            List arrayList = (List) iL1Iii.f32735ILil.get(path);
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                                iL1Iii.f32735ILil.put(path, arrayList);
                            }
                            ClasspathEntry classpathEntry2 = (ClasspathEntry) lil;
                            arrayList.add(new C3743ILl.ILil(lilii, path, classpathEntry2.iIlLiL(), classpathEntry2.iIi1(), lil));
                        }
                        if (lil.mo14468lLi1LL() == 1) {
                            try {
                                strI11li1 = p172ll1lLI.LlLI1.I11li1(path);
                            } catch (JavaModelException e) {
                                e.printStackTrace();
                                strI11li1 = null;
                            }
                            if (strI11li1 != null) {
                                int iLastIndexOf = strI11li1.lastIndexOf(42);
                                interfaceC1101Mo14466L11I = iLastIndexOf < 0 ? new p165lil.LlIl(strI11li1) : new p165lil.LlIl(strI11li1.substring(0, iLastIndexOf));
                            } else {
                                interfaceC1101Mo14466L11I = lil.mo14466L11I();
                            }
                            if (interfaceC1101Mo14466L11I != null) {
                                iL1Iii.f32733I1I.put(interfaceC1101Mo14466L11I, path);
                            }
                        }
                    }
                    i3 = i2 + 1;
                }
            }
            return iL1Iii;
        } catch (JavaModelException unused2) {
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x005c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.Hashtable m15127iILLL1() {
        /*
            r8 = this;
            java.util.Hashtable r0 = r8.f32730LlLI1
            if (r0 != 0) goto L60
            java.util.Hashtable r0 = new java.util.Hashtable
            r0.<init>()
            java.io.File r1 = r8.m15129il()
            r2 = 0
            java.io.DataInputStream r3 = new java.io.DataInputStream     // Catch: java.lang.Throwable -> L43 java.io.IOException -> L45
            java.io.BufferedInputStream r4 = new java.io.BufferedInputStream     // Catch: java.lang.Throwable -> L43 java.io.IOException -> L45
            java.io.FileInputStream r5 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L43 java.io.IOException -> L45
            r5.<init>(r1)     // Catch: java.lang.Throwable -> L43 java.io.IOException -> L45
            r4.<init>(r5)     // Catch: java.lang.Throwable -> L43 java.io.IOException -> L45
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L43 java.io.IOException -> L45
            int r2 = r3.readInt()     // Catch: java.lang.Throwable -> L3e java.io.IOException -> L41
        L21:
            int r4 = r2 + (-1)
            if (r2 > 0) goto L29
        L25:
            r3.close()     // Catch: java.io.IOException -> L57
            goto L57
        L29:
            java.lang.String r2 = r3.readUTF()     // Catch: java.lang.Throwable -> L3e java.io.IOException -> L41
            long r5 = r3.readLong()     // Catch: java.lang.Throwable -> L3e java.io.IOException -> L41
            li丨l.丨丨 r2 = p165lil.LlIl.Lil(r2)     // Catch: java.lang.Throwable -> L3e java.io.IOException -> L41
            java.lang.Long r5 = java.lang.Long.valueOf(r5)     // Catch: java.lang.Throwable -> L3e java.io.IOException -> L41
            r0.put(r2, r5)     // Catch: java.lang.Throwable -> L3e java.io.IOException -> L41
            r2 = r4
            goto L21
        L3e:
            r0 = move-exception
            r2 = r3
            goto L5a
        L41:
            r2 = move-exception
            goto L49
        L43:
            r0 = move-exception
            goto L5a
        L45:
            r3 = move-exception
            r7 = r3
            r3 = r2
            r2 = r7
        L49:
            boolean r1 = r1.exists()     // Catch: java.lang.Throwable -> L3e
            if (r1 == 0) goto L54
            java.lang.String r1 = "Unable to read external time stamps"
            p172ll1lLI.LlLI1.m13657(r2, r1)     // Catch: java.lang.Throwable -> L3e
        L54:
            if (r3 == 0) goto L57
            goto L25
        L57:
            r8.f32730LlLI1 = r0
            goto L60
        L5a:
            if (r2 == 0) goto L5f
            r2.close()     // Catch: java.io.IOException -> L5f
        L5f:
            throw r0
        L60:
            java.util.Hashtable r0 = r8.f32730LlLI1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eclipse.jdt.internal.core.lIiI.m15127iILLL1():java.util.Hashtable");
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public C3743ILl m15128lLi1LL() {
        C3743ILl c3743ILl = (C3743ILl) this.f18768iILLL1.get();
        if (c3743ILl != null) {
            return c3743ILl;
        }
        C3743ILl c3743ILl2 = new C3743ILl(this, JavaModelManager.m15021());
        this.f18768iILLL1.set(c3743ILl2);
        return c3743ILl2;
    }

    public LlLLL Ilil(String str) {
        if (m15125IiL().contains(str)) {
            return JavaModelManager.m15021().m15052ill().I11L(str);
        }
        return null;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final File m15129il() {
        I1L11L.m14424Ll1();
        throw null;
    }
}
