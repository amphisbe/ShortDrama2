package p135ii1LI1;

import LlIII.C1;
import LlIII.l;
import LlIII.llI;
import iI1Lll.IiL;
import iiiL.LlIl;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.zip.CRC32;
import liLi.I1I;
import org.greenrobot.eclipse.core.runtime.OperationCanceledException;
import org.greenrobot.eclipse.jdt.core.I1L11L;
import org.greenrobot.eclipse.jdt.internal.core.lIlii;
import p046LIIi.ILil;
import p165lil.InterfaceC1101;
import p165lil.iIilII1;
import p167liiLIL.IL;
import p167liiLIL.lLi1LL;
import p172ll1lLI.L11I;
import p172ll1lLI.LlLI1;

/* JADX INFO: renamed from: i丨i1丨LI1.丨il, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class C3408il extends I1I implements IiL {

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public static final Integer f16108i11i = 0;

    /* JADX INFO: renamed from: L1iI1, reason: collision with root package name */
    public static final Integer f30747L1iI1 = 1;

    /* JADX INFO: renamed from: lL, reason: collision with root package name */
    public static final Integer f30750lL = 2;

    /* JADX INFO: renamed from: l1Lll, reason: collision with root package name */
    public static final Integer f30749l1Lll = 3;

    /* JADX INFO: renamed from: I1IILIIL, reason: collision with root package name */
    public static final Integer f30746I1IILIIL = 4;

    /* JADX INFO: renamed from: ill1LI1l, reason: collision with root package name */
    public static final boolean f30748ill1LI1l = Boolean.getBoolean("jdt.core.manageProductIndexes");

    /* JADX INFO: renamed from: lIIiIlL丨, reason: contains not printable characters */
    public static boolean f16107lIIiIlL = false;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public l f16115li11 = new l();

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public l f30754iIilII1 = new l();

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public boolean f30752i1 = false;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public InterfaceC1101 f16114ili11 = null;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public l f16110LIl = null;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public File f30753iI = new File(m11045L111(), "indexNamesMap.txt");

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public File f16111LlLiLL = new File(m11045L111(), "participantsIndexNames.txt");

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public boolean f16109I = true;

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public final Ll1 f16113iiIIi11 = new Ll1(new File(m11045L111(), "savedIndexNames.txt"), m11052LlLLL());

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public l f16112iILilI = null;

    /* JADX INFO: renamed from: I1, reason: collision with root package name */
    public boolean f30751I1 = false;

    public synchronized IL I11L(lLi1LL lli1ll) {
        return (IL) this.f30754iIilII1.ILil(lli1ll);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0076 A[Catch: all -> 0x0014, TRY_LEAVE, TryCatch #2 {all -> 0x0014, blocks: (B:3:0x0001, B:5:0x0007, B:7:0x0011, B:11:0x0019, B:13:0x001e, B:16:0x0023, B:18:0x0029, B:21:0x0034, B:24:0x003b, B:25:0x0040, B:39:0x0072, B:41:0x0076, B:44:0x007b, B:46:0x007f, B:48:0x0083, B:49:0x009c, B:51:0x00a0, B:52:0x00ad, B:29:0x0048, B:31:0x004c, B:33:0x0050, B:35:0x0054, B:36:0x006d, B:56:0x00b4, B:58:0x00b8, B:59:0x00d1, B:62:0x00de, B:64:0x00e2, B:19:0x002e, B:10:0x0017), top: B:76:0x0001, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007b A[Catch: all -> 0x0014, TRY_ENTER, TryCatch #2 {all -> 0x0014, blocks: (B:3:0x0001, B:5:0x0007, B:7:0x0011, B:11:0x0019, B:13:0x001e, B:16:0x0023, B:18:0x0029, B:21:0x0034, B:24:0x003b, B:25:0x0040, B:39:0x0072, B:41:0x0076, B:44:0x007b, B:46:0x007f, B:48:0x0083, B:49:0x009c, B:51:0x00a0, B:52:0x00ad, B:29:0x0048, B:31:0x004c, B:33:0x0050, B:35:0x0054, B:36:0x006d, B:56:0x00b4, B:58:0x00b8, B:59:0x00d1, B:62:0x00de, B:64:0x00e2, B:19:0x002e, B:10:0x0017), top: B:76:0x0001, inners: #3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized p167liiLIL.IL I11li1(p165lil.InterfaceC1101 r6, p167liiLIL.lLi1LL r7, boolean r8, boolean r9) {
        /*
            Method dump skipped, instruction units count: 257
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p135ii1LI1.C3408il.I11li1(li丨l.丨丨, li丨丨iLIL.l丨Li1LL, boolean, boolean):li丨丨iLIL.I丨L");
    }

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public synchronized boolean m11038I1L11L(InterfaceC1101 interfaceC1101) {
        try {
            String string = interfaceC1101.mo13222Ll1() == null ? interfaceC1101.toString() : interfaceC1101.mo13234LLlI1();
            try {
                lLi1LL lli1llLlLI1 = LlLI1(interfaceC1101);
                IL ilI11L = I11L(lli1llLlLI1);
                if (I1I.f17103ILLIi) {
                    LlLI1.LLL("-> reseting index: " + lli1llLlLI1 + " for path: " + string);
                }
                if (ilI11L == null) {
                    return m11039IIiI(interfaceC1101) != null;
                }
                ilI11L.ILL();
                return true;
            } catch (IOException e) {
                if (I1I.f17103ILLIi) {
                    LlLI1.LLL("-> failed to reset index for path: " + string);
                    e.printStackTrace();
                }
                return false;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public synchronized IL m11039IIiI(InterfaceC1101 interfaceC1101) {
        IL il2;
        try {
            String string = interfaceC1101.mo13222Ll1() == null ? interfaceC1101.toString() : interfaceC1101.mo13234LLlI1();
            try {
                lLi1LL lli1llLlLI1 = LlLI1(interfaceC1101);
                IL ilI11L = I11L(lli1llLlLI1);
                Lil lil = ilI11L == null ? null : ilI11L.f31373ILil;
                if (I1I.f17103ILLIi) {
                    LlLI1.LLL("-> recreating index: " + lli1llLlLI1 + " for path: " + string);
                }
                il2 = new IL(lli1llLlLI1, string, false);
                this.f30754iIilII1.Ilil(lli1llLlLI1, il2);
                il2.f31373ILil = lil;
            } catch (IOException e) {
                if (I1I.f17103ILLIi) {
                    LlLI1.LLL("-> failed to recreate index for path: " + string);
                    e.printStackTrace();
                }
                return null;
            }
        } catch (Throwable th) {
            throw th;
        }
        return il2;
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public synchronized void m11041ILl(InterfaceC1101 interfaceC1101, Integer num) {
        try {
            lLi1LL lli1llLlLI1 = LlLI1(interfaceC1101);
            Object objILil = m11064l().ILil(lli1llLlLI1);
            Integer num2 = objILil == null ? f30750lL : (Integer) objILil;
            if (num2.compareTo(f30749l1Lll) >= 0) {
                return;
            }
            int iCompareTo = num.compareTo(num2);
            if (iCompareTo > 0) {
                i1(lli1llLlLI1, num);
            } else if (iCompareTo < 0 && this.f30754iIilII1.ILil(lli1llLlLI1) == null) {
                m11044L11(lli1llLlLI1, interfaceC1101);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: I丨Ii, reason: contains not printable characters */
    public synchronized void m11042IIi(InterfaceC1101 interfaceC1101) {
        try {
            lLi1LL lli1llLlLI1 = LlLI1(interfaceC1101);
            IL ilI11L = I11L(lli1llLlLI1);
            if (ilI11L != null) {
                ilI11L.f31373ILil = null;
                this.f30754iIilII1.m2530L11I(lli1llLlLI1);
            }
            i1(lli1llLlLI1, f30750lL);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // liLi.I1I
    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public synchronized void mo11043IiL() {
        this.f30752i1 = true;
        super.mo11043IiL();
    }

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final void m11044L11(lLi1LL lli1ll, InterfaceC1101 interfaceC1101) {
        m11048LlIl(lli1ll, interfaceC1101, false);
    }

    public synchronized void LLL(InterfaceC1101 interfaceC1101) {
        File fileMo13259IiL;
        try {
            if (I1I.f17103ILLIi || f16107lIIiIlL) {
                LlLI1.LLL("removing index " + interfaceC1101);
            }
            lLi1LL lli1llLlLI1 = LlLI1(interfaceC1101);
            IL ilI11L = I11L(lli1llLlLI1);
            if (ilI11L != null) {
                ilI11L.f31373ILil = null;
                fileMo13259IiL = ilI11L.I1I();
            } else {
                fileMo13259IiL = null;
            }
            if (fileMo13259IiL == null) {
                fileMo13259IiL = lli1llLlLI1.mo13259IiL();
            }
            if (this.f16110LIl.ILil(lli1llLlLI1) == f30746I1IILIIL) {
                lli1llLlLI1.IL1Iii();
                this.f16115li11.Ilil(interfaceC1101, null);
            } else if (fileMo13259IiL != null && fileMo13259IiL.exists()) {
                if (f16107lIIiIlL) {
                    LlLI1.LLL("removing index file " + fileMo13259IiL);
                }
                fileMo13259IiL.delete();
            }
            this.f30754iIilII1.m2530L11I(lli1llLlLI1);
            if (f30748ill1LI1l) {
                this.f16115li11.m2530L11I(interfaceC1101);
            }
            i1(lli1llLlLI1, null);
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized boolean Lil(InterfaceC1101 interfaceC1101, lLi1LL lli1ll) {
        m11064l().Ilil(lli1ll, f30746I1IILIIL);
        this.f16115li11.Ilil(interfaceC1101, lli1ll);
        if (I11li1(interfaceC1101, lli1ll, true, false) != null) {
            m11054ili11();
            return true;
        }
        lli1ll.IL1Iii();
        this.f16115li11.Ilil(interfaceC1101, null);
        return false;
    }

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final void m11048LlIl(lLi1LL lli1ll, InterfaceC1101 interfaceC1101, boolean z) {
        Object objM10397IlLLl = LlIl.m10397IlLLl(interfaceC1101, true);
        if (objM10397IlLLl == null) {
            return;
        }
        if (I1I.f17103ILLIi) {
            LlLI1.LLL("-> request to rebuild index: " + lli1ll + " path: " + interfaceC1101);
        }
        i1(lli1ll, f30749l1Lll);
        lIiI liiiLL1IL = objM10397IlLLl instanceof File ? LL1IL(objM10397IlLLl, interfaceC1101, null, this, z) : null;
        if (liiiLL1IL != null) {
            m13156Ll1(liiiLL1IL);
        }
    }

    public synchronized lLi1LL LlLI1(InterfaceC1101 interfaceC1101) {
        lLi1LL lli1ll;
        try {
            lli1ll = (lLi1LL) this.f16115li11.ILil(interfaceC1101);
            if (lli1ll == null) {
                String strMo13234LLlI1 = interfaceC1101.mo13234LLlI1();
                CRC32 crc32 = new CRC32();
                crc32.update(strMo13234LLlI1.getBytes());
                String str = String.valueOf(Long.toString(crc32.getValue())) + ".index";
                if (I1I.f17103ILLIi) {
                    LlLI1.LLL("-> index name for " + strMo13234LLlI1 + " is " + str);
                }
                lli1ll = (lLi1LL) m11064l().I1I(new p167liiLIL.I1I(new File(m11045L111(), str)));
                this.f16115li11.Ilil(interfaceC1101, lli1ll);
            }
        } catch (Throwable th) {
            throw th;
        }
        return lli1ll;
    }

    public final synchronized void i1(lLi1LL lli1ll, Integer num) {
        try {
            if (lli1ll == null) {
                throw new IllegalArgumentException();
            }
            m11064l();
            if (num != null) {
                if (num.equals(this.f16110LIl.ILil(lli1ll))) {
                    return;
                } else {
                    this.f16110LIl.Ilil(lli1ll, num);
                }
            } else if (!this.f16110LIl.IL1Iii(lli1ll)) {
                return;
            } else {
                this.f16110LIl.m2530L11I(lli1ll);
            }
            m11049LlLiLL();
            if (I1I.f17103ILLIi) {
                if (num == null) {
                    LlLI1.LLL("-> index state removed for: " + lli1ll);
                } else {
                    String str = "?";
                    if (num == f16108i11i) {
                        str = "SAVED";
                    } else if (num == f30747L1iI1) {
                        str = "UPDATING";
                    } else if (num == f30750lL) {
                        str = "UNKNOWN";
                    } else if (num == f30749l1Lll) {
                        str = "REBUILDING";
                    } else if (num == f30746I1IILIIL) {
                        str = "REUSE";
                    }
                    LlLI1.LLL("-> index state updated to: " + str + " for: " + lli1ll);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void iI() throws Throwable {
        BufferedWriter bufferedWriter;
        Throwable th;
        BufferedWriter bufferedWriter2 = null;
        try {
            try {
                try {
                    bufferedWriter = new BufferedWriter(new FileWriter(this.f16111LlLiLL));
                    try {
                        bufferedWriter.write("INDEX VERSION 1.131");
                        bufferedWriter.write(10);
                        l lVar = this.f16112iILilI;
                        Object[] objArr = lVar.f2071ill;
                        Object[] objArr2 = lVar.f2072;
                        int length = objArr.length;
                        for (int i = 0; i < length; i++) {
                            lLi1LL lli1ll = (lLi1LL) objArr[i];
                            if (lli1ll != null) {
                                bufferedWriter.write(lli1ll.mo13259IiL().getPath());
                                bufferedWriter.write(10);
                                bufferedWriter.write(((InterfaceC1101) objArr2[i]).mo13234LLlI1());
                                bufferedWriter.write(10);
                            }
                        }
                        bufferedWriter.close();
                    } catch (IOException unused) {
                        bufferedWriter2 = bufferedWriter;
                        if (I1I.f17103ILLIi) {
                            LlLI1.m13643iI1iI("Failed to write participant index file names", System.err);
                        }
                        if (bufferedWriter2 != null) {
                            bufferedWriter2.close();
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        if (bufferedWriter != null) {
                            try {
                                bufferedWriter.close();
                            } catch (IOException unused2) {
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    bufferedWriter = bufferedWriter2;
                    th = th3;
                }
            } catch (IOException unused3) {
            }
        } catch (IOException unused4) {
        }
    }

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public final void m11054ili11() throws Throwable {
        BufferedWriter bufferedWriter;
        Throwable th;
        InterfaceC1101 interfaceC1101;
        BufferedWriter bufferedWriter2 = null;
        try {
            try {
                try {
                    bufferedWriter = new BufferedWriter(new FileWriter(this.f30753iI));
                    try {
                        bufferedWriter.write("INDEX VERSION 1.131");
                        bufferedWriter.write(10);
                        l lVar = this.f16110LIl;
                        Object[] objArr = lVar.f2071ill;
                        Object[] objArr2 = lVar.f2072;
                        int length = objArr2.length;
                        for (int i = 0; i < length; i++) {
                            lLi1LL lli1ll = (lLi1LL) objArr[i];
                            if (lli1ll != null && objArr2[i] == f30746I1IILIIL && (interfaceC1101 = (InterfaceC1101) this.f16115li11.m2529IL(lli1ll)) != null) {
                                bufferedWriter.write(lli1ll.toString());
                                bufferedWriter.write(10);
                                bufferedWriter.write(interfaceC1101.mo13234LLlI1());
                                bufferedWriter.write(10);
                            }
                        }
                        bufferedWriter.close();
                    } catch (IOException unused) {
                        bufferedWriter2 = bufferedWriter;
                        if (I1I.f17103ILLIi) {
                            LlLI1.m13643iI1iI("Failed to write saved index file names", System.err);
                        }
                        if (bufferedWriter2 != null) {
                            bufferedWriter2.close();
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        if (bufferedWriter != null) {
                            try {
                                bufferedWriter.close();
                            } catch (IOException unused2) {
                            }
                        }
                        throw th;
                    }
                } catch (IOException unused3) {
                }
            } catch (Throwable th3) {
                bufferedWriter = null;
                th = th3;
            }
        } catch (IOException unused4) {
        }
    }

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final char[][] m11055ill() throws Throwable {
        try {
            File file = new File(m11052LlLLL().mo13234LLlI1(), "javaLikeNames.txt");
            if (!file.exists()) {
                return null;
            }
            char[] cArrILL = llI.ILL(file, null);
            if (cArrILL.length > 0) {
                return ILil.m1962ili11('\n', cArrILL);
            }
        } catch (IOException unused) {
            if (I1I.f17103ILLIi) {
                LlLI1.LLL("Failed to read javaLikeNames file");
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public final void m11059lIlii() {
        iIlLiL(null);
    }

    public void llI(InterfaceC1101 interfaceC1101, IiL iiL, URL url) {
        m11056l1IIi1(interfaceC1101, iiL, url, false);
    }

    public synchronized IL llliI(InterfaceC1101 interfaceC1101, boolean z, boolean z2) {
        lLi1LL lli1llLlLI1 = LlLI1(interfaceC1101);
        if (m11064l().ILil(lli1llLlLI1) != f30749l1Lll) {
            return null;
        }
        return I11li1(interfaceC1101, lli1llLlLI1, z, z2);
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public synchronized lLi1LL m11060llL1ii(InterfaceC1101 interfaceC1101, URL url) {
        lLi1LL lli1ll;
        try {
            lli1ll = (lLi1LL) this.f16115li11.ILil(interfaceC1101);
            if (lli1ll != null) {
                URL urlM13295il = lli1ll.m13295il();
                if (url != null && !url.equals(urlM13295il)) {
                    LLL(interfaceC1101);
                    lli1ll = (lLi1LL) m11064l().I1I(lLi1LL.ILil(url));
                    this.f16115li11.Ilil(interfaceC1101, lli1ll);
                }
            } else if (url != null) {
                lli1ll = (lLi1LL) m11064l().I1I(lLi1LL.ILil(url));
                this.f16115li11.Ilil(interfaceC1101, lli1ll);
            }
        } catch (Throwable th) {
            throw th;
        }
        return lli1ll;
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public synchronized IL m11063lL(InterfaceC1101 interfaceC1101, boolean z, boolean z2) {
        return I11li1(interfaceC1101, LlLI1(interfaceC1101), z, z2);
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public void m11065(p274Il1.I1I i1i, p274Il1.lLi1LL lli1ll, IL il2, InterfaceC1101 interfaceC1101) {
        try {
            i1i.m17117L11I(il2);
            lli1ll.IL1Iii(i1i, interfaceC1101);
        } finally {
            i1i.m17117L11I(null);
        }
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public IL[] m110671(lLi1LL[] lli1llArr, p165lil.llI lli2) {
        int length = lli1llArr.length;
        IL[] ilArr = new IL[length];
        if (this.f16109I) {
            this.f16109I = m11066LLlI1();
        }
        int i = 0;
        for (lLi1LL lli1ll : lli1llArr) {
            if (lli2 != null && lli2.isCanceled()) {
                throw new OperationCanceledException();
            }
            IL ilI11L = I11L(lli1ll);
            if (ilI11L == null) {
                InterfaceC1101 interfaceC1101 = (InterfaceC1101) this.f16115li11.m2529IL(lli1ll);
                if (interfaceC1101 != null) {
                    ilI11L = I11li1(interfaceC1101, lli1ll, true, false);
                    if (ilI11L != null && this.f16109I && !ilI11L.m13291lLi1LL()) {
                        File fileI1I = ilI11L.I1I();
                        if (fileI1I.exists()) {
                            if (f16107lIIiIlL) {
                                LlLI1.LLL("Change in javaLikeNames - removing index file for " + interfaceC1101);
                            }
                            fileI1I.delete();
                        }
                        this.f30754iIilII1.Ilil(lli1ll, null);
                        m11044L11(lli1ll, interfaceC1101);
                        ilI11L = null;
                    }
                } else if (lli1ll.ILL() && lli1ll.Ilil()) {
                    try {
                        InterfaceC1101 interfaceC1101M11058lIII = m11058lIII(lli1ll);
                        if (interfaceC1101M11058lIII != null) {
                            IL il2 = new IL(lli1ll, interfaceC1101M11058lIII.mo13234LLlI1(), true);
                            try {
                                this.f30754iIilII1.Ilil(lli1ll, il2);
                            } catch (IOException unused) {
                            }
                            ilI11L = il2;
                        }
                    } catch (IOException unused2) {
                    }
                }
            }
            if (ilI11L != null) {
                ilArr[i] = ilI11L;
                i++;
            }
        }
        if (this.f16109I) {
            m11046LIl();
            this.f16109I = false;
        }
        if (i >= length) {
            return ilArr;
        }
        IL[] ilArr2 = new IL[i];
        System.arraycopy(ilArr, 0, ilArr2, 0, i);
        return ilArr2;
    }

    /* JADX INFO: renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    private boolean m11037iILLl(String str) {
        return str != null && str.endsWith("jrt-fs.jar");
    }

    @Override // liLi.I1I
    public String ILL() {
        return L11I.f31658lI1I1;
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public final File m11045L111() {
        return new File(m11052LlLLL().mo13234LLlI1());
    }

    /* JADX INFO: renamed from: LI丨丨l丨l, reason: contains not printable characters */
    public final void m11047LIll() {
        try {
            char[][] cArrM1962ili11 = ILil.m1962ili11('\n', llI.ILL(this.f30753iI, null));
            if (cArrM1962ili11.length < 3 || !"INDEX VERSION 1.131".equals(new String(cArrM1962ili11[0]))) {
                return;
            }
            int length = cArrM1962ili11.length - 1;
            for (int i = 1; i < length; i += 2) {
                lLi1LL lli1llILil = lLi1LL.ILil(new URL(new String(cArrM1962ili11[i])));
                if (lli1llILil != null) {
                    this.f16115li11.Ilil(new p165lil.LlIl(new String(cArrM1962ili11[i + 1])), lli1llILil);
                    this.f16110LIl.Ilil(lli1llILil, f30746I1IILIIL);
                }
            }
        } catch (IOException unused) {
            if (I1I.f17103ILLIi) {
                LlLI1.LLL("Failed to read saved index file names");
            }
        }
    }

    public final lIiI LL1IL(Object obj, InterfaceC1101 interfaceC1101, lLi1LL lli1ll, C3408il c3408il, boolean z) {
        return m11037iILLl(((File) obj).getName()) ? new IL(interfaceC1101, lli1ll, this, z) : new I1I(interfaceC1101, lli1ll, this, z);
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public final void m11049LlLiLL() {
        l lVar = this.f16110LIl;
        Object[] objArr = lVar.f2071ill;
        Object[] objArr2 = lVar.f2072;
        int length = objArr2.length;
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            if (((lLi1LL) objArr[i2]) != null && objArr2[i2] == f16108i11i) {
                i++;
            }
        }
        char[][] cArr = new char[i][];
        int length2 = objArr2.length;
        int i3 = 0;
        for (int i4 = 0; i4 < length2; i4++) {
            lLi1LL lli1ll = (lLi1LL) objArr[i4];
            if (lli1ll != null && objArr2[i4] == f16108i11i) {
                cArr[i3] = lli1ll.mo13263lLi1LL().toCharArray();
                i3++;
            }
        }
        this.f16113iiIIi11.Ilil(cArr);
    }

    @Override // liLi.I1I
    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public void mo11051L11I(long j) throws Throwable {
        if (j <= 1000 || !this.f30752i1) {
            return;
        }
        m11062li11();
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public final InterfaceC1101 m11052LlLLL() {
        InterfaceC1101 interfaceC1101 = this.f16114ili11;
        if (interfaceC1101 != null) {
            return interfaceC1101;
        }
        I1L11L.m14424Ll1();
        throw null;
    }

    public void iIlLiL(p165lil.llI lli2) {
        if (f16107lIIiIlL) {
            LlLI1.LLL("Deleting index files");
        }
        this.f16113iiIIi11.ILil();
        iIi1(null, lli2);
    }

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public void m11056l1IIi1(InterfaceC1101 interfaceC1101, IiL iiL, URL url, boolean z) {
        if (url != null) {
            if (f30748ill1LI1l) {
                lLi1LL lli1llM11060llL1ii = m11060llL1ii(interfaceC1101, url);
                if (!z) {
                    lli1llM11060llL1ii.Ilil();
                }
            } else {
                lLi1LL.ILil(url);
            }
        }
        I1L11L.m14424Ll1();
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public final InterfaceC1101 m11058lIII(lLi1LL lli1ll) throws Throwable {
        if (this.f16112iILilI == null) {
            m11068();
        }
        return (InterfaceC1101) this.f16112iILilI.ILil(lli1ll);
    }

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public void m11061lliiI1(String str, InterfaceC1101 interfaceC1101) {
        m13156Ll1(new llL1ii(str, interfaceC1101, this));
    }

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public void m11062li11() throws Throwable {
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            for (Object obj : this.f30754iIilII1.f2072) {
                IL il2 = (IL) obj;
                if (il2 != null) {
                    arrayList.add(il2);
                }
            }
        }
        int size = arrayList.size();
        boolean z = true;
        for (int i = 0; i < size; i++) {
            IL il3 = (IL) arrayList.get(i);
            Lil lil = il3.f31373ILil;
            if (lil != null) {
                try {
                    lil.IL1Iii();
                    if (il3.Ilil()) {
                        if (lil.m10999IL()) {
                            try {
                                try {
                                    m11040ILLIi(il3);
                                } finally {
                                }
                            } catch (IOException e) {
                                if (I1I.f17103ILLIi) {
                                    LlLI1.m13643iI1iI("-> got the following exception while saving:", System.err);
                                    e.printStackTrace();
                                }
                                lil.m11000lLi1LL();
                                z = false;
                            }
                        } else {
                            z = false;
                        }
                    }
                } finally {
                    lil.I1I();
                }
            }
        }
        if (this.f16112iILilI != null && this.f30751I1) {
            iI();
            this.f30751I1 = false;
        }
        this.f30752i1 = !z;
    }

    @Override // liLi.I1I
    public String toString() {
        StringBuffer stringBuffer = new StringBuffer(10);
        stringBuffer.append(super.toString());
        stringBuffer.append("In-memory indexes:\n");
        int i = 0;
        for (Object obj : this.f30754iIilII1.f2072) {
            IL il2 = (IL) obj;
            if (il2 != null) {
                i++;
                stringBuffer.append(i);
                stringBuffer.append(" - ");
                stringBuffer.append(il2.toString());
                stringBuffer.append('\n');
            }
        }
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public final l m11064l() throws Throwable {
        l lVar = this.f16110LIl;
        if (lVar != null) {
            return lVar;
        }
        this.f16110LIl = new l();
        File fileM11045L111 = m11045L111();
        char[][] cArrI1I = this.f16113iiIIi11.I1I(null);
        if (cArrI1I != null) {
            int length = cArrI1I.length;
            for (int i = 1; i < length; i++) {
                char[] cArr = cArrI1I[i];
                if (cArr.length > 0) {
                    p167liiLIL.I1I i1i = new p167liiLIL.I1I(new File(fileM11045L111, String.valueOf(cArr)));
                    if (I1I.f17103ILLIi) {
                        LlLI1.LLL("Reading saved index file " + i1i);
                    }
                    this.f16110LIl.Ilil(i1i, f16108i11i);
                }
            }
        } else {
            m11046LIl();
            this.f16109I = false;
            m11059lIlii();
        }
        m11047LIll();
        return this.f16110LIl;
    }

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final void m11068() throws Throwable {
        l lVar = new l(3);
        try {
            char[] cArrILL = llI.ILL(this.f16111LlLiLL, null);
            if (cArrILL.length > 0) {
                char[][] cArrM1962ili11 = ILil.m1962ili11('\n', cArrILL);
                if (cArrM1962ili11.length >= 3 && "INDEX VERSION 1.131".equals(new String(cArrM1962ili11[0]))) {
                    int length = cArrM1962ili11.length - 1;
                    for (int i = 1; i < length; i += 2) {
                        lVar.Ilil(new p167liiLIL.I1I(new File(new String(cArrM1962ili11[i])), true), new p165lil.LlIl(new String(cArrM1962ili11[i + 1])));
                    }
                }
            }
        } catch (IOException unused) {
            if (I1I.f17103ILLIi) {
                LlLI1.LLL("Failed to read participant index file names");
            }
        }
        this.f16112iILilI = lVar;
    }

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public void m11040ILLIi(IL il2) {
        if (il2.Ilil()) {
            if (I1I.f17103ILLIi) {
                LlLI1.LLL("-> saving index " + il2.m13286IL());
            }
            il2.m13288Ll1();
        }
        synchronized (this) {
            try {
                p165lil.LlIl llIl2 = new p165lil.LlIl(il2.f31372IL1Iii);
                int i = this.f17106L11;
                if (i > this.f17111) {
                    while (i > this.f17111) {
                        liLi.ILil iLil = this.f17109ill[i];
                        if ((iLil instanceof lIiI) && ((lIiI) iLil).f30745ILil.equals(llIl2)) {
                            return;
                        } else {
                            i--;
                        }
                    }
                }
                i1(LlLI1(llIl2), f16108i11i);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public final void m11046LIl() throws Throwable {
        int i;
        String strMo13234LLlI1 = m11052LlLLL().mo13234LLlI1();
        BufferedWriter bufferedWriter = null;
        try {
            try {
                try {
                    char[][] cArrM13647lIiI = LlLI1.m13647lIiI();
                    int length = cArrM13647lIiI.length;
                    int i2 = 0;
                    if (length > 1) {
                        char[][] cArr = new char[length][];
                        System.arraycopy(cArrM13647lIiI, 0, cArr, 0, length);
                        LlLI1.m13635L11(cArr);
                        cArrM13647lIiI = cArr;
                    }
                    BufferedWriter bufferedWriter2 = new BufferedWriter(new FileWriter(new File(strMo13234LLlI1, "javaLikeNames.txt")));
                    while (true) {
                        i = length - 1;
                        if (i2 >= i) {
                            break;
                        }
                        try {
                            bufferedWriter2.write(cArrM13647lIiI[i2]);
                            bufferedWriter2.write(10);
                            i2++;
                        } catch (IOException unused) {
                            bufferedWriter = bufferedWriter2;
                            if (I1I.f17103ILLIi) {
                                LlLI1.m13643iI1iI("Failed to write javaLikeNames file", System.err);
                            }
                            if (bufferedWriter != null) {
                                bufferedWriter.close();
                                return;
                            }
                            return;
                        } catch (Throwable th) {
                            bufferedWriter = bufferedWriter2;
                            th = th;
                            if (bufferedWriter != null) {
                                try {
                                    bufferedWriter.close();
                                } catch (IOException unused2) {
                                }
                            }
                            throw th;
                        }
                    }
                    if (length > 0) {
                        bufferedWriter2.write(cArrM13647lIiI[i]);
                    }
                    bufferedWriter2.close();
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (IOException unused3) {
            }
        } catch (IOException unused4) {
        }
    }

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public void m11050L1l(lIlii lilii, InterfaceC1101 interfaceC1101, char[][] cArr, char[][] cArr2) {
        lilii.L1iI1();
        if (this.f17106L11 > this.f17111 && m13157iILLL1(new L11I(null, this))) {
            return;
        }
        m13156Ll1(new ILil(interfaceC1101, null, cArr, cArr2, this));
    }

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public void m11053iI1iI(lIlii lilii, InterfaceC1101 interfaceC1101, char[][] cArr, char[][] cArr2) {
        lilii.L1iI1();
        if (this.f17106L11 > this.f17111 && m13157iILLL1(new L11I(null, this))) {
            return;
        }
        m13156Ll1(new LlLI1(interfaceC1101, cArr, cArr2, null, this));
    }

    public final void iIi1(C1 c1, p165lil.llI lli2) {
        File[] fileArrListFiles = m11045L111().listFiles();
        if (fileArrListFiles != null) {
            iIilII1 iiilii1M13242il = iIilII1.m13242il(lli2, fileArrListFiles.length);
            int length = fileArrListFiles.length;
            for (int i = 0; i < length; i++) {
                iiilii1M13242il.iIi1(1);
                String absolutePath = fileArrListFiles[i].getAbsolutePath();
                if ((c1 == null || !c1.I1I(new p167liiLIL.I1I(fileArrListFiles[i]))) && absolutePath.regionMatches(true, absolutePath.length() - 6, ".index", 0, 6)) {
                    if (I1I.f17103ILLIi || f16107lIIiIlL) {
                        LlLI1.LLL("Deleting index file " + fileArrListFiles[i]);
                    }
                    fileArrListFiles[i].delete();
                }
            }
        }
    }

    public void iIilII1(IL il2) {
        if (il2.Ilil()) {
            if (I1I.f17103ILLIi) {
                LlLI1.LLL("-> saving pre-build index " + il2.m13286IL());
            }
            il2.m13288Ll1();
        }
        synchronized (this) {
            i1(il2.m13286IL(), f30746I1IILIIL);
        }
    }

    @Override // liLi.I1I
    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public void mo11057lIiI() {
        super.mo11057lIiI();
        synchronized (this) {
            try {
                if (this.f30754iIilII1 != null) {
                    this.f30754iIilII1 = new l();
                    this.f16110LIl = null;
                }
                this.f16115li11 = new l();
                this.f16114ili11 = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public final boolean m11066LLlI1() throws Throwable {
        char[][] cArrM13647lIiI = LlLI1.m13647lIiI();
        int length = cArrM13647lIiI.length;
        char[][] cArrM11055ill = m11055ill();
        if (cArrM11055ill == null) {
            if (I1I.f17103ILLIi && length != 1) {
                LlLI1.m13643iI1iI("No Java like names found and there is atleast one non-default javaLikeName", System.err);
            }
            if (length == 1) {
                return false;
            }
            return true;
        }
        if (length != cArrM11055ill.length) {
            if (I1I.f17103ILLIi) {
                LlLI1.m13643iI1iI("Java like names have changed", System.err);
            }
            return true;
        }
        if (length > 1) {
            char[][] cArr = new char[length][];
            System.arraycopy(cArrM13647lIiI, 0, cArr, 0, length);
            LlLI1.m13635L11(cArr);
            cArrM13647lIiI = cArr;
        }
        for (int i = 0; i < length; i++) {
            if (!ILil.I11li1(cArrM13647lIiI[i], cArrM11055ill[i])) {
                if (I1I.f17103ILLIi) {
                    LlLI1.m13643iI1iI("Java like names have changed", System.err);
                }
                return true;
            }
        }
        return false;
    }
}
