package io.adjoe.sdk.internal;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentSkipListSet;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import p139il1Li.L111;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class llI {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static volatile llI f30633I1I;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final IL1Iii f30634ILil = new IL1Iii(null);

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Lazy f30635IL1Iii;

    public static final class IL1Iii {
        public IL1Iii() {
        }

        public /* synthetic */ IL1Iii(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final llI IL1Iii(Context context) {
            llI lli2;
            Intrinsics.checkNotNullParameter(context, "context");
            llI lli3 = llI.f30633I1I;
            if (lli3 != null) {
                return lli3;
            }
            synchronized (this) {
                lli2 = llI.f30633I1I;
                if (lli2 == null) {
                    lli2 = new llI(context, null);
                    llI.f30633I1I = lli2;
                }
            }
            return lli2;
        }
    }

    public static final class ILil extends Lambda implements Function0 {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ Context f15979ill;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ILil(Context context) {
            super(0);
            this.f15979ill = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.f15979ill.getSharedPreferences("adjoe", 0);
        }
    }

    public /* synthetic */ llI(Context context, DefaultConstructorMarker defaultConstructorMarker) {
        this(context);
    }

    public static final llI I1I(Context context) {
        return f30634ILil.IL1Iii(context);
    }

    public llI(Context context) {
        this.f30635IL1Iii = LazyKt.lazy(new ILil(context));
    }

    public final void Ilil(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        SharedPreferences.Editor editor = m10914L11I().edit();
        Intrinsics.checkNotNullExpressionValue(editor, "editor");
        editor.remove(key);
        editor.apply();
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final Object m10913IL(String key, Class clazz, Object obj) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        try {
        } catch (ClassCastException e) {
            e.printStackTrace();
        }
        if (Intrinsics.areEqual(clazz, String.class)) {
            return m10914L11I().getString(key, obj instanceof String ? (String) obj : null);
        }
        boolean zAreEqual = true;
        if (Intrinsics.areEqual(clazz, Integer.TYPE) ? true : Intrinsics.areEqual(clazz, Integer.class)) {
            SharedPreferences sharedPreferencesM10914L11I = m10914L11I();
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            return Integer.valueOf(sharedPreferencesM10914L11I.getInt(key, num != null ? num.intValue() : -1));
        }
        if (Intrinsics.areEqual(clazz, Boolean.TYPE) ? true : Intrinsics.areEqual(clazz, Boolean.class)) {
            SharedPreferences sharedPreferencesM10914L11I2 = m10914L11I();
            Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
            return Boolean.valueOf(sharedPreferencesM10914L11I2.getBoolean(key, bool != null ? bool.booleanValue() : false));
        }
        if (Intrinsics.areEqual(clazz, Float.TYPE) ? true : Intrinsics.areEqual(clazz, Float.class)) {
            SharedPreferences sharedPreferencesM10914L11I3 = m10914L11I();
            Float f = obj instanceof Float ? (Float) obj : null;
            return Float.valueOf(sharedPreferencesM10914L11I3.getFloat(key, f != null ? f.floatValue() : -1.0f));
        }
        if (Intrinsics.areEqual(clazz, Long.TYPE) ? true : Intrinsics.areEqual(clazz, Long.class)) {
            SharedPreferences sharedPreferencesM10914L11I4 = m10914L11I();
            Long l = obj instanceof Long ? (Long) obj : null;
            return Long.valueOf(sharedPreferencesM10914L11I4.getLong(key, l != null ? l.longValue() : -1L));
        }
        if (!Intrinsics.areEqual(clazz, Set.class)) {
            zAreEqual = Intrinsics.areEqual(clazz, Set.class);
        }
        if (zAreEqual) {
            Set<String> stringSet = m10914L11I().getStringSet(key, obj instanceof Set ? (Set) obj : null);
            if (stringSet != null) {
                return new ConcurrentSkipListSet(stringSet);
            }
            return obj;
        }
        throw new IllegalArgumentException("Unsupported type: " + clazz.getSimpleName());
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final SharedPreferences m10914L11I() {
        Object value = this.f30635IL1Iii.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (SharedPreferences) value;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final void m10916lLi1LL(String key, Object obj) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (obj != null) {
            SharedPreferences sharedPreferencesM10914L11I = m10914L11I();
            Intrinsics.checkNotNullParameter(sharedPreferencesM10914L11I, "<this>");
            if (obj instanceof String) {
                SharedPreferences.Editor editor = sharedPreferencesM10914L11I.edit();
                Intrinsics.checkNotNullExpressionValue(editor, "editor");
                editor.putString(key, (String) obj);
                editor.apply();
                return;
            }
            if (obj instanceof Integer) {
                SharedPreferences.Editor editor2 = sharedPreferencesM10914L11I.edit();
                Intrinsics.checkNotNullExpressionValue(editor2, "editor");
                editor2.putInt(key, ((Number) obj).intValue());
                editor2.apply();
                return;
            }
            if (obj instanceof Boolean) {
                SharedPreferences.Editor editor3 = sharedPreferencesM10914L11I.edit();
                Intrinsics.checkNotNullExpressionValue(editor3, "editor");
                editor3.putBoolean(key, ((Boolean) obj).booleanValue());
                editor3.apply();
                return;
            }
            if (obj instanceof Float) {
                SharedPreferences.Editor editor4 = sharedPreferencesM10914L11I.edit();
                Intrinsics.checkNotNullExpressionValue(editor4, "editor");
                editor4.putFloat(key, ((Number) obj).floatValue());
                editor4.apply();
                return;
            }
            if (obj instanceof Long) {
                SharedPreferences.Editor editor5 = sharedPreferencesM10914L11I.edit();
                Intrinsics.checkNotNullExpressionValue(editor5, "editor");
                editor5.putLong(key, ((Number) obj).longValue());
                editor5.apply();
                return;
            }
            if (!(obj instanceof Set)) {
                StringBuilder sbIL1Iii = L111.IL1Iii("Unsupported type: ");
                sbIL1Iii.append(obj.getClass().getSimpleName());
                throw new IllegalArgumentException(sbIL1Iii.toString());
            }
            SharedPreferences.Editor editor6 = sharedPreferencesM10914L11I.edit();
            Intrinsics.checkNotNullExpressionValue(editor6, "editor");
            Iterable iterable = (Iterable) obj;
            if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    if (!(it.next() instanceof String)) {
                        throw new IllegalArgumentException("Set contains non-string elements");
                    }
                }
            }
            SharedPreferences.Editor editor7 = sharedPreferencesM10914L11I.edit();
            Intrinsics.checkNotNullExpressionValue(editor7, "editor");
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.Set<kotlin.String>");
            editor7.putStringSet(key, (Set) obj);
            editor7.apply();
            editor6.apply();
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final Set m10915iILLL1() {
        return m10914L11I().getAll().keySet();
    }
}
