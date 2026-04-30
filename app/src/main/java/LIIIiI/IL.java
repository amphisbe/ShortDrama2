package LIIIiI;

import java.io.Serializable;
import p016IiL.LlLI1;

/* JADX INFO: renamed from: LIIIiI.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class IL {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public static final char[] f1296ill = "0123456789abcdef".toCharArray();

    /* JADX INFO: renamed from: LIIIiI.I丨L$IL1Iii */
    public static final class IL1Iii extends IL implements Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final byte[] f1297;

        @Override // LIIIiI.IL
        public int I1I() {
            return this.f1297.length * 8;
        }

        @Override // LIIIiI.IL
        public int IL1Iii() {
            byte[] bArr = this.f1297;
            LlLI1.llliI(bArr.length >= 4, "HashCode#asInt() requires >= 4 bytes (it only has %s bytes).", bArr.length);
            byte[] bArr2 = this.f1297;
            return ((bArr2[3] & 255) << 24) | (bArr2[0] & 255) | ((bArr2[1] & 255) << 8) | ((bArr2[2] & 255) << 16);
        }

        @Override // LIIIiI.IL
        public long ILil() {
            byte[] bArr = this.f1297;
            LlLI1.llliI(bArr.length >= 8, "HashCode#asLong() requires >= 8 bytes (it only has %s bytes).", bArr.length);
            return m1880iILLL1();
        }

        @Override // LIIIiI.IL
        /* JADX INFO: renamed from: I丨L */
        public boolean mo1878IL(IL il2) {
            if (this.f1297.length != il2.mo1879lLi1LL().length) {
                return false;
            }
            boolean z = true;
            int i = 0;
            while (true) {
                byte[] bArr = this.f1297;
                if (i >= bArr.length) {
                    return z;
                }
                z &= bArr[i] == il2.mo1879lLi1LL()[i];
                i++;
            }
        }

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public long m1880iILLL1() {
            long j = this.f1297[0] & 255;
            for (int i = 1; i < Math.min(this.f1297.length, 8); i++) {
                j |= (((long) this.f1297[i]) & 255) << (i * 8);
            }
            return j;
        }

        @Override // LIIIiI.IL
        /* JADX INFO: renamed from: l丨Li1LL */
        public byte[] mo1879lLi1LL() {
            return this.f1297;
        }

        public IL1Iii(byte[] bArr) {
            this.f1297 = (byte[]) LlLI1.m416llL1ii(bArr);
        }
    }

    public abstract int I1I();

    public abstract int IL1Iii();

    public abstract long ILil();

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public abstract boolean mo1878IL(IL il2);

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public abstract byte[] mo1879lLi1LL();

    public static IL Ilil(byte[] bArr) {
        return new IL1Iii(bArr);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof IL) {
            IL il2 = (IL) obj;
            if (I1I() == il2.I1I() && mo1878IL(il2)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        if (I1I() >= 32) {
            return IL1Iii();
        }
        byte[] bArrMo1879lLi1LL = mo1879lLi1LL();
        int i = bArrMo1879lLi1LL[0] & 255;
        for (int i2 = 1; i2 < bArrMo1879lLi1LL.length; i2++) {
            i |= (bArrMo1879lLi1LL[i2] & 255) << (i2 * 8);
        }
        return i;
    }

    public final String toString() {
        byte[] bArrMo1879lLi1LL = mo1879lLi1LL();
        StringBuilder sb = new StringBuilder(bArrMo1879lLi1LL.length * 2);
        for (byte b : bArrMo1879lLi1LL) {
            char[] cArr = f1296ill;
            sb.append(cArr[(b >> 4) & 15]);
            sb.append(cArr[b & 15]);
        }
        return sb.toString();
    }
}
