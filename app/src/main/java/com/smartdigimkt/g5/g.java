package com.smartdigimkt.g5;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.WindowManager;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.google.android.gms.ads.AdError;
import com.smartdigimkt.sdk.basead.mraid.MraidBaseWebView;
import com.tapjoy.TJAdUnitConstants;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class g extends Dialog {
    private final String X;
    private String Y;
    private boolean Z;
    private FrameLayout e0;
    private MraidBaseWebView f0;
    private TextView g0;
    private e h0;
    private com.smartdigimkt.s4.b i0;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            g.this.dismiss();
        }
    }

    public class b extends com.smartdigimkt.g5.b {

        public class a implements ValueCallback<String> {
            @Override // android.webkit.ValueCallback
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onReceiveValue(String str) {
            }

            public a() {
            }
        }

        public b() {
        }

        @Override // com.smartdigimkt.g5.b, com.smartdigimkt.u4.c
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            webView.evaluateJavascript("javascript:" + com.smartdigimkt.j5.b.a().b(), new a());
            g.this.b();
        }
    }

    public class c implements DialogInterface.OnDismissListener {
        public c() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            g.this.f0.loadDataWithBaseURL(null, "", "text/html", com.smartdigimkt.b0.a.R1, null);
            g.this.e0.removeView(g.this.f0);
            g.this.f0.release();
            g.this.f0 = null;
            g.this.h0 = null;
        }
    }

    public class d implements com.smartdigimkt.s4.b {
        @Override // com.smartdigimkt.s4.b
        public void expand(String str, boolean z) {
        }

        public d() {
        }

        @Override // com.smartdigimkt.s4.b
        public void close() {
            g.this.dismiss();
        }

        @Override // com.smartdigimkt.s4.b
        public void open(String str) {
            try {
                if (g.this.h0 != null) {
                    g.this.h0.open(str);
                }
            } catch (Throwable unused) {
            }
        }

        @Override // com.smartdigimkt.s4.b
        public void useCustomClose(boolean z) {
            try {
                g.this.g0.setVisibility(z ? 4 : 0);
            } catch (Throwable unused) {
            }
        }

        @Override // com.smartdigimkt.s4.b
        public void unload() {
            close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        try {
            int i = com.smartdigimkt.m6.b.p().k().getResources().getConfiguration().orientation;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("orientation", i == 2 ? TJAdUnitConstants.String.LANDSCAPE : i == 1 ? TJAdUnitConstants.String.PORTRAIT : AdError.UNDEFINED_DOMAIN);
            jSONObject.put("locked", "true");
            float fD = com.smartdigimkt.n8.h.d(com.smartdigimkt.m6.b.p().k());
            float fC = com.smartdigimkt.n8.h.c(com.smartdigimkt.m6.b.p().k());
            HashMap mapE = com.smartdigimkt.n8.h.e(com.smartdigimkt.m6.b.p().k());
            int iIntValue = ((Integer) mapE.get("width")).intValue();
            int iIntValue2 = ((Integer) mapE.get("height")).intValue();
            HashMap map = new HashMap();
            map.put("placementType", "Interstitial");
            map.put("state", "expanded");
            map.put("viewable", "true");
            map.put("currentAppOrientation", jSONObject);
            this.f0.getLocationInWindow(new int[2]);
            com.smartdigimkt.s4.a.a().b(this.f0, r1[0], r1[1], r11.getWidth(), this.f0.getHeight());
            com.smartdigimkt.s4.a.a().a(this.f0, r1[0], r1[1], r5.getWidth(), this.f0.getHeight());
            com.smartdigimkt.s4.a.a().b(this.f0, fD, fC);
            com.smartdigimkt.s4.a.a().a(this.f0, iIntValue, iIntValue2);
            com.smartdigimkt.s4.a.a().a(this.f0, map);
            com.smartdigimkt.s4.a.a().a(this.f0);
        } catch (Throwable unused) {
        }
    }

    public g(Context context, Bundle bundle, e eVar) {
        super(context);
        this.X = "BannerExpandDialog";
        this.i0 = new d();
        if (bundle != null) {
            this.Y = bundle.getString("url");
            this.Z = bundle.getBoolean("shouldUseCustomClose");
        }
        this.h0 = eVar;
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        setCanceledOnTouchOutside(false);
        setCancelable(true);
        a();
    }

    private void a() {
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.e0 = frameLayout;
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        MraidBaseWebView mraidBaseWebView = new MraidBaseWebView(getContext().getApplicationContext());
        this.f0 = mraidBaseWebView;
        mraidBaseWebView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.e0.addView(this.f0);
        TextView textView = new TextView(getContext());
        this.g0 = textView;
        textView.setBackgroundColor(0);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(96, 96);
        layoutParams.gravity = 8388661;
        layoutParams.setMargins(30, 30, 30, 30);
        this.g0.setLayoutParams(layoutParams);
        this.g0.setVisibility(this.Z ? 4 : 0);
        this.g0.setOnClickListener(new a());
        this.e0.addView(this.g0);
        setContentView(this.e0);
        if (getWindow() != null) {
            getWindow().setBackgroundDrawable(new ColorDrawable(0));
            getWindow().getDecorView().setPadding(0, 0, 0, 0);
            WindowManager.LayoutParams attributes = getWindow().getAttributes();
            attributes.width = -1;
            attributes.height = -1;
            getWindow().setAttributes(attributes);
            getWindow().getDecorView().setSystemUiVisibility(4615);
        }
        this.f0.setWebViewListener(new b());
        this.f0.setObject(this.i0);
        this.f0.loadUrl(this.Y);
        setOnDismissListener(new c());
    }
}
