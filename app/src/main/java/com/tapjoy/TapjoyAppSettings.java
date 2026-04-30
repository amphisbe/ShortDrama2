package com.tapjoy;

import android.content.Context;
import android.content.SharedPreferences;
import com.applovin.sdk.AppLovinEventTypes;
import com.safedk.android.analytics.events.RedirectEvent;
import com.tapjoy.TJAdUnitConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\r\bÆ\u0002\u0018\u00002\u00020\u0001J\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0014\u001a\u0004\u0018\u00010\u00072\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\r¢\u0006\u0004\b\u0014\u0010\u0015R(\u0010\u0019\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00078F@BX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\n¨\u0006\u001a"}, d2 = {"Lcom/tapjoy/TapjoyAppSettings;", "", "Landroid/content/Context;", "applicationContext", "", "initSettings", "(Landroid/content/Context;)V", "", AppLovinEventTypes.USER_COMPLETED_LEVEL, "saveLoggingLevel", "(Ljava/lang/String;)V", "result", "paramsHash", "", "expires", "saveConnectResultAndParams", "(Ljava/lang/String;Ljava/lang/String;J)V", "removeConnectResult", "()V", "currentTimeMillis", "getConnectResult", "(Ljava/lang/String;J)Ljava/lang/String;", "getLoggingLevel", "()Ljava/lang/String;", "setLoggingLevel", TJAdUnitConstants.String.LOGGING_LEVEL, "TapjoySDK_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class TapjoyAppSettings {

    @NotNull
    public static final TapjoyAppSettings INSTANCE = new TapjoyAppSettings();
    public static SharedPreferences a;

    public final void saveLoggingLevel(@Nullable String level) {
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorRemove;
        SharedPreferences.Editor editorEdit2;
        SharedPreferences.Editor editorPutString;
        if (level == null || level.length() == 0) {
            SharedPreferences sharedPreferences = a;
            if (sharedPreferences != null && (editorEdit = sharedPreferences.edit()) != null && (editorRemove = editorEdit.remove(TapjoyConstants.PREF_LOG_LEVEL)) != null) {
                editorRemove.apply();
            }
            if (Intrinsics.areEqual((Object) null, RedirectEvent.i)) {
                TapjoyLog.setLoggingLevel(TJLogLevel.DEBUG, true);
                return;
            }
            return;
        }
        SharedPreferences sharedPreferences2 = a;
        if (sharedPreferences2 != null && (editorEdit2 = sharedPreferences2.edit()) != null && (editorPutString = editorEdit2.putString(TapjoyConstants.PREF_LOG_LEVEL, level)) != null) {
            editorPutString.apply();
        }
        if (Intrinsics.areEqual(level, RedirectEvent.i)) {
            TapjoyLog.setLoggingLevel(TJLogLevel.DEBUG, true);
        }
        TapjoyLog.i("Server-side logging enabled");
    }

    @Nullable
    public final String getConnectResult(@NotNull String paramsHash, long currentTimeMillis) {
        Intrinsics.checkNotNullParameter(paramsHash, "paramsHash");
        SharedPreferences sharedPreferences = a;
        String string = sharedPreferences != null ? sharedPreferences.getString(TapjoyConstants.PREF_LAST_CONNECT_RESULT, null) : null;
        if (string != null && string.length() != 0 && paramsHash.length() > 0) {
            SharedPreferences sharedPreferences2 = a;
            if (Intrinsics.areEqual(paramsHash, sharedPreferences2 != null ? sharedPreferences2.getString(TapjoyConstants.PREF_LAST_CONNECT_PARAMS_HASH, null) : null)) {
                SharedPreferences sharedPreferences3 = a;
                long j = sharedPreferences3 != null ? sharedPreferences3.getLong(TapjoyConstants.PREF_LAST_CONNECT_RESULT_EXPIRES, -1L) : -1L;
                if (j < 0 || j >= currentTimeMillis) {
                    return string;
                }
            }
        }
        return null;
    }

    @Nullable
    public final String getLoggingLevel() {
        SharedPreferences sharedPreferences = a;
        if (sharedPreferences != null) {
            return sharedPreferences.getString(TapjoyConstants.PREF_LOG_LEVEL, null);
        }
        return null;
    }

    public final void initSettings(@NotNull Context applicationContext) {
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        a = applicationContext.getSharedPreferences(TapjoyConstants.TJC_PREFERENCE, 0);
    }

    public final void removeConnectResult() {
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorRemove;
        SharedPreferences.Editor editorRemove2;
        SharedPreferences.Editor editorRemove3;
        SharedPreferences sharedPreferences = a;
        if ((sharedPreferences != null ? sharedPreferences.getString(TapjoyConstants.PREF_LAST_CONNECT_PARAMS_HASH, null) : null) != null) {
            SharedPreferences sharedPreferences2 = a;
            if (sharedPreferences2 != null && (editorEdit = sharedPreferences2.edit()) != null && (editorRemove = editorEdit.remove(TapjoyConstants.PREF_LAST_CONNECT_RESULT)) != null && (editorRemove2 = editorRemove.remove(TapjoyConstants.PREF_LAST_CONNECT_PARAMS_HASH)) != null && (editorRemove3 = editorRemove2.remove(TapjoyConstants.PREF_LAST_CONNECT_RESULT_EXPIRES)) != null) {
                editorRemove3.apply();
            }
            TapjoyLog.d("Removed connect result");
        }
    }

    public final void saveConnectResultAndParams(@NotNull String result, @Nullable String paramsHash, long expires) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (result.length() == 0 || paramsHash == null || paramsHash.length() == 0) {
            return;
        }
        SharedPreferences sharedPreferences = a;
        SharedPreferences.Editor editorEdit = sharedPreferences != null ? sharedPreferences.edit() : null;
        if (editorEdit != null) {
            editorEdit.putString(TapjoyConstants.PREF_LAST_CONNECT_RESULT, result);
        }
        if (editorEdit != null) {
            editorEdit.putString(TapjoyConstants.PREF_LAST_CONNECT_PARAMS_HASH, paramsHash);
        }
        if (expires >= 0) {
            if (editorEdit != null) {
                editorEdit.putLong(TapjoyConstants.PREF_LAST_CONNECT_RESULT_EXPIRES, expires);
            }
        } else if (editorEdit != null) {
            editorEdit.remove(TapjoyConstants.PREF_LAST_CONNECT_RESULT_EXPIRES);
        }
        TapjoyLog.d("Stored connect result: " + result);
        if (editorEdit != null) {
            editorEdit.apply();
        }
    }
}
