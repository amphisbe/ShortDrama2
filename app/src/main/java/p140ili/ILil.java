package p140ili;

import java.lang.reflect.Array;
import java.util.Arrays;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class ILil {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final int f30862I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final byte[][] f30863IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final int f30864ILil;

    public byte[][] I1I() {
        return this.f30863IL1Iii;
    }

    public void IL1Iii(byte b) {
        for (byte[] bArr : this.f30863IL1Iii) {
            Arrays.fill(bArr, b);
        }
    }

    public byte ILil(int i, int i2) {
        return this.f30863IL1Iii[i2][i];
    }

    public int Ilil() {
        return this.f30864ILil;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public int m11121IL() {
        return this.f30862I1I;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m11122iILLL1(int i, int i2, boolean z) {
        this.f30863IL1Iii[i2][i] = z ? (byte) 1 : (byte) 0;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m11123lLi1LL(int i, int i2, int i3) {
        this.f30863IL1Iii[i2][i] = (byte) i3;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder((this.f30864ILil * 2 * this.f30862I1I) + 2);
        for (int i = 0; i < this.f30862I1I; i++) {
            byte[] bArr = this.f30863IL1Iii[i];
            for (int i2 = 0; i2 < this.f30864ILil; i2++) {
                byte b = bArr[i2];
                if (b == 0) {
                    sb.append(" 0");
                } else if (b != 1) {
                    sb.append("  ");
                } else {
                    sb.append(" 1");
                }
            }
            sb.append('\n');
        }
        return sb.toString();
    }

    public ILil(int i, int i2) {
        this.f30863IL1Iii = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, i2, i);
        this.f30864ILil = i;
        this.f30862I1I = i2;
    }
}
