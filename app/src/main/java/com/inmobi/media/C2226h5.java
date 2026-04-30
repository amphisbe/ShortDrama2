package com.inmobi.media;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.h5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class C2226h5 implements InterfaceC2109a4 {
    public final /* synthetic */ C2258j5 a;

    public C2226h5(C2258j5 c2258j5) {
        this.a = c2258j5;
    }

    public final void a(String expandInput, Z3 inputType, float f, boolean z, long j, R6 r6) {
        String adType;
        String creativeId;
        String impressionId;
        Y3 y3;
        Intrinsics.checkNotNullParameter(expandInput, "expandInput");
        Intrinsics.checkNotNullParameter(inputType, "inputType");
        C2258j5 c2258j5 = this.a;
        Activity activity = (Activity) c2258j5.a.get();
        if (activity == null) {
            return;
        }
        if (c2258j5.e == null) {
            Y3 y32 = new Y3(activity);
            InterfaceC2513z5 interfaceC2513z5 = c2258j5.h;
            if (interfaceC2513z5 != null) {
                y32.setLogger(interfaceC2513z5);
            }
            y32.setId(65518);
            y32.setEmbeddedBrowserUpdateListener(c2258j5.i);
            c2258j5.e = y32;
        }
        InterfaceC2475x interfaceC2475x = c2258j5.b;
        if ((interfaceC2475x instanceof GestureDetectorOnGestureListenerC2185ec) && (y3 = c2258j5.e) != null) {
            y3.setUserLeftApplicationListener(((GestureDetectorOnGestureListenerC2185ec) interfaceC2475x).getListener());
        }
        Y3 y33 = c2258j5.e;
        if (y33 != null) {
            InterfaceC2475x interfaceC2475x2 = c2258j5.b;
            if (interfaceC2475x2 == null || (adType = interfaceC2475x2.getAdType()) == null) {
                adType = "banner";
            }
            String placementType = adType;
            InterfaceC2475x interfaceC2475x3 = c2258j5.b;
            String impressionId2 = (interfaceC2475x3 == null || (impressionId = interfaceC2475x3.getImpressionId()) == null) ? "" : impressionId;
            InterfaceC2475x interfaceC2475x4 = c2258j5.b;
            String creativeId2 = (interfaceC2475x4 == null || (creativeId = interfaceC2475x4.getCreativeId()) == null) ? "" : creativeId;
            Intrinsics.checkNotNullParameter(expandInput, "expandInput");
            Intrinsics.checkNotNullParameter(inputType, "inputType");
            Intrinsics.checkNotNullParameter(placementType, "placementType");
            Intrinsics.checkNotNullParameter(impressionId2, "impressionId");
            Intrinsics.checkNotNullParameter(creativeId2, "creativeId");
            if (y33.c == null) {
                Context context = y33.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                C2225h4 c2225h4 = new C2225h4(context, j, placementType, impressionId2, creativeId2, new X3(y33), y33.f);
                y33.c = c2225h4;
                c2225h4.setId(65517);
            }
            C2225h4 c2225h42 = y33.c;
            if (c2225h42 != null) {
                c2225h42.setLandingPageTelemetryControlInfo(r6);
            }
            if (y33.b != expandInput.hashCode()) {
                if (inputType == Z3.a) {
                    C2225h4 c2225h43 = y33.c;
                    if (c2225h43 != null) {
                        c2225h43.loadUrl(expandInput);
                    }
                } else {
                    C2225h4 c2225h44 = y33.c;
                    if (c2225h44 != null) {
                        c2225h44.loadData(expandInput, "text/html", "UTF-8");
                    }
                }
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
                layoutParams.addRule(10);
                layoutParams.addRule(2, 65533);
                C2225h4 c2225h45 = y33.c;
                if (c2225h45 != null) {
                    c2225h45.setLayoutParams(layoutParams);
                }
                if (y33.findViewById(65517) == null) {
                    y33.addView(y33.c, layoutParams);
                }
            }
            y33.b = expandInput.hashCode();
            if (!z) {
                View viewFindViewById = y33.findViewById(65533);
                if (viewFindViewById != null) {
                    y33.removeView(viewFindViewById);
                }
            } else if (y33.findViewById(65533) == null) {
                float f2 = U3.d().c;
                LinearLayout linearLayout = new LinearLayout(y33.getContext());
                linearLayout.setOrientation(0);
                linearLayout.setId(65533);
                linearLayout.setWeightSum(100.0f);
                linearLayout.setBackgroundResource(R.drawable.bottom_bar);
                linearLayout.setBackgroundColor(-7829368);
                y33.setBackgroundColor(-7829368);
                RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, (int) (48 * f2));
                layoutParams2.addRule(12);
                y33.addView(linearLayout, layoutParams2);
                if (B2.a(y33.a)) {
                    Df df = y33.g;
                    if (df != null) {
                        df.a();
                    }
                    y33.g = new Df(y33.a, new W3(layoutParams2), y33.f);
                }
                LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -1);
                layoutParams3.weight = 25.0f;
                y33.b(linearLayout, layoutParams3);
                y33.d(linearLayout, layoutParams3);
                y33.a(linearLayout, layoutParams3);
                y33.c(linearLayout, layoutParams3);
            }
        }
        float f3 = 1 - f;
        c2258j5.g = f3;
        P p = c2258j5.c;
        if (p != null) {
            p.c = f3;
            p.e();
        }
        c2258j5.c();
    }
}
