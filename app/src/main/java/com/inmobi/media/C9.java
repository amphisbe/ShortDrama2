package com.inmobi.media;

import android.content.Context;
import android.view.View;
import com.google.android.gms.ads.OutOfContextTestingActivity;
import com.inmobi.commons.core.configs.AdConfig;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class C9 extends AbstractC2389r9 {
    public final /* synthetic */ D9 e;

    @Override // com.inmobi.media.AbstractC2389r9
    public final View a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Context applicationContext = context.getApplicationContext();
            tf tfVar = new tf(null);
            Cc cc = new Cc(OutOfContextTestingActivity.AD_UNIT_KEY, "default");
            Intrinsics.checkNotNull(applicationContext);
            return new GestureDetectorOnGestureListenerC2185ec(applicationContext, (byte) 0, null, null, false, null, 0L, null, null, cc, tfVar, null, 252);
        } catch (Exception e) {
            HashMap map = D9.c;
            S5 s5 = S5.a;
            S5.d.a(AbstractC2465w5.a(e, "event"));
            return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9(D9 d9) {
        super(d9);
        this.e = d9;
    }

    @Override // com.inmobi.media.AbstractC2389r9
    public final void a(View view, C2164d8 asset, AdConfig adConfig) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(asset, "asset");
        Intrinsics.checkNotNullParameter(adConfig, "adConfig");
        super.a(view, asset, adConfig);
        if (view instanceof GestureDetectorOnGestureListenerC2185ec) {
            GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec = (GestureDetectorOnGestureListenerC2185ec) view;
            this.e.getClass();
            try {
                F9 f9 = asset instanceof F9 ? (F9) asset : null;
                gestureDetectorOnGestureListenerC2185ec.a(GestureDetectorOnGestureListenerC2185ec.Z0, adConfig);
                InterfaceC2513z5 interfaceC2513z5 = gestureDetectorOnGestureListenerC2185ec.i;
                if (interfaceC2513z5 != null) {
                    String TAG = GestureDetectorOnGestureListenerC2185ec.a1;
                    Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                    ((A5) interfaceC2513z5).a(TAG, "disableUrlsToOpenInExternalApp " + gestureDetectorOnGestureListenerC2185ec);
                }
                gestureDetectorOnGestureListenerC2185ec.y = true;
                Object obj = asset.e;
                String str = obj instanceof String ? (String) obj : null;
                String str2 = f9 != null ? f9.y : null;
                if (str2 != null) {
                    int iHashCode = str2.hashCode();
                    if (iHashCode == -1081286672) {
                        if (!str2.equals("REF_IFRAME")) {
                        }
                        gestureDetectorOnGestureListenerC2185ec.e(str);
                        return;
                    }
                    if (iHashCode == 84303) {
                        if (!str2.equals("URL")) {
                        }
                        gestureDetectorOnGestureListenerC2185ec.e(str);
                        return;
                    } else if (iHashCode != 2228139) {
                        if (iHashCode != 83774455 || !str2.equals("REF_HTML")) {
                        }
                        gestureDetectorOnGestureListenerC2185ec.d(str);
                        return;
                    } else {
                        if (!str2.equals("HTML")) {
                        }
                        gestureDetectorOnGestureListenerC2185ec.d(str);
                        return;
                    }
                }
                gestureDetectorOnGestureListenerC2185ec.e(str);
            } catch (Exception e) {
                Intrinsics.checkNotNullExpressionValue("D9", "TAG");
                S5 s5 = S5.a;
                S5.d.a(AbstractC2465w5.a(e, "event"));
            }
        }
    }

    @Override // com.inmobi.media.AbstractC2389r9
    public final void a(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (!(view instanceof GestureDetectorOnGestureListenerC2185ec) || ((GestureDetectorOnGestureListenerC2185ec) view).h0) {
            return;
        }
        super.a(view);
    }
}
