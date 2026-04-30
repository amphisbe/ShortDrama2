package Il1iLLi;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.io.IOUtils;
import org.greenrobot.eclipse.jdt.internal.compiler.env.IIi;
import org.greenrobot.eclipse.jdt.internal.compiler.env.L11I;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.BinaryTypeBinding;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.C3742il;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.lIiI;

/* JADX INFO: renamed from: Il1iLLi.丨丨丨1丨, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class C11931 extends lIlIl {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil f21713I1I;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public IIi f21714ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public boolean f21715Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public C3742il f525IL;

    public C11931(C3742il c3742il) {
        this.f525IL = c3742il;
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public static void m957llL1ii(LL ll2, String str) {
        InputStream inputStream;
        ZipFile zipFile = null;
        try {
            try {
                try {
                    File file = new File(str);
                    if (file.exists()) {
                        String strValueOf = String.valueOf(ll2.mo549IIi());
                        String str2 = String.valueOf(strValueOf.replace(FilenameUtils.EXTENSION_SEPARATOR, IOUtils.DIR_SEPARATOR_UNIX)) + ".eea";
                        if (file.isDirectory()) {
                            inputStream = new FileInputStream(String.valueOf(str) + IOUtils.DIR_SEPARATOR_UNIX + str2);
                        } else {
                            ZipFile zipFile2 = new ZipFile(str);
                            try {
                                ZipEntry entry = zipFile2.getEntry(str2);
                                if (entry == null) {
                                    zipFile2.close();
                                    return;
                                } else {
                                    inputStream = zipFile2.getInputStream(entry);
                                    zipFile = zipFile2;
                                }
                            } catch (FileNotFoundException unused) {
                                zipFile = zipFile2;
                                if (zipFile == null) {
                                    return;
                                }
                                zipFile.close();
                                return;
                            } catch (IOException e) {
                                e = e;
                                zipFile = zipFile2;
                                ll2.f419lilli.mo559IlL1ll1().iIi1(LlIII.I11L.I1I(LlIII.I11L.f23129ILL, new String[]{String.valueOf(ll2.iIi1()), str, e.getMessage()}));
                                if (zipFile == null) {
                                    return;
                                }
                                zipFile.close();
                                return;
                            } catch (Throwable th) {
                                th = th;
                                zipFile = zipFile2;
                                if (zipFile != null) {
                                    try {
                                        zipFile.close();
                                    } catch (IOException unused2) {
                                    }
                                }
                                throw th;
                            }
                        }
                        LlLI1(ll2, new LlILli11.Ll1(inputStream, strValueOf), ll2.f407IilL);
                    }
                    if (zipFile != null) {
                        zipFile.close();
                    }
                } catch (FileNotFoundException unused3) {
                } catch (IOException e2) {
                    e = e2;
                }
            } catch (IOException unused4) {
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // Il1iLLi.lIlIl
    public boolean Ilil(C0018 c0018) {
        return false;
    }

    @Override // Il1iLLi.lIlIl
    /* JADX INFO: renamed from: 丨il */
    public boolean mo783il(org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILil iLil) {
        return false;
    }

    public final C11931 I11li1() {
        C11931 c11931 = new C11931(this.f21713I1I, this.f21715Ilil, this.f21714ILil);
        this.f21713I1I = null;
        this.f21715Ilil = false;
        return c11931;
    }

    @Override // Il1iLLi.lIlIl
    /* JADX INFO: renamed from: I丨iL */
    public boolean mo777IiL(IliLL1i iliLL1i) {
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lilIIi1 = iliLL1i.f381Lilil;
        C11931 c11931I11li1 = I11li1();
        if (lilIIi1 != null) {
            try {
                lilIIi1 = iIi1(c11931I11li1.f21714ILil.mo2549IiL(), lilIIi1);
            } catch (Throwable th) {
                iIlLiL(c11931I11li1);
                throw th;
            }
        }
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil = lilIIi1;
        L11I[] l11iArrMo2547ILl = c11931I11li1.f21714ILil.mo2547ILl(-1, false);
        if (this.f21715Ilil || l11iArrMo2547ILl != IIi.f32383IL1Iii) {
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr = iliLL1i.f380LLi1;
            if (l11iArrMo2547ILl != IIi.f32383IL1Iii) {
                this.f21713I1I = this.f525IL.m14926iI1iI(iliLL1i.f376IIL, iliLL1i.f382LlI1, lil, lilArr, iliLL1i.f378LLil1iI, BinaryTypeBinding.m14715il(l11iArrMo2547ILl, this.f525IL, null));
            } else {
                this.f21713I1I = this.f525IL.LLL(iliLL1i.f376IIL, iliLL1i.f382LlI1, lil, lilArr, iliLL1i.f378LLil1iI);
            }
        }
        iIlLiL(c11931I11li1);
        return false;
    }

    @Override // Il1iLLi.lIlIl
    /* JADX INFO: renamed from: Ll丨1 */
    public boolean mo778Ll1(AbstractC3741ILl abstractC3741ILl) {
        L11I[] l11iArrMo2547ILl = this.f21714ILil.mo2547ILl(abstractC3741ILl.f18423lilIL, false);
        if (l11iArrMo2547ILl != IIi.f32383IL1Iii) {
            C3742il c3742il = this.f525IL;
            this.f21713I1I = c3742il.m14957lL(abstractC3741ILl, BinaryTypeBinding.m14715il(l11iArrMo2547ILl, c3742il, null));
        }
        return false;
    }

    public final org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil iIi1(IIi iIi, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil) {
        if (iIi != IIi.f32384ILil) {
            this.f21714ILil = iIi;
            lIlIl.ILil(this, lil);
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil2 = this.f21713I1I;
            if (lil2 != null) {
                this.f21715Ilil = true;
                this.f21713I1I = null;
                return lil2;
            }
        }
        return lil;
    }

    public final void iIlLiL(C11931 c11931) {
        this.f21715Ilil = c11931.f21715Ilil;
        this.f21714ILil = c11931.f21714ILil;
    }

    public C11931(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil, boolean z, IIi iIi) {
        this.f21713I1I = lil;
        this.f21715Ilil = z;
        this.f21714ILil = iIi;
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static void m956ILl(LlLLL llLLL, LlILli11.Ll1 ll1, C3742il c3742il) {
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil;
        char[] cArrM717l1IIi1 = llLLL.m717l1IIi1();
        if (cArrM717l1IIi1 == null && (lil = llLLL.f473ILlLl) != null) {
            cArrM717l1IIi1 = lil.Li();
        }
        IIi iIiILil = ll1.ILil(llLLL.f474II, cArrM717l1IIi1, c3742il);
        C11931 c11931 = new C11931(c3742il);
        if (c11931.m958lIlii(iIiILil)) {
            llLLL.f473ILlLl = c11931.m959lL(llLLL.f473ILlLl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.class);
        }
    }

    public static void Lil(I1L11L i1l11l, LlILli11.Ll1 ll1, C3742il c3742il) {
        char[] cArrM481IIi = i1l11l.m481IIi();
        if (cArrM481IIi == null) {
            cArrM481IIi = i1l11l.m514IillIi();
        }
        IIi iIiI1I = ll1.I1I(i1l11l.f360ILlLl, cArrM481IIi, c3742il);
        if (iIiI1I != null && iIiI1I != IIi.f32384ILil) {
            C11931 c11931 = new C11931(c3742il);
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1[] llLI1Arr = i1l11l.f21546Il1;
            for (short s = 0; s < llLI1Arr.length; s = (short) (s + 1)) {
                if (c11931.m958lIlii(iIiI1I.mo2553lLi1LL(false, s))) {
                    llLI1Arr[s] = (org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1) c11931.m959lL(llLI1Arr[s], org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1.class);
                }
            }
            if (!i1l11l.i1() && c11931.m958lIlii(iIiI1I.IL1Iii())) {
                i1l11l.f361II = c11931.m959lL(i1l11l.f361II, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.class);
            }
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr = i1l11l.f21547LLl;
            for (short s2 = 0; s2 < lilArr.length; s2 = (short) (s2 + 1)) {
                if (c11931.m958lIlii(iIiI1I.I1I(s2))) {
                    lilArr[s2] = c11931.m959lL(lilArr[s2], org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.class);
                }
            }
        }
    }

    public static void LlLI1(LL ll2, LlILli11.Ll1 ll1, C3742il c3742il) {
        IIi iIiM2591IL = ll1.m2591IL(c3742il);
        if (iIiM2591IL != null && iIiM2591IL != IIi.f32384ILil) {
            C11931 c11931 = new C11931(c3742il);
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1[] llLI1ArrMo636iiLL = ll2.mo636iiLL();
            for (int i = 0; i < llLI1ArrMo636iiLL.length; i++) {
                if (c11931.m958lIlii(iIiM2591IL.mo2553lLi1LL(true, i))) {
                    llLI1ArrMo636iiLL[i] = (org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1) c11931.m959lL(llLI1ArrMo636iiLL[i], org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1.class);
                }
            }
        }
        ll2.f412II = ll1;
    }

    @Override // Il1iLLi.lIlIl
    public boolean ILL(lIiI liii) {
        C11931 c11931I11li1 = I11li1();
        try {
            L11I[] l11iArrMo2547ILl = this.f21714ILil.mo2547ILl(liii.f18423lilIL, false);
            ILil[] iLilArrM14715il = org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f18364Ill;
            if (l11iArrMo2547ILl != IIi.f32383IL1Iii) {
                iLilArrM14715il = BinaryTypeBinding.m14715il(l11iArrMo2547ILl, this.f525IL, null);
                this.f21715Ilil = true;
            }
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArrMo14858ii1 = liii.mo14858ii1();
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr = new org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[lilArrMo14858ii1.length];
            for (int i = 0; i < lilArrMo14858ii1.length; i++) {
                lilArr[i] = iIi1(c11931I11li1.f21714ILil.mo2551iILLL1(i), lilArrMo14858ii1[i]);
            }
            if (this.f21715Ilil) {
                this.f21713I1I = this.f525IL.m14935ill(liii.ilii(), lilArr, liii.mo764lliiI1(), iLilArrM14715il);
            }
            iIlLiL(c11931I11li1);
            return false;
        } catch (Throwable th) {
            iIlLiL(c11931I11li1);
            throw th;
        }
    }

    @Override // Il1iLLi.lIlIl
    /* JADX INFO: renamed from: L丨1丨1丨I */
    public boolean mo779L11I(org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL1Iii iL1Iii) {
        C11931 c11931I11li1 = I11li1();
        try {
            int i = iL1Iii.f32411iIL;
            ILil[][] iLilArr = new ILil[i][];
            IIi iIiMo2550Ll1 = this.f21714ILil;
            for (int i2 = 0; i2 < i; i2++) {
                L11I[] l11iArrMo2547ILl = iIiMo2550Ll1.mo2547ILl(iL1Iii.f18423lilIL, false);
                if (l11iArrMo2547ILl != IIi.f32383IL1Iii) {
                    iLilArr[i2] = BinaryTypeBinding.m14715il(l11iArrMo2547ILl, this.f525IL, null);
                    this.f21715Ilil = true;
                } else {
                    iLilArr[i2] = org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f18364Ill;
                }
                iIiMo2550Ll1 = iIiMo2550Ll1.mo2550Ll1();
            }
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lilIIi1 = iIi1(iIiMo2550Ll1, iL1Iii.IL1());
            if (this.f21715Ilil) {
                this.f21713I1I = this.f525IL.m149611(lilIIi1, i, IL1Iii.m536l(iLilArr));
            }
            return false;
        } finally {
            iIlLiL(c11931I11li1);
        }
    }

    @Override // Il1iLLi.lIlIl
    /* JADX INFO: renamed from: iI丨LLL1 */
    public boolean mo780iILLL1(iil1 iil1Var) {
        return mo778Ll1(iil1Var);
    }

    @Override // Il1iLLi.lIlIl
    /* JADX INFO: renamed from: lIi丨I */
    public boolean mo781lIiI(org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1 llLI1) {
        return mo778Ll1(llLI1);
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public boolean m958lIlii(IIi iIi) {
        IL1Iii();
        this.f21713I1I = null;
        this.f21715Ilil = false;
        this.f21714ILil = iIi;
        if (iIi == IIi.f32384ILil) {
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil m959lL(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil, Class cls) {
        lIlIl.ILil(this, lil);
        if (cls.isInstance(this.f21713I1I)) {
            return (org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil) cls.cast(this.f21713I1I);
        }
        return lil;
    }
}
