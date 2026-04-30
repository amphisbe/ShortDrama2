package com.smartdigimkt.y0;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.WindowManager;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.google.android.gms.ads.AdError;
import com.safedk.android.utils.Logger;
import com.smartdigimkt.expressad.atsignalcommon.mraid.IMraidJSBridge;
import com.smartdigimkt.expressad.atsignalcommon.windvane.WindVaneWebView;
import com.smartdigimkt.v0.n;
import com.tapjoy.TJAdUnitConstants;
import java.util.HashMap;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class b extends Dialog {
    private final String X;
    private String Y;
    private boolean Z;
    private FrameLayout e0;
    private WindVaneWebView f0;
    private TextView g0;
    private String h0;
    private List<com.smartdigimkt.x.d> i0;
    private com.smartdigimkt.a1.a j0;
    private IMraidJSBridge k0;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            b.this.dismiss();
        }
    }

    /* JADX INFO: renamed from: com.smartdigimkt.y0.b$b, reason: collision with other inner class name */
    public class C0909b extends com.smartdigimkt.k.b {

        /* JADX INFO: renamed from: com.smartdigimkt.y0.b$b$a */
        public class a implements ValueCallback<String> {
            @Override // android.webkit.ValueCallback
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onReceiveValue(String str) {
            }

            public a() {
            }
        }

        public C0909b() {
        }

        @Override // com.smartdigimkt.k.b, com.smartdigimkt.u4.c
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            webView.evaluateJavascript("javascript:" + com.smartdigimkt.j5.b.a().b(), new a());
            b.this.c();
        }
    }

    public class c implements DialogInterface.OnDismissListener {
        public c() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            if (b.this.j0 != null) {
                b.this.j0.a(false);
            }
            b.this.f0.loadDataWithBaseURL(null, "", "text/html", com.smartdigimkt.b0.a.R1, null);
            b.this.e0.removeView(b.this.f0);
            b.this.f0.release();
            b.this.f0 = null;
            b.this.j0 = null;
        }
    }

    public class d implements IMraidJSBridge {
        public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
            Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
            if (p1 == null) {
                return;
            }
            p0.startActivity(p1);
        }

        @Override // com.smartdigimkt.s4.b
        public void expand(String str, boolean z) {
        }

        @Override // com.smartdigimkt.expressad.atsignalcommon.mraid.IMraidJSBridge
        public com.smartdigimkt.x.d getMraidCampaign() {
            return null;
        }

        public d() {
        }

        @Override // com.smartdigimkt.s4.b
        public void close() {
            b.this.dismiss();
        }

        @Override // com.smartdigimkt.s4.b
        public void open(String str) {
            try {
                if (b.this.f0 == null || System.currentTimeMillis() - b.this.f0.lastTouchTime <= com.smartdigimkt.r.a.e || !com.smartdigimkt.r.a.a((com.smartdigimkt.x.d) b.this.i0.get(0), b.this.f0.getUrl(), com.smartdigimkt.r.a.c)) {
                    if (b.this.i0.size() > 1) {
                        safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(com.smartdigimkt.m6.b.p().k(), new Intent("android.intent.action.VIEW", Uri.parse(str)));
                        str = null;
                    }
                    if (b.this.j0 != null) {
                        b.this.j0.a(true, str);
                    }
                }
            } catch (Throwable unused) {
            }
        }

        @Override // com.smartdigimkt.s4.b
        public void useCustomClose(boolean z) {
            try {
                b.this.g0.setVisibility(z ? 4 : 0);
            } catch (Throwable unused) {
            }
        }

        @Override // com.smartdigimkt.s4.b
        public void unload() {
            close();
        }
    }

    private void b() {
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.e0 = frameLayout;
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        WindVaneWebView windVaneWebView = new WindVaneWebView(getContext().getApplicationContext());
        this.f0 = windVaneWebView;
        windVaneWebView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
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
        a();
        this.f0.setWebViewListener(new C0909b());
        this.f0.setObject(this.k0);
        this.f0.loadUrl(this.Y);
        setOnDismissListener(new c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        try {
            int i = com.smartdigimkt.m6.b.p().k().getResources().getConfiguration().orientation;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("orientation", i == 2 ? TJAdUnitConstants.String.LANDSCAPE : i == 1 ? TJAdUnitConstants.String.PORTRAIT : AdError.UNDEFINED_DOMAIN);
            jSONObject.put("locked", "true");
            float fG = n.g(com.smartdigimkt.m6.b.p().k());
            float f = n.f(com.smartdigimkt.m6.b.p().k());
            HashMap mapJ = n.j(com.smartdigimkt.m6.b.p().k());
            int iIntValue = ((Integer) mapJ.get("width")).intValue();
            int iIntValue2 = ((Integer) mapJ.get("height")).intValue();
            HashMap map = new HashMap();
            map.put("placementType", "Interstitial");
            map.put("state", "expanded");
            map.put("viewable", "true");
            map.put("currentAppOrientation", jSONObject);
            this.f0.getLocationInWindow(new int[2]);
            com.smartdigimkt.s4.a.a().b(this.f0, r1[0], r1[1], r11.getWidth(), this.f0.getHeight());
            com.smartdigimkt.s4.a.a().a(this.f0, r1[0], r1[1], r5.getWidth(), this.f0.getHeight());
            com.smartdigimkt.s4.a.a().b(this.f0, fG, f);
            com.smartdigimkt.s4.a.a().a(this.f0, iIntValue, iIntValue2);
            com.smartdigimkt.s4.a.a().a(this.f0, map);
            com.smartdigimkt.s4.a.a().a(this.f0);
        } catch (Throwable unused) {
        }
    }

    public b(Context context, Bundle bundle, com.smartdigimkt.a1.a aVar) {
        super(context);
        this.X = "BannerExpandDialog";
        this.k0 = new d();
        if (bundle != null) {
            this.Y = bundle.getString("url");
            this.Z = bundle.getBoolean("shouldUseCustomClose");
        }
        this.j0 = aVar;
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        setCanceledOnTouchOutside(false);
        setCancelable(true);
        b();
    }

    private void a() {
        if (getWindow() != null) {
            getWindow().setBackgroundDrawable(new ColorDrawable(0));
            getWindow().getDecorView().setPadding(0, 0, 0, 0);
            WindowManager.LayoutParams attributes = getWindow().getAttributes();
            attributes.width = -1;
            attributes.height = -1;
            getWindow().setAttributes(attributes);
            getWindow().getDecorView().setSystemUiVisibility(4615);
        }
    }

    public void a(String str, List<com.smartdigimkt.x.d> list) {
        this.h0 = str;
        this.i0 = list;
    }
}
