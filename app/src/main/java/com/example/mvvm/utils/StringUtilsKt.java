package com.example.mvvm.utils;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001¨\u0006\u0003"}, d2 = {"doubleString", "", "input", "kotlin_mvvm_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class StringUtilsKt {
    @NotNull
    public static final String doubleString(@NotNull String input) {
        Intrinsics.checkNotNullParameter(input, "input");
        return input + input;
    }
}
