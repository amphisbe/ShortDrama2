package p135ii1LI1;

import p165lil.InterfaceC1101;
import p167liiLIL.lLi1LL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class I1I extends lLi1LL {

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static final char f16059iILLL1 = "|".charAt(0);

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public lLi1LL f30719Ilil;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final boolean f16060lLi1LL;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:165:0x03b1 A[Catch: ZipError -> 0x01f3, IOException -> 0x01f6, TRY_ENTER, TryCatch #9 {IOException -> 0x01f6, ZipError -> 0x01f3, blocks: (B:96:0x01d1, B:98:0x01d5, B:103:0x01f9, B:119:0x024d, B:121:0x0251, B:122:0x026e, B:140:0x0303, B:142:0x0307, B:143:0x0324, B:150:0x0349, B:152:0x034d, B:153:0x036a, B:165:0x03b1, B:167:0x03b5, B:168:0x03d2, B:169:0x03d5, B:170:0x03d8), top: B:189:0x009d }] */
    /* JADX WARN: Removed duplicated region for block: B:173:0x03dd  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00e6 A[Catch: all -> 0x0101, TRY_ENTER, TryCatch #1 {all -> 0x0101, blocks: (B:45:0x00da, B:48:0x00e6, B:50:0x00ea, B:61:0x0131, B:63:0x0135, B:64:0x014a), top: B:180:0x00da }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0131 A[Catch: all -> 0x0101, TRY_ENTER, TryCatch #1 {all -> 0x0101, blocks: (B:45:0x00da, B:48:0x00e6, B:50:0x00ea, B:61:0x0131, B:63:0x0135, B:64:0x014a), top: B:180:0x00da }] */
    @Override // liLi.ILil
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean I1I(p165lil.llI r24) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1025
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p135ii1LI1.I1I.I1I(li丨l.llI):boolean");
    }

    @Override // p135ii1LI1.lIiI, liLi.ILil
    public String Ilil() {
        return this.f30745ILil.mo13234LLlI1();
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public boolean m10981L11I() {
        lLi1LL lli1ll;
        return (this.f16060lLi1LL || (lli1ll = this.f30719Ilil) == null || !lli1ll.Ilil()) ? false : true;
    }

    public boolean equals(Object obj) {
        InterfaceC1101 interfaceC1101;
        if (!(obj instanceof I1I) || (interfaceC1101 = this.f30745ILil) == null) {
            return false;
        }
        return interfaceC1101.equals(((I1I) obj).f30745ILil);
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

    public I1I(InterfaceC1101 interfaceC1101, lLi1LL lli1ll, C3408il c3408il, boolean z) {
        super(interfaceC1101, c3408il);
        this.f30719Ilil = lli1ll;
        this.f16060lLi1LL = z;
    }

    @Override // p135ii1LI1.lIiI
    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public Integer mo10982lLi1LL() {
        if (m10981L11I()) {
            return C3408il.f30746I1IILIIL;
        }
        return C3408il.f30749l1Lll;
    }
}
