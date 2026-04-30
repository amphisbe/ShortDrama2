package com.inmobi.media;

import android.widget.RelativeLayout;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class W3 extends Af {
    public final /* synthetic */ RelativeLayout.LayoutParams a;

    public W3(RelativeLayout.LayoutParams layoutParams) {
        this.a = layoutParams;
    }

    @Override // com.inmobi.media.Af
    public final void a(EnumC2359pa orientation, Cf finalInsets) {
        Intrinsics.checkNotNullParameter(orientation, "orientation");
        Intrinsics.checkNotNullParameter(finalInsets, "finalInsets");
        B2.a(finalInsets, this.a, orientation);
    }
}
