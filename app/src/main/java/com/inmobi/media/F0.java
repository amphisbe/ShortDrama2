package com.inmobi.media;

import androidx.annotation.UiThread;
import com.inmobi.ads.AdMetaInfo;
import com.inmobi.ads.InMobiAdRequestStatus;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public abstract class F0 {
    @UiThread
    public void a(int i, int i2, @Nullable GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec) {
    }

    public abstract void a(AdMetaInfo adMetaInfo);

    public abstract void a(InMobiAdRequestStatus inMobiAdRequestStatus);

    public abstract void a(D1 d1);

    public abstract void a(S0 s0, InMobiAdRequestStatus inMobiAdRequestStatus);

    public abstract void a(Yd yd);

    public abstract void a(String str);

    public abstract void a(Map map);

    public abstract void a(byte[] bArr);

    public abstract void b();

    public abstract void b(AdMetaInfo adMetaInfo);

    public abstract void b(InMobiAdRequestStatus inMobiAdRequestStatus);

    public abstract void b(Map map);

    public void c() {
    }

    public abstract void c(AdMetaInfo adMetaInfo);

    public void d() {
    }

    public abstract void e();

    public void f() {
    }

    public void g() {
    }

    public abstract void h();

    public void i() {
    }

    public void a(boolean z) {
    }

    public boolean a() {
        return true;
    }

    public void a(@NotNull Z placement, @NotNull C2492y0 adSet) {
        Intrinsics.checkNotNullParameter(placement, "placement");
        Intrinsics.checkNotNullParameter(adSet, "adSet");
    }
}
