package com.inmobi.media;

import android.content.Context;
import android.view.View;
import com.inmobi.commons.core.configs.AdConfig;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class B9 extends AbstractC2389r9 {
    @Override // com.inmobi.media.AbstractC2389r9
    public final View a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return new Sc(applicationContext);
    }

    public B9(D9 d9) {
        super(d9);
    }

    @Override // com.inmobi.media.AbstractC2389r9
    public final void a(View view, C2164d8 asset, AdConfig adConfig) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(asset, "asset");
        Intrinsics.checkNotNullParameter(adConfig, "adConfig");
        super.a(view, asset, adConfig);
        HashMap map = D9.c;
        C2326n9.a(view, asset.d);
    }

    @Override // com.inmobi.media.AbstractC2389r9
    public final void a(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        ((Sc) view).g = null;
        super.a(view);
    }
}
