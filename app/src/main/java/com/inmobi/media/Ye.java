package com.inmobi.media;

import android.view.View;
import com.iab.omid.library.inmobi.adsession.FriendlyObstructionPurpose;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class Ye extends Lambda implements Function1 {
    public final /* synthetic */ View a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Ye(View view) {
        super(1);
        this.a = view;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        C2297lc it = (C2297lc) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.getViewableAd().a(this.a, FriendlyObstructionPurpose.OTHER);
        return Unit.INSTANCE;
    }
}
