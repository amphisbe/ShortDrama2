package com.novelah.widget;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.bumptech.glide.IiL;
import com.novelah.App;
import com.novelah.adapter.BannerVideoImageAdapter;
import com.novelah.adapter.BannerVideoImageHolder;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.util.AbstractC3169il;
import com.novelah.util.EventUtils;
import com.novelah.util.lIlii;
import com.youth.banner.Banner;
import com.youth.banner.indicator.CircleIndicator;
import com.youth.banner.listener.OnPageChangeListener;
import java.util.List;
import p039L11.L111;
import p039L11.Ll1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class BannerVideoView extends RelativeLayout {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public I1I f13115IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public int f13116L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public List f13117LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public Banner f13118ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public boolean f13119;

    public interface I1I {
        void onBannerChanged(String str, int i);
    }

    public class IL1Iii implements OnPageChangeListener {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ List f13120ill;

        @Override // com.youth.banner.listener.OnPageChangeListener
        public void onPageScrollStateChanged(int i) {
        }

        @Override // com.youth.banner.listener.OnPageChangeListener
        public void onPageScrolled(int i, float f, int i2) {
        }

        public IL1Iii(List list) {
            this.f13120ill = list;
        }

        @Override // com.youth.banner.listener.OnPageChangeListener
        public void onPageSelected(int i) {
            List list;
            if (BannerVideoView.this.f13115IIiI == null || (list = this.f13120ill) == null || i >= list.size()) {
                return;
            }
            BannerVideoView.this.f13115IIiI.onBannerChanged(((com.novelah.net.response.Banner) this.f13120ill.get(i)).getImageUrl(), i);
        }
    }

    public class ILil extends BannerVideoImageAdapter {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ int f13122ill;

        public class IL1Iii implements IExposureCallback {

            /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
            public final /* synthetic */ BannerVideoImageHolder f28918IL1Iii;

            /* JADX INFO: renamed from: ILil, reason: collision with root package name */
            public final /* synthetic */ com.novelah.net.response.Banner f28919ILil;

            public IL1Iii(BannerVideoImageHolder bannerVideoImageHolder, com.novelah.net.response.Banner banner) {
                this.f28918IL1Iii = bannerVideoImageHolder;
                this.f28919ILil = banner;
            }

            @Override // com.novelah.widget.IExposureCallback
            public void show() {
                if (AbstractC3169il.m8567IL(this.f28918IL1Iii.getExposureLayout().getId(), 1000L)) {
                    return;
                }
                ILil iLil = ILil.this;
                int i = iLil.f13122ill;
                if (i == 0) {
                    Bundle bundle = new Bundle();
                    bundle.putString("bannerId", this.f28919ILil.getBannerId() + "");
                    App.fireBaseInstance.IL1Iii("Home_banner_show_" + this.f28919ILil.getBannerId(), bundle);
                    EventUtils.INSTANCE.sendEvent("show", "Home_banner_show_" + this.f28919ILil.getBannerId(), this.f28919ILil.getBannerId() + "", "banner");
                    return;
                }
                if (i == 1 && BannerVideoView.this.f13119) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putString("bannerId", this.f28919ILil.getBannerId() + "");
                    App.fireBaseInstance.IL1Iii("Dis_banner_show_" + this.f28919ILil.getBannerId(), bundle2);
                    EventUtils.INSTANCE.sendEvent("show", "Dis_banner_show_" + this.f28919ILil.getBannerId(), this.f28919ILil.getBannerId() + "", "banner");
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ILil(List list, int i) {
            super(list);
            this.f13122ill = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public /* synthetic */ void m8574IL(com.novelah.net.response.Banner banner, int i, View view) {
            if (AbstractC3169il.I1I(view.getId())) {
                return;
            }
            try {
                if (BannerVideoView.this.getContext() != null) {
                    com.novelah.util.llliI.m8553L11I(BannerVideoView.this.getContext(), banner.getType(), banner.getJumpurl(), banner.getExtra());
                }
                BannerVideoView.this.getClass();
                if (i == 0) {
                    Bundle bundle = new Bundle();
                    bundle.putString("bannerId", banner.getBannerId() + "");
                    App.fireBaseInstance.IL1Iii("Home_banner_click_" + banner.getBannerId(), bundle);
                    EventUtils.INSTANCE.sendEvent("click", "Home_banner_click_" + banner.getBannerId(), banner.getBannerId() + "", "banner");
                }
            } catch (Exception unused) {
            }
        }

        @Override // com.youth.banner.holder.IViewHolder
        /* JADX INFO: renamed from: Ilil, reason: merged with bridge method [inline-methods] */
        public void onBindView(BannerVideoImageHolder bannerVideoImageHolder, final com.novelah.net.response.Banner banner, int i, int i2) {
            if (BannerVideoView.this.getContext() instanceof Activity) {
                Activity activity = (Activity) BannerVideoView.this.getContext();
                if (activity.isFinishing() || activity.isDestroyed()) {
                    return;
                }
            }
            try {
                ((IiL) ((IiL) ((IiL) com.bumptech.glide.ILil.I11li1(BannerVideoView.this.getContext()).m4203ILl(banner.getImageUrl()).m139951(R$drawable.bg_banner_default)).Lil(R$drawable.bg_banner_default)).m14002ili(new Ll1(), new L111(lIlii.m8547IL(BannerVideoView.this.getContext(), BannerVideoView.this.getContext().getResources().getDimensionPixelOffset(2131165706))))).m4194iLI(bannerVideoImageHolder.getImageView());
            } catch (Exception unused) {
            }
            ImageView imageView = bannerVideoImageHolder.getImageView();
            final int i3 = this.f13122ill;
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.widget.IL1Iii
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f13198ill.m8574IL(banner, i3, view);
                }
            });
            bannerVideoImageHolder.getExposureLayout().setShowRatio(0.8f);
            bannerVideoImageHolder.getExposureLayout().setExposureCallback(new IL1Iii(bannerVideoImageHolder, banner));
        }
    }

    public BannerVideoView(Context context) {
        super(context);
        this.f13119 = true;
        m8570IL();
    }

    public void I1I() {
        Banner banner = this.f13118ill;
        if (banner != null) {
            banner.destroy();
        }
    }

    public void Ilil(int i, int i2, float f) {
        Banner banner = this.f13118ill;
        if (banner != null) {
            banner.setBannerGalleryEffect(i, i2, f);
        }
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public void m8571IiL() {
        Banner banner = this.f13118ill;
        if (banner != null) {
            banner.stop();
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m8572iILLL1() {
        Banner banner = this.f13118ill;
        if (banner != null) {
            banner.start();
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m8573lLi1LL(List list, int i) {
        if (this.f13118ill == null || getContext() == null) {
            return;
        }
        this.f13116L11 = i;
        this.f13117LlIl = list;
        this.f13118ill.setAdapter(new ILil(list, i)).setIndicator(new CircleIndicator(getContext())).addOnPageChangeListener(new IL1Iii(list));
    }

    public void setOnBannerChangeListener(I1I i1i) {
        this.f13115IIiI = i1i;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final void m8570IL() {
        this.f13118ill = (Banner) LayoutInflater.from(getContext()).inflate(R$layout.view_video_banner, this).findViewById(R$id.banner);
    }

    public BannerVideoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f13119 = true;
        m8570IL();
    }

    public BannerVideoView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f13119 = true;
        m8570IL();
    }
}
