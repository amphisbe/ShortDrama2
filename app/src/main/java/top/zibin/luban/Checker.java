package top.zibin.luban;

import android.graphics.BitmapFactory;
import android.text.TextUtils;
import com.thinkup.core.common.n.mo;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import p205Ii.IL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public enum Checker {
    SINGLE;

    private static final String JPG = ".jpg";
    private static final String TAG = "Luban";
    private final byte[] JPEG_SIGNATURE = {-1, -40, -1};

    private byte[] toByteArray(InputStream inputStream) {
        if (inputStream == null) {
            return new byte[0];
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[4096];
        while (true) {
            try {
                try {
                    int i = inputStream.read(bArr, 0, 4096);
                    if (i != -1) {
                        byteArrayOutputStream.write(bArr, 0, i);
                    } else {
                        try {
                            break;
                        } catch (IOException unused) {
                        }
                    }
                } catch (Exception unused2) {
                    byte[] bArr2 = new byte[0];
                    try {
                        byteArrayOutputStream.close();
                    } catch (IOException unused3) {
                    }
                    return bArr2;
                }
            } finally {
                try {
                    byteArrayOutputStream.close();
                } catch (IOException unused4) {
                }
            }
        }
        return byteArrayOutputStream.toByteArray();
    }

    public int getOrientation(InputStream inputStream) {
        return getOrientation(toByteArray(inputStream));
    }

    public boolean isJPG(InputStream inputStream) {
        return isJPG(toByteArray(inputStream));
    }

    public boolean needCompress(int i, String str) {
        if (i <= 0) {
            return true;
        }
        File file = new File(str);
        return file.exists() && file.length() > (((long) i) << 10);
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x005a, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x005b, code lost:
    
        r8 = 0;
        r1 = r2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int getOrientation(byte[] r11) {
        /*
            r10 = this;
            r0 = 0
            if (r11 != 0) goto L4
            return r0
        L4:
            r1 = r0
        L5:
            int r2 = r1 + 3
            int r3 = r11.length
            r4 = 1
            r5 = 4
            r6 = 8
            r7 = 2
            if (r2 >= r3) goto L5e
            int r2 = r1 + 1
            r3 = r11[r1]
            r8 = 255(0xff, float:3.57E-43)
            r3 = r3 & r8
            if (r3 != r8) goto L5b
            r3 = r11[r2]
            r3 = r3 & r8
            if (r3 != r8) goto L1f
        L1d:
            r1 = r2
            goto L5
        L1f:
            int r2 = r1 + 2
            r8 = 216(0xd8, float:3.03E-43)
            if (r3 == r8) goto L1d
            if (r3 != r4) goto L28
            goto L1d
        L28:
            r8 = 217(0xd9, float:3.04E-43)
            if (r3 == r8) goto L5b
            r8 = 218(0xda, float:3.05E-43)
            if (r3 != r8) goto L31
            goto L5b
        L31:
            int r8 = r10.pack(r11, r2, r7, r0)
            if (r8 < r7) goto L5a
            int r2 = r2 + r8
            int r9 = r11.length
            if (r2 <= r9) goto L3c
            goto L5a
        L3c:
            r9 = 225(0xe1, float:3.15E-43)
            if (r3 != r9) goto L1d
            if (r8 < r6) goto L1d
            int r3 = r1 + 4
            int r3 = r10.pack(r11, r3, r5, r0)
            r9 = 1165519206(0x45786966, float:3974.5874)
            if (r3 != r9) goto L1d
            int r3 = r1 + 8
            int r3 = r10.pack(r11, r3, r7, r0)
            if (r3 != 0) goto L1d
            int r1 = r1 + 10
            int r8 = r8 + (-8)
            goto L5f
        L5a:
            return r0
        L5b:
            r8 = r0
            r1 = r2
            goto L5f
        L5e:
            r8 = r0
        L5f:
            if (r8 <= r6) goto Lb7
            int r2 = r10.pack(r11, r1, r5, r0)
            r3 = 1229531648(0x49492a00, float:823968.0)
            if (r2 == r3) goto L70
            r9 = 1296891946(0x4d4d002a, float:2.14958752E8)
            if (r2 == r9) goto L70
            return r0
        L70:
            if (r2 != r3) goto L73
            goto L74
        L73:
            r4 = r0
        L74:
            int r2 = r1 + 4
            int r2 = r10.pack(r11, r2, r5, r4)
            int r2 = r2 + r7
            r3 = 10
            if (r2 < r3) goto Lb7
            if (r2 <= r8) goto L82
            goto Lb7
        L82:
            int r1 = r1 + r2
            int r8 = r8 - r2
            int r2 = r1 + (-2)
            int r2 = r10.pack(r11, r2, r7, r4)
        L8a:
            int r3 = r2 + (-1)
            if (r2 <= 0) goto Lb7
            r2 = 12
            if (r8 < r2) goto Lb7
            int r2 = r10.pack(r11, r1, r7, r4)
            r5 = 274(0x112, float:3.84E-43)
            if (r2 != r5) goto Lb1
            int r1 = r1 + r6
            int r11 = r10.pack(r11, r1, r7, r4)
            r1 = 3
            if (r11 == r1) goto Lae
            r1 = 6
            if (r11 == r1) goto Lab
            if (r11 == r6) goto La8
            return r0
        La8:
            r11 = 270(0x10e, float:3.78E-43)
            return r11
        Lab:
            r11 = 90
            return r11
        Lae:
            r11 = 180(0xb4, float:2.52E-43)
            return r11
        Lb1:
            int r1 = r1 + 12
            int r8 = r8 + (-12)
            r2 = r3
            goto L8a
        Lb7:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: top.zibin.luban.Checker.getOrientation(byte[]):int");
    }

    private boolean isJPG(byte[] bArr) {
        if (bArr == null || bArr.length < 3) {
            return false;
        }
        return Arrays.equals(this.JPEG_SIGNATURE, new byte[]{bArr[0], bArr[1], bArr[2]});
    }

    private int pack(byte[] bArr, int i, int i2, boolean z) {
        int i3;
        if (z) {
            i += i2 - 1;
            i3 = -1;
        } else {
            i3 = 1;
        }
        int i4 = 0;
        while (true) {
            int i5 = i2 - 1;
            if (i2 <= 0) {
                return i4;
            }
            i4 = (bArr[i] & 255) | (i4 << 8);
            i += i3;
            i2 = i5;
        }
    }

    public String extSuffix(IL il2) {
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeStream(il2.open(), null, options);
            return options.outMimeType.replace("image/", mo.ono);
        } catch (Exception unused) {
            return ".jpg";
        }
    }

    Checker() {
    }

    public static boolean isContent(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith("content://");
    }
}
