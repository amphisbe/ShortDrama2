package com.lzx.starrysky.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\f0\u000b2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\fJ&\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00100\u000b2\b\b\u0002\u0010\r\u001a\u00020\u00102\b\b\u0002\u0010\u000e\u001a\u00020\fJ(\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u000b2\b\b\u0002\u0010\r\u001a\u00020\u00122\b\b\u0002\u0010\u000e\u001a\u00020\fJ&\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00140\u000b2\b\b\u0002\u0010\r\u001a\u00020\u00142\b\b\u0002\u0010\u000e\u001a\u00020\fJ&\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00160\u000b2\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u000e\u001a\u00020\fJ\u0012\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u000e\u001a\u00020\fH\u0007J\u0012\u0010\u001a\u001a\u00020\u0019*\u00020\u001b2\u0006\u0010\u000e\u001a\u00020\fR\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u001d"}, d2 = {"Lcom/lzx/starrysky/utils/KtPreferences;", "", "<init>", "()V", "preferences", "Landroid/content/SharedPreferences;", "getPreferences", "()Landroid/content/SharedPreferences;", "preferences$delegate", "Lkotlin/Lazy;", "booleanPref", "Lkotlin/properties/ReadWriteProperty;", "", "default", "synchronous", "intPref", "", "stringPref", "", "longPref", "", "floatPref", "", "defaultValue", "clearAll", "", AdminPermission.EXECUTE, "Landroid/content/SharedPreferences$Editor;", "Companion", "starrysky_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class KtPreferences {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private static Context context;

    /* JADX INFO: renamed from: preferences$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy preferences = LazyKt.lazy(new Function0() { // from class: com.lzx.starrysky.utils.ILil
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return KtPreferences.preferences_delegate$lambda$0();
        }
    });

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\n\u001a\u00020\u000b2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0007R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lcom/lzx/starrysky/utils/KtPreferences$Companion;", "", "<init>", "()V", AdminPermission.CONTEXT, "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "setContext", "(Landroid/content/Context;)V", "init", "", "starrysky_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final void init(@Nullable Context context) {
            Companion companion = KtPreferences.INSTANCE;
            if (companion.getContext() == null) {
                companion.setContext(context);
            }
        }

        @Nullable
        public final Context getContext() {
            return KtPreferences.context;
        }

        public final void setContext(@Nullable Context context) {
            KtPreferences.context = context;
        }
    }

    @JvmStatic
    public static final void init(@Nullable Context context2) {
        INSTANCE.init(context2);
    }

    public static /* synthetic */ ReadWriteProperty booleanPref$default(KtPreferences ktPreferences, boolean z, boolean z2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: booleanPref");
        }
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            z2 = false;
        }
        return ktPreferences.booleanPref(z, z2);
    }

    public static /* synthetic */ void clearAll$default(KtPreferences ktPreferences, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: clearAll");
        }
        if ((i & 1) != 0) {
            z = false;
        }
        ktPreferences.clearAll(z);
    }

    public static /* synthetic */ ReadWriteProperty floatPref$default(KtPreferences ktPreferences, float f, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: floatPref");
        }
        if ((i & 1) != 0) {
            f = 0.0f;
        }
        if ((i & 2) != 0) {
            z = false;
        }
        return ktPreferences.floatPref(f, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SharedPreferences getPreferences() {
        Object value = this.preferences.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (SharedPreferences) value;
    }

    public static /* synthetic */ ReadWriteProperty intPref$default(KtPreferences ktPreferences, int i, boolean z, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: intPref");
        }
        if ((i2 & 1) != 0) {
            i = 0;
        }
        if ((i2 & 2) != 0) {
            z = false;
        }
        return ktPreferences.intPref(i, z);
    }

    public static /* synthetic */ ReadWriteProperty longPref$default(KtPreferences ktPreferences, long j, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: longPref");
        }
        if ((i & 1) != 0) {
            j = 0;
        }
        if ((i & 2) != 0) {
            z = false;
        }
        return ktPreferences.longPref(j, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SharedPreferences preferences_delegate$lambda$0() {
        return PreferenceManager.getDefaultSharedPreferences(context);
    }

    public static /* synthetic */ ReadWriteProperty stringPref$default(KtPreferences ktPreferences, String str, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: stringPref");
        }
        if ((i & 1) != 0) {
            str = "";
        }
        if ((i & 2) != 0) {
            z = false;
        }
        return ktPreferences.stringPref(str, z);
    }

    @NotNull
    public final ReadWriteProperty<Object, Boolean> booleanPref(final boolean z, final boolean synchronous) {
        return new ReadWriteProperty<Object, Boolean>() { // from class: com.lzx.starrysky.utils.KtPreferences.booleanPref.1
            @Override // kotlin.properties.ReadWriteProperty, kotlin.properties.ReadOnlyProperty
            public /* bridge */ /* synthetic */ Object getValue(Object obj, KProperty kProperty) {
                return getValue(obj, (KProperty<?>) kProperty);
            }

            @Override // kotlin.properties.ReadWriteProperty
            public /* bridge */ /* synthetic */ void setValue(Object obj, KProperty kProperty, Boolean bool) {
                setValue(obj, (KProperty<?>) kProperty, bool.booleanValue());
            }

            @Override // kotlin.properties.ReadWriteProperty, kotlin.properties.ReadOnlyProperty
            public Boolean getValue(Object thisRef, KProperty<?> property) {
                Intrinsics.checkNotNullParameter(thisRef, "thisRef");
                Intrinsics.checkNotNullParameter(property, "property");
                return Boolean.valueOf(KtPreferences.this.getPreferences().getBoolean(property.getName(), z));
            }

            public void setValue(Object thisRef, KProperty<?> property, boolean value) {
                Intrinsics.checkNotNullParameter(thisRef, "thisRef");
                Intrinsics.checkNotNullParameter(property, "property");
                KtPreferences ktPreferences = KtPreferences.this;
                SharedPreferences.Editor editorPutBoolean = ktPreferences.getPreferences().edit().putBoolean(property.getName(), value);
                Intrinsics.checkNotNullExpressionValue(editorPutBoolean, "putBoolean(...)");
                ktPreferences.execute(editorPutBoolean, synchronous);
            }
        };
    }

    public final void execute(@NotNull SharedPreferences.Editor editor, boolean z) {
        Intrinsics.checkNotNullParameter(editor, "<this>");
        if (z) {
            editor.commit();
        } else {
            editor.apply();
        }
    }

    @NotNull
    public final ReadWriteProperty<Object, Float> floatPref(final float defaultValue, final boolean synchronous) {
        return new ReadWriteProperty<Object, Float>() { // from class: com.lzx.starrysky.utils.KtPreferences.floatPref.1
            @Override // kotlin.properties.ReadWriteProperty, kotlin.properties.ReadOnlyProperty
            public /* bridge */ /* synthetic */ Object getValue(Object obj, KProperty kProperty) {
                return getValue(obj, (KProperty<?>) kProperty);
            }

            @Override // kotlin.properties.ReadWriteProperty
            public /* bridge */ /* synthetic */ void setValue(Object obj, KProperty kProperty, Float f) {
                setValue(obj, (KProperty<?>) kProperty, f.floatValue());
            }

            @Override // kotlin.properties.ReadWriteProperty, kotlin.properties.ReadOnlyProperty
            public Float getValue(Object thisRef, KProperty<?> property) {
                Intrinsics.checkNotNullParameter(thisRef, "thisRef");
                Intrinsics.checkNotNullParameter(property, "property");
                return Float.valueOf(KtPreferences.this.getPreferences().getFloat(property.getName(), defaultValue));
            }

            public void setValue(Object thisRef, KProperty<?> property, float value) {
                Intrinsics.checkNotNullParameter(thisRef, "thisRef");
                Intrinsics.checkNotNullParameter(property, "property");
                KtPreferences ktPreferences = KtPreferences.this;
                SharedPreferences.Editor editorPutFloat = ktPreferences.getPreferences().edit().putFloat(property.getName(), value);
                Intrinsics.checkNotNullExpressionValue(editorPutFloat, "putFloat(...)");
                ktPreferences.execute(editorPutFloat, synchronous);
            }
        };
    }

    @NotNull
    public final ReadWriteProperty<Object, Integer> intPref(final int i, final boolean synchronous) {
        return new ReadWriteProperty<Object, Integer>() { // from class: com.lzx.starrysky.utils.KtPreferences.intPref.1
            @Override // kotlin.properties.ReadWriteProperty, kotlin.properties.ReadOnlyProperty
            public /* bridge */ /* synthetic */ Object getValue(Object obj, KProperty kProperty) {
                return getValue(obj, (KProperty<?>) kProperty);
            }

            @Override // kotlin.properties.ReadWriteProperty
            public /* bridge */ /* synthetic */ void setValue(Object obj, KProperty kProperty, Integer num) {
                setValue(obj, (KProperty<?>) kProperty, num.intValue());
            }

            @Override // kotlin.properties.ReadWriteProperty, kotlin.properties.ReadOnlyProperty
            public Integer getValue(Object thisRef, KProperty<?> property) {
                Intrinsics.checkNotNullParameter(thisRef, "thisRef");
                Intrinsics.checkNotNullParameter(property, "property");
                return Integer.valueOf(KtPreferences.this.getPreferences().getInt(property.getName(), i));
            }

            public void setValue(Object thisRef, KProperty<?> property, int value) {
                Intrinsics.checkNotNullParameter(thisRef, "thisRef");
                Intrinsics.checkNotNullParameter(property, "property");
                KtPreferences ktPreferences = KtPreferences.this;
                SharedPreferences.Editor editorPutInt = ktPreferences.getPreferences().edit().putInt(property.getName(), value);
                Intrinsics.checkNotNullExpressionValue(editorPutInt, "putInt(...)");
                ktPreferences.execute(editorPutInt, synchronous);
            }
        };
    }

    @NotNull
    public final ReadWriteProperty<Object, Long> longPref(final long j, final boolean synchronous) {
        return new ReadWriteProperty<Object, Long>() { // from class: com.lzx.starrysky.utils.KtPreferences.longPref.1
            @Override // kotlin.properties.ReadWriteProperty, kotlin.properties.ReadOnlyProperty
            public /* bridge */ /* synthetic */ Object getValue(Object obj, KProperty kProperty) {
                return getValue(obj, (KProperty<?>) kProperty);
            }

            @Override // kotlin.properties.ReadWriteProperty
            public /* bridge */ /* synthetic */ void setValue(Object obj, KProperty kProperty, Long l) {
                setValue(obj, (KProperty<?>) kProperty, l.longValue());
            }

            @Override // kotlin.properties.ReadWriteProperty, kotlin.properties.ReadOnlyProperty
            public Long getValue(Object thisRef, KProperty<?> property) {
                Intrinsics.checkNotNullParameter(thisRef, "thisRef");
                Intrinsics.checkNotNullParameter(property, "property");
                return Long.valueOf(KtPreferences.this.getPreferences().getLong(property.getName(), j));
            }

            public void setValue(Object thisRef, KProperty<?> property, long value) {
                Intrinsics.checkNotNullParameter(thisRef, "thisRef");
                Intrinsics.checkNotNullParameter(property, "property");
                KtPreferences ktPreferences = KtPreferences.this;
                SharedPreferences.Editor editorPutLong = ktPreferences.getPreferences().edit().putLong(property.getName(), value);
                Intrinsics.checkNotNullExpressionValue(editorPutLong, "putLong(...)");
                ktPreferences.execute(editorPutLong, synchronous);
            }
        };
    }

    @NotNull
    public final ReadWriteProperty<Object, String> stringPref(@NotNull final String str, final boolean synchronous) {
        Intrinsics.checkNotNullParameter(str, "default");
        return new ReadWriteProperty<Object, String>() { // from class: com.lzx.starrysky.utils.KtPreferences.stringPref.1
            @Override // kotlin.properties.ReadWriteProperty, kotlin.properties.ReadOnlyProperty
            public /* bridge */ /* synthetic */ Object getValue(Object obj, KProperty kProperty) {
                return getValue(obj, (KProperty<?>) kProperty);
            }

            @Override // kotlin.properties.ReadWriteProperty
            public /* bridge */ /* synthetic */ void setValue(Object obj, KProperty kProperty, String str2) {
                setValue2(obj, (KProperty<?>) kProperty, str2);
            }

            @Override // kotlin.properties.ReadWriteProperty, kotlin.properties.ReadOnlyProperty
            public String getValue(Object thisRef, KProperty<?> property) {
                Intrinsics.checkNotNullParameter(thisRef, "thisRef");
                Intrinsics.checkNotNullParameter(property, "property");
                return KtPreferences.this.getPreferences().getString(property.getName(), str);
            }

            /* JADX INFO: renamed from: setValue, reason: avoid collision after fix types in other method */
            public void setValue2(Object thisRef, KProperty<?> property, String value) {
                Intrinsics.checkNotNullParameter(thisRef, "thisRef");
                Intrinsics.checkNotNullParameter(property, "property");
                KtPreferences ktPreferences = KtPreferences.this;
                SharedPreferences.Editor editorPutString = ktPreferences.getPreferences().edit().putString(property.getName(), value);
                Intrinsics.checkNotNullExpressionValue(editorPutString, "putString(...)");
                ktPreferences.execute(editorPutString, synchronous);
            }
        };
    }

    public final void clearAll(boolean synchronous) {
        SharedPreferences.Editor editorClear = getPreferences().edit().clear();
        Intrinsics.checkNotNullExpressionValue(editorClear, "clear(...)");
        execute(editorClear, synchronous);
    }
}
