package com.inmobi.media;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.iab.omid.library.inmobi.adsession.FriendlyObstructionPurpose;
import com.inmobi.commons.core.configs.AdConfig;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.cf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class C2154cf extends Xe {
    public final C2114a9 e;
    public final InterfaceC2513z5 f;
    public boolean g;

    @Override // com.inmobi.media.Xe
    public final void a(byte b) {
    }

    @Override // com.inmobi.media.Xe
    public final void e() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2154cf(C2114a9 mNativeVideoAdContainer, InterfaceC2513z5 interfaceC2513z5) {
        super(mNativeVideoAdContainer);
        Intrinsics.checkNotNullParameter(mNativeVideoAdContainer, "mNativeVideoAdContainer");
        this.e = mNativeVideoAdContainer;
        this.f = interfaceC2513z5;
    }

    @Override // com.inmobi.media.Xe
    public final void a(Map map) {
    }

    @Override // com.inmobi.media.Xe
    public final void a(View childView, FriendlyObstructionPurpose obstructionCode) {
        Intrinsics.checkNotNullParameter(childView, "childView");
        Intrinsics.checkNotNullParameter(obstructionCode, "obstructionCode");
    }

    @Override // com.inmobi.media.Xe
    public final void a(Context context, byte b) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.inmobi.media.Xe
    public final void a(View childView) {
        Intrinsics.checkNotNullParameter(childView, "childView");
    }

    @Override // com.inmobi.media.Xe
    public final View a(View view, ViewGroup parent, boolean z) {
        Context contextJ;
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (this.g || (contextJ = this.e.j()) == null) {
            return null;
        }
        AdConfig adConfig = this.d;
        C2114a9 c2114a9 = this.e;
        C2357p8 c2357p8 = c2114a9.b;
        Intrinsics.checkNotNull(c2357p8, "null cannot be cast to non-null type com.inmobi.ads.modelsv2.NativeDataModel");
        C2484x8 c2484x8 = new C2484x8(contextJ, adConfig, c2114a9, c2357p8, this.f);
        this.b = c2484x8;
        this.c = new WeakReference(c2484x8.a(view, parent, false, null));
        C2114a9 c2114a92 = this.e;
        c2114a92.getClass();
        D4.a(new J7(c2114a92, c2114a92), "EndCardBuilderTask");
        return b();
    }

    @Override // com.inmobi.media.Xe
    public final void a() {
        if (this.g) {
            return;
        }
        this.g = true;
        C2484x8 c2484x8 = this.b;
        if (c2484x8 != null) {
            D8 d8 = c2484x8.e;
            d8.n = true;
            d8.i.clear();
            d8.p = null;
            L8 l8 = d8.j;
            if (l8 != null) {
                l8.destroy();
            }
            d8.j = null;
            if (!c2484x8.a) {
                c2484x8.a = true;
            }
        }
        this.b = null;
        super.a();
    }
}
