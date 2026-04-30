package com.inmobi.media;

import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.qa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class AbstractC2375qa {
    public static final EnumC2359pa a(byte b) {
        return b == 1 ? EnumC2359pa.a : b == 2 ? EnumC2359pa.c : b == 3 ? EnumC2359pa.b : b == 4 ? EnumC2359pa.d : EnumC2359pa.a;
    }

    public static final boolean b(EnumC2359pa enumC2359pa) {
        Intrinsics.checkNotNullParameter(enumC2359pa, "<this>");
        return enumC2359pa == EnumC2359pa.b || enumC2359pa == EnumC2359pa.d;
    }

    public static final int a(EnumC2359pa enumC2359pa) {
        Intrinsics.checkNotNullParameter(enumC2359pa, "<this>");
        int iOrdinal = enumC2359pa.ordinal();
        if (iOrdinal == 0) {
            return 0;
        }
        if (iOrdinal == 1) {
            return 90;
        }
        if (iOrdinal == 2) {
            return SubsamplingScaleImageView.ORIENTATION_180;
        }
        if (iOrdinal == 3) {
            return SubsamplingScaleImageView.ORIENTATION_270;
        }
        throw new NoWhenBranchMatchedException();
    }
}
