package com.tapjoy.internal;

import android.content.Context;
import com.tapjoy.TJPlacement;
import com.tapjoy.TJPlacementManager;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class m extends l0 {
    @Override // com.tapjoy.internal.l0
    public final TJPlacement a(Context context, k0 k0Var) {
        return TJPlacementManager.createPlacement(context, "InsufficientCurrency", true, k0Var);
    }

    @Override // com.tapjoy.internal.l0
    public final /* bridge */ /* synthetic */ String b() {
        return "InsufficientCurrency";
    }
}
