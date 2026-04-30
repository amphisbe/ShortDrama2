package com.smartdigimkt.sdk.basead.ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.smartdigimkt.d7.b;
import com.smartdigimkt.m3.i;
import com.smartdigimkt.n8.h;
import com.smartdigimkt.o8.b;
import com.smartdigimkt.q5.a;
import com.smartdigimkt.sdk.basead.ui.component.RoundImageView;
import com.smartdigimkt.sdk.core.common.res.image.RecycleImageView;
import com.smartdigimkt.v3.l;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class SdkBannerATView extends BaseBannerATView {
    private static final int M0 = 1;
    private static final int N0 = 2;
    String H0;
    private int I0;
    SimplePlayerBannerMediaView J0;
    private final View.OnClickListener K0;
    private final View.OnClickListener L0;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SdkBannerATView.super.a(1, 3);
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SdkBannerATView sdkBannerATView = SdkBannerATView.this;
            View view2 = sdkBannerATView.q0;
            if (view2 == null || view2 != view) {
                SdkBannerATView.super.a(1, 2);
            } else {
                SdkBannerATView.super.a(1, 1);
            }
        }
    }

    public class c implements b.f {
        final /* synthetic */ RoundImageView a;

        @Override // com.smartdigimkt.d7.b.f
        public void a(String str, String str2) {
        }

        public c(RoundImageView roundImageView) {
            this.a = roundImageView;
        }

        @Override // com.smartdigimkt.d7.b.f
        public void a(String str, Bitmap bitmap) {
            if (TextUtils.equals(SdkBannerATView.this.g0.w(), str)) {
                this.a.setImageBitmap(bitmap);
            }
        }
    }

    public class d implements a.c {
        public d() {
        }

        @Override // com.smartdigimkt.q5.a.c
        public l a() {
            return SdkBannerATView.this.b();
        }

        @Override // com.smartdigimkt.q5.a.c
        public com.smartdigimkt.v3.a b() {
            return SdkBannerATView.this.getAdClickRecord();
        }
    }

    public class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SdkBannerATView.this.L0.onClick(view);
        }
    }

    public class f implements b.f {
        final /* synthetic */ String a;
        final /* synthetic */ RecycleImageView b;
        final /* synthetic */ RecycleImageView c;

        public class a implements b.InterfaceC0831b {
            @Override // com.smartdigimkt.o8.b.InterfaceC0831b
            public void a() {
            }

            public a() {
            }

            @Override // com.smartdigimkt.o8.b.InterfaceC0831b
            public void a(Bitmap bitmap) {
                f.this.c.setImageBitmap(bitmap);
            }
        }

        @Override // com.smartdigimkt.d7.b.f
        public void a(String str, String str2) {
        }

        public f(String str, RecycleImageView recycleImageView, RecycleImageView recycleImageView2) {
            this.a = str;
            this.b = recycleImageView;
            this.c = recycleImageView2;
        }

        @Override // com.smartdigimkt.d7.b.f
        public void a(String str, Bitmap bitmap) {
            if (TextUtils.equals(this.a, str)) {
                this.b.setImageBitmap(bitmap);
                com.smartdigimkt.o8.b.a(SdkBannerATView.this.getContext(), bitmap, new a());
            }
        }
    }

    public SdkBannerATView(Context context) {
        super(context);
        this.K0 = new a();
        this.L0 = new b();
    }

    private void b(String str) {
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(h.a(getContext(), "myoffer_banner_root", "id"));
        this.D0 = (CloseImageView) findViewById(h.a(getContext(), "myoffer_banner_close", "id"));
        if (this.f0.t.t0() == 0) {
            this.D0.setVisibility(0);
            if (TextUtils.equals("728x90", this.H0)) {
                ViewGroup.LayoutParams layoutParams = this.D0.getLayoutParams();
                layoutParams.width = h.a(getContext(), 23.0f);
                layoutParams.height = h.a(getContext(), 23.0f);
                this.D0.setLayoutParams(layoutParams);
            }
            a((com.smartdigimkt.l5.b) this.D0, false);
        } else {
            com.smartdigimkt.a6.b.a((View) this.D0, true, true);
        }
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) relativeLayout.getLayoutParams();
        layoutParams2.width = -1;
        layoutParams2.height = -1;
        relativeLayout.setLayoutParams(layoutParams2);
        a(this, str);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void u() {
        /*
            Method dump skipped, instruction units count: 426
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.sdk.basead.ui.SdkBannerATView.u():void");
    }

    private int a(String str) {
        com.smartdigimkt.w6.f fVar = this.g0;
        int i = 1;
        if (!(fVar instanceof com.smartdigimkt.w6.l) ? !(fVar instanceof com.smartdigimkt.z6.a) || TextUtils.equals(str, fVar.s()) : ((com.smartdigimkt.w6.l) fVar).B0() != 1) {
            i = 2;
        }
        this.I0 = i;
        return i;
    }

    @Override // com.smartdigimkt.sdk.basead.ui.BaseATView
    public void d() {
        u();
        com.smartdigimkt.a6.a aVar = new com.smartdigimkt.a6.a(this.g0, this.f0);
        this.G0 = aVar;
        aVar.a(this);
    }

    @Override // com.smartdigimkt.sdk.basead.ui.BaseATView
    public void destroy() {
        super.destroy();
        SimplePlayerBannerMediaView simplePlayerBannerMediaView = this.J0;
        if (simplePlayerBannerMediaView != null) {
            simplePlayerBannerMediaView.destroyPlayerView(4);
        }
    }

    @Override // com.smartdigimkt.sdk.basead.ui.BaseBannerATView
    public void r() {
        super.r();
        if (this.I0 != 1) {
            if (this.f0.t.T() == 1) {
                View view = this.q0;
                if (view != null) {
                    view.setOnClickListener(this.L0);
                }
            } else {
                int size = this.n0.size();
                for (int i = 0; i < size; i++) {
                    View view2 = this.n0.get(i);
                    if (view2 != null) {
                        view2.setOnClickListener(this.L0);
                    }
                }
            }
            if (this.f0.t.T() == 0) {
                setOnClickListener(this.K0);
                return;
            }
            return;
        }
        setOnClickListener(this.K0);
    }

    public void t() {
        RoundImageView roundImageView = (RoundImageView) findViewById(h.a(getContext(), "myoffer_banner_icon", "id"));
        TextView textView = (TextView) findViewById(h.a(getContext(), "myoffer_banner_ad_title", "id"));
        TextView textView2 = (TextView) findViewById(h.a(getContext(), "myoffer_banner_desc", "id"));
        Button button = (Button) findViewById(h.a(getContext(), "myoffer_banner_ad_install_btn", "id"));
        this.q0 = button;
        this.D0 = (CloseImageView) findViewById(h.a(getContext(), "myoffer_banner_close", "id"));
        if (this.f0.t.t0() == 0) {
            this.D0.setVisibility(0);
            a(this.D0, false);
        } else {
            com.smartdigimkt.a6.b.a((View) this.D0, true, true);
        }
        if (roundImageView != null) {
            if (!TextUtils.isEmpty(this.g0.w())) {
                ViewGroup.LayoutParams layoutParams = roundImageView.getLayoutParams();
                roundImageView.setVisibility(0);
                roundImageView.setRadiusInDip(6);
                roundImageView.setNeedRadiu(true);
                this.n0.add(roundImageView);
                com.smartdigimkt.d7.b.a(getContext()).a(new com.smartdigimkt.d7.e(1, this.g0.w()), layoutParams.width, layoutParams.height, new c(roundImageView));
            } else {
                roundImageView.setVisibility(0);
                com.smartdigimkt.a6.b.a((View) roundImageView, true, false);
            }
        }
        if (!TextUtils.isEmpty(this.g0.n())) {
            button.setText(this.g0.n());
            button.setVisibility(0);
            this.n0.add(button);
            setTrackClickAreaView(button);
        } else {
            button.setVisibility(8);
        }
        if (!TextUtils.isEmpty(this.g0.g0())) {
            textView.setText(this.g0.g0());
            textView.setVisibility(0);
            this.n0.add(textView);
        } else {
            textView.setVisibility(8);
        }
        if (textView2 != null) {
            if (!TextUtils.isEmpty(this.g0.r())) {
                textView2.setText(this.g0.r());
                textView2.setVisibility(0);
                this.n0.add(textView2);
            } else {
                textView2.setVisibility(8);
            }
        }
        a((ViewGroup) findViewById(h.a(getContext(), "myoffer_main_resouce_container", "id")), (String) null);
    }

    public SdkBannerATView(Context context, com.smartdigimkt.v6.a aVar, com.smartdigimkt.w6.f fVar, com.smartdigimkt.f5.a aVar2) {
        super(context, aVar, fVar, aVar2);
        this.K0 = new a();
        this.L0 = new b();
        s();
        r();
    }

    private void a(ViewGroup viewGroup, String str) {
        if (viewGroup != null) {
            if (i.g(this.g0, this.f0)) {
                SimplePlayerBannerMediaView simplePlayerBannerMediaView = new SimplePlayerBannerMediaView(getContext());
                this.J0 = simplePlayerBannerMediaView;
                simplePlayerBannerMediaView.setmIsPureMode(this.I0 == 1);
                viewGroup.addView(this.J0, 0, new RelativeLayout.LayoutParams(-1, -1));
                this.J0.setATImproveClickViewController(this.s0);
                this.J0.setIsMuted(true);
                this.J0.initPlayerView(this.g0, this.f0, new d(), this.A0);
                this.J0.setPlayerOnClickListener(new e());
            } else {
                if (TextUtils.isEmpty(str)) {
                    str = this.g0.a(this.f0.t);
                }
                if (TextUtils.isEmpty(str)) {
                    str = this.g0.w();
                }
                if (!TextUtils.isEmpty(str)) {
                    RecycleImageView recycleImageView = new RecycleImageView(getContext());
                    recycleImageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                    RecycleImageView recycleImageView2 = new RecycleImageView(getContext());
                    recycleImageView2.setScaleType(ImageView.ScaleType.CENTER_CROP);
                    viewGroup.addView(recycleImageView2, 0, new RelativeLayout.LayoutParams(-1, -1));
                    com.smartdigimkt.d7.b.a(getContext()).a(new com.smartdigimkt.d7.e(1, str), new f(str, recycleImageView, recycleImageView2));
                    viewGroup.addView(recycleImageView, 1, new RelativeLayout.LayoutParams(-1, -1));
                    this.n0.add(recycleImageView);
                } else {
                    viewGroup.setVisibility(8);
                    return;
                }
            }
            viewGroup.setVisibility(0);
        }
    }
}
