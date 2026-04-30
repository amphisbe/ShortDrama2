package com.bytedance.sdk.component.jK.pFY;

import java.net.HttpURLConnection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class gb implements com.bytedance.sdk.component.jK.gq<ax> {
    /* JADX WARN: Can't wrap try/catch for region: R(13:47|3|4|50|5|(7:52|6|(1:8)(1:55)|41|40|43|44)|15|48|16|(1:18)|24|43|44) */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0054, code lost:
    
        r9 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0056, code lost:
    
        r9 = e;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.io.ByteArrayOutputStream, java.io.Closeable] */
    @Override // com.bytedance.sdk.component.jK.gq
    /* JADX INFO: renamed from: pFY, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.bytedance.sdk.component.jK.pFY.ax<byte[]> gb(com.bytedance.sdk.component.jK.jK r9) throws java.lang.Throwable {
        /*
            r8 = this;
            r0 = 0
            r1 = 0
            java.net.URL r2 = new java.net.URL     // Catch: java.lang.Throwable -> L6c java.io.IOException -> L6f java.net.MalformedURLException -> L73
            java.lang.String r3 = r9.gb()     // Catch: java.lang.Throwable -> L6c java.io.IOException -> L6f java.net.MalformedURLException -> L73
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L6c java.io.IOException -> L6f java.net.MalformedURLException -> L73
            java.net.URLConnection r2 = r2.openConnection()     // Catch: java.lang.Throwable -> L6c java.io.IOException -> L6f java.net.MalformedURLException -> L73
            java.net.HttpURLConnection r2 = (java.net.HttpURLConnection) r2     // Catch: java.lang.Throwable -> L6c java.io.IOException -> L6f java.net.MalformedURLException -> L73
            java.lang.String r3 = "GET"
            r2.setRequestMethod(r3)     // Catch: java.lang.Throwable -> L6c java.io.IOException -> L6f java.net.MalformedURLException -> L73
            r3 = 5000(0x1388, float:7.006E-42)
            r2.setConnectTimeout(r3)     // Catch: java.lang.Throwable -> L6c java.io.IOException -> L6f java.net.MalformedURLException -> L73
            r2.setReadTimeout(r3)     // Catch: java.lang.Throwable -> L6c java.io.IOException -> L6f java.net.MalformedURLException -> L73
            r2.connect()     // Catch: java.lang.Throwable -> L6c java.io.IOException -> L6f java.net.MalformedURLException -> L73
            java.io.InputStream r3 = com.safedk.android.internal.partials.PangleNetworkBridge.urlConnectionGetInputStream(r2)     // Catch: java.lang.Throwable -> L6c java.io.IOException -> L6f java.net.MalformedURLException -> L73
            r4 = 1024(0x400, float:1.435E-42)
            byte[] r4 = new byte[r4]     // Catch: java.lang.Throwable -> L61 java.io.IOException -> L64 java.net.MalformedURLException -> L68
            java.io.ByteArrayOutputStream r5 = new java.io.ByteArrayOutputStream     // Catch: java.lang.Throwable -> L61 java.io.IOException -> L64 java.net.MalformedURLException -> L68
            r5.<init>()     // Catch: java.lang.Throwable -> L61 java.io.IOException -> L64 java.net.MalformedURLException -> L68
        L2e:
            int r6 = r3.read(r4)     // Catch: java.lang.Throwable -> L39 java.io.IOException -> L3d java.net.MalformedURLException -> L40
            r7 = -1
            if (r6 == r7) goto L43
            r5.write(r4, r1, r6)     // Catch: java.lang.Throwable -> L39 java.io.IOException -> L3d java.net.MalformedURLException -> L40
            goto L2e
        L39:
            r9 = move-exception
        L3a:
            r0 = r3
            goto L93
        L3d:
            r9 = move-exception
            r4 = r0
            goto L77
        L40:
            r9 = move-exception
            r4 = r0
            goto L85
        L43:
            r1 = 200(0xc8, float:2.8E-43)
            byte[] r4 = r5.toByteArray()     // Catch: java.lang.Throwable -> L39 java.io.IOException -> L3d java.net.MalformedURLException -> L40
            boolean r9 = r9.pFY()     // Catch: java.lang.Throwable -> L39 java.io.IOException -> L54 java.net.MalformedURLException -> L56
            if (r9 == 0) goto L58
            java.util.Map r0 = r8.gb(r2)     // Catch: java.lang.Throwable -> L39 java.io.IOException -> L54 java.net.MalformedURLException -> L56
            goto L58
        L54:
            r9 = move-exception
            goto L77
        L56:
            r9 = move-exception
            goto L85
        L58:
            com.bytedance.sdk.component.utils.LQ.gb(r3)
            com.bytedance.sdk.component.utils.LQ.gb(r5)
            java.lang.String r9 = "success"
            goto L8d
        L61:
            r9 = move-exception
            r5 = r0
            goto L3a
        L64:
            r9 = move-exception
            r4 = r0
        L66:
            r5 = r4
            goto L77
        L68:
            r9 = move-exception
            r4 = r0
        L6a:
            r5 = r4
            goto L85
        L6c:
            r9 = move-exception
            r5 = r0
            goto L93
        L6f:
            r9 = move-exception
            r3 = r0
            r4 = r3
            goto L66
        L73:
            r9 = move-exception
            r3 = r0
            r4 = r3
            goto L6a
        L77:
            r9.getMessage()     // Catch: java.lang.Throwable -> L39
            java.lang.String r9 = r9.getMessage()     // Catch: java.lang.Throwable -> L39
        L7e:
            com.bytedance.sdk.component.utils.LQ.gb(r3)
            com.bytedance.sdk.component.utils.LQ.gb(r5)
            goto L8d
        L85:
            r9.getMessage()     // Catch: java.lang.Throwable -> L39
            java.lang.String r9 = r9.getMessage()     // Catch: java.lang.Throwable -> L39
            goto L7e
        L8d:
            com.bytedance.sdk.component.jK.pFY.ax r2 = new com.bytedance.sdk.component.jK.pFY.ax
            r2.<init>(r1, r4, r9, r0)
            return r2
        L93:
            com.bytedance.sdk.component.utils.LQ.gb(r0)
            com.bytedance.sdk.component.utils.LQ.gb(r5)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.jK.pFY.gb.gb(com.bytedance.sdk.component.jK.jK):com.bytedance.sdk.component.jK.pFY.ax");
    }

    private Map<String, String> gb(HttpURLConnection httpURLConnection) {
        HashMap map = new HashMap();
        Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
        for (String str : headerFields.keySet()) {
            List<String> list = headerFields.get(str);
            if (list != null && list.size() > 0) {
                map.put(str, list.get(0));
            }
        }
        return map;
    }
}
