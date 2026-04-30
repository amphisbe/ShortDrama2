package p034Il;

import java.security.MessageDigest;

/* JADX INFO: renamed from: I丨l.丨丨LLlI1, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public abstract class AbstractC1217LLlI1 {
    public static byte[] I1I(String str) {
        return str == null ? new byte[0] : MessageDigest.getInstance("SHA-256").digest(str.getBytes(AbstractC1215lL.f21980IL1Iii));
    }

    public static String IL1Iii(byte[] bArr) {
        if (bArr == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (byte b : bArr) {
            String hexString = Integer.toHexString(b & 255);
            if (hexString.length() == 1) {
                sb.append('0');
            }
            sb.append(hexString);
        }
        return sb.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0052 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static byte[] ILil(java.io.File r6) throws java.lang.Throwable {
        /*
            java.lang.String r0 = "Playtime"
            boolean r1 = r6.exists()
            r2 = 0
            if (r1 == 0) goto L5b
            boolean r1 = r6.isDirectory()
            if (r1 == 0) goto L10
            goto L5b
        L10:
            java.lang.String r1 = "SHA-256"
            java.security.MessageDigest r1 = java.security.MessageDigest.getInstance(r1)
            r3 = 0
            java.io.FileInputStream r4 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L3b java.io.IOException -> L3d
            r4.<init>(r6)     // Catch: java.lang.Throwable -> L3b java.io.IOException -> L3d
            r6 = 8192(0x2000, float:1.14794E-41)
            byte[] r6 = new byte[r6]     // Catch: java.lang.Throwable -> L2a java.io.IOException -> L2c
        L20:
            int r5 = r4.read(r6)     // Catch: java.lang.Throwable -> L2a java.io.IOException -> L2c
            if (r5 <= 0) goto L2e
            r1.update(r6, r2, r5)     // Catch: java.lang.Throwable -> L2a java.io.IOException -> L2c
            goto L20
        L2a:
            r6 = move-exception
            goto L50
        L2c:
            r6 = move-exception
            goto L3f
        L2e:
            byte[] r6 = r1.digest()     // Catch: java.lang.Throwable -> L2a java.io.IOException -> L2c
            r4.close()     // Catch: java.io.IOException -> L36
            return r6
        L36:
            r1 = move-exception
            p034Il.iIlL1.m1230lLi1LL(r0, r1)
            return r6
        L3b:
            r6 = move-exception
            goto L4f
        L3d:
            r6 = move-exception
            r4 = r3
        L3f:
            p034Il.iIlL1.m1230lLi1LL(r0, r6)     // Catch: java.lang.Throwable -> L4d
            if (r4 == 0) goto L4c
            r4.close()     // Catch: java.io.IOException -> L48
            goto L4c
        L48:
            r6 = move-exception
            p034Il.iIlL1.m1230lLi1LL(r0, r6)
        L4c:
            return r3
        L4d:
            r6 = move-exception
            r3 = r4
        L4f:
            r4 = r3
        L50:
            if (r4 == 0) goto L5a
            r4.close()     // Catch: java.io.IOException -> L56
            goto L5a
        L56:
            r1 = move-exception
            p034Il.iIlL1.m1230lLi1LL(r0, r1)
        L5a:
            throw r6
        L5b:
            byte[] r6 = new byte[r2]
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p034Il.AbstractC1217LLlI1.ILil(java.io.File):byte[]");
    }
}
