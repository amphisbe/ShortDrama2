package LlILli11;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import org.apache.commons.io.IOUtils;
import org.greenrobot.eclipse.jdt.internal.compiler.env.IIi;
import org.greenrobot.eclipse.jdt.internal.compiler.env.InterfaceC3737ILl;
import org.greenrobot.eclipse.jdt.internal.compiler.env.L11I;
import org.greenrobot.eclipse.jdt.internal.compiler.env.Ll1;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.BinaryTypeBinding;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.C3742il;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.TypeConstants;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class ILL implements org.greenrobot.eclipse.jdt.internal.compiler.env.Lil {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public boolean f2097L11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public org.greenrobot.eclipse.jdt.internal.compiler.env.Lil f2098ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public Ll1 f2099;

    public interface IL1Iii {
        ZipFile IL1Iii();
    }

    public ILL(org.greenrobot.eclipse.jdt.internal.compiler.env.Lil lil, Ll1 ll1) {
        if (lil == null) {
            throw new NullPointerException("toDecorate");
        }
        this.f2098ill = lil;
        this.f2099 = ll1;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static ZipFile m2565IiL(String str, IL1Iii iL1Iii) {
        File file = new File(str);
        if (file.isFile()) {
            return iL1Iii != null ? iL1Iii.IL1Iii() : new ZipFile(file);
        }
        return null;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static Ll1 m2566iILLL1(String str, String str2, ZipFile zipFile) {
        String str3 = String.valueOf(str2) + ".eea";
        if (zipFile == null) {
            File file = new File(str);
            if (file.isDirectory()) {
                try {
                    return new Ll1(new FileInputStream(String.valueOf(file.getAbsolutePath()) + IOUtils.DIR_SEPARATOR_UNIX + str3), str2);
                } catch (FileNotFoundException unused) {
                    return null;
                }
            }
        } else {
            ZipEntry entry = zipFile.getEntry(str3);
            if (entry != null) {
                return new Ll1(zipFile.getInputStream(entry), str2);
            }
        }
        return null;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.Lil
    public char[] I11li1() {
        return this.f2098ill.I11li1();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.Lil
    public org.greenrobot.eclipse.jdt.internal.compiler.env.LlLI1[] I1I() {
        return this.f2098ill.I1I();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.Lil
    public long ILil() {
        return this.f2098ill.ILil();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.Lil
    public boolean Ilil() {
        return this.f2098ill.Ilil();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.Lil
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public char[] mo2567IL() {
        return this.f2098ill.mo2567IL();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.Lil
    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public IIi mo2568LlLLL(IIi iIi, Object obj, C3742il c3742il) {
        Ll1 ll1;
        if (iIi != IIi.f32384ILil || (ll1 = this.f2099) == null) {
            return iIi;
        }
        if (obj == null) {
            return ll1.m2591IL(c3742il);
        }
        if (obj instanceof org.greenrobot.eclipse.jdt.internal.compiler.env.ILL) {
            org.greenrobot.eclipse.jdt.internal.compiler.env.ILL ill = (org.greenrobot.eclipse.jdt.internal.compiler.env.ILL) obj;
            char[] cArrMo2607IL = ill.mo2607IL();
            if (cArrMo2607IL == null) {
                cArrMo2607IL = ill.getTypeName();
            }
            return this.f2099.ILil(ill.getName(), cArrMo2607IL, c3742il);
        }
        if (!(obj instanceof Ll1)) {
            return iIi;
        }
        Ll1 ll12 = (Ll1) obj;
        char[] cArrMo2615IL = ll12.mo2615IL();
        if (cArrMo2615IL == null) {
            cArrMo2615IL = ll12.mo2622iILLl();
        }
        return this.f2099.I1I(ll12.mo2614I() ? TypeConstants.f32553ilii : ll12.getSelector(), cArrMo2615IL, c3742il);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.Lil
    public L11I[] getAnnotations() {
        return this.f2098ill.getAnnotations();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.Lil
    public org.greenrobot.eclipse.jdt.internal.compiler.env.ILL[] getFields() {
        return this.f2098ill.getFields();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.iIi1
    public char[] getFileName() {
        return this.f2098ill.getFileName();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.Lil
    public Ll1[] getMethods() {
        return this.f2098ill.getMethods();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.lL
    public int getModifiers() {
        return this.f2098ill.getModifiers();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.Lil
    public char[] getModule() {
        return this.f2098ill.getModule();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.Lil
    public char[] getName() {
        return this.f2098ill.getName();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.Lil
    /* JADX INFO: renamed from: i丨ILiiLl, reason: contains not printable characters */
    public BinaryTypeBinding.ExternalAnnotationStatus mo2569iILiiLl() {
        return this.f2099 == null ? this.f2097L11 ? BinaryTypeBinding.ExternalAnnotationStatus.FROM_SOURCE : BinaryTypeBinding.ExternalAnnotationStatus.NO_EEA_FILE : BinaryTypeBinding.ExternalAnnotationStatus.TYPE_IS_ANNOTATED;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.Lil
    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public char[] mo2570l1IIi1() {
        return this.f2098ill.mo2570l1IIi1();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.Lil
    public char[] lI1I1() {
        return this.f2098ill.lI1I1();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.Lil
    public char[][][] lL() {
        return this.f2098ill.lL();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.Lil
    /* JADX INFO: renamed from: l丨, reason: contains not printable characters */
    public char[][] mo2571l() {
        return this.f2098ill.mo2571l();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.Lil
    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public boolean mo2572lLi1LL() {
        return this.f2098ill.mo2572lLi1LL();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.Lil
    /* JADX INFO: renamed from: 丨1, reason: contains not printable characters */
    public char[] mo25731() {
        return this.f2098ill.mo25731();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.Lil
    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public boolean mo2574il() {
        return this.f2098ill.mo2574il();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.Lil
    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public InterfaceC3737ILl[] mo2575lL() {
        return this.f2098ill.mo2575lL();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.Lil
    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public char[] mo2576() {
        return this.f2098ill.mo2576();
    }

    public static org.greenrobot.eclipse.jdt.internal.compiler.env.Lil IL1Iii(org.greenrobot.eclipse.jdt.internal.compiler.env.Lil lil, String str, String str2, ZipFile zipFile) {
        Ll1 ll1M2566iILLL1 = m2566iILLL1(str, str2, zipFile);
        if (ll1M2566iILLL1 == null) {
            return lil;
        }
        return new ILL(lil, ll1M2566iILLL1);
    }

    public ILL(org.greenrobot.eclipse.jdt.internal.compiler.env.Lil lil, boolean z) {
        if (lil != null) {
            this.f2097L11 = z;
            this.f2098ill = lil;
            return;
        }
        throw new NullPointerException("toDecorate");
    }
}
