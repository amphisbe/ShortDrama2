package com.novelah.net;

import android.os.Build;
import com.example.mvvm.baseNet.BaseRequest;
import com.example.mvvm.tools.LogUtil;
import com.example.mvvm.utils.AbstractC1862ILl;
import com.example.mvvm.utils.AppUtils;
import com.example.mvvm.utils.EncryptUtils;
import com.example.mvvm.utils.ILL;
import com.example.mvvm.utils.L11I;
import com.example.mvvm.utils.Lil;
import com.novelah.App;
import com.novelah.util.li11;
import com.safedk.android.a.g;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okio.Buffer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0012\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0002J\b\u0010\f\u001a\u00020\tH\u0002¨\u0006\r"}, d2 = {"Lcom/novelah/net/EncryptInterceptor;", "Lokhttp3/Interceptor;", "<init>", "()V", "intercept", "Lokhttp3/Response;", "chain", "Lokhttp3/Interceptor$Chain;", "bodyToString", "", "request", "Lokhttp3/RequestBody;", "getUserAgent", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EncryptInterceptor implements Interceptor {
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

    private final String getUserAgent() {
        AppUtils appUtils = AppUtils.INSTANCE;
        App.Companion companion = App.INSTANCE;
        String str = String.format("Android/%s/Android/%s/%s/%s/%s/%s/%s/%s", Build.BRAND, Build.VERSION.RELEASE, "guaguazhuan", appUtils.appVersionName(companion.getInstance()), appUtils.appIsFromGooglePlay(companion.getInstance()), AbstractC1862ILl.I1I(companion.getInstance()), appUtils.getLocalIpAddress(), appUtils.appPackageName(companion.getInstance()));
        String str2 = String.format("%s/%s/%s/%s/%s/%s/%s/%s/%s", "", "", "", "", "", ILL.I1I(companion.getInstance()), com.example.mvvm.utils.IL1Iii.I1I(companion.getInstance()), "", "");
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str3 = String.format("%s/%s", Arrays.copyOf(new Object[]{str, str2}, 2));
        Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
        String str4 = String.format("%s/%s", str3, L11I.IL1Iii(L11I.IL1Iii(str3) + "guaguazhuan123"));
        Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
        return str4;
    }

    @Override // okhttp3.Interceptor
    @NotNull
    public Response intercept(@NotNull Interceptor.Chain chain) {
        int i;
        Intrinsics.checkNotNullParameter(chain, "chain");
        Request request = chain.request();
        String url = request.url().getUrl();
        String element = li11.f28903IL1Iii;
        if (element.length() == 0) {
            element = "https://storymorph-api.pointsculture.com";
        }
        if (request.body() != null) {
            String strBodyToString = bodyToString(request.body());
            Type type = new iiLIL.IL1Iii<Map<String, ? extends Object>>() { // from class: com.novelah.net.EncryptInterceptor$intercept$1$type$1
            }.getType();
            Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
            com.google.gson.I1I i1i = new com.google.gson.I1I();
            Object objM6856lIiI = i1i.m6856lIiI(strBodyToString, type);
            Intrinsics.checkNotNullExpressionValue(objM6856lIiI, "fromJson(...)");
            Object objM6856lIiI2 = i1i.m6856lIiI(i1i.I11li1(new BaseRequest()), type);
            Intrinsics.checkNotNullExpressionValue(objM6856lIiI2, "fromJson(...)");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.putAll((Map) objM6856lIiI2);
            linkedHashMap.putAll((Map) objM6856lIiI);
            linkedHashMap.put("userid", Lil.m4426IL());
            linkedHashMap.put("userId", Lil.m4426IL());
            String strI11li1 = i1i.I11li1(linkedHashMap);
            LogUtil logUtil = LogUtil.INSTANCE;
            if (logUtil.getIS_DEBUG()) {
                Object obj = linkedHashMap.get("Method");
                i = 1;
                if (!Intrinsics.areEqual(request.method(), "POST") && !Intrinsics.areEqual(request.method(), g.f)) {
                    StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                    String str = String.format("%s\n%s\n", Arrays.copyOf(new Object[]{"请求URL>>" + ((Object) element), "请求方法>>" + obj}, 2));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    logUtil.showHttpApiLog(str);
                } else if (StringsKt.contains$default((CharSequence) url, (CharSequence) "UpLoadFile", false, 2, (Object) null)) {
                    StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
                    String str2 = String.format("%s\n%s\n", Arrays.copyOf(new Object[]{"请求URL>>" + ((Object) element), "请求方法>>" + obj}, 2));
                    Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                    logUtil.showHttpApiLog(str2);
                } else {
                    StringCompanionObject stringCompanionObject3 = StringCompanionObject.INSTANCE;
                    String str3 = String.format("%s\n%s\n%s\n", Arrays.copyOf(new Object[]{"请求URL>>" + ((Object) element), "请求方法>>" + obj, "Request>>" + strI11li1}, 3));
                    Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                    logUtil.showHttpApiLog(str3);
                }
            } else {
                i = 1;
            }
            Request.Builder builderMethod = request.newBuilder().addHeader("content-pwd", "1").addHeader("User-Agent", getUserAgent()).method(request.method(), RequestBody.INSTANCE.create(EncryptUtils.INSTANCE.toJson(strI11li1), MediaType.INSTANCE.get("application/json")));
            Intrinsics.checkNotNullExpressionValue(element, "element");
            request = builderMethod.url(element).build();
            if (logUtil.getIS_DEBUG()) {
                StringCompanionObject stringCompanionObject4 = StringCompanionObject.INSTANCE;
                int i2 = i;
                Object[] objArr = new Object[i2];
                objArr[0] = "Header>>" + request.headers();
                String str4 = String.format("%s\n", Arrays.copyOf(objArr, i2));
                Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
                logUtil.showHttpHeaderLog(str4);
            }
        }
        return chain.proceed(request);
    }
}
