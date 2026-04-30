package Liil;

import IL1lIiiI.lIlii;
import IL1lIiiI.lL;
import org.greenrobot.eclipse.jdt.internal.core.nd.field.StructDef;
import p156lL1Ll.IiL;
import p156lL1Ll.L11I;

/* JADX INFO: renamed from: Liil.ll丨L1ii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class llL1ii extends Liil.IL implements I11li1 {

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static IL f1874lLi1LL = new IL1Iii();

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final p156lL1Ll.lLi1LL f23020I1I = IL1lIiiI.IL1Iii.Ilil(new ILil());

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final lL.I1I f23021Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public lIlii f1875IL;

    /* JADX INFO: renamed from: Liil.ll丨L1ii$I1I */
    public class I1I extends iILLL1 {

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public final /* synthetic */ IL f23022Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final /* synthetic */ llL1ii f1876IL;

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public final /* synthetic */ long[] f1877IiL;

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public final /* synthetic */ long[] f1878iILLL1;

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public final /* synthetic */ IiL f1879lLi1LL;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public I1I(llL1ii lll1ii, llL1ii lll1ii2, lLi1LL lli1ll, IiL iiL, IL il2, IiL iiL2, long[] jArr, long[] jArr2) {
            super(lli1ll, iiL);
            this.f1876IL = lll1ii2;
            this.f23022Ilil = il2;
            this.f1879lLi1LL = iiL2;
            this.f1878iILLL1 = jArr;
            this.f1877IiL = jArr2;
        }

        @Override // Liil.llL1ii.iILLL1
        public boolean I1I(long j) {
            long jIL1Iii = this.f23022Ilil.IL1Iii(this.f1879lLi1LL, j);
            long[] jArr = this.f1878iILLL1;
            if (jIL1Iii < jArr[0]) {
                return true;
            }
            jArr[0] = jIL1Iii;
            this.f1877IiL[0] = j;
            return true;
        }
    }

    /* JADX INFO: renamed from: Liil.ll丨L1ii$IL1Iii */
    public class IL1Iii implements IL {
        @Override // Liil.llL1ii.IL
        public long IL1Iii(IiL iiL, long j) {
            return 1L;
        }
    }

    /* JADX INFO: renamed from: Liil.ll丨L1ii$ILil */
    public class ILil implements IL1lIiiI.LlLI1 {
        public ILil() {
        }
    }

    /* JADX INFO: renamed from: Liil.ll丨L1ii$I丨L, reason: invalid class name */
    public interface IL {
        long IL1Iii(IiL iiL, long j);
    }

    /* JADX INFO: renamed from: Liil.ll丨L1ii$iI丨LLL1, reason: invalid class name */
    public abstract class iILLL1 implements IL1lIiiI.llL1ii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final lLi1LL f23025IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final IiL f23026ILil;

        public abstract boolean I1I(long j);

        public iILLL1(lLi1LL lli1ll, IiL iiL) {
            this.f23025IL1Iii = lli1ll;
            this.f23026ILil = iiL;
        }

        @Override // IL1lIiiI.llL1ii
        public int IL1Iii(long j) {
            lIlii liliiM2370lLi1LL = llL1ii.this.f1875IL.m2370lLi1LL(this.f23026ILil, j);
            return this.f23025IL1Iii.Ilil() ? liliiM2370lLi1LL.Ilil(this.f23025IL1Iii.I1I(), false) : liliiM2370lLi1LL.ILil(this.f23025IL1Iii.I1I());
        }

        @Override // IL1lIiiI.llL1ii
        public boolean ILil(long j) {
            if (this.f23025IL1Iii.m2374lLi1LL()) {
                if (!this.f23025IL1Iii.IL1Iii(L11I.f31116ILil.Ilil(this.f23026ILil, j))) {
                    return true;
                }
            }
            lIlii liliiM2370lLi1LL = llL1ii.this.f1875IL.m2370lLi1LL(this.f23026ILil, j);
            if (this.f23025IL1Iii.m2373IL()) {
                if (this.f23025IL1Iii.Ilil()) {
                    if (liliiM2370lLi1LL.Ilil(this.f23025IL1Iii.I1I(), true) != 0) {
                        return true;
                    }
                } else if (liliiM2370lLi1LL.I1I(this.f23025IL1Iii.I1I(), true) != 0) {
                    return true;
                }
            }
            return I1I(j);
        }
    }

    /* JADX INFO: renamed from: Liil.ll丨L1ii$l丨Li1LL, reason: invalid class name */
    public static final class lLi1LL {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public char[] f23027I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public boolean f23028IL1Iii = true;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public boolean f23029ILil = false;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public short f1880IL = -1;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public boolean f23030Ilil = false;

        public static lLi1LL ILil(char[] cArr) {
            return new lLi1LL(cArr);
        }

        public char[] I1I() {
            return this.f23027I1I;
        }

        public boolean IL1Iii(short s) {
            short s2 = this.f1880IL;
            return s2 == -1 || s2 == s;
        }

        public boolean Ilil() {
            return this.f23029ILil;
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public boolean m2373IL() {
            return this.f23028IL1Iii;
        }

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public boolean m2374lLi1LL() {
            return this.f1880IL != -1;
        }

        public lLi1LL(char[] cArr) {
            this.f23027I1I = cArr;
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public L11I m2372lLi1LL(IiL iiL, long j, lLi1LL lli1ll, IL il2) {
        long[] jArr = new long[1];
        m2371iILLL1(iiL, j).ILil(new I1I(this, this, lli1ll, iiL, il2, iiL, new long[1], jArr));
        long j2 = jArr[0];
        if (j2 == 0) {
            return null;
        }
        return L11I.IL1Iii(iiL, j2);
    }

    public static llL1ii Ilil(StructDef structDef, lIlii lilii) {
        llL1ii lll1ii = new llL1ii(lilii, structDef.m15186lIII(), structDef.m151931());
        structDef.IL1Iii(lll1ii);
        structDef.Ilil(lll1ii);
        return lll1ii;
    }

    @Override // Liil.I11L
    public int IL1Iii() {
        return this.f23020I1I.IL1Iii();
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public IL1lIiiI.IL1Iii m2371iILLL1(IiL iiL, long j) {
        return (IL1lIiiI.IL1Iii) this.f23020I1I.ILil(iiL, j + ((long) this.f23003IL1Iii));
    }

    public llL1ii(lIlii lilii, String str, int i) {
        if (lilii != null) {
            llL1ii lll1ii = lilii.f23018I1I;
            if (lll1ii != null && lll1ii != this) {
                throw new IllegalArgumentException("Attempted to construct a FieldSearchIndex referring to a search key that is already in use by a different index");
            }
            lilii.f23018I1I = this;
        }
        this.f1875IL = lilii;
        m2367IL("field " + i + ", a " + getClass().getSimpleName() + " in struct " + str);
        StringBuilder sb = new StringBuilder("Destructing ");
        sb.append(ILil());
        this.f23021Ilil = lL.m319IL(sb.toString());
    }
}
