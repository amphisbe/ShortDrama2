package io.adjoe.sdk.internal;

import android.content.Context;
import android.content.SharedPreferences;
import io.adjoe.sdk.R$string;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentSkipListSet;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.text.MatchResult;
import kotlin.text.Regex;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class p2 {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public String f30651I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public String f30652IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public String f30653ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public a f30654Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public String f15989IL;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public String f15990lLi1LL;

    public static final class IL1Iii extends Lambda implements Function1 {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ Map f15991ill;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public IL1Iii(Map map) {
            super(1);
            this.f15991ill = map;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            MatchResult matchResult = (MatchResult) obj;
            Intrinsics.checkNotNullParameter(matchResult, "matchResult");
            String str = (String) this.f15991ill.get(matchResult.getGroupValues().get(1));
            return str != null ? str : matchResult.getValue();
        }
    }

    /* JADX WARN: $VALUES field not found */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static final class a {
        public static final a a;
        public static final a b;

        static {
            a aVar = new a("TIME_BASED", 0);
            a = aVar;
            a aVar2 = new a("EVENT_BASED", 1);
            b = aVar2;
            EnumEntriesKt.enumEntries(new a[]{aVar, aVar2});
        }

        private a(String str, int i) {
        }
    }

    public p2(a type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.f15989IL = "";
        a aVar = a.a;
        this.f30654Ilil = type;
    }

    public final String I1I(String str) {
        return new Regex("\\{([^{}]*)\\}").replace(str, new IL1Iii(MapsKt.mapOf(TuplesKt.to("reward_amount", this.f30653ILil), TuplesKt.to("currency", this.f30652IL1Iii), TuplesKt.to("app_name", this.f30651I1I))));
    }

    public final String IL1Iii() {
        return this.f15990lLi1LL;
    }

    public final String ILil(Context context) {
        String string;
        String str;
        Set<String> setEmptySet;
        String string2;
        Intrinsics.checkNotNullParameter(context, "context");
        a aVar = this.f30654Ilil;
        a aVar2 = a.a;
        Class cls = Long.TYPE;
        Class cls2 = Float.TYPE;
        Class cls3 = Boolean.TYPE;
        Class cls4 = Integer.TYPE;
        if (aVar == aVar2) {
            String string3 = context.getResources().getString(R$string.fg_notification_2_title_value_currency, this.f30653ILil, this.f30652IL1Iii);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            String strM10795I1L11L = I11L.m10795I1L11L();
            llI lliIL1Iii = llI.f30634ILil.IL1Iii(context);
            String strIL1Iii = p139il1Li.I1I.IL1Iii(strM10795I1L11L, "_playtime_reward_notification");
            SharedPreferences sharedPreferencesM10914L11I = lliIL1Iii.m10914L11I();
            try {
                KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(String.class);
                if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String.class))) {
                    string2 = sharedPreferencesM10914L11I.getString(strIL1Iii, "");
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(cls4))) {
                    string2 = (String) Integer.valueOf(sharedPreferencesM10914L11I.getInt(strIL1Iii, -1));
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(cls3))) {
                    string2 = (String) Boolean.valueOf(sharedPreferencesM10914L11I.getBoolean(strIL1Iii, false));
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(cls2))) {
                    string2 = (String) Float.valueOf(sharedPreferencesM10914L11I.getFloat(strIL1Iii, -1.0f));
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(cls))) {
                    string2 = (String) Long.valueOf(sharedPreferencesM10914L11I.getLong(strIL1Iii, -1L));
                } else {
                    if (!Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Set.class))) {
                        throw new IllegalArgumentException("Unsupported type: " + Reflection.getOrCreateKotlinClass(String.class).getSimpleName());
                    }
                    setEmptySet = "" instanceof Set ? (Set) "" : null;
                    if (setEmptySet == null) {
                        setEmptySet = SetsKt.emptySet();
                    }
                    string2 = (String) new ConcurrentSkipListSet(sharedPreferencesM10914L11I.getStringSet(strIL1Iii, setEmptySet));
                }
            } catch (ClassCastException e) {
                e.printStackTrace();
                string2 = "";
            }
            str = string2 != null ? string2 : "";
            return str.length() == 0 ? string3 : I1I(str);
        }
        String string4 = context.getResources().getString(R$string.fg_notification_2_title_value_currency, this.f30653ILil, this.f30652IL1Iii);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        String strM10795I1L11L2 = I11L.m10795I1L11L();
        llI lliIL1Iii2 = llI.f30634ILil.IL1Iii(context);
        String strIL1Iii2 = p139il1Li.I1I.IL1Iii(strM10795I1L11L2, "_advance_reward_notification");
        SharedPreferences sharedPreferencesM10914L11I2 = lliIL1Iii2.m10914L11I();
        try {
            KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(String.class);
            if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(String.class))) {
                string = sharedPreferencesM10914L11I2.getString(strIL1Iii2, "");
            } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(cls4))) {
                string = (String) Integer.valueOf(sharedPreferencesM10914L11I2.getInt(strIL1Iii2, -1));
            } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(cls3))) {
                string = (String) Boolean.valueOf(sharedPreferencesM10914L11I2.getBoolean(strIL1Iii2, false));
            } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(cls2))) {
                string = (String) Float.valueOf(sharedPreferencesM10914L11I2.getFloat(strIL1Iii2, -1.0f));
            } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(cls))) {
                string = (String) Long.valueOf(sharedPreferencesM10914L11I2.getLong(strIL1Iii2, -1L));
            } else {
                if (!Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Set.class))) {
                    throw new IllegalArgumentException("Unsupported type: " + Reflection.getOrCreateKotlinClass(String.class).getSimpleName());
                }
                setEmptySet = "" instanceof Set ? (Set) "" : null;
                if (setEmptySet == null) {
                    setEmptySet = SetsKt.emptySet();
                }
                string = (String) new ConcurrentSkipListSet(sharedPreferencesM10914L11I2.getStringSet(strIL1Iii2, setEmptySet));
            }
        } catch (ClassCastException e2) {
            e2.printStackTrace();
            string = "";
        }
        str = string != null ? string : "";
        return str.length() == 0 ? string4 : I1I(str);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final void m10934IL(String str) {
        this.f15990lLi1LL = str;
    }
}
