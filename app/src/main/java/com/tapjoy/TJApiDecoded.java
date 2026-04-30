package com.tapjoy;

import android.content.Context;
import android.content.SharedPreferences;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001J\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/tapjoy/TJApiDecoded;", "", "", "apiKey", "", "decode", "(Ljava/lang/String;)V", "getAppID", "()Ljava/lang/String;", "getSecretKey", "TapjoySDK_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTJApiDecoded.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TJApiDecoded.kt\ncom/tapjoy/TJApiDecoded\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,35:1\n1#2:36\n*E\n"})
public final class TJApiDecoded {

    @NotNull
    public static final TJApiDecoded INSTANCE = new TJApiDecoded();
    public static SharedPreferences a;

    public final void decode(@NotNull String apiKey) {
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorPutString;
        SharedPreferences.Editor editorPutString2;
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Context context = TapjoyConnectCore.getInstance().getContext();
        a = context != null ? context.getSharedPreferences(TapjoyConstants.TJC_PREFERENCE, 0) : null;
        try {
            com.tapjoy.internal.d dVar = new com.tapjoy.internal.d(apiKey);
            if (dVar.c != 1) {
                throw new IllegalArgumentException("The given API key was not for Android.");
            }
            String str = dVar.d;
            Intrinsics.checkNotNullExpressionValue(str, "getAppId(...)");
            if (str.length() <= 0) {
                throw new IllegalArgumentException("The given API key is corrupted.");
            }
            SharedPreferences sharedPreferences = a;
            if (sharedPreferences == null || (editorEdit = sharedPreferences.edit()) == null || (editorPutString = editorEdit.putString("pref_app_id", dVar.d)) == null || (editorPutString2 = editorPutString.putString("pref_secret", dVar.e)) == null) {
                return;
            }
            editorPutString2.apply();
        } catch (IllegalArgumentException e) {
            throw new TapjoyIntegrationException(e.getMessage());
        }
    }

    @NotNull
    public final String getAppID() {
        String string;
        SharedPreferences sharedPreferences = a;
        return (sharedPreferences == null || (string = sharedPreferences.getString("pref_app_id", "")) == null) ? "" : string;
    }

    @NotNull
    public final String getSecretKey() {
        String string;
        SharedPreferences sharedPreferences = a;
        return (sharedPreferences == null || (string = sharedPreferences.getString("pref_secret", "")) == null) ? "" : string;
    }
}
