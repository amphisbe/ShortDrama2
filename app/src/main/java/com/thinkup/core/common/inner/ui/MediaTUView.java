package com.thinkup.core.common.inner.ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.thinkup.core.common.inner.ui.BaseMediaTUView;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.on.oon;
import com.thinkup.core.common.on.ooo;
import com.thinkup.core.common.ooo.moo;
import com.thinkup.core.common.ooo.o00;
import com.thinkup.core.common.ooo.on;
import com.thinkup.core.common.res.m;
import com.thinkup.core.common.res.oo;
import com.thinkup.core.common.ui.component.RoundImageView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class MediaTUView extends BaseMediaTUView {
    public static final String TAG = "tpn_thinkup_" + MediaTUView.class.getSimpleName();
    protected TextView mm;
    protected TextView mn;
    protected ImageView n0;
    protected RoundImageView nm;
    protected TextView nn;
    protected ImageView no;
    protected ImageView o00;
    RelativeLayout o0o;

    /* JADX INFO: renamed from: com.thinkup.core.common.inner.ui.MediaTUView$2, reason: invalid class name */
    public class AnonymousClass2 implements m.o {
        public AnonymousClass2() {
        }

        @Override // com.thinkup.core.common.res.m.o
        public final void onFail(String str, String str2) {
            String str3 = MediaTUView.TAG;
            "load: image load fail:".concat(String.valueOf(str2));
        }

        @Override // com.thinkup.core.common.res.m.o
        public final void onSuccess(String str, final Bitmap bitmap) {
            if (TextUtils.equals(MediaTUView.this.o.nm(), str)) {
                MediaTUView.this.no.setVisibility(0);
                MediaTUView.this.no.setImageBitmap(bitmap);
                MediaTUView.this.post(new Runnable() { // from class: com.thinkup.core.common.inner.ui.MediaTUView.2.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        int width = MediaTUView.this.getWidth();
                        int height = MediaTUView.this.getHeight();
                        if (width <= 0 || height <= 0) {
                            return;
                        }
                        int[] iArrO = moo.o(width, height, bitmap.getWidth() / bitmap.getHeight());
                        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) MediaTUView.this.no.getLayoutParams();
                        if (layoutParams != null) {
                            layoutParams.width = iArrO[0];
                            layoutParams.height = iArrO[1];
                            layoutParams.addRule(13);
                            MediaTUView.this.no.setLayoutParams(layoutParams);
                        }
                    }
                });
                on.o(MediaTUView.this.getContext(), bitmap, new on.o() { // from class: com.thinkup.core.common.inner.ui.MediaTUView.2.2
                    @Override // com.thinkup.core.common.ooo.on.o
                    public final void o() {
                    }

                    @Override // com.thinkup.core.common.ooo.on.o
                    public final void o(Bitmap bitmap2) {
                        MediaTUView.this.n0.setVisibility(0);
                        MediaTUView.this.n0.setScaleType(ImageView.ScaleType.FIT_XY);
                        MediaTUView.this.n0.setImageBitmap(bitmap2);
                    }
                });
            }
        }
    }

    private String m() {
        int i = this.m0;
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? "myoffer_media_ad_view" : "myoffer_template_text_float" : "myoffer_template_top_text" : "myoffer_template_top_image" : "myoffer_template_left_text" : "myoffer_template_left_image";
    }

    private static void o0() {
    }

    public boolean o() {
        return TextUtils.isEmpty(this.o.no());
    }

    @Override // com.thinkup.core.common.inner.ui.BaseMediaTUView
    public List<View> getClickViews() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.mn);
        if (this.m.o0o() != 1) {
            arrayList.add(this.mm);
            arrayList.add(this.no);
            arrayList.add(this.nm);
            arrayList.add(this.nn);
            oon oonVar = this.m;
            if (oonVar != null && oonVar.o0o() == 0) {
                arrayList.add(this.n0);
                arrayList.add(this.o0o);
            }
        }
        return arrayList;
    }

    public void o(int i, int i2) {
        this.no.setScaleType(ImageView.ScaleType.FIT_CENTER);
        m.o(getContext()).o(new oo(1, this.o.nm()), i, i2, new AnonymousClass2());
    }

    public MediaTUView(Context context, ooo oooVar, oom oomVar, boolean z, BaseMediaTUView.o oVar) {
        super(context, oooVar, oomVar, z, oVar);
    }

    private void n() {
        FrameLayout frameLayout;
        TextView textView;
        if (o()) {
            int i = this.m0;
            if (i != 3 && i != 4 && i != 5) {
                if ((i == 1 || i == 2) && (textView = this.mm) != null) {
                    ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
                    if (layoutParams instanceof LinearLayout.LayoutParams) {
                        ((LinearLayout.LayoutParams) layoutParams).leftMargin = 0;
                        this.mm.setLayoutParams(layoutParams);
                    }
                }
            } else {
                ViewGroup viewGroup = (ViewGroup) findViewById(o00.o(getContext(), "myoffer_title_desc", "id"));
                if (viewGroup != null) {
                    ViewGroup.LayoutParams layoutParams2 = viewGroup.getLayoutParams();
                    if (layoutParams2 instanceof RelativeLayout.LayoutParams) {
                        ((RelativeLayout.LayoutParams) layoutParams2).leftMargin = getResources().getDimensionPixelSize(o00.o(getContext(), "myoffer_template_margin_white", "dimen"));
                        viewGroup.setLayoutParams(layoutParams2);
                    }
                }
            }
        }
        if (TextUtils.isEmpty(this.o.mn()) && this.m0 == 6) {
            ViewGroup.LayoutParams layoutParams3 = this.nn.getLayoutParams();
            if (layoutParams3 instanceof LinearLayout.LayoutParams) {
                ((LinearLayout.LayoutParams) layoutParams3).topMargin = 0;
                this.nn.setLayoutParams(layoutParams3);
            }
        }
        if (TextUtils.isEmpty(this.o.n0())) {
            int i2 = this.m0;
            if (i2 == 2 || i2 == 1) {
                ViewGroup.LayoutParams layoutParams4 = this.mn.getLayoutParams();
                if (layoutParams4 instanceof RelativeLayout.LayoutParams) {
                    RelativeLayout.LayoutParams layoutParams5 = (RelativeLayout.LayoutParams) layoutParams4;
                    layoutParams5.addRule(13);
                    layoutParams5.removeRule(12);
                }
            }
            if (this.m0 == 5 && (frameLayout = (FrameLayout) findViewById(o00.o(getContext(), "myoffer_template_bg_desc", "id"))) != null) {
                frameLayout.setVisibility(8);
            }
        }
    }

    @Override // com.thinkup.core.common.inner.ui.BaseMediaTUView
    public void init(int i, int i2, int i3) {
        String str;
        FrameLayout frameLayout;
        TextView textView;
        ooo oooVar;
        View viewFindViewById;
        super.init(i, i2, i3);
        int i4 = this.m0;
        if (i4 != 1) {
            if (i4 != 2) {
                if (i4 != 3) {
                    if (i4 != 4) {
                        if (i4 != 5) {
                            str = "myoffer_media_ad_view";
                        } else {
                            str = "myoffer_template_text_float";
                        }
                    } else {
                        str = "myoffer_template_top_text";
                    }
                } else {
                    str = "myoffer_template_top_image";
                }
            } else {
                str = "myoffer_template_left_text";
            }
        } else {
            str = "myoffer_template_left_image";
        }
        View viewInflate = LayoutInflater.from(getContext()).inflate(o00.o(getContext(), str, "layout"), (ViewGroup) null, false);
        FrameLayout frameLayout2 = this.om;
        if (frameLayout2 != null) {
            frameLayout2.removeAllViews();
            this.om.addView(viewInflate, new ViewGroup.LayoutParams(-1, -1));
        }
        this.mm = (TextView) findViewById(o00.o(getContext(), "myoffer_banner_ad_title", "id"));
        this.mn = (TextView) findViewById(o00.o(getContext(), "myoffer_media_ad_cta", "id"));
        this.n0 = (ImageView) findViewById(o00.o(getContext(), "myoffer_media_ad_bg_blur", "id"));
        this.no = (ImageView) findViewById(o00.o(getContext(), "myoffer_media_ad_main_image", "id"));
        this.o00 = (ImageView) findViewById(o00.o(getContext(), "myoffer_ad_logo", "id"));
        this.nm = (RoundImageView) findViewById(o00.o(getContext(), "myoffer_media_ad_icon", "id"));
        this.nn = (TextView) findViewById(o00.o(getContext(), "myoffer_banner_ad_desc", "id"));
        this.o0o = (RelativeLayout) findViewById(o00.o(getContext(), "myoffer_media_ad_container", "id"));
        String strMn = this.o.mn();
        if (!TextUtils.isEmpty(strMn)) {
            this.mm.setText(strMn);
        } else {
            this.mm.setVisibility(8);
        }
        String strO00 = this.o.o00();
        if (!TextUtils.isEmpty(strO00)) {
            this.mn.setText(strO00);
        } else {
            this.mn.setText(o00.o(getContext(), "myoffer_cta_learn_more", "string"));
        }
        String strN0 = this.o.n0();
        if (!TextUtils.isEmpty(strN0)) {
            this.nn.setText(strN0);
        } else {
            this.nn.setVisibility(8);
        }
        if (!TextUtils.isEmpty(this.o.no())) {
            this.nm.setRadiusInDip(6);
            this.nm.setNeedRadiu(true);
            ViewGroup.LayoutParams layoutParams = this.nm.getLayoutParams();
            m.o(getContext()).o(new oo(1, this.o.no()), layoutParams.width, layoutParams.height, new m.o() { // from class: com.thinkup.core.common.inner.ui.MediaTUView.1
                @Override // com.thinkup.core.common.res.m.o
                public final void onFail(String str2, String str3) {
                }

                @Override // com.thinkup.core.common.res.m.o
                public final void onSuccess(String str2, Bitmap bitmap) {
                    if (TextUtils.equals(MediaTUView.this.o.no(), str2)) {
                        MediaTUView.this.nm.setImageBitmap(bitmap);
                    }
                }
            });
        } else {
            this.nm.setVisibility(8);
        }
        com.thinkup.core.common.inner.ui.oo.o oVar = new com.thinkup.core.common.inner.ui.oo.o(this.o, this.n);
        this.mo = oVar;
        oVar.m(this);
        if (!com.thinkup.core.common.inner.o.o.o(this.o) && (viewFindViewById = findViewById(o00.o(getContext(), "myoffer_media_ad_main_image_container", "id"))) != null) {
            ViewGroup.LayoutParams layoutParams2 = viewFindViewById.getLayoutParams();
            if (layoutParams2 instanceof RelativeLayout.LayoutParams) {
                ((RelativeLayout.LayoutParams) layoutParams2).bottomMargin = o00.o(getContext(), 84.0f);
                viewFindViewById.setLayoutParams(layoutParams2);
            }
        }
        o(i, i2);
        if ((this.mn instanceof ScanningAnimButton) && (oooVar = this.o) != null && oooVar.on() != null) {
            ((ScanningAnimButton) this.mn).startAnimation(this.o.on().onm());
        }
        if (o()) {
            int i5 = this.m0;
            if (i5 != 3 && i5 != 4 && i5 != 5) {
                if ((i5 == 1 || i5 == 2) && (textView = this.mm) != null) {
                    ViewGroup.LayoutParams layoutParams3 = textView.getLayoutParams();
                    if (layoutParams3 instanceof LinearLayout.LayoutParams) {
                        ((LinearLayout.LayoutParams) layoutParams3).leftMargin = 0;
                        this.mm.setLayoutParams(layoutParams3);
                    }
                }
            } else {
                ViewGroup viewGroup = (ViewGroup) findViewById(o00.o(getContext(), "myoffer_title_desc", "id"));
                if (viewGroup != null) {
                    ViewGroup.LayoutParams layoutParams4 = viewGroup.getLayoutParams();
                    if (layoutParams4 instanceof RelativeLayout.LayoutParams) {
                        ((RelativeLayout.LayoutParams) layoutParams4).leftMargin = getResources().getDimensionPixelSize(o00.o(getContext(), "myoffer_template_margin_white", "dimen"));
                        viewGroup.setLayoutParams(layoutParams4);
                    }
                }
            }
        }
        if (TextUtils.isEmpty(this.o.mn()) && this.m0 == 6) {
            ViewGroup.LayoutParams layoutParams5 = this.nn.getLayoutParams();
            if (layoutParams5 instanceof LinearLayout.LayoutParams) {
                ((LinearLayout.LayoutParams) layoutParams5).topMargin = 0;
                this.nn.setLayoutParams(layoutParams5);
            }
        }
        if (TextUtils.isEmpty(this.o.n0())) {
            int i6 = this.m0;
            if (i6 == 2 || i6 == 1) {
                ViewGroup.LayoutParams layoutParams6 = this.mn.getLayoutParams();
                if (layoutParams6 instanceof RelativeLayout.LayoutParams) {
                    RelativeLayout.LayoutParams layoutParams7 = (RelativeLayout.LayoutParams) layoutParams6;
                    layoutParams7.addRule(13);
                    layoutParams7.removeRule(12);
                }
            }
            if (this.m0 == 5 && (frameLayout = (FrameLayout) findViewById(o00.o(getContext(), "myoffer_template_bg_desc", "id"))) != null) {
                frameLayout.setVisibility(8);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }

    private void m(int i, int i2) {
        this.no.setScaleType(ImageView.ScaleType.FIT_CENTER);
        m.o(getContext()).o(new oo(1, this.o.nm()), i, i2, new AnonymousClass2());
    }
}
