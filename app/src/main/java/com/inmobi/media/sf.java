package com.inmobi.media;

import android.content.Context;
import com.inmobi.commons.core.configs.AdConfig;
import java.util.LinkedHashMap;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class sf {
    public static final sf a = new sf();
    public static final ConcurrentHashMap b = new ConcurrentHashMap();
    public static final AdConfig.WebAssetCacheConfig c;
    public static final pf d;

    /* JADX WARN: Can't wrap try/catch for region: R(20:30|(4:32|122|33|(1:35)(14:36|50|(1:(1:53))(2:54|(3:(1:57)|58|59)(2:(1:61)|62))|63|117|(7:115|70|(1:72)(6:73|(1:75)(1:77)|78|79|80|81)|104|(1:106)|107|108)|65|88|(1:90)(1:92)|91|120|94|107|108))(1:40)|41|42|124|43|(1:45)(1:49)|50|(0)(0)|63|117|(9:66|67|115|70|(0)(0)|104|(0)|107|108)|65|88|(0)(0)|91|120|94|107|108) */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00e7, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00e8, code lost:
    
        r5 = r16;
        r6 = r20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00ee, code lost:
    
        r5 = r16;
        r6 = r20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x01cd, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x01f5, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0119 A[Catch: Exception -> 0x00e7, TimeoutException -> 0x00ee, TryCatch #9 {TimeoutException -> 0x00ee, Exception -> 0x00e7, blocks: (B:43:0x00d2, B:45:0x00e0, B:50:0x00fa, B:53:0x010e, B:63:0x015d, B:66:0x0188, B:75:0x01a9, B:54:0x0119, B:57:0x0121, B:58:0x012b, B:61:0x0144, B:62:0x014e, B:49:0x00f4), top: B:124:0x00d2 }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0196 A[Catch: Exception -> 0x01d4, TimeoutException -> 0x01d8, TRY_LEAVE, TryCatch #14 {TimeoutException -> 0x01d8, Exception -> 0x01d4, blocks: (B:70:0x0192, B:73:0x0196, B:78:0x01b1), top: B:115:0x0192 }] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01df A[Catch: Exception -> 0x01cd, TimeoutException -> 0x01d1, TryCatch #13 {TimeoutException -> 0x01d1, Exception -> 0x01cd, blocks: (B:88:0x01db, B:90:0x01df, B:92:0x01ea, B:80:0x01be), top: B:117:0x0183 }] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01ea A[Catch: Exception -> 0x01cd, TimeoutException -> 0x01d1, TRY_LEAVE, TryCatch #13 {TimeoutException -> 0x01d1, Exception -> 0x01cd, blocks: (B:88:0x01db, B:90:0x01df, B:92:0x01ea, B:80:0x01be), top: B:117:0x0183 }] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v17, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v31 */
    /* JADX WARN: Type inference failed for: r6v34 */
    /* JADX WARN: Type inference failed for: r6v35 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v40 */
    /* JADX WARN: Type inference failed for: r6v41 */
    /* JADX WARN: Type inference failed for: r6v42 */
    /* JADX WARN: Type inference failed for: r6v43 */
    /* JADX WARN: Type inference failed for: r6v44 */
    /* JADX WARN: Type inference failed for: r6v45 */
    /* JADX WARN: Type inference failed for: r6v46 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.webkit.WebResourceResponse a(final java.lang.String r22, final com.inmobi.media.InterfaceC2513z5 r23) {
        /*
            Method dump skipped, instruction units count: 621
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.sf.a(java.lang.String, com.inmobi.media.z5):android.webkit.WebResourceResponse");
    }

    static {
        LinkedHashMap linkedHashMap = O2.a;
        AdConfig.WebAssetCacheConfig webAssetCache = ((AdConfig) AbstractC2354p5.a("ads", "null cannot be cast to non-null type com.inmobi.commons.core.configs.AdConfig", null)).getWebAssetCache();
        c = webAssetCache;
        Context contextD = Uc.d();
        d = contextD != null ? new pf(contextD, webAssetCache) : null;
    }

    public static final C2504yc a(sf this_run, String url, InterfaceC2513z5 interfaceC2513z5) throws Throwable {
        S3 s3;
        C2504yc response;
        I9 i9;
        Intrinsics.checkNotNullParameter(this_run, "$this_run");
        Intrinsics.checkNotNullParameter(url, "$url");
        this_run.getClass();
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).c("WebResourceHandler", AbstractC2221h0.a("downloadResourceFile(): ", url));
        }
        EnumC2392rc method = EnumC2392rc.a;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(method, "method");
        C2377qc c2377qc = new C2377qc(url, method);
        AdConfig.WebAssetCacheConfig webAssetCacheConfig = c;
        c2377qc.h = Integer.valueOf(webAssetCacheConfig.getTimeout());
        c2377qc.i = Integer.valueOf(webAssetCacheConfig.getTimeout());
        C2424tc retryPolicy = new C2424tc(webAssetCacheConfig.getMaxRetries(), 500);
        Intrinsics.checkNotNullParameter(retryPolicy, "retryPolicy");
        c2377qc.g = retryPolicy;
        C2440uc request = new C2440uc(c2377qc);
        Intrinsics.checkNotNullParameter(request, "request");
        do {
            s3 = null;
            response = H9.a(request, (Function2) null);
            i9 = response.a;
        } while ((i9 != null ? i9.a : null) == EnumC2337o4.m);
        Intrinsics.checkNotNullParameter(response, "response");
        byte[] bArr = response.c;
        Integer num = response.d;
        if (num != null && num.intValue() == 200 && bArr != null && bArr.length != 0) {
            if (interfaceC2513z5 != null) {
                ((A5) interfaceC2513z5).c("WebResourceHandler", "onSuccessfulResponse: ".concat(url));
            }
            pf pfVar = d;
            if (pfVar != null) {
                String data = J9.a(response.c);
                Intrinsics.checkNotNullParameter(url, "url");
                Intrinsics.checkNotNullParameter(data, "data");
                if (pfVar.a != null) {
                    try {
                        String strValueOf = String.valueOf(url.hashCode());
                        S3 s32 = pfVar.a;
                        if (s32 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("diskLruCache");
                        } else {
                            s3 = s32;
                        }
                        P3 p3A = s3.a(strValueOf);
                        if (p3A != null) {
                            p3A.a(url, 0);
                            p3A.a(data, 1);
                            if (p3A.c) {
                                S3.a(p3A.d, p3A, false);
                                p3A.d.d(p3A.a.a);
                                return response;
                            }
                            S3.a(p3A.d, p3A, true);
                            return response;
                        }
                        if (interfaceC2513z5 != null) {
                            ((A5) interfaceC2513z5).a("WebAssetLRUCacheHelper", "Failed to write to cache diskLruCache with: diskLruCache.editor is null for ".concat(url));
                            return response;
                        }
                    } catch (Exception e) {
                        if (interfaceC2513z5 != null) {
                            ((A5) interfaceC2513z5).a("WebAssetLRUCacheHelper", "Failed to write to cache diskLruCache with: " + e.getMessage() + " for " + url);
                        }
                    }
                } else if (interfaceC2513z5 != null) {
                    ((A5) interfaceC2513z5).a("WebAssetLRUCacheHelper", "Disk Cache Failed to Initialize. Failed writeToCache: ".concat(url));
                }
            }
        }
        return response;
    }
}
