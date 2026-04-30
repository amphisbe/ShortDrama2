package com.example.mvvm.sp;

import android.content.SharedPreferences;
import com.example.mvvm.baseNet.NetHelper;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\n\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\n \t*\u0004\u0018\u00010\u00070\u0007H\u0002¢\u0006\u0002\u0010\nJ#\u0010\u000b\u001a\u00020\f\"\u0004\b\u0000\u0010\r2\u0006\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u0002H\rH\u0016¢\u0006\u0002\u0010\u0010J#\u0010\u0011\u001a\u0002H\r\"\u0004\b\u0000\u0010\r2\u0006\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u0002H\rH\u0016¢\u0006\u0002\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0003H\u0016J\b\u0010\u0015\u001a\u00020\fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/example/mvvm/sp/CommonSpHelper;", "Lcom/example/mvvm/sp/ISP;", "filename", "", "<init>", "(Ljava/lang/String;)V", "preferences", "Landroid/content/SharedPreferences;", "getPreferences", "kotlin.jvm.PlatformType", "()Landroid/content/SharedPreferences;", "setValue", "", "T", "key", "value", "(Ljava/lang/String;Ljava/lang/Object;)V", "getValue", "defaultValue", "(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;", "removeOf", "removeAll", "kotlin_mvvm_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class CommonSpHelper implements ISP {

    @NotNull
    private final String filename;
    private SharedPreferences preferences;

    public CommonSpHelper(@NotNull String filename) {
        Intrinsics.checkNotNullParameter(filename, "filename");
        this.filename = filename;
    }

    private final SharedPreferences getPreferences() {
        return NetHelper.INSTANCE.getmContext().getSharedPreferences(this.filename, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.sp.ISP
    public <T> T getValue(@NotNull String key, T defaultValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        SharedPreferences preferences = getPreferences();
        this.preferences = preferences;
        if (defaultValue instanceof Integer) {
            if (preferences == null) {
                Intrinsics.throwUninitializedPropertyAccessException("preferences");
                preferences = null;
            }
            return (T) Integer.valueOf(preferences.getInt(key, ((Number) defaultValue).intValue()));
        }
        if (defaultValue instanceof String) {
            if (preferences == null) {
                Intrinsics.throwUninitializedPropertyAccessException("preferences");
                preferences = null;
            }
            return (T) preferences.getString(key, (String) defaultValue);
        }
        if (defaultValue instanceof Float) {
            if (preferences == null) {
                Intrinsics.throwUninitializedPropertyAccessException("preferences");
                preferences = null;
            }
            return (T) Float.valueOf(preferences.getFloat(key, ((Number) defaultValue).floatValue()));
        }
        if (defaultValue instanceof Long) {
            if (preferences == null) {
                Intrinsics.throwUninitializedPropertyAccessException("preferences");
                preferences = null;
            }
            return (T) Long.valueOf(preferences.getLong(key, ((Number) defaultValue).longValue()));
        }
        if (defaultValue instanceof Boolean) {
            if (preferences == null) {
                Intrinsics.throwUninitializedPropertyAccessException("preferences");
                preferences = null;
            }
            return (T) Boolean.valueOf(preferences.getBoolean(key, ((Boolean) defaultValue).booleanValue()));
        }
        if (!(defaultValue instanceof Set)) {
            throw new UnsupportedOperationException("unknown type");
        }
        if (preferences == null) {
            Intrinsics.throwUninitializedPropertyAccessException("preferences");
            preferences = null;
        }
        Intrinsics.checkNotNull(defaultValue, "null cannot be cast to non-null type kotlin.collections.Set<kotlin.String>");
        return (T) preferences.getStringSet(key, (Set) defaultValue);
    }

    @Override // com.example.mvvm.sp.ISP
    public void removeOf(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        SharedPreferences.Editor editorEdit = getPreferences().edit();
        editorEdit.remove(key);
        editorEdit.apply();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.sp.ISP
    public <T> void setValue(@NotNull String key, T value) {
        Intrinsics.checkNotNullParameter(key, "key");
        SharedPreferences preferences = getPreferences();
        this.preferences = preferences;
        if (preferences == null) {
            Intrinsics.throwUninitializedPropertyAccessException("preferences");
            preferences = null;
        }
        SharedPreferences.Editor editorEdit = preferences.edit();
        if (value instanceof Integer) {
            editorEdit.putInt(key, ((Number) value).intValue());
        } else if (value instanceof String) {
            editorEdit.putString(key, (String) value);
        } else if (value instanceof Float) {
            editorEdit.putFloat(key, ((Number) value).floatValue());
        } else if (value instanceof Long) {
            editorEdit.putLong(key, ((Number) value).longValue());
        } else if (value instanceof Boolean) {
            editorEdit.putBoolean(key, ((Boolean) value).booleanValue());
        } else {
            if (!(value instanceof Set)) {
                throw new UnsupportedOperationException("unknown type");
            }
            Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.collections.Set<kotlin.String>");
            editorEdit.putStringSet(key, (Set) value);
        }
        editorEdit.apply();
    }

    @Override // com.example.mvvm.sp.ISP
    public void removeAll() {
        SharedPreferences.Editor editorEdit = getPreferences().edit();
        editorEdit.clear();
        editorEdit.apply();
    }
}
