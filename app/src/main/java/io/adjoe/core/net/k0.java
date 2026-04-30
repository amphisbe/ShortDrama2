package io.adjoe.core.net;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: $VALUES field not found */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class k0 {
    public static final k0 a;
    public static final k0 b;
    public static final k0 c;

    static {
        k0 k0Var = new k0("USER", 0);
        a = k0Var;
        k0 k0Var2 = new k0("PUBLISHER", 1);
        b = k0Var2;
        k0 k0Var3 = new k0("SYSTEM", 2);
        c = k0Var3;
        EnumEntriesKt.enumEntries(new k0[]{k0Var, k0Var2, k0Var3});
    }

    private k0(String str, int i) {
    }
}
