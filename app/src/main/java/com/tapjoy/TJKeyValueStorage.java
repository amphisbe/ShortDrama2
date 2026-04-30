package com.tapjoy;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DoubleCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\f\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bJ!\u0010\u000b\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\r\u001a\u0004\u0018\u00010\u00012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u000f\u0010\u000eJ#\u0010\u0011\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0014\u001a\u00020\u00132\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0010\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0017\u001a\u00020\u00162\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0010\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001a\u001a\u00020\u00192\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0010\u001a\u00020\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001d\u001a\u00020\u001c2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0010\u001a\u00020\u001c¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010 \u001a\u00020\u001f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0010\u001a\u00020\u001f¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\"\u0010#J\r\u0010$\u001a\u00020\n¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\u00162\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b&\u0010'R\u0011\u0010*\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b(\u0010)¨\u0006+"}, d2 = {"Lcom/tapjoy/TJKeyValueStorage;", "", "Landroid/content/Context;", AdminPermission.CONTEXT, "<init>", "(Landroid/content/Context;)V", "", "key", "(Landroid/content/Context;Ljava/lang/String;)V", "value", "", "setValue", "(Ljava/lang/String;Ljava/lang/Object;)V", "getValue", "(Ljava/lang/String;)Ljava/lang/Object;", "getValueType", "defaultValue", "getString", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "", "getInt", "(Ljava/lang/String;I)I", "", "getBoolean", "(Ljava/lang/String;Z)Z", "", "getLong", "(Ljava/lang/String;J)J", "", "getFloat", "(Ljava/lang/String;F)F", "", "getDouble", "(Ljava/lang/String;D)D", "remove", "(Ljava/lang/String;)V", "reset", "()V", "contains", "(Ljava/lang/String;)Z", "getSize", "()I", "size", "TapjoySDK_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class TJKeyValueStorage {
    public final SharedPreferences a;

    public TJKeyValueStorage(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context.getSharedPreferences("tjJSSharedPreference", 0);
    }

    public final boolean contains(@Nullable String key) {
        SharedPreferences sharedPreferences = this.a;
        if (sharedPreferences != null) {
            return sharedPreferences.contains(key);
        }
        return false;
    }

    public final boolean getBoolean(@Nullable String key, boolean defaultValue) {
        SharedPreferences sharedPreferences = this.a;
        if (sharedPreferences != null) {
            return sharedPreferences.getBoolean(key, defaultValue);
        }
        return false;
    }

    public final double getDouble(@Nullable String key, double defaultValue) {
        DoubleCompanionObject doubleCompanionObject = DoubleCompanionObject.INSTANCE;
        SharedPreferences sharedPreferences = this.a;
        return Double.longBitsToDouble(sharedPreferences != null ? sharedPreferences.getLong(key, (long) defaultValue) : -1L);
    }

    public final float getFloat(@Nullable String key, float defaultValue) {
        SharedPreferences sharedPreferences = this.a;
        if (sharedPreferences != null) {
            return sharedPreferences.getFloat(key, defaultValue);
        }
        return -1.0f;
    }

    public final int getInt(@Nullable String key, int defaultValue) {
        SharedPreferences sharedPreferences = this.a;
        if (sharedPreferences != null) {
            return sharedPreferences.getInt(key, defaultValue);
        }
        return -1;
    }

    public final long getLong(@Nullable String key, long defaultValue) {
        SharedPreferences sharedPreferences = this.a;
        if (sharedPreferences != null) {
            return sharedPreferences.getLong(key, defaultValue);
        }
        return -1L;
    }

    public final int getSize() {
        Map<String, ?> all;
        SharedPreferences sharedPreferences = this.a;
        if (sharedPreferences == null || (all = sharedPreferences.getAll()) == null) {
            return 0;
        }
        return all.size();
    }

    @Nullable
    public final String getString(@Nullable String key, @Nullable String defaultValue) {
        SharedPreferences sharedPreferences = this.a;
        if (sharedPreferences != null) {
            return sharedPreferences.getString(key, defaultValue);
        }
        return null;
    }

    @Nullable
    public final Object getValue(@Nullable String key) {
        Map<String, ?> all;
        SharedPreferences sharedPreferences = this.a;
        Object obj = (sharedPreferences == null || (all = sharedPreferences.getAll()) == null) ? null : all.get(key);
        if (obj == null) {
            return null;
        }
        if (obj instanceof String) {
            CharSequence charSequence = (CharSequence) obj;
            return StringsKt.contains$default(charSequence, (CharSequence) "tjJSON@", false, 2, (Object) null) ? new JSONObject(StringsKt.replace$default((String) obj, "tjJSON@", "", false, 4, (Object) null)) : StringsKt.contains$default(charSequence, (CharSequence) "tjJSONArray@", false, 2, (Object) null) ? new JSONArray(StringsKt.replace$default((String) obj, "tjJSONArray@", "", false, 4, (Object) null)) : obj;
        }
        if (!(obj instanceof Long)) {
            return obj;
        }
        DoubleCompanionObject doubleCompanionObject = DoubleCompanionObject.INSTANCE;
        return Double.valueOf(Double.longBitsToDouble(((Number) obj).longValue()));
    }

    @Nullable
    public final Object getValueType(@Nullable String key) {
        Map<String, ?> all;
        Object obj;
        SharedPreferences sharedPreferences = this.a;
        if (sharedPreferences == null || (all = sharedPreferences.getAll()) == null || (obj = all.get(key)) == null) {
            return null;
        }
        return obj.getClass();
    }

    public final void remove(@Nullable String key) {
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorRemove;
        SharedPreferences sharedPreferences = this.a;
        if (sharedPreferences == null || (editorEdit = sharedPreferences.edit()) == null || (editorRemove = editorEdit.remove(key)) == null) {
            return;
        }
        editorRemove.apply();
    }

    public final void reset() {
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorClear;
        SharedPreferences sharedPreferences = this.a;
        if (sharedPreferences == null || (editorEdit = sharedPreferences.edit()) == null || (editorClear = editorEdit.clear()) == null) {
            return;
        }
        editorClear.apply();
    }

    public final void setValue(@Nullable String key, @Nullable Object value) {
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorRemove;
        SharedPreferences sharedPreferences;
        SharedPreferences.Editor editorEdit2;
        SharedPreferences.Editor editorPutBoolean;
        SharedPreferences.Editor editorEdit3;
        SharedPreferences.Editor editorPutFloat;
        SharedPreferences.Editor editorEdit4;
        SharedPreferences.Editor editorPutLong;
        SharedPreferences.Editor editorEdit5;
        SharedPreferences.Editor editorPutLong2;
        SharedPreferences.Editor editorEdit6;
        SharedPreferences.Editor editorEdit7;
        SharedPreferences.Editor editorEdit8;
        SharedPreferences.Editor editorPutInt;
        SharedPreferences.Editor editorEdit9;
        SharedPreferences.Editor editorPutString;
        if (value == null || value == JSONObject.NULL) {
            SharedPreferences sharedPreferences2 = this.a;
            if (sharedPreferences2 == null || (editorEdit = sharedPreferences2.edit()) == null || (editorRemove = editorEdit.remove(key)) == null) {
                return;
            }
            editorRemove.apply();
            return;
        }
        if (value instanceof String) {
            SharedPreferences sharedPreferences3 = this.a;
            if (sharedPreferences3 == null || (editorEdit9 = sharedPreferences3.edit()) == null || (editorPutString = editorEdit9.putString(key, StringsKt.replace$default((String) value, "\"", "\\\"", false, 4, (Object) null))) == null) {
                return;
            }
            editorPutString.apply();
            return;
        }
        if (value instanceof Integer) {
            SharedPreferences sharedPreferences4 = this.a;
            if (sharedPreferences4 == null || (editorEdit8 = sharedPreferences4.edit()) == null || (editorPutInt = editorEdit8.putInt(key, ((Number) value).intValue())) == null) {
                return;
            }
            editorPutInt.apply();
            return;
        }
        if (value instanceof JSONObject) {
            SharedPreferences sharedPreferences5 = this.a;
            if (sharedPreferences5 == null || (editorEdit7 = sharedPreferences5.edit()) == null) {
                return;
            }
            SharedPreferences.Editor editorPutString2 = editorEdit7.putString(key, "tjJSON@" + value);
            if (editorPutString2 != null) {
                editorPutString2.apply();
                return;
            }
            return;
        }
        if (value instanceof JSONArray) {
            SharedPreferences sharedPreferences6 = this.a;
            if (sharedPreferences6 == null || (editorEdit6 = sharedPreferences6.edit()) == null) {
                return;
            }
            SharedPreferences.Editor editorPutString3 = editorEdit6.putString(key, "tjJSONArray@" + value);
            if (editorPutString3 != null) {
                editorPutString3.apply();
                return;
            }
            return;
        }
        if (value instanceof Long) {
            SharedPreferences sharedPreferences7 = this.a;
            if (sharedPreferences7 == null || (editorEdit5 = sharedPreferences7.edit()) == null || (editorPutLong2 = editorEdit5.putLong(key, ((Number) value).longValue())) == null) {
                return;
            }
            editorPutLong2.apply();
            return;
        }
        if (value instanceof Double) {
            SharedPreferences sharedPreferences8 = this.a;
            if (sharedPreferences8 == null || (editorEdit4 = sharedPreferences8.edit()) == null || (editorPutLong = editorEdit4.putLong(key, Double.doubleToRawLongBits(((Number) value).doubleValue()))) == null) {
                return;
            }
            editorPutLong.apply();
            return;
        }
        if (value instanceof Float) {
            SharedPreferences sharedPreferences9 = this.a;
            if (sharedPreferences9 == null || (editorEdit3 = sharedPreferences9.edit()) == null || (editorPutFloat = editorEdit3.putFloat(key, ((Number) value).floatValue())) == null) {
                return;
            }
            editorPutFloat.apply();
            return;
        }
        if (!(value instanceof Boolean) || (sharedPreferences = this.a) == null || (editorEdit2 = sharedPreferences.edit()) == null || (editorPutBoolean = editorEdit2.putBoolean(key, ((Boolean) value).booleanValue())) == null) {
            return;
        }
        editorPutBoolean.apply();
    }

    public TJKeyValueStorage(@NotNull Context context, @Nullable String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context.getSharedPreferences(str, 0);
    }
}
