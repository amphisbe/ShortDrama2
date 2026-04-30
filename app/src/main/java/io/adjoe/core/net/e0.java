package io.adjoe.core.net;

import java.util.Locale;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: $VALUES field not found */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class e0 {
    public static final e0 a;
    public static final e0 b;

    static {
        e0 e0Var = new e0("FATAL", 0);
        a = e0Var;
        e0 e0Var2 = new e0("ERROR", 1);
        b = e0Var2;
        EnumEntriesKt.enumEntries(new e0[]{e0Var, e0Var2, new e0("WARN", 2), new e0("INFO", 3), new e0("DEBUG", 4)});
    }

    private e0(String str, int i) {
    }

    @Override // java.lang.Enum
    @NotNull
    public final String toString() {
        String lowerCase = name().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }
}
