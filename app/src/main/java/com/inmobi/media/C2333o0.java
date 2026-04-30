package com.inmobi.media;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.Window;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.inmobi.adquality.models.AdQualityControl;
import com.inmobi.adquality.models.AdQualityResult;
import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.media.C2333o0;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.inmobi.media.o0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class C2333o0 {
    public final AdConfig.AdQualityConfig a;
    public final InterfaceC2513z5 b;
    public final AtomicBoolean c;
    public final AtomicBoolean d;
    public final AtomicBoolean e;
    public final CopyOnWriteArrayList f;
    public AdQualityControl g;
    public EnumC2171df h;
    public AdQualityResult i;
    public String j;
    public JSONObject k;
    public final AtomicBoolean l;

    public final boolean a() {
        if (this.c.get()) {
            a("ad quality session is already in progress. skipping...");
            return false;
        }
        if (!this.a.getEnabled()) {
            a("config kill switch - false. ad quality will skip");
            return false;
        }
        if (this.g == null) {
            a("setup not done. skipping");
            return false;
        }
        EnumC2171df enumC2171df = this.h;
        if (enumC2171df != EnumC2171df.a && enumC2171df != EnumC2171df.b) {
            return true;
        }
        a("ad view is not visible. skipping");
        return false;
    }

    public C2333o0(AdConfig.AdQualityConfig adQualityConfig, InterfaceC2513z5 interfaceC2513z5) {
        Intrinsics.checkNotNullParameter(adQualityConfig, "adQualityConfig");
        this.a = adQualityConfig;
        this.b = interfaceC2513z5;
        this.c = new AtomicBoolean(false);
        this.d = new AtomicBoolean(false);
        this.e = new AtomicBoolean(false);
        this.f = new CopyOnWriteArrayList();
        this.h = EnumC2171df.a;
        this.j = "";
        this.k = new JSONObject();
        this.l = new AtomicBoolean(false);
    }

    public final void a(AdQualityResult adQualityResult, boolean z) {
        if (adQualityResult.getBeaconUrl().length() == 0) {
            a("beacon is empty");
            return;
        }
        C2455vb process = new C2455vb(adQualityResult);
        C2237i0 c2237i0 = new C2237i0(this, z);
        C2253j0 shouldProcess = C2253j0.a;
        Intrinsics.checkNotNullParameter(process, "process");
        Intrinsics.checkNotNullParameter(shouldProcess, "shouldProcess");
        ScheduledExecutorService scheduledExecutorService = C2189f0.a;
        C2189f0.a(0L, new C2155d(shouldProcess, process, c2237i0));
    }

    public final void a(final GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec, final long j, final boolean z, final Jb jb) {
        a("isCapture started - " + this.l.get() + ", isReporting - " + z);
        if (this.l.get() && !z) {
            a((Exception) null, "Screenshot process already in progress... skipping...");
        } else {
            gestureDetectorOnGestureListenerC2185ec.post(new Runnable() { // from class: i丨l.LL丨il1iI
                @Override // java.lang.Runnable
                public final void run() {
                    C2333o0.a(this.f16244ill, gestureDetectorOnGestureListenerC2185ec, j, z, jb);
                }
            });
        }
    }

    public static final void a(C2333o0 this$0, View adView, long j, boolean z, Jb jb) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(adView, "$adView");
        Intrinsics.checkNotNullParameter("AdQualityManager", ViewHierarchyConstants.TAG_KEY);
        Intrinsics.checkNotNullParameter("starting capture - draw", "message");
        this$0.getClass();
        Intrinsics.checkNotNullParameter(adView, "adView");
        Qc process = new Qc(adView, this$0.a);
        if (!z) {
            this$0.f.add(process);
        }
        C2301m0 c2301m0 = new C2301m0(this$0, process, z, jb);
        C2317n0 shouldProcess = new C2317n0(this$0);
        Intrinsics.checkNotNullParameter(process, "process");
        Intrinsics.checkNotNullParameter(shouldProcess, "shouldProcess");
        ScheduledExecutorService scheduledExecutorService = C2189f0.a;
        C2189f0.a(j, new C2155d(shouldProcess, process, c2301m0));
        this$0.l.set(!z);
    }

    public final void a(final Activity activity, final long j, final boolean z, final Jb jb) {
        a("isCapture started - " + this.l.get() + ", isReporting - " + z);
        if (this.l.get() && !z) {
            a((Exception) null, "Screenshot process already in progress... skipping...");
        } else {
            activity.getWindow().getDecorView().post(new Runnable() { // from class: i丨l.丨li丨lli
                @Override // java.lang.Runnable
                public final void run() {
                    C2333o0.a(this.f16522ill, activity, j, z, jb);
                }
            });
        }
    }

    public static final void a(C2333o0 this$0, Activity activity, long j, boolean z, Jb jb) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(activity, "$activity");
        this$0.a("activity is visible");
        Window window = activity.getWindow();
        Intrinsics.checkNotNullExpressionValue(window, "getWindow(...)");
        Intrinsics.checkNotNullParameter(window, "window");
        Qa process = new Qa(window, this$0.a);
        if (!z) {
            this$0.f.add(process);
        }
        C2301m0 c2301m0 = new C2301m0(this$0, process, z, jb);
        C2317n0 shouldProcess = new C2317n0(this$0);
        Intrinsics.checkNotNullParameter(process, "process");
        Intrinsics.checkNotNullParameter(shouldProcess, "shouldProcess");
        ScheduledExecutorService scheduledExecutorService = C2189f0.a;
        C2189f0.a(j, new C2155d(shouldProcess, process, c2301m0));
        this$0.l.set(!z);
    }

    public final void a(String str, byte[] bArr, boolean z) {
        Context contextD = Uc.d();
        if (contextD != null) {
            Dd process = new Dd(contextD.getFilesDir().getAbsolutePath() + "/adQuality/screenshots", bArr);
            if (!z) {
                this.f.add(process);
            }
            C2269k0 c2269k0 = new C2269k0(this, z, process, str);
            C2285l0 shouldProcess = C2285l0.a;
            Intrinsics.checkNotNullParameter(process, "process");
            Intrinsics.checkNotNullParameter(shouldProcess, "shouldProcess");
            ScheduledExecutorService scheduledExecutorService = C2189f0.a;
            C2189f0.a(0L, new C2155d(shouldProcess, process, c2269k0));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0090  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(boolean r13) {
        /*
            Method dump skipped, instruction units count: 217
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.C2333o0.a(boolean):void");
    }

    public final void a(String str) {
        InterfaceC2513z5 interfaceC2513z5 = this.b;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).a("AdQualityManager", str);
        }
    }

    public final void a(Exception exc, String str) {
        Unit unit;
        if (exc != null) {
            InterfaceC2513z5 interfaceC2513z5 = this.b;
            if (interfaceC2513z5 != null) {
                ((A5) interfaceC2513z5).a("AdQualityManager", str, exc);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit != null) {
                return;
            }
        }
        InterfaceC2513z5 interfaceC2513z52 = this.b;
        if (interfaceC2513z52 != null) {
            ((A5) interfaceC2513z52).b("AdQualityManager", AbstractC2221h0.a("Error with null exception : ", str));
            Unit unit2 = Unit.INSTANCE;
        }
    }
}
