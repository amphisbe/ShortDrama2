package com.inmobi.ads;

import com.inmobi.media.A5;
import com.inmobi.media.InterfaceC2513z5;
import com.inmobi.media.R1;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class d extends Lambda implements Function0 {
    public final /* synthetic */ InMobiBanner a;
    public final /* synthetic */ byte[] b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(InMobiBanner inMobiBanner, byte[] bArr) {
        super(0);
        this.a = inMobiBanner;
        this.b = bArr;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        InterfaceC2513z5 interfaceC2513z5P;
        R1 mAdManager = this.a.getMAdManager();
        if (mAdManager != null && (interfaceC2513z5P = mAdManager.p()) != null) {
            String strAccess$getTAG$cp = InMobiBanner.access$getTAG$cp();
            Intrinsics.checkNotNullExpressionValue(strAccess$getTAG$cp, "access$getTAG$cp(...)");
            ((A5) interfaceC2513z5P).c(strAccess$getTAG$cp, "load with response");
        }
        R1 mAdManager2 = this.a.getMAdManager();
        if (mAdManager2 != null) {
            mAdManager2.a(this.b, this.a.e);
        }
        return Unit.INSTANCE;
    }
}
