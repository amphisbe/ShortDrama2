package com.inmobi.media;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import com.inmobi.commons.core.configs.AdConfig;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class A9 extends AbstractC2389r9 {
    public final /* synthetic */ D9 e;

    @Override // com.inmobi.media.AbstractC2389r9
    public final View a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return new C2310m9(applicationContext);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A9(D9 d9) {
        super(d9);
        this.e = d9;
    }

    @Override // com.inmobi.media.AbstractC2389r9
    public final void a(View view, C2164d8 asset, AdConfig adConfig) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(asset, "asset");
        Intrinsics.checkNotNullParameter(adConfig, "adConfig");
        super.a(view, asset, adConfig);
        if (view instanceof C2310m9) {
            C2310m9 c2310m9 = (C2310m9) view;
            this.e.getClass();
            HashMap map = D9.c;
            C2326n9.a(c2310m9, asset.d);
            Object obj = asset.u;
            if (obj instanceof Bitmap) {
                c2310m9.setPosterImage((Bitmap) obj);
            }
            c2310m9.getProgressBar().setVisibility(0);
        }
    }

    @Override // com.inmobi.media.AbstractC2389r9
    public final void a(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (view instanceof C2310m9) {
            C2310m9 c2310m9 = (C2310m9) view;
            c2310m9.getProgressBar().setVisibility(8);
            c2310m9.setPosterImage((Bitmap) null);
            c2310m9.getVideoView().f();
            super.a(view);
        }
    }
}
