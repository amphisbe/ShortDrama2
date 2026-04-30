package com.smartdigimkt.sdk.basead.ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.smartdigimkt.a6.d;
import com.smartdigimkt.d7.b;
import com.smartdigimkt.d7.e;
import com.smartdigimkt.n8.h;
import com.smartdigimkt.o8.b;
import com.smartdigimkt.sdk.api.SDMSDK;
import com.smartdigimkt.sdk.basead.ui.component.CTAButtonLayout;
import com.smartdigimkt.sdk.basead.ui.component.RoundImageView;
import com.smartdigimkt.v3.i;
import com.smartdigimkt.w6.f;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class SinglePictureSplashATView extends BaseSdkSplashATView {

    public class a implements com.smartdigimkt.y5.a {
        public a() {
        }

        @Override // com.smartdigimkt.y5.a
        public void a(int i, int i2) {
            SinglePictureSplashATView.this.a(i, i2);
        }
    }

    public class b implements b.f {

        public class a implements Runnable {
            final /* synthetic */ WrapRoundImageView X;
            final /* synthetic */ Bitmap Y;

            public a(WrapRoundImageView wrapRoundImageView, Bitmap bitmap) {
                this.X = wrapRoundImageView;
                this.Y = bitmap;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.X.setBitmapAndResize(this.Y, SinglePictureSplashATView.this.getWidth(), SinglePictureSplashATView.this.getHeight());
            }
        }

        /* JADX INFO: renamed from: com.smartdigimkt.sdk.basead.ui.SinglePictureSplashATView$b$b, reason: collision with other inner class name */
        public class C0870b implements b.InterfaceC0831b {
            final /* synthetic */ RoundImageView a;

            @Override // com.smartdigimkt.o8.b.InterfaceC0831b
            public void a() {
            }

            public C0870b(RoundImageView roundImageView) {
                this.a = roundImageView;
            }

            @Override // com.smartdigimkt.o8.b.InterfaceC0831b
            public void a(Bitmap bitmap) {
                this.a.setVisibility(0);
                this.a.setImageBitmap(bitmap);
            }
        }

        @Override // com.smartdigimkt.d7.b.f
        public void a(String str, String str2) {
        }

        public b() {
        }

        @Override // com.smartdigimkt.d7.b.f
        public void a(String str, Bitmap bitmap) {
            if (TextUtils.equals(str, SinglePictureSplashATView.this.g0.s())) {
                SinglePictureSplashATView singlePictureSplashATView = SinglePictureSplashATView.this;
                WrapRoundImageView wrapRoundImageView = (WrapRoundImageView) singlePictureSplashATView.findViewById(h.a(singlePictureSplashATView.getContext(), "myoffer_splash_ad_content_image_area", "id"));
                SinglePictureSplashATView singlePictureSplashATView2 = SinglePictureSplashATView.this;
                RoundImageView roundImageView = (RoundImageView) singlePictureSplashATView2.findViewById(h.a(singlePictureSplashATView2.getContext(), "myoffer_splash_bg", "id"));
                wrapRoundImageView.setVisibility(0);
                if (SinglePictureSplashATView.this.f0.t.C1() == 2) {
                    wrapRoundImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                    wrapRoundImageView.setImageBitmap(bitmap);
                } else {
                    wrapRoundImageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                    wrapRoundImageView.post(new a(wrapRoundImageView, bitmap));
                }
                if (roundImageView != null) {
                    com.smartdigimkt.o8.b.a(SinglePictureSplashATView.this.getContext(), bitmap, new C0870b(roundImageView));
                }
            }
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SinglePictureSplashATView singlePictureSplashATView = SinglePictureSplashATView.this;
            if (singlePictureSplashATView.I0 == null) {
                return;
            }
            int width = singlePictureSplashATView.getWidth();
            int height = SinglePictureSplashATView.this.getHeight();
            int i = (int) (((double) SinglePictureSplashATView.this.getResources().getDisplayMetrics().widthPixels) * 0.5d);
            int i2 = (int) (((double) SinglePictureSplashATView.this.getResources().getDisplayMetrics().heightPixels) * 0.5d);
            if (width < i) {
                SinglePictureSplashATView.this.a(i.a("40002", "Splash display width is less than 50% of screen width!"));
            } else if (height < i2) {
                SinglePictureSplashATView.this.a(i.a("40002", "Splash display height is less than 50% of screen height!"));
            } else {
                SinglePictureSplashATView.super.m();
            }
        }
    }

    public SinglePictureSplashATView(Context context) {
        super(context);
    }

    public SinglePictureSplashATView(Context context, com.smartdigimkt.v6.a aVar, f fVar, com.smartdigimkt.f5.a aVar2) {
        super(context, aVar, fVar, aVar2);
    }

    @Override // com.smartdigimkt.sdk.basead.ui.BaseSdkSplashATView
    public void F() {
        super.a(this.f0.t.i0() < 0 ? 100 : this.f0.t.i0(), new c());
    }

    @Override // com.smartdigimkt.sdk.basead.ui.BaseATView
    public void d() {
        View viewInflate = this.f0.t.D1() == 2 ? LayoutInflater.from(getContext()).inflate(h.a(getContext(), "myoffer_splash_ad_layout_single_land", "layout"), this) : LayoutInflater.from(getContext()).inflate(h.a(getContext(), "myoffer_splash_ad_layout_single_port", "layout"), this);
        B();
        d dVar = this.R0;
        if (dVar != null) {
            dVar.a(-102).a(new a()).a(getContext(), viewInflate);
        }
    }

    @Override // com.smartdigimkt.sdk.basead.ui.BaseSdkSplashATView
    public void D() {
        View view;
        this.q0 = findViewById(h.a(getContext(), "myoffer_splash_ad_cta_layout", "id"));
        if (this.g0.O() == 4) {
            try {
                View directlySplashCTAButton = SDMSDK.getInstance().getDirectlyOfferSetting().getDirectlySplashCTAButton();
                if (directlySplashCTAButton != null) {
                    try {
                        int iIndexOfChild = indexOfChild(this.q0);
                        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.q0.getLayoutParams();
                        this.q0.setVisibility(8);
                        this.q0 = directlySplashCTAButton;
                        if (directlySplashCTAButton.getLayoutParams() != null && (directlySplashCTAButton.getLayoutParams() instanceof RelativeLayout.LayoutParams)) {
                            layoutParams = (RelativeLayout.LayoutParams) directlySplashCTAButton.getLayoutParams();
                        }
                        com.smartdigimkt.j7.c.a(directlySplashCTAButton);
                        addView(directlySplashCTAButton, iIndexOfChild, layoutParams);
                        com.smartdigimkt.m6.b.p().D();
                    } catch (Throwable unused) {
                        this.q0 = findViewById(h.a(getContext(), "myoffer_splash_ad_cta_layout", "id"));
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        com.smartdigimkt.v6.a aVar = this.f0;
        if (aVar.t != null && (view = this.q0) != null) {
            if (view instanceof CTAButtonLayout) {
                ((CTAButtonLayout) view).initSetting(this.g0, aVar, false, null);
            } else if (view instanceof TextView) {
                if (!TextUtils.isEmpty(this.g0.n())) {
                    ((TextView) this.q0).setText(this.g0.n());
                } else {
                    ((TextView) this.q0).setText(com.smartdigimkt.m3.i.a(getContext(), this.g0));
                }
            }
            if (this.f0.t.T() != 0 && !p()) {
                this.n0.add(this.q0);
            } else {
                this.q0.setVisibility(8);
            }
        }
    }

    @Override // com.smartdigimkt.sdk.basead.ui.BaseSdkSplashATView
    public void z() {
        super.z();
        com.smartdigimkt.d7.b.a(getContext()).a(new e(1, this.g0.s()), getResources().getDisplayMetrics().widthPixels, getResources().getDisplayMetrics().heightPixels, new b());
    }
}
