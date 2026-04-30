package com.smartdigimkt.expressad.splash.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.smartdigimkt.expressad.shake.MBShakeView;
import com.smartdigimkt.expressad.widget.FeedBackButton;
import com.smartdigimkt.n8.h;
import com.smartdigimkt.o8.b;
import com.smartdigimkt.v0.k;
import com.smartdigimkt.v0.q;
import com.smartdigimkt.v0.v;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class BaseATSplashNativeView extends RelativeLayout {
    private static final String Y0 = "MBSplashNativeView";
    protected int A0;
    protected int B0;
    protected int C0;
    protected int D0;
    private int E0;
    private int F0;
    private int G0;
    private float H0;
    private float I0;
    private boolean J0;
    private boolean K0;
    protected boolean L0;
    protected boolean M0;
    protected boolean N0;
    private String O0;
    private String P0;
    protected ATSplashView Q0;
    protected com.smartdigimkt.x.d R0;
    protected MBShakeView S0;
    private String T0;
    private String U0;
    private String V0;
    private String W0;
    protected com.smartdigimkt.t4.b X0;
    private MBNoRecycledCrashImageView e0;
    private MBNoRecycledCrashImageView f0;
    private RelativeLayout g0;
    private ImageView h0;
    private FeedBackButton i0;
    protected TextView j0;
    private RelativeLayout k0;
    private MBNoRecycledCrashImageView l0;
    private TextView m0;
    private MBNoRecycledCrashImageView n0;
    private TextView o0;
    private TextView p0;
    protected RelativeLayout q0;
    protected TextView r0;
    protected TextView s0;
    protected TextView t0;
    protected TextView u0;
    protected MBSplashClickView v0;
    private int w0;
    private int x0;
    private int y0;
    private int z0;

    public class a implements com.smartdigimkt.f0.c {

        /* JADX INFO: renamed from: com.smartdigimkt.expressad.splash.view.BaseATSplashNativeView$a$a, reason: collision with other inner class name */
        public class C0741a implements b.InterfaceC0831b {
            @Override // com.smartdigimkt.o8.b.InterfaceC0831b
            public void a() {
            }

            public C0741a() {
            }

            @Override // com.smartdigimkt.o8.b.InterfaceC0831b
            public void a(Bitmap bitmap) {
                if (bitmap == null || bitmap.isRecycled()) {
                    return;
                }
                BaseATSplashNativeView.this.e0.setScaleType(ImageView.ScaleType.CENTER_CROP);
                BaseATSplashNativeView.this.e0.setImageBitmap(bitmap);
            }
        }

        @Override // com.smartdigimkt.f0.c
        public void a(String str, String str2) {
        }

        public a() {
        }

        @Override // com.smartdigimkt.f0.c
        public void a(Bitmap bitmap, String str) {
            if (bitmap != null) {
                try {
                    if (bitmap.isRecycled()) {
                        return;
                    }
                    if (bitmap.getWidth() < bitmap.getHeight()) {
                        BaseATSplashNativeView.this.K0 = true;
                        BaseATSplashNativeView.this.k0.setVisibility(4);
                        BaseATSplashNativeView.this.f0.setScaleType(ImageView.ScaleType.FIT_CENTER);
                        BaseATSplashNativeView.this.f0.setImageBitmap(bitmap);
                    } else if (BaseATSplashNativeView.this.E0 == 1) {
                        BaseATSplashNativeView.this.k0.setVisibility(0);
                        try {
                            Bitmap bitmapA = q.a(bitmap, 1, v.a(com.smartdigimkt.m6.b.p().k(), 10.0f));
                            if (bitmapA != null && !bitmapA.isRecycled()) {
                                BaseATSplashNativeView.this.n0.setScaleType(ImageView.ScaleType.FIT_XY);
                                BaseATSplashNativeView.this.n0.setImageBitmap(bitmapA);
                            }
                        } catch (Throwable th) {
                            try {
                                th.getMessage();
                                BaseATSplashNativeView.this.n0.setImageBitmap(bitmap);
                            } catch (Throwable th2) {
                                th2.getMessage();
                            }
                        }
                        BaseATSplashNativeView.this.m0.setText(BaseATSplashNativeView.this.R0.f());
                        BaseATSplashNativeView.this.g();
                    } else {
                        BaseATSplashNativeView.this.k0.setVisibility(4);
                        BaseATSplashNativeView.this.f0.setScaleType(ImageView.ScaleType.FIT_CENTER);
                        BaseATSplashNativeView.this.f0.setImageBitmap(bitmap);
                    }
                    try {
                        com.smartdigimkt.o8.b.a(com.smartdigimkt.m6.b.p().k(), bitmap, new C0741a());
                    } catch (Throwable unused) {
                        BaseATSplashNativeView.this.f0.setImageBitmap(bitmap);
                    }
                } catch (Throwable th3) {
                    th3.getMessage();
                }
            }
        }
    }

    public class b implements com.smartdigimkt.f0.c {
        @Override // com.smartdigimkt.f0.c
        public void a(Bitmap bitmap, String str) {
            Bitmap bitmapA;
            if (bitmap != null) {
                try {
                    if (bitmap.isRecycled()) {
                        return;
                    }
                    try {
                        if (BaseATSplashNativeView.this.l0 == null || (bitmapA = q.a(bitmap, 1, v.a(com.smartdigimkt.m6.b.p().k(), 40.0f))) == null || bitmapA.isRecycled()) {
                            return;
                        }
                        BaseATSplashNativeView.this.l0.setImageBitmap(bitmapA);
                    } catch (Throwable th) {
                        th.getMessage();
                        BaseATSplashNativeView.this.l0.setImageBitmap(bitmap);
                    }
                } catch (Throwable th2) {
                    th2.getMessage();
                }
            }
        }

        public b() {
        }

        @Override // com.smartdigimkt.f0.c
        public void a(String str, String str2) {
            BaseATSplashNativeView.this.l0.setVisibility(4);
        }
    }

    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            BaseATSplashNativeView.this.a(1);
        }
    }

    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            BaseATSplashNativeView.this.a(0);
        }
    }

    public class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            BaseATSplashNativeView baseATSplashNativeView = BaseATSplashNativeView.this;
            if (baseATSplashNativeView.L0) {
                if (baseATSplashNativeView.Q0.getSplashJSBridgeImpl() != null && BaseATSplashNativeView.this.Q0.getSplashJSBridgeImpl().getSplashBridgeListener() != null) {
                    BaseATSplashNativeView.this.Q0.getSplashJSBridgeImpl().getSplashBridgeListener().close();
                }
                BaseATSplashNativeView.this.j0.setVisibility(4);
                BaseATSplashNativeView.this.j0.setEnabled(false);
            }
        }
    }

    public class f implements com.smartdigimkt.z.a {
        @Override // com.smartdigimkt.z.a
        public void a() {
            BaseATSplashNativeView baseATSplashNativeView = BaseATSplashNativeView.this;
            baseATSplashNativeView.N0 = true;
            baseATSplashNativeView.setCountDownStatus(false);
        }

        public f() {
        }

        @Override // com.smartdigimkt.z.a
        public void close() {
            BaseATSplashNativeView baseATSplashNativeView = BaseATSplashNativeView.this;
            baseATSplashNativeView.N0 = false;
            baseATSplashNativeView.setCountDownStatus(true);
        }

        @Override // com.smartdigimkt.z.a
        public void a(String str) {
            BaseATSplashNativeView baseATSplashNativeView = BaseATSplashNativeView.this;
            baseATSplashNativeView.N0 = false;
            baseATSplashNativeView.setCountDownStatus(true);
        }
    }

    public BaseATSplashNativeView(Context context) {
        super(context);
        this.M0 = false;
        this.N0 = false;
    }

    public void b() {
    }

    public void f() {
    }

    private void c() {
        try {
            this.J0 = getContext().getResources().getConfiguration().locale.getLanguage().contains(com.smartdigimkt.d2.a.S);
        } catch (Throwable th) {
            th.getMessage();
        }
        a();
        h();
        i();
        f();
        j();
        k();
        b();
        updateCountDown(this.w0);
    }

    private void d() {
        try {
            View viewInflate = LayoutInflater.from(getContext()).inflate(this.E0 == 1 ? k.a(getContext().getApplicationContext(), "sdm_splash_portrait", "layout") : k.a(getContext().getApplicationContext(), "sdm_splash_landscape", "layout"), (ViewGroup) null);
            addView(viewInflate);
            this.e0 = (MBNoRecycledCrashImageView) viewInflate.findViewById(k.a(getContext().getApplicationContext(), "sdm_splash_iv_image_bg", "id"));
            this.f0 = (MBNoRecycledCrashImageView) viewInflate.findViewById(k.a(getContext().getApplicationContext(), "sdm_splash_iv_image", "id"));
            this.g0 = (RelativeLayout) viewInflate.findViewById(k.a(getContext().getApplicationContext(), "sdm_splash_topcontroller", "id"));
            this.h0 = (ImageView) viewInflate.findViewById(k.a(getContext().getApplicationContext(), "sdm_splash_iv_link", "id"));
            this.i0 = (FeedBackButton) viewInflate.findViewById(k.a(getContext().getApplicationContext(), "sdm_splash_feedback", "id"));
            this.j0 = (TextView) viewInflate.findViewById(k.a(getContext().getApplicationContext(), "sdm_splash_tv_skip", "id"));
            this.k0 = (RelativeLayout) viewInflate.findViewById(k.a(getContext().getApplicationContext(), "sdm_splash_landscape_foreground", "id"));
            this.l0 = (MBNoRecycledCrashImageView) viewInflate.findViewById(k.a(getContext().getApplicationContext(), "sdm_splash_iv_icon", "id"));
            this.m0 = (TextView) viewInflate.findViewById(k.a(getContext().getApplicationContext(), "sdm_splash_tv_title", "id"));
            this.n0 = (MBNoRecycledCrashImageView) viewInflate.findViewById(k.a(getContext().getApplicationContext(), "sdm_splash_iv_foregroundimage", "id"));
            this.o0 = (TextView) viewInflate.findViewById(k.a(getContext().getApplicationContext(), "sdm_splash_tv_adrect", "id"));
            this.q0 = (RelativeLayout) viewInflate.findViewById(k.a(getContext().getApplicationContext(), "sdm_splash_layout_appinfo", "id"));
            this.r0 = (TextView) viewInflate.findViewById(k.a(getContext().getApplicationContext(), "sdm_splash_tv_appinfo", "id"));
            this.s0 = (TextView) viewInflate.findViewById(k.a(getContext().getApplicationContext(), "sdm_splash_tv_privacy", "id"));
            this.t0 = (TextView) viewInflate.findViewById(k.a(getContext().getApplicationContext(), "sdm_splash_tv_permission", "id"));
            this.u0 = (TextView) viewInflate.findViewById(k.a(getContext().getApplicationContext(), "sdm_splash_tv_app_desc", "id"));
            this.v0 = (MBSplashClickView) viewInflate.findViewById(k.a(getContext().getApplicationContext(), "sdm_splash_tv_click", "id"));
            this.p0 = (TextView) viewInflate.findViewById(k.a(getContext().getApplicationContext(), "sdm_splash_tv_adcircle", "id"));
            int iA = k.a(getContext().getApplicationContext(), "sdm_splash_count_time_can_skip", "string");
            int iA2 = k.a(getContext().getApplicationContext(), "sdm_splash_count_time_can_skip_not", "string");
            int iA3 = k.a(getContext().getApplicationContext(), "sdm_splash_count_time_can_skip_s", "string");
            int iA4 = k.a(getContext().getApplicationContext(), "sdm_splash_count_time_can_skip_action", "string");
            this.U0 = getContext().getResources().getString(iA);
            this.V0 = getContext().getResources().getString(iA2);
            this.T0 = getContext().getResources().getString(iA3);
            this.W0 = getContext().getResources().getString(iA4);
            this.G0 = v.a(getContext(), 9.0f);
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        if (TextUtils.isEmpty(this.R0.i())) {
            this.l0.setVisibility(4);
        } else {
            com.smartdigimkt.f0.b.a(com.smartdigimkt.m6.b.p().k()).a(this.R0.i(), new b());
        }
    }

    private void h() {
        if (TextUtils.isEmpty(this.R0.k())) {
            this.f0.setVisibility(4);
        } else {
            com.smartdigimkt.f0.b.a(com.smartdigimkt.m6.b.p().k()).a(this.R0.k(), new a());
        }
    }

    private void i() {
        Drawable drawable;
        v.a(this.h0, this.R0, getContext(), true);
        try {
            drawable = getResources().getDrawable(k.a(getContext().getApplicationContext(), "sdm_splash_m_circle", k.d));
        } catch (Throwable th) {
            th = th;
            drawable = null;
        }
        try {
            drawable.setBounds(0, 0, v.a(getContext(), 10.0f), v.a(getContext(), 10.0f));
        } catch (Throwable th2) {
            th = th2;
            th.getMessage();
        }
        if (this.E0 == 1 && this.K0) {
            if (this.F0 != 0 && drawable != null) {
                this.p0.setCompoundDrawables(drawable, null, null, null);
            }
            this.p0.setText(k.a(com.smartdigimkt.m6.b.p().k(), "sdm_splash_ad_text", "string"));
            this.o0.setVisibility(4);
            return;
        }
        if (this.F0 != 0 && drawable != null) {
            this.o0.setCompoundDrawables(drawable, null, null, null);
        }
        this.o0.setText(k.a(com.smartdigimkt.m6.b.p().k(), "sdm_splash_ad_text", "string"));
        this.p0.setVisibility(4);
    }

    private void j() {
        if (this.z0 == 1) {
            this.v0.setVisibility(8);
        } else if (this.B0 == 1) {
            this.v0.setVisibility(8);
        } else {
            this.v0.initView(this.R0.b());
        }
    }

    private void k() {
        if (this.y0 == 1) {
            setOnClickListener(new c());
        } else {
            this.v0.setOnClickListener(new d());
        }
        this.j0.setOnClickListener(new e());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCountDownStatus(boolean z) {
        if (this.Q0.getSplashJSBridgeImpl() == null || this.Q0.getSplashJSBridgeImpl().getSplashBridgeListener() == null) {
            return;
        }
        this.Q0.getSplashJSBridgeImpl().getSplashBridgeListener().a(z ? 2 : 1, this.x0);
    }

    public void e() {
        if (this.X0 != null) {
            com.smartdigimkt.t4.a.a().a(this.X0);
        }
    }

    public void l() {
        if (this.X0 != null) {
            com.smartdigimkt.t4.a.a().b(this.X0);
        }
    }

    public void release() {
        try {
            if (this.X0 != null) {
                l();
                this.X0 = null;
            }
            com.smartdigimkt.z.b.b().d(this.O0);
            detachAllViewsFromParent();
        } catch (Exception e2) {
            e2.getMessage();
        }
    }

    public void setIsPause(boolean z) {
        this.M0 = z;
    }

    public void setNotchPadding(int i, int i2, int i3, int i4) {
        try {
            RelativeLayout relativeLayout = this.g0;
            if (relativeLayout == null) {
                return;
            }
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) relativeLayout.getLayoutParams();
            int i5 = this.G0;
            layoutParams.leftMargin = i + i5;
            layoutParams.rightMargin = i2 + i5;
            layoutParams.topMargin = i3 + i5;
            layoutParams.bottomMargin = i5 + i4;
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public void updateCountDown(int i) {
        String str;
        if (this.j0 != null) {
            this.x0 = i;
            if (i <= 0) {
                str = this.W0;
            } else if (this.L0) {
                str = this.U0 + " " + i + this.T0;
            } else {
                str = i + this.T0 + " " + this.V0;
            }
            this.j0.setText(str);
        }
    }

    public void a(int i) {
        if (this.Q0.getSplashJSBridgeImpl() == null || this.Q0.getSplashJSBridgeImpl().getSplashBridgeListener() == null) {
            return;
        }
        try {
            this.Q0.getSplashJSBridgeImpl().getSplashBridgeListener().install(com.smartdigimkt.r1.a.a(com.smartdigimkt.r1.a.a(i, this.H0, this.I0), this.R0));
        } catch (Throwable th) {
            th.getMessage();
            this.Q0.getSplashJSBridgeImpl().getSplashBridgeListener().install(this.R0);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        try {
            if (this.B0 == 1 && this.S0 != null && this.X0 != null) {
                e();
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        release();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.H0 = motionEvent.getRawX();
        this.I0 = motionEvent.getRawY();
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        TextView textView = this.j0;
        if (textView != null && textView.getParent() != null && (this.j0.getParent() instanceof ViewGroup)) {
            ViewGroup.LayoutParams layoutParams = ((ViewGroup) this.j0.getParent()).getLayoutParams();
            if (layoutParams instanceof RelativeLayout.LayoutParams) {
                int iF = ((RelativeLayout.LayoutParams) layoutParams).topMargin + h.f(getContext());
                int[] iArr = new int[2];
                this.j0.getLocationOnScreen(iArr);
                int i5 = iArr[1];
                if (i5 < iF) {
                    int i6 = iF - i5;
                    ViewParent parent = this.j0.getParent();
                    if (parent instanceof ViewGroup) {
                        ViewGroup viewGroup = (ViewGroup) parent;
                        viewGroup.setPadding(viewGroup.getPaddingLeft(), viewGroup.getPaddingTop() + i6, viewGroup.getPaddingRight(), viewGroup.getPaddingBottom() + i6);
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public void onVisibilityAggregated(boolean z) {
        super.onVisibilityAggregated(z);
        if (Build.VERSION.SDK_INT >= 24) {
            if (z) {
                if (this.B0 == 1 && this.S0 != null && this.X0 != null) {
                    e();
                    return;
                }
                return;
            }
            l();
        }
    }

    @Override // android.view.View
    public void onVisibilityChanged(@NonNull View view, int i) {
        super.onVisibilityChanged(view, i);
        if (Build.VERSION.SDK_INT < 24) {
            if (i == 0) {
                if (this.B0 == 1 && this.S0 != null && this.X0 != null) {
                    e();
                    return;
                }
                return;
            }
            l();
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z) {
            if (this.B0 == 1 && this.S0 != null && this.X0 != null) {
                e();
                return;
            }
            return;
        }
        l();
    }

    public BaseATSplashNativeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BaseATSplashNativeView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.M0 = false;
        this.N0 = false;
    }

    public BaseATSplashNativeView(Context context, ATSplashView aTSplashView, com.smartdigimkt.q1.b bVar) {
        super(context);
        this.M0 = false;
        this.N0 = false;
        if (bVar != null) {
            this.O0 = bVar.m();
            this.P0 = bVar.i();
            this.R0 = bVar.b();
            this.Q0 = aTSplashView;
            this.w0 = bVar.d();
            this.z0 = bVar.c();
            this.y0 = bVar.f();
            this.A0 = bVar.a();
            this.B0 = bVar.j();
            this.C0 = bVar.k();
            this.D0 = bVar.l();
            this.E0 = bVar.h();
            this.L0 = bVar.n();
            this.F0 = bVar.e();
            d();
            c();
            return;
        }
        throw new IllegalArgumentException("Parameters is NULL, can't gen view.");
    }

    private void a() {
        com.smartdigimkt.x.d dVar = this.R0;
        if (dVar != null) {
            dVar.G(this.O0);
        }
        if (com.smartdigimkt.z.b.b().a()) {
            com.smartdigimkt.z.b.b().a(this.O0, new f());
            com.smartdigimkt.z.b.b().a(this.O0, this.i0);
            com.smartdigimkt.z.b.b().a(this.O0, this.R0);
        } else {
            FeedBackButton feedBackButton = this.i0;
            if (feedBackButton != null) {
                feedBackButton.setVisibility(8);
            }
        }
    }
}
