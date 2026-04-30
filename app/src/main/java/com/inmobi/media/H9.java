package com.inmobi.media;

import androidx.media3.exoplayer.rtsp.RtspHeaders;
import com.safedk.android.internal.partials.InMobiNetworkBridge;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPOutputStream;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public abstract class H9 {
    public static final /* synthetic */ int a = 0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01af  */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.net.HttpURLConnection] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.inmobi.media.C2504yc a(com.inmobi.media.C2440uc r10, kotlin.jvm.functions.Function2 r11) {
        /*
            Method dump skipped, instruction units count: 485
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.H9.a(com.inmobi.media.uc, kotlin.jvm.functions.Function2):com.inmobi.media.yc");
    }

    static {
        Intrinsics.checkNotNullExpressionValue(H9.class.getSimpleName(), "getSimpleName(...)");
    }

    public static HttpURLConnection a(C2440uc c2440uc, String str) throws IOException {
        URLConnection uRLConnectionOpenConnection = new URL(str).openConnection();
        Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
        HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
        httpURLConnection.setConnectTimeout(c2440uc.i);
        httpURLConnection.setReadTimeout(c2440uc.j);
        httpURLConnection.setUseCaches(false);
        HashMap map = c2440uc.c;
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
            }
        }
        httpURLConnection.setRequestMethod(c2440uc.b.name());
        if (EnumC2392rc.a != c2440uc.b) {
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setDoInput(true);
        }
        return httpURLConnection;
    }

    public static void a(String str, HttpURLConnection httpURLConnection, boolean z) {
        OutputStream bufferedOutputStream;
        OutputStream outputStream = null;
        try {
            if (z) {
                bufferedOutputStream = new GZIPOutputStream(InMobiNetworkBridge.urlConnectionGetOutputStream(httpURLConnection), 4096);
            } else {
                bufferedOutputStream = new BufferedOutputStream(InMobiNetworkBridge.urlConnectionGetOutputStream(httpURLConnection));
            }
            outputStream = bufferedOutputStream;
            byte[] bytes = str.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
            outputStream.write(bytes);
            outputStream.flush();
            T9.a(outputStream);
        } catch (Throwable th) {
            T9.a(outputStream);
            throw th;
        }
    }

    public static C2504yc a(C2440uc c2440uc, HttpURLConnection httpURLConnection) throws IOException {
        EnumC2337o4 enumC2337o4;
        JSONObject jSONObject;
        C2504yc c2504yc = new C2504yc();
        int iHttpUrlConnectionGetResponseCode = InMobiNetworkBridge.httpUrlConnectionGetResponseCode(httpURLConnection);
        c2504yc.d = Integer.valueOf(iHttpUrlConnectionGetResponseCode);
        c2504yc.b = httpURLConnection.getHeaderFields();
        c2504yc.e = httpURLConnection.getContentLength();
        if (!c2440uc.k) {
            if (iHttpUrlConnectionGetResponseCode == 200) {
                InputStream inputStreamUrlConnectionGetInputStream = InMobiNetworkBridge.urlConnectionGetInputStream(httpURLConnection);
                Intrinsics.checkNotNullExpressionValue(inputStreamUrlConnectionGetInputStream, "getInputStream(...)");
                a(c2504yc, inputStreamUrlConnectionGetInputStream);
                return c2504yc;
            }
            EnumC2337o4.b.getClass();
            if (400 <= iHttpUrlConnectionGetResponseCode && 500 > iHttpUrlConnectionGetResponseCode) {
                enumC2337o4 = EnumC2337o4.i;
            } else if (200 < iHttpUrlConnectionGetResponseCode && 300 > iHttpUrlConnectionGetResponseCode) {
                enumC2337o4 = EnumC2337o4.k;
            } else {
                enumC2337o4 = (EnumC2337o4) EnumC2337o4.c.get(iHttpUrlConnectionGetResponseCode);
                if (enumC2337o4 == null) {
                    enumC2337o4 = EnumC2337o4.e;
                }
            }
            if (enumC2337o4 == EnumC2337o4.i) {
                InputStream errorStream = httpURLConnection.getErrorStream();
                Intrinsics.checkNotNullExpressionValue(errorStream, "getErrorStream(...)");
                a(c2504yc, errorStream);
                try {
                    jSONObject = new JSONObject(J9.a(c2504yc.c));
                } catch (JSONException unused) {
                }
                String string = jSONObject.has("errorMessage") ? jSONObject.getString("errorMessage") : null;
                c2504yc.a = new I9(enumC2337o4, string);
            } else {
                c2504yc.a = new I9(enumC2337o4, "HTTP:" + iHttpUrlConnectionGetResponseCode);
                return c2504yc;
            }
        }
        return c2504yc;
    }

    public static void a(C2504yc c2504yc, InputStream inputStream) {
        byte[] bArrA = T9.a(inputStream);
        T9.a((Closeable) inputStream);
        if (bArrA != null) {
            if (!(bArrA.length == 0)) {
                Intrinsics.checkNotNullParameter(c2504yc, "<this>");
                Map map = c2504yc.b;
                List list = map != null ? (List) map.get(RtspHeaders.CONTENT_ENCODING) : null;
                if (Intrinsics.areEqual(list != null ? (String) list.get(0) : null, com.smartdigimkt.o0.b.d) && (bArrA = T9.a(bArrA)) == null) {
                    c2504yc.a = new I9(EnumC2337o4.h, "Failed to uncompress gzip response");
                }
                if (bArrA != null) {
                    c2504yc.c = bArrA;
                }
            }
        }
    }
}
