package com.novelah.net;

import java.io.IOException;
import kotlin.Metadata;
import okhttp3.Interceptor;
import okhttp3.RequestBody;
import okio.Buffer;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0014\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0002J\u001c\u0010\f\u001a\u0004\u0018\u00010\t2\b\u0010\r\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000e\u001a\u00020\tH\u0002¨\u0006\u000f"}, d2 = {"Lcom/novelah/net/LoggingInterceptor;", "Lokhttp3/Interceptor;", "<init>", "()V", "intercept", "Lokhttp3/Response;", "chain", "Lokhttp3/Interceptor$Chain;", "bodyToString", "", "request", "Lokhttp3/RequestBody;", "extractTargetParam", "requestBodyString", "paramName", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LoggingInterceptor implements Interceptor {
    private final String extractTargetParam(String requestBodyString, String paramName) {
        try {
            JSONObject jSONObject = new JSONObject(requestBodyString);
            if (jSONObject.has(paramName)) {
                return jSONObject.getString(paramName);
            }
        } catch (Exception unused) {
        }
        return null;
    }

    private final String bodyToString(RequestBody request) {
        try {
            Buffer buffer = new Buffer();
            if (request == null) {
                return "";
            }
            request.writeTo(buffer);
            return buffer.readUtf8();
        } catch (IOException unused) {
            return "did not work";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0118 A[Catch: Exception -> 0x014d, TRY_ENTER, TryCatch #1 {Exception -> 0x014d, blocks: (B:29:0x0104, B:32:0x0118, B:34:0x0133, B:36:0x0143, B:40:0x0151, B:43:0x0159, B:45:0x0165, B:54:0x01ae, B:56:0x01b4, B:64:0x01cd, B:66:0x01d5, B:68:0x01db, B:57:0x01b8, B:59:0x01be, B:61:0x01c4, B:63:0x01ca), top: B:75:0x0104 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01b8 A[Catch: Exception -> 0x014d, TryCatch #1 {Exception -> 0x014d, blocks: (B:29:0x0104, B:32:0x0118, B:34:0x0133, B:36:0x0143, B:40:0x0151, B:43:0x0159, B:45:0x0165, B:54:0x01ae, B:56:0x01b4, B:64:0x01cd, B:66:0x01d5, B:68:0x01db, B:57:0x01b8, B:59:0x01be, B:61:0x01c4, B:63:0x01ca), top: B:75:0x0104 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01d5 A[Catch: Exception -> 0x014d, TryCatch #1 {Exception -> 0x014d, blocks: (B:29:0x0104, B:32:0x0118, B:34:0x0133, B:36:0x0143, B:40:0x0151, B:43:0x0159, B:45:0x0165, B:54:0x01ae, B:56:0x01b4, B:64:0x01cd, B:66:0x01d5, B:68:0x01db, B:57:0x01b8, B:59:0x01be, B:61:0x01c4, B:63:0x01ca), top: B:75:0x0104 }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01da  */
    /* JADX WARN: Type inference failed for: r4v2, types: [T, java.util.List] */
    @Override // okhttp3.Interceptor
    @org.jetbrains.annotations.NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public okhttp3.Response intercept(@org.jetbrains.annotations.NotNull okhttp3.Interceptor.Chain r17) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 511
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.net.LoggingInterceptor.intercept(okhttp3.Interceptor$Chain):okhttp3.Response");
    }
}
