package p044LI1l;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.Locale;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import lILi1lLl.iILLL1;
import org.apache.commons.io.IOUtils;
import p044LI1l.IiL;
import p116il1L.AbstractC3393il;

/* JADX INFO: renamed from: LI1丨l.L丨1丨1丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class L11I implements I1I {

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static final Charset f1284IL = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public IiL f22405I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final File f22406IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final int f22407ILil;

    /* JADX INFO: renamed from: LI1丨l.L丨1丨1丨I$IL1Iii */
    public class IL1Iii implements IiL.IL {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ byte[] f22409IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ int[] f22410ILil;

        public IL1Iii(byte[] bArr, int[] iArr) {
            this.f22409IL1Iii = bArr;
            this.f22410ILil = iArr;
        }

        @Override // p044LI1l.IiL.IL
        public void IL1Iii(InputStream inputStream, int i) throws IOException {
            try {
                inputStream.read(this.f22409IL1Iii, this.f22410ILil[0], i);
                int[] iArr = this.f22410ILil;
                iArr[0] = iArr[0] + i;
            } finally {
                inputStream.close();
            }
        }
    }

    /* JADX INFO: renamed from: LI1丨l.L丨1丨1丨I$ILil */
    public static class ILil {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final byte[] f22411IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final int f22412ILil;

        public ILil(byte[] bArr, int i) {
            this.f22411IL1Iii = bArr;
            this.f22412ILil = i;
        }
    }

    @Override // p044LI1l.I1I
    /* JADX INFO: renamed from: I丨L */
    public void mo1822IL() {
        AbstractC3393il.m10663lLi1LL(this.f22405I1I, "There was a problem closing the Crashlytics log file.");
        this.f22405I1I = null;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final void m1853IiL() {
        if (this.f22405I1I == null) {
            try {
                this.f22405I1I = new IiL(this.f22406IL1Iii);
            } catch (IOException e) {
                iILLL1.m12885lLi1LL().Ilil("Could not open log file: " + this.f22406IL1Iii, e);
            }
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final ILil m1854iILLL1() {
        if (!this.f22406IL1Iii.exists()) {
            return null;
        }
        m1853IiL();
        IiL iiL = this.f22405I1I;
        if (iiL == null) {
            return null;
        }
        int[] iArr = {0};
        byte[] bArr = new byte[iiL.m1843L111()];
        try {
            this.f22405I1I.m1844Ll1(new IL1Iii(bArr, iArr));
        } catch (IOException e) {
            iILLL1.m12885lLi1LL().Ilil("A problem occurred while reading the Crashlytics log file.", e);
        }
        return new ILil(bArr, iArr[0]);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final void m1855lLi1LL(long j, String str) {
        if (this.f22405I1I == null) {
            return;
        }
        if (str == null) {
            str = AbstractJsonLexerKt.NULL;
        }
        try {
            int i = this.f22407ILil / 4;
            if (str.length() > i) {
                str = "..." + str.substring(str.length() - i);
            }
            this.f22405I1I.m1848lLi1LL(String.format(Locale.US, "%d %s%n", Long.valueOf(j), str.replaceAll("\r", " ").replaceAll(IOUtils.LINE_SEPARATOR_UNIX, " ")).getBytes(f1284IL));
            while (!this.f22405I1I.Lil() && this.f22405I1I.m1843L111() > this.f22407ILil) {
                this.f22405I1I.m18521();
            }
        } catch (IOException e) {
            iILLL1.m12885lLi1LL().Ilil("There was a problem writing to the Crashlytics log.", e);
        }
    }

    public L11I(File file, int i) {
        this.f22406IL1Iii = file;
        this.f22407ILil = i;
    }

    @Override // p044LI1l.I1I
    public void I1I(long j, String str) {
        m1853IiL();
        m1855lLi1LL(j, str);
    }

    @Override // p044LI1l.I1I
    public byte[] IL1Iii() {
        ILil iLilM1854iILLL1 = m1854iILLL1();
        if (iLilM1854iILLL1 == null) {
            return null;
        }
        int i = iLilM1854iILLL1.f22412ILil;
        byte[] bArr = new byte[i];
        System.arraycopy(iLilM1854iILLL1.f22411IL1Iii, 0, bArr, 0, i);
        return bArr;
    }

    @Override // p044LI1l.I1I
    public void ILil() {
        mo1822IL();
        this.f22406IL1Iii.delete();
    }

    @Override // p044LI1l.I1I
    public String Ilil() {
        byte[] bArrIL1Iii = IL1Iii();
        if (bArrIL1Iii != null) {
            return new String(bArrIL1Iii, f1284IL);
        }
        return null;
    }
}
