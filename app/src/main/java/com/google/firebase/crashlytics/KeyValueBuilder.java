package com.google.firebase.crashlytics;

import L11LlL.L11I;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.firebase.crashlytics.IL1Iii;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u001b\b\u0002\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\bB\t\b\u0010¢\u0006\u0004\b\u0006\u0010\tJ\u000f\u0010\r\u001a\u00020\nH\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000f\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u000f\u0010\u0013J\u001d\u0010\u000f\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0014¢\u0006\u0004\b\u000f\u0010\u0015J\u001d\u0010\u000f\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0016¢\u0006\u0004\b\u000f\u0010\u0017J\u001d\u0010\u000f\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0018¢\u0006\u0004\b\u000f\u0010\u0019J\u001d\u0010\u000f\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u001a¢\u0006\u0004\b\u000f\u0010\u001bJ\u001d\u0010\u000f\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u001cR\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001dR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/google/firebase/crashlytics/KeyValueBuilder;", "", "LL11LlL/L丨1丨1丨I;", "crashlytics", "Lcom/google/firebase/crashlytics/IL1Iii$IL1Iii;", "builder", "<init>", "(LL11LlL/L丨1丨1丨I;Lcom/google/firebase/crashlytics/IL1Iii$IL1Iii;)V", "(LL11LlL/L丨1丨1丨I;)V", "()V", "Lcom/google/firebase/crashlytics/IL1Iii;", "build$com_google_firebase_firebase_crashlytics", "()Lcom/google/firebase/crashlytics/IL1Iii;", InAppPurchaseConstants.METHOD_BUILD, "", "key", "", "value", "", "(Ljava/lang/String;Z)V", "", "(Ljava/lang/String;D)V", "", "(Ljava/lang/String;F)V", "", "(Ljava/lang/String;I)V", "", "(Ljava/lang/String;J)V", "(Ljava/lang/String;Ljava/lang/String;)V", "LL11LlL/L丨1丨1丨I;", "Lcom/google/firebase/crashlytics/IL1Iii$IL1Iii;", "com.google.firebase-firebase-crashlytics"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class KeyValueBuilder {

    @NotNull
    private final IL1Iii.C0428IL1Iii builder;

    @Nullable
    private final L11I crashlytics;

    private KeyValueBuilder(L11I l11i, IL1Iii.C0428IL1Iii c0428IL1Iii) {
        this.crashlytics = l11i;
        this.builder = c0428IL1Iii;
    }

    public final void key(@NotNull String key, boolean value) {
        Intrinsics.checkNotNullParameter(key, "key");
        L11I l11i = this.crashlytics;
        if (l11i == null) {
            Intrinsics.checkNotNullExpressionValue(this.builder.I1I(key, value), "builder.putBoolean(key, value)");
        } else {
            l11i.m1280il(key, value);
            Unit unit = Unit.INSTANCE;
        }
    }

    @NotNull
    public final IL1Iii build$com_google_firebase_firebase_crashlytics() {
        IL1Iii iL1IiiILil = this.builder.ILil();
        Intrinsics.checkNotNullExpressionValue(iL1IiiILil, "builder.build()");
        return iL1IiiILil;
    }

    public final void key(@NotNull String key, double value) {
        Intrinsics.checkNotNullParameter(key, "key");
        L11I l11i = this.crashlytics;
        if (l11i == null) {
            Intrinsics.checkNotNullExpressionValue(this.builder.m6537IL(key, value), "builder.putDouble(key, value)");
        } else {
            l11i.Ilil(key, value);
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void key(@NotNull String key, float value) {
        Intrinsics.checkNotNullParameter(key, "key");
        L11I l11i = this.crashlytics;
        if (l11i == null) {
            Intrinsics.checkNotNullExpressionValue(this.builder.Ilil(key, value), "builder.putFloat(key, value)");
        } else {
            l11i.m1279lLi1LL(key, value);
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @Deprecated(message = "Do not construct this directly. Use `setCustomKeys` instead. To be removed in the next major release.")
    public KeyValueBuilder(@NotNull L11I crashlytics) {
        this(crashlytics, new IL1Iii.C0428IL1Iii());
        Intrinsics.checkNotNullParameter(crashlytics, "crashlytics");
    }

    public final void key(@NotNull String key, int value) {
        Intrinsics.checkNotNullParameter(key, "key");
        L11I l11i = this.crashlytics;
        if (l11i == null) {
            Intrinsics.checkNotNullExpressionValue(this.builder.m6540lLi1LL(key, value), "builder.putInt(key, value)");
        } else {
            l11i.m1278iILLL1(key, value);
            Unit unit = Unit.INSTANCE;
        }
    }

    public KeyValueBuilder() {
        this(null, new IL1Iii.C0428IL1Iii());
    }

    public final void key(@NotNull String key, long value) {
        Intrinsics.checkNotNullParameter(key, "key");
        L11I l11i = this.crashlytics;
        if (l11i == null) {
            Intrinsics.checkNotNullExpressionValue(this.builder.m6539iILLL1(key, value), "builder.putLong(key, value)");
        } else {
            l11i.m1276IiL(key, value);
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void key(@NotNull String key, @NotNull String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        L11I l11i = this.crashlytics;
        if (l11i == null) {
            Intrinsics.checkNotNullExpressionValue(this.builder.m6538IiL(key, value), "builder.putString(key, value)");
        } else {
            l11i.m1277L11I(key, value);
            Unit unit = Unit.INSTANCE;
        }
    }
}
