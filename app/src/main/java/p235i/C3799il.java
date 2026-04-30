package p235i;

import java.util.Arrays;
import p235i.llL1ii;

/* JADX INFO: renamed from: 丨i.丨il, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class C3799il extends llL1ii {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final byte[] f33501IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final byte[] f33502ILil;

    /* JADX INFO: renamed from: 丨i.丨il$ILil */
    public static final class ILil extends llL1ii.IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public byte[] f33503IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public byte[] f33504ILil;

        @Override // p235i.llL1ii.IL1Iii
        public llL1ii.IL1Iii I1I(byte[] bArr) {
            this.f33504ILil = bArr;
            return this;
        }

        @Override // p235i.llL1ii.IL1Iii
        public llL1ii IL1Iii() {
            return new C3799il(this.f33503IL1Iii, this.f33504ILil);
        }

        @Override // p235i.llL1ii.IL1Iii
        public llL1ii.IL1Iii ILil(byte[] bArr) {
            this.f33503IL1Iii = bArr;
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof llL1ii) {
            llL1ii lll1ii = (llL1ii) obj;
            boolean z = lll1ii instanceof C3799il;
            if (Arrays.equals(this.f33501IL1Iii, z ? ((C3799il) lll1ii).f33501IL1Iii : lll1ii.ILil())) {
                if (Arrays.equals(this.f33502ILil, z ? ((C3799il) lll1ii).f33502ILil : lll1ii.I1I())) {
                    return true;
                }
            }
        }
        return false;
    }

    public C3799il(byte[] bArr, byte[] bArr2) {
        this.f33501IL1Iii = bArr;
        this.f33502ILil = bArr2;
    }

    @Override // p235i.llL1ii
    public byte[] I1I() {
        return this.f33502ILil;
    }

    @Override // p235i.llL1ii
    public byte[] ILil() {
        return this.f33501IL1Iii;
    }

    public int hashCode() {
        return ((Arrays.hashCode(this.f33501IL1Iii) ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f33502ILil);
    }

    public String toString() {
        return "ExperimentIds{clearBlob=" + Arrays.toString(this.f33501IL1Iii) + ", encryptedBlob=" + Arrays.toString(this.f33502ILil) + "}";
    }
}
