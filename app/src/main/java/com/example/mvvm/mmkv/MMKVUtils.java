package com.example.mvvm.mmkv;

import android.content.Context;
import android.content.SharedPreferences;
import com.example.mvvm.utils.MainConstant;
import com.tencent.mmkv.MMKV;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0005J\u000e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u000bJ\u0018\u0010\u001b\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u001c\u001a\u00020\u0019J\u0018\u0010\u001d\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u001c\u001a\u00020\u0019J\u0018\u0010\u001e\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u001c\u001a\u00020\u001fJ\u0018\u0010 \u001a\u00020\u001f2\b\u0010\u001a\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u001c\u001a\u00020\u001fJ\u0018\u0010!\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u001c\u001a\u00020\"J\u0018\u0010#\u001a\u00020\"2\b\u0010\u001a\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u001c\u001a\u00020\"J\u001f\u0010$\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u000b2\b\u0010\u001c\u001a\u0004\u0018\u00010%¢\u0006\u0002\u0010&J\u0018\u0010'\u001a\u00020%2\b\u0010\u001a\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u001c\u001a\u00020%J\u001a\u0010(\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u000b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u000bJ\u0018\u0010)\u001a\u00020\u000b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u001c\u001a\u00020\u000bJ\u0010\u0010*\u001a\u00020\u00162\b\u0010\u001a\u001a\u0004\u0018\u00010\u000bJ,\u0010+\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010,2\b\u0010\u001a\u001a\u0004\u0018\u00010\u000b2\u0010\u0010-\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010,J\"\u0010.\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u000b2\u0010\u0010/\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010,J&\u00100\u001a\u001e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b01j\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b`2*\u00020\u000bJ\u0018\u00103\u001a\u00020\u000b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u001c\u001a\u00020\u000bJ\u001a\u00104\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u000b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u000bJ\u0018\u00105\u001a\u00020\u000b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u001c\u001a\u00020\u000bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u000fR\u001a\u0010\u0012\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\r\"\u0004\b\u0014\u0010\u000f¨\u00066"}, d2 = {"Lcom/example/mvvm/mmkv/MMKVUtils;", "", "<init>", "()V", "mContext", "Landroid/content/Context;", "getMContext", "()Landroid/content/Context;", "setMContext", "(Landroid/content/Context;)V", "name", "", "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "isImportFromSp", "setImportFromSp", "playLetName", "getPlayLetName", "setPlayLetName", "init", "", AdminPermission.CONTEXT, "containsKey", "", "key", "putBoolean", "value", "getBoolean", "putFloat", "", "getFloat", "putInt", "", "getInt", "putLong", "", "(Ljava/lang/String;Ljava/lang/Long;)Z", "getLong", "putString", "getString", "removeShare", "getStringSet", "", "defValues", "putStringSet", "values", "toHashMap", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "getMapString", "putPlayLetString", "getPlayLetString", "kotlin_mvvm_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMMKVUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MMKVUtils.kt\ncom/example/mvvm/mmkv/MMKVUtils\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Iterators.kt\nkotlin/collections/CollectionsKt__IteratorsKt\n*L\n1#1,340:1\n1#2:341\n32#3,2:342\n*S KotlinDebug\n*F\n+ 1 MMKVUtils.kt\ncom/example/mvvm/mmkv/MMKVUtils\n*L\n297#1:342,2\n*E\n"})
public final class MMKVUtils {

    @Nullable
    private static Context mContext;

    @NotNull
    public static final MMKVUtils INSTANCE = new MMKVUtils();

    @NotNull
    private static String name = "SharedPreferences_ruit";

    @NotNull
    private static String isImportFromSp = "isImportFromSp";

    @NotNull
    private static String playLetName = "SharedPreferences_playlet";

    public final boolean containsKey(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            MMKV mmkvM9039l = MMKV.m9039l(name);
            Intrinsics.checkNotNullExpressionValue(mmkvM9039l, "mmkvWithID(...)");
            return mmkvM9039l.contains(key);
        } catch (Exception unused) {
            return false;
        }
    }

    public final boolean getBoolean(@Nullable String key, boolean value) {
        try {
            MMKV mmkvM9039l = MMKV.m9039l(name);
            Intrinsics.checkNotNullExpressionValue(mmkvM9039l, "mmkvWithID(...)");
            return mmkvM9039l.I1I(key, value);
        } catch (Exception unused) {
            return value;
        }
    }

    public final float getFloat(@Nullable String key, float value) {
        try {
            MMKV mmkvM9039l = MMKV.m9039l(name);
            Intrinsics.checkNotNullExpressionValue(mmkvM9039l, "mmkvWithID(...)");
            return mmkvM9039l.m9041IL(key, value);
        } catch (Exception unused) {
            return value;
        }
    }

    public final int getInt(@Nullable String key, int value) {
        try {
            MMKV mmkvM9039l = MMKV.m9039l(name);
            Intrinsics.checkNotNullExpressionValue(mmkvM9039l, "mmkvWithID(...)");
            return mmkvM9039l.Ilil(key, value);
        } catch (Exception unused) {
            return value;
        }
    }

    public final long getLong(@Nullable String key, long value) {
        try {
            MMKV mmkvM9039l = MMKV.m9039l(name);
            Intrinsics.checkNotNullExpressionValue(mmkvM9039l, "mmkvWithID(...)");
            return mmkvM9039l.m9048lLi1LL(key, value);
        } catch (Exception unused) {
            return value;
        }
    }

    @Nullable
    public final Context getMContext() {
        return mContext;
    }

    @NotNull
    public final String getMapString(@Nullable String key, @NotNull String value) {
        String str;
        Intrinsics.checkNotNullParameter(value, "value");
        try {
            MMKV mmkvM9039l = MMKV.m9039l(name);
            Intrinsics.checkNotNullExpressionValue(mmkvM9039l, "mmkvWithID(...)");
            String strM9044iILLL1 = mmkvM9039l.m9044iILLL1(MainConstant.VIP_INCOME_REMIND, value);
            if (strM9044iILLL1 == null) {
                strM9044iILLL1 = value;
            }
            str = toHashMap(strM9044iILLL1).get(key);
        } catch (Exception unused) {
        }
        return str == null ? value : str;
    }

    @NotNull
    public final String getName() {
        return name;
    }

    @NotNull
    public final String getPlayLetName() {
        return playLetName;
    }

    @NotNull
    public final String getPlayLetString(@Nullable String key, @NotNull String value) {
        String strM9044iILLL1;
        Intrinsics.checkNotNullParameter(value, "value");
        try {
            MMKV mmkvM9039l = MMKV.m9039l(playLetName);
            Intrinsics.checkNotNullExpressionValue(mmkvM9039l, "mmkvWithID(...)");
            strM9044iILLL1 = mmkvM9039l.m9044iILLL1(key, value);
        } catch (Exception unused) {
        }
        return strM9044iILLL1 == null ? value : strM9044iILLL1;
    }

    @NotNull
    public final String getString(@Nullable String key, @NotNull String value) {
        String strM9044iILLL1;
        Intrinsics.checkNotNullParameter(value, "value");
        try {
            MMKV mmkvM9039l = MMKV.m9039l(name);
            Intrinsics.checkNotNullExpressionValue(mmkvM9039l, "mmkvWithID(...)");
            strM9044iILLL1 = mmkvM9039l.m9044iILLL1(key, value);
        } catch (Exception unused) {
        }
        return strM9044iILLL1 == null ? value : strM9044iILLL1;
    }

    @Nullable
    public final Set<String> getStringSet(@Nullable String key, @Nullable Set<String> defValues) {
        try {
            MMKV mmkvM9039l = MMKV.m9039l(name);
            Intrinsics.checkNotNullExpressionValue(mmkvM9039l, "mmkvWithID(...)");
            return mmkvM9039l.m9042IiL(key, defValues);
        } catch (Exception unused) {
            return defValues;
        }
    }

    public final void init(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        MMKV.iIlLiL(context);
        mContext = context;
        MMKV mmkvM9039l = MMKV.m9039l(name);
        Intrinsics.checkNotNullExpressionValue(mmkvM9039l, "mmkvWithID(...)");
        if (mmkvM9039l.I1I(isImportFromSp, false)) {
            return;
        }
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(name, 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        mmkvM9039l.iIi1(sharedPreferences);
        sharedPreferences.edit().clear().commit();
        mmkvM9039l.m9046lIlii(isImportFromSp, true);
    }

    @NotNull
    public final String isImportFromSp() {
        return isImportFromSp;
    }

    public final boolean putBoolean(@Nullable String key, boolean value) {
        try {
            MMKV mmkvM9039l = MMKV.m9039l(name);
            Intrinsics.checkNotNullExpressionValue(mmkvM9039l, "mmkvWithID(...)");
            mmkvM9039l.m9046lIlii(key, value);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public final boolean putFloat(@Nullable String key, float value) {
        try {
            MMKV mmkvM9039l = MMKV.m9039l(name);
            Intrinsics.checkNotNullExpressionValue(mmkvM9039l, "mmkvWithID(...)");
            mmkvM9039l.m9045lIiI(key, value);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public final boolean putInt(@Nullable String key, int value) {
        try {
            MMKV mmkvM9039l = MMKV.m9039l(name);
            Intrinsics.checkNotNullExpressionValue(mmkvM9039l, "mmkvWithID(...)");
            mmkvM9039l.m9040ILl(key, value);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public final boolean putLong(@Nullable String key, @Nullable Long value) {
        try {
            MMKV mmkvM9039l = MMKV.m9039l(name);
            Intrinsics.checkNotNullExpressionValue(mmkvM9039l, "mmkvWithID(...)");
            if (value == null) {
                return true;
            }
            mmkvM9039l.Lil(key, value.longValue());
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public final boolean putPlayLetString(@Nullable String key, @Nullable String value) {
        try {
            MMKV mmkvM9039l = MMKV.m9039l(playLetName);
            Intrinsics.checkNotNullExpressionValue(mmkvM9039l, "mmkvWithID(...)");
            mmkvM9039l.LlLI1(key, value);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public final boolean putString(@Nullable String key, @Nullable String value) {
        try {
            MMKV mmkvM9039l = MMKV.m9039l(name);
            Intrinsics.checkNotNullExpressionValue(mmkvM9039l, "mmkvWithID(...)");
            mmkvM9039l.LlLI1(key, value);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public final boolean putStringSet(@Nullable String key, @Nullable Set<String> values) {
        try {
            MMKV mmkvM9039l = MMKV.m9039l(name);
            Intrinsics.checkNotNullExpressionValue(mmkvM9039l, "mmkvWithID(...)");
            mmkvM9039l.m9047llL1ii(key, values);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public final void removeShare(@Nullable String key) {
        try {
            MMKV mmkvM9039l = MMKV.m9039l(name);
            Intrinsics.checkNotNullExpressionValue(mmkvM9039l, "mmkvWithID(...)");
            mmkvM9039l.remove(key);
        } catch (Exception unused) {
        }
    }

    public final void setImportFromSp(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        isImportFromSp = str;
    }

    public final void setMContext(@Nullable Context context) {
        mContext = context;
    }

    public final void setName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        name = str;
    }

    public final void setPlayLetName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        playLetName = str;
    }

    @NotNull
    public final HashMap<String, String> toHashMap(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        HashMap<String, String> map = new HashMap<>();
        JSONObject jSONObject = new JSONObject(str);
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            map.put(next, jSONObject.getString(next));
        }
        return map;
    }

    private MMKVUtils() {
    }
}
