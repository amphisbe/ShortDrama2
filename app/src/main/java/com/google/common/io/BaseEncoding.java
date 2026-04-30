package com.google.common.io;

import java.io.IOException;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.Objects;
import p016IiL.LlLI1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class BaseEncoding {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final BaseEncoding f26630IL1Iii = new I1I("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/", '=');

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final BaseEncoding f26631ILil = new I1I("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_", '=');

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static final BaseEncoding f26629I1I = new IL("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567", '=');

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static final BaseEncoding f7113IL = new IL("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV", '=');

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public static final BaseEncoding f26632Ilil = new ILil("base16()", "0123456789ABCDEF");

    public static final class I1I extends IL {
        public I1I(String str, String str2, Character ch) {
            this(new IL1Iii(str, str2.toCharArray()), ch);
        }

        public I1I(IL1Iii iL1Iii, Character ch) {
            super(iL1Iii, ch);
            LlLI1.m409IL(iL1Iii.f26635ILil.length == 64);
        }

        @Override // com.google.common.io.BaseEncoding.IL
        public BaseEncoding I1I(IL1Iii iL1Iii, Character ch) {
            return new I1I(iL1Iii, ch);
        }
    }

    public static final class IL1Iii {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final int f26633I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final String f26634IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final char[] f26635ILil;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public final int f26636Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final int f7114IL;

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public final boolean[] f7115IiL;

        /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public final boolean f7116L11I;

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public final byte[] f7117iILLL1;

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public final int f7118lLi1LL;

        public IL1Iii(String str, char[] cArr) {
            this(str, cArr, ILil(cArr), false);
        }

        public IL1Iii(String str, char[] cArr, byte[] bArr, boolean z) {
            this.f26634IL1Iii = (String) LlLI1.m416llL1ii(str);
            this.f26635ILil = (char[]) LlLI1.m416llL1ii(cArr);
            try {
                int iIlil = com.google.common.math.IL.Ilil(cArr.length, RoundingMode.UNNECESSARY);
                this.f7114IL = iIlil;
                int iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(iIlil);
                int i = 1 << (3 - iNumberOfTrailingZeros);
                this.f26636Ilil = i;
                this.f7118lLi1LL = iIlil >> iNumberOfTrailingZeros;
                this.f26633I1I = cArr.length - 1;
                this.f7117iILLL1 = bArr;
                boolean[] zArr = new boolean[i];
                for (int i2 = 0; i2 < this.f7118lLi1LL; i2++) {
                    zArr[com.google.common.math.IL.ILil(i2 * 8, this.f7114IL, RoundingMode.CEILING)] = true;
                }
                this.f7115IiL = zArr;
                this.f7116L11I = z;
            } catch (ArithmeticException e) {
                throw new IllegalArgumentException("Illegal alphabet length " + cArr.length, e);
            }
        }

        public static byte[] ILil(char[] cArr) {
            byte[] bArr = new byte[128];
            Arrays.fill(bArr, (byte) -1);
            for (int i = 0; i < cArr.length; i++) {
                char c = cArr[i];
                boolean z = true;
                LlLI1.m417lLi1LL(c < 128, "Non-ASCII character: %s", c);
                if (bArr[c] != -1) {
                    z = false;
                }
                LlLI1.m417lLi1LL(z, "Duplicate character: %s", c);
                bArr[c] = (byte) i;
            }
            return bArr;
        }

        public char I1I(int i) {
            return this.f26635ILil[i];
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public boolean m6333IL(char c) {
            byte[] bArr = this.f7117iILLL1;
            return c < bArr.length && bArr[c] != -1;
        }

        public boolean equals(Object obj) {
            if (obj instanceof IL1Iii) {
                IL1Iii iL1Iii = (IL1Iii) obj;
                if (this.f7116L11I == iL1Iii.f7116L11I && Arrays.equals(this.f26635ILil, iL1Iii.f26635ILil)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return Arrays.hashCode(this.f26635ILil) + (this.f7116L11I ? 1231 : 1237);
        }

        public String toString() {
            return this.f26634IL1Iii;
        }
    }

    public static final class ILil extends IL {

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public final char[] f7119IiL;

        public ILil(String str, String str2) {
            this(new IL1Iii(str, str2.toCharArray()));
        }

        public ILil(IL1Iii iL1Iii) {
            super(iL1Iii, null);
            this.f7119IiL = new char[512];
            LlLI1.m409IL(iL1Iii.f26635ILil.length == 16);
            for (int i = 0; i < 256; i++) {
                this.f7119IiL[i] = iL1Iii.I1I(i >>> 4);
                this.f7119IiL[i | 256] = iL1Iii.I1I(i & 15);
            }
        }

        @Override // com.google.common.io.BaseEncoding.IL
        public BaseEncoding I1I(IL1Iii iL1Iii, Character ch) {
            return new ILil(iL1Iii);
        }
    }

    /* JADX INFO: renamed from: com.google.common.io.BaseEncoding$I丨L, reason: invalid class name */
    public static class IL extends BaseEncoding {

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public final Character f7120iILLL1;

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public final IL1Iii f7121lLi1LL;

        public IL(String str, String str2, Character ch) {
            this(new IL1Iii(str, str2.toCharArray()), ch);
        }

        public IL(IL1Iii iL1Iii, Character ch) {
            this.f7121lLi1LL = (IL1Iii) LlLI1.m416llL1ii(iL1Iii);
            LlLI1.m411Ll1(ch == null || !iL1Iii.m6333IL(ch.charValue()), "Padding character %s was already in alphabet", ch);
            this.f7120iILLL1 = ch;
        }

        public BaseEncoding I1I(IL1Iii iL1Iii, Character ch) {
            return new IL(iL1Iii, ch);
        }

        @Override // com.google.common.io.BaseEncoding
        public BaseEncoding ILil() {
            return this.f7120iILLL1 == null ? this : I1I(this.f7121lLi1LL, null);
        }

        public boolean equals(Object obj) {
            if (obj instanceof IL) {
                IL il2 = (IL) obj;
                if (this.f7121lLi1LL.equals(il2.f7121lLi1LL) && Objects.equals(this.f7120iILLL1, il2.f7120iILLL1)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return this.f7121lLi1LL.hashCode() ^ Objects.hashCode(this.f7120iILLL1);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("BaseEncoding.");
            sb.append(this.f7121lLi1LL);
            if (8 % this.f7121lLi1LL.f7114IL != 0) {
                if (this.f7120iILLL1 == null) {
                    sb.append(".omitPadding()");
                } else {
                    sb.append(".withPadChar('");
                    sb.append(this.f7120iILLL1);
                    sb.append("')");
                }
            }
            return sb.toString();
        }
    }

    public abstract BaseEncoding ILil();

    public static final class DecodingException extends IOException {
        public DecodingException(String str) {
            super(str);
        }
    }

    public static BaseEncoding IL1Iii() {
        return f26630IL1Iii;
    }
}
