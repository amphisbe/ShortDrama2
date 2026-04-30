package com.airbnb.lottie.parser.moshi;

import java.io.Closeable;
import java.io.IOException;
import java.util.Arrays;
import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;
import okio.Options;
import p154lIlii.I1I;
import p154lIlii.ILil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public abstract class JsonReader implements Closeable {

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public static final String[] f24672LLL = new String[128];

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public boolean f3697IIiI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public int f3700ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public boolean f3701lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public int[] f3702 = new int[32];

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public String[] f3698L11 = new String[32];

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public int[] f3699LlIl = new int[32];

    public enum Token {
        BEGIN_ARRAY,
        END_ARRAY,
        BEGIN_OBJECT,
        END_OBJECT,
        NAME,
        STRING,
        NUMBER,
        BOOLEAN,
        NULL,
        END_DOCUMENT
    }

    static {
        for (int i = 0; i <= 31; i++) {
            f24672LLL[i] = String.format("\\u%04x", Integer.valueOf(i));
        }
        String[] strArr = f24672LLL;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
    }

    public abstract void I11li1();

    public abstract void I1I();

    public abstract double ILL();

    /* JADX INFO: renamed from: IL丨丨l */
    public abstract String mo3742ILl();

    public abstract void Ilil();

    /* JADX INFO: renamed from: I丨L */
    public abstract void mo3744IL();

    /* JADX INFO: renamed from: I丨iL */
    public abstract boolean mo3745IiL();

    public abstract String Lil();

    /* JADX INFO: renamed from: Ll丨1 */
    public abstract int mo3750Ll1();

    public abstract int iIlLiL(IL1Iii iL1Iii);

    /* JADX INFO: renamed from: iI丨LLL1 */
    public abstract boolean mo3752iILLL1();

    /* JADX INFO: renamed from: lI丨lii */
    public abstract Token mo3755lIlii();

    /* JADX INFO: renamed from: l丨Li1LL */
    public abstract void mo3756lLi1LL();

    /* JADX INFO: renamed from: 丨l丨 */
    public abstract void mo3757l();

    public static final class IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final String[] f24673IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final Options f24674ILil;

        public static IL1Iii IL1Iii(String... strArr) {
            try {
                ByteString[] byteStringArr = new ByteString[strArr.length];
                Buffer buffer = new Buffer();
                for (int i = 0; i < strArr.length; i++) {
                    JsonReader.m37611(buffer, strArr[i]);
                    buffer.readByte();
                    byteStringArr[i] = buffer.readByteString();
                }
                return new IL1Iii((String[]) strArr.clone(), Options.of(byteStringArr));
            } catch (IOException e) {
                throw new AssertionError(e);
            }
        }

        public IL1Iii(String[] strArr, Options options) {
            this.f24673IL1Iii = strArr;
            this.f24674ILil = options;
        }
    }

    public static JsonReader LlLI1(BufferedSource bufferedSource) {
        return new com.airbnb.lottie.parser.moshi.IL1Iii(bufferedSource);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002b  */
    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m37611(okio.BufferedSink r7, java.lang.String r8) throws java.io.IOException {
        /*
            java.lang.String[] r0 = com.airbnb.lottie.parser.moshi.JsonReader.f24672LLL
            r1 = 34
            r7.writeByte(r1)
            int r2 = r8.length()
            r3 = 0
            r4 = r3
        Ld:
            if (r3 >= r2) goto L36
            char r5 = r8.charAt(r3)
            r6 = 128(0x80, float:1.794E-43)
            if (r5 >= r6) goto L1c
            r5 = r0[r5]
            if (r5 != 0) goto L29
            goto L33
        L1c:
            r6 = 8232(0x2028, float:1.1535E-41)
            if (r5 != r6) goto L23
            java.lang.String r5 = "\\u2028"
            goto L29
        L23:
            r6 = 8233(0x2029, float:1.1537E-41)
            if (r5 != r6) goto L33
            java.lang.String r5 = "\\u2029"
        L29:
            if (r4 >= r3) goto L2e
            r7.writeUtf8(r8, r4, r3)
        L2e:
            r7.writeUtf8(r5)
            int r4 = r3 + 1
        L33:
            int r3 = r3 + 1
            goto Ld
        L36:
            if (r4 >= r2) goto L3b
            r7.writeUtf8(r8, r4, r2)
        L3b:
            r7.writeByte(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.parser.moshi.JsonReader.m37611(okio.BufferedSink, java.lang.String):void");
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public final ILil m3762LlLLL(String str) throws ILil {
        throw new ILil(str + " at path " + getPath());
    }

    public final String getPath() {
        return I1I.IL1Iii(this.f3700ill, this.f3702, this.f3698L11, this.f3699LlIl);
    }

    public final void iIi1(int i) {
        int i2 = this.f3700ill;
        int[] iArr = this.f3702;
        if (i2 == iArr.length) {
            if (i2 == 256) {
                throw new p154lIlii.IL1Iii("Nesting too deep at " + getPath());
            }
            this.f3702 = Arrays.copyOf(iArr, iArr.length * 2);
            String[] strArr = this.f3698L11;
            this.f3698L11 = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
            int[] iArr2 = this.f3699LlIl;
            this.f3699LlIl = Arrays.copyOf(iArr2, iArr2.length * 2);
        }
        int[] iArr3 = this.f3702;
        int i3 = this.f3700ill;
        this.f3700ill = i3 + 1;
        iArr3[i3] = i;
    }
}
