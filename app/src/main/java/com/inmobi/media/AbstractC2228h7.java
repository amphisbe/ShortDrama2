package com.inmobi.media;

import androidx.annotation.VisibleForTesting;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.inmobi.media.h7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class AbstractC2228h7 {
    public static byte a;
    public static boolean b;

    @JvmStatic
    public static final void a(byte b2, @NotNull String tag, @Nullable String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (b) {
            System.out.println((Object) str);
        }
        if (b2 == 1) {
            byte b3 = a;
            if (2 == b3 || 1 == b3 || 3 == b3) {
                Intrinsics.checkNotNull(str);
                return;
            }
            return;
        }
        if (b2 == 2) {
            byte b4 = a;
            if (2 == b4 || 3 == b4) {
                Intrinsics.checkNotNull(str);
                return;
            }
            return;
        }
        if (b2 == 3) {
            Intrinsics.checkNotNull(str);
            if (str.length() > 4000) {
                b(tag, str);
            }
        }
    }

    public static void b(String str, String str2) {
        if (str2.length() > 4000) {
            Intrinsics.checkNotNullExpressionValue(str2.substring(0, 4000), "this as java.lang.String…ing(startIndex, endIndex)");
            String strSubstring = str2.substring(4000);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String).substring(startIndex)");
            b(str, strSubstring);
        }
    }

    @JvmStatic
    public static final void a(@NotNull String tag, @Nullable String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        a((byte) 3, tag, str);
    }

    @JvmStatic
    public static final void a(@Nullable String str, @Nullable String str2, @Nullable Throwable th) {
        a((byte) 3, str, str2, th);
    }

    @JvmStatic
    public static final void a(byte b2, @Nullable String str, @Nullable String str2, @Nullable Throwable th) {
        if (b) {
            System.out.println((Object) str2);
        }
    }

    @JvmStatic
    public static final void a(byte b2) {
        a = b2;
    }

    @JvmStatic
    @VisibleForTesting(otherwise = 5)
    public static final void a(boolean z) {
        b = z;
    }
}
