package p135ii1LI1;

import LlIII.l;
import LlIII.lIiI;
import LlIII.llI;
import com.applovin.shadow.okio.L11I;
import java.io.File;
import java.io.IOException;
import java.nio.file.FileVisitResult;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import org.greenrobot.eclipse.jdt.internal.compiler.classfmt.ClassFormatException;
import p055LLiII.IiL;
import p165lil.InterfaceC1101;
import p165lil.LlIl;
import p167liiLIL.lLi1LL;

/* JADX INFO: renamed from: i丨i1丨LI1.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class IL extends lLi1LL {

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static final char f16064iILLL1 = "|".charAt(0);

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public lLi1LL f30722Ilil;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final boolean f16065lLi1LL;

    /* JADX INFO: renamed from: i丨i1丨LI1.I丨L$I1I */
    public class I1I implements lIiI.ILil {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public l f30723IL1Iii;

        public I1I() {
        }

        public I1I(l lVar) {
            this.f30723IL1Iii = lVar;
        }

        @Override // LlIII.lIiI.ILil
        public /* bridge */ /* synthetic */ FileVisitResult I1I(Object obj, Object obj2, BasicFileAttributes basicFileAttributes) {
            return m10998lLi1LL(L11I.IL1Iii(obj), L11I.IL1Iii(obj2), basicFileAttributes);
        }

        @Override // LlIII.lIiI.ILil
        public /* bridge */ /* synthetic */ FileVisitResult IL1Iii(Object obj, Object obj2, BasicFileAttributes basicFileAttributes) {
            return mo10997IL(L11I.IL1Iii(obj), L11I.IL1Iii(obj2), basicFileAttributes);
        }

        @Override // LlIII.lIiI.ILil
        public /* bridge */ /* synthetic */ FileVisitResult ILil(Object obj, String str) {
            return Ilil(L11I.IL1Iii(obj), str);
        }

        public FileVisitResult Ilil(Path path, String str) {
            return FileVisitResult.CONTINUE;
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public FileVisitResult mo10997IL(Path path, Path path2, BasicFileAttributes basicFileAttributes) {
            String strM2498IiL = lIiI.m2498IiL(path);
            if (llI.m2516lIlii(strM2498IiL) && IL.this.m11035IiL(strM2498IiL)) {
                this.f30723IL1Iii.Ilil(strM2498IiL, IL1Iii.EXISTS);
            }
            return FileVisitResult.CONTINUE;
        }

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public FileVisitResult m10998lLi1LL(Path path, Path path2, BasicFileAttributes basicFileAttributes) {
            return FileVisitResult.CONTINUE;
        }
    }

    /* JADX INFO: renamed from: i丨i1丨LI1.I丨L$IL1Iii */
    public enum IL1Iii {
        EXISTS,
        DELETED;

        /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
        public static IL1Iii[] valuesCustom() {
            IL1Iii[] iL1IiiArrValuesCustom = values();
            int length = iL1IiiArrValuesCustom.length;
            IL1Iii[] iL1IiiArr = new IL1Iii[length];
            System.arraycopy(iL1IiiArrValuesCustom, 0, iL1IiiArr, 0, length);
            return iL1IiiArr;
        }
    }

    /* JADX INFO: renamed from: i丨i1丨LI1.I丨L$ILil */
    public class ILil extends I1I {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final p274Il1.lLi1LL f30725I1I;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public final C3408il f30726Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final InterfaceC1101 f16067IL;

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public final File f16068IiL;

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public final p167liiLIL.IL f16070iILLL1;

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public final InterfaceC1101 f16071lLi1LL;

        public ILil(File file, p274Il1.lLi1LL lli1ll, p167liiLIL.IL il2, InterfaceC1101 interfaceC1101, C3408il c3408il) {
            super();
            this.f16068IiL = file;
            this.f30725I1I = lli1ll == null ? p274Il1.IL.IL1Iii() : lli1ll;
            this.f16070iILLL1 = il2;
            lLi1LL lli1llM13286IL = il2.m13286IL();
            this.f16067IL = lli1llM13286IL != null ? new LlIl(lli1llM13286IL.mo13262iILLL1()) : null;
            this.f16071lLi1LL = interfaceC1101;
            this.f30726Ilil = c3408il;
        }

        @Override // p135ii1LI1.IL.I1I
        /* JADX INFO: renamed from: I丨L */
        public FileVisitResult mo10997IL(Path path, Path path2, BasicFileAttributes basicFileAttributes) {
            String strM2498IiL = lIiI.m2498IiL(path);
            if (llI.m2516lIlii(strM2498IiL) && IL.this.m11035IiL(strM2498IiL)) {
                try {
                    String string = path.toString();
                    byte[] bArrILil = lIiI.ILil(this.f16068IiL, string, path2.toString());
                    StringBuilder sb = new StringBuilder(String.valueOf(this.f16071lLi1LL.toString()));
                    char c = IL.f16064iILLL1;
                    sb.append(c);
                    sb.append(path2.toString());
                    sb.append(c);
                    sb.append(string);
                    this.f30726Ilil.m11065(new IiL(sb.toString(), bArrILil, this.f30725I1I), this.f30725I1I, this.f16070iILLL1, this.f16067IL);
                } catch (IOException | ClassFormatException e) {
                    e.printStackTrace();
                }
            }
            return FileVisitResult.CONTINUE;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x0139 A[PHI: r7
  0x0139: PHI (r7v1 boolean) = (r7v0 boolean), (r7v2 boolean) binds: [B:42:0x00c9, B:53:0x00f1] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // liLi.ILil
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean I1I(p165lil.llI r18) {
        /*
            Method dump skipped, instruction units count: 470
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p135ii1LI1.IL.I1I(li丨l.llI):boolean");
    }

    @Override // p135ii1LI1.lIiI, liLi.ILil
    public String Ilil() {
        return this.f30745ILil.mo13234LLlI1();
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public boolean m10996L11I() {
        lLi1LL lli1ll;
        return (this.f16065lLi1LL || (lli1ll = this.f30722Ilil) == null || !lli1ll.Ilil()) ? false : true;
    }

    public boolean equals(Object obj) {
        InterfaceC1101 interfaceC1101;
        if (!(obj instanceof IL) || (interfaceC1101 = this.f30745ILil) == null) {
            return false;
        }
        return interfaceC1101.equals(((IL) obj).f30745ILil);
    }

    public int hashCode() {
        InterfaceC1101 interfaceC1101 = this.f30745ILil;
        if (interfaceC1101 != null) {
            return interfaceC1101.hashCode();
        }
        return -1;
    }

    public String toString() {
        return "indexing " + this.f30745ILil.toString();
    }

    public IL(InterfaceC1101 interfaceC1101, lLi1LL lli1ll, C3408il c3408il, boolean z) {
        super(interfaceC1101, c3408il);
        this.f30722Ilil = lli1ll;
        this.f16065lLi1LL = z;
    }

    @Override // p135ii1LI1.lIiI
    /* JADX INFO: renamed from: l丨Li1LL */
    public Integer mo10982lLi1LL() {
        if (m10996L11I()) {
            return C3408il.f30746I1IILIIL;
        }
        return C3408il.f30749l1Lll;
    }
}
