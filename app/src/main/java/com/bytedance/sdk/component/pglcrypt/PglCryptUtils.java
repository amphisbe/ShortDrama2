package com.bytedance.sdk.component.pglcrypt;

import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class PglCryptUtils {
    public static final int BASE64_FAILED = 504;
    public static final int COMPRESS_FAILED = 503;
    public static final int CRYPT_OK = 0;
    public static final int CYPHER_VERSION = 4;
    public static final int DECRYPT_FAILED = 506;
    public static final int ENCRYPT_FAILED = 505;
    public static final int INPUT_INVALID = 502;
    public static final String KEY_CYPHER = "cypher";
    public static final String KEY_MESSAGE = "message";
    public static final int LOAD_SO_FAILED = 501;
    public static final int UNKNOWN_ERR = 507;
    private static volatile PglCryptUtils gb = null;
    private static volatile boolean pFY = true;

    public static native byte[] bc(int i, byte[] bArr);

    /* JADX WARN: Removed duplicated region for block: B:37:0x0059 A[Catch: Exception -> 0x0055, TRY_LEAVE, TryCatch #5 {Exception -> 0x0055, blocks: (B:33:0x0051, B:37:0x0059), top: B:45:0x0051 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0051 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static byte[] gb(java.lang.String r4) throws java.lang.Throwable {
        /*
            r0 = 0
            if (r4 == 0) goto L64
            int r1 = r4.length()
            if (r1 != 0) goto La
            goto L64
        La:
            java.io.ByteArrayOutputStream r1 = new java.io.ByteArrayOutputStream     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L3a
            r1.<init>()     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L3a
            java.util.zip.GZIPOutputStream r2 = new java.util.zip.GZIPOutputStream     // Catch: java.lang.Throwable -> L32 java.lang.Exception -> L34
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L32 java.lang.Exception -> L34
            java.lang.String r3 = "utf-8"
            byte[] r4 = r4.getBytes(r3)     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L30
            r2.write(r4)     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L30
            r2.close()     // Catch: java.lang.Exception -> L28
            byte[] r0 = r1.toByteArray()     // Catch: java.lang.Exception -> L28
            r1.close()     // Catch: java.lang.Exception -> L28
            return r0
        L28:
            r4 = move-exception
            r4.toString()
            goto L4e
        L2d:
            r4 = move-exception
            r0 = r2
            goto L4f
        L30:
            r4 = move-exception
            goto L3d
        L32:
            r4 = move-exception
            goto L4f
        L34:
            r4 = move-exception
            r2 = r0
            goto L3d
        L37:
            r4 = move-exception
            r1 = r0
            goto L4f
        L3a:
            r4 = move-exception
            r1 = r0
            r2 = r1
        L3d:
            r4.toString()     // Catch: java.lang.Throwable -> L2d
            if (r2 == 0) goto L45
            r2.close()     // Catch: java.lang.Exception -> L28
        L45:
            if (r1 == 0) goto L4e
            byte[] r0 = r1.toByteArray()     // Catch: java.lang.Exception -> L28
            r1.close()     // Catch: java.lang.Exception -> L28
        L4e:
            return r0
        L4f:
            if (r0 == 0) goto L57
            r0.close()     // Catch: java.lang.Exception -> L55
            goto L57
        L55:
            r0 = move-exception
            goto L60
        L57:
            if (r1 == 0) goto L63
            r1.toByteArray()     // Catch: java.lang.Exception -> L55
            r1.close()     // Catch: java.lang.Exception -> L55
            goto L63
        L60:
            r0.toString()
        L63:
            throw r4
        L64:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.pglcrypt.PglCryptUtils.gb(java.lang.String):byte[]");
    }

    public Pair<Integer, JSONObject> cypher4Encrypt(JSONObject jSONObject) throws Throwable {
        Pair<Integer, String> pairCypher4EncryptWithNoWrapBase64 = cypher4EncryptWithNoWrapBase64(jSONObject.toString());
        if (pairCypher4EncryptWithNoWrapBase64 == null) {
            return new Pair<>(507, null);
        }
        if (((Integer) pairCypher4EncryptWithNoWrapBase64.first).intValue() != 0) {
            return new Pair<>(pairCypher4EncryptWithNoWrapBase64.first, null);
        }
        JSONObject jSONObject2 = new JSONObject();
        String str = (String) pairCypher4EncryptWithNoWrapBase64.second;
        if (TextUtils.isEmpty(str)) {
            return new Pair<>(504, null);
        }
        jSONObject2.put("message", str);
        jSONObject2.put("cypher", 4);
        return new Pair<>(0, jSONObject2);
    }

    public static PglCryptUtils getInstance() {
        if (gb == null) {
            synchronized (PglCryptUtils.class) {
                try {
                    if (gb == null) {
                        try {
                            System.loadLibrary("pglarmor");
                        } catch (Throwable unused) {
                            pFY = false;
                        }
                        gb = new PglCryptUtils();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return gb;
    }

    public Pair<Integer, String> cypher4Decrypt(String str) throws Throwable {
        byte[] bArrBc;
        if (!pFY) {
            return new Pair<>(501, null);
        }
        if (str == null || str.length() == 0) {
            return new Pair<>(502, null);
        }
        byte[] bArrDecode = Base64.decode(str, 0);
        if (bArrDecode == null || bArrDecode.length == 0) {
            return new Pair<>(504, null);
        }
        try {
            bArrBc = bc(1011, bArrDecode);
        } catch (Throwable th) {
            th.toString();
            bArrBc = null;
        }
        if (bArrBc == null || bArrBc.length == 0) {
            return new Pair<>(506, null);
        }
        String strGb = gb(bArrBc);
        return TextUtils.isEmpty(strGb) ? new Pair<>(503, null) : new Pair<>(0, strGb);
    }

    public Pair<Integer, String> cypher4EncryptWithNoWrapBase64(String str) throws Throwable {
        if (!pFY) {
            return new Pair<>(501, null);
        }
        if (TextUtils.isEmpty(str)) {
            return new Pair<>(502, null);
        }
        byte[] bArrGb = gb(str);
        if (bArrGb == null || bArrGb.length == 0) {
            return new Pair<>(503, null);
        }
        Pair<Integer, byte[]> pairCypher4Encrypt = cypher4Encrypt(bArrGb);
        if (pairCypher4Encrypt == null) {
            return new Pair<>(507, null);
        }
        if (((Integer) pairCypher4Encrypt.first).intValue() != 0) {
            return new Pair<>(pairCypher4Encrypt.first, null);
        }
        String strEncodeToString = Base64.encodeToString((byte[]) pairCypher4Encrypt.second, 2);
        return TextUtils.isEmpty(strEncodeToString) ? new Pair<>(504, null) : new Pair<>(0, strEncodeToString);
    }

    private PglCryptUtils() {
    }

    public Pair<Integer, byte[]> cypher4Encrypt(byte[] bArr) {
        byte[] bArrBc;
        if (!pFY) {
            return new Pair<>(501, null);
        }
        if (bArr != null && bArr.length != 0) {
            try {
                bArrBc = bc(1010, bArr);
            } catch (Throwable th) {
                th.toString();
                bArrBc = null;
            }
            if (bArrBc != null && bArrBc.length != 0) {
                return new Pair<>(0, bArrBc);
            }
            return new Pair<>(505, null);
        }
        return new Pair<>(502, null);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:65|7|59|8|9|63|10|(4:11|(1:13)(1:67)|56|41)|18|52|19|56|41) */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x003f, code lost:
    
        r7 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0040, code lost:
    
        r7.toString();
        r7 = r7;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.zip.GZIPInputStream] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r7v0, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9, types: [java.lang.Exception, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String gb(byte[] r7) throws java.lang.Throwable {
        /*
            r0 = 0
            if (r7 == 0) goto L7d
            int r1 = r7.length
            if (r1 != 0) goto L8
            goto L7d
        L8:
            java.io.ByteArrayInputStream r1 = new java.io.ByteArrayInputStream     // Catch: java.lang.Throwable -> L4c java.lang.Exception -> L51
            r1.<init>(r7)     // Catch: java.lang.Throwable -> L4c java.lang.Exception -> L51
            java.io.ByteArrayOutputStream r7 = new java.io.ByteArrayOutputStream     // Catch: java.lang.Throwable -> L4c java.lang.Exception -> L51
            r7.<init>()     // Catch: java.lang.Throwable -> L4c java.lang.Exception -> L51
            java.util.zip.GZIPInputStream r2 = new java.util.zip.GZIPInputStream     // Catch: java.lang.Throwable -> L44 java.lang.Exception -> L48
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L44 java.lang.Exception -> L48
            r3 = 1024(0x400, float:1.435E-42)
            byte[] r3 = new byte[r3]     // Catch: java.lang.Throwable -> L27 java.lang.Exception -> L29
        L1b:
            int r4 = r2.read(r3)     // Catch: java.lang.Throwable -> L27 java.lang.Exception -> L29
            r5 = -1
            if (r4 == r5) goto L2f
            r5 = 0
            r7.write(r3, r5, r4)     // Catch: java.lang.Throwable -> L27 java.lang.Exception -> L29
            goto L1b
        L27:
            r0 = move-exception
            goto L6b
        L29:
            r1 = move-exception
            r6 = r1
            r1 = r0
            r0 = r2
            r2 = r6
            goto L55
        L2f:
            java.lang.String r3 = "utf-8"
            java.lang.String r0 = r7.toString(r3)     // Catch: java.lang.Throwable -> L27 java.lang.Exception -> L29
            r1.close()     // Catch: java.lang.Throwable -> L27 java.lang.Exception -> L29
            r2.close()     // Catch: java.lang.Exception -> L3f
            r7.close()     // Catch: java.lang.Exception -> L3f
            goto L6a
        L3f:
            r7 = move-exception
            r7.toString()
            goto L6a
        L44:
            r1 = move-exception
            r2 = r0
            r0 = r1
            goto L6b
        L48:
            r1 = move-exception
            r2 = r1
            r1 = r0
            goto L55
        L4c:
            r7 = move-exception
            r2 = r0
            r0 = r7
            r7 = r2
            goto L6b
        L51:
            r1 = move-exception
            r7 = r0
            r2 = r1
            r1 = r7
        L55:
            r2.toString()     // Catch: java.lang.Throwable -> L44
            if (r0 == 0) goto L60
            r0.close()     // Catch: java.lang.Exception -> L5e
            goto L60
        L5e:
            r7 = move-exception
            goto L66
        L60:
            if (r7 == 0) goto L69
            r7.close()     // Catch: java.lang.Exception -> L5e
            goto L69
        L66:
            r7.toString()
        L69:
            r0 = r1
        L6a:
            return r0
        L6b:
            if (r2 == 0) goto L73
            r2.close()     // Catch: java.lang.Exception -> L71
            goto L73
        L71:
            r7 = move-exception
            goto L79
        L73:
            if (r7 == 0) goto L7c
            r7.close()     // Catch: java.lang.Exception -> L71
            goto L7c
        L79:
            r7.toString()
        L7c:
            throw r0
        L7d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.pglcrypt.PglCryptUtils.gb(byte[]):java.lang.String");
    }
}
