package com.bytedance.sdk.openadsdk.mediation.adapter.feed;

import android.content.Context;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.ItemTouchHelper;
import com.bytedance.R;
import com.bytedance.sdk.openadsdk.mediation.adapter.banner.PAGMBannerSize;
import com.bytedance.sdk.openadsdk.mediation.adapter.util.PAGMLog;
import com.bytedance.sdk.openadsdk.mediation.gb.ax.gq;
import com.bytedance.sdk.openadsdk.mediation.pFY.Czi;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.h;
import com.vungle.ads.internal.protos.Sdk;
import java.io.InputStream;
import java.net.URL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class PAGMNativeAdBannerView extends RelativeLayout {
    private ViewGroup Czi;
    private ViewGroup Ofk;
    private TextView ax;
    private ViewGroup cHk;
    private ImageView gb;
    private TextView gq;
    private Button jK;
    private ImageView pFY;

    public static class PAGMNativeAdInfo {
        private View Czi;
        private boolean LQ;
        private View Ofk;
        private String ax;
        private Drawable cHk;
        private PAGMBannerSize gb = new PAGMBannerSize(Sdk.SDKError.Reason.WEBVIEW_ERROR_VALUE, 50);
        private String gq;
        private View id;
        private String jK;
        private String pFY;

        public PAGMNativeAdInfo isCloseViewVisible(boolean z) {
            this.LQ = z;
            return this;
        }

        public PAGMNativeAdInfo setActionText(String str) {
            this.gq = str;
            return this;
        }

        public PAGMNativeAdInfo setAdChoicesView(View view) {
            this.id = view;
            return this;
        }

        public PAGMNativeAdInfo setAdDescription(String str) {
            this.ax = str;
            return this;
        }

        public PAGMNativeAdInfo setAdLogoView(View view) {
            this.Ofk = view;
            return this;
        }

        public PAGMNativeAdInfo setBannerAdSize(@NonNull PAGMBannerSize pAGMBannerSize) {
            this.gb = pAGMBannerSize;
            return this;
        }

        public PAGMNativeAdInfo setIconDrawable(Drawable drawable) {
            this.cHk = drawable;
            return this;
        }

        public PAGMNativeAdInfo setIconUrl(String str) {
            this.jK = str;
            return this;
        }

        public PAGMNativeAdInfo setMediaView(View view) {
            this.Czi = view;
            return this;
        }

        public PAGMNativeAdInfo setTitle(String str) {
            this.pFY = str;
            return this;
        }
    }

    public PAGMNativeAdBannerView(@NonNull PAGMNativeAdInfo pAGMNativeAdInfo, Context context) {
        this(pAGMNativeAdInfo, context, null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(h.u, this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            CreativeInfoManager.viewOnMeasure(h.u, this, widthMeasureSpec, heightMeasureSpec);
        }
    }

    public PAGMNativeAdBannerView(@NonNull PAGMNativeAdInfo pAGMNativeAdInfo, Context context, AttributeSet attributeSet) {
        this(pAGMNativeAdInfo, context, attributeSet, 0);
    }

    private void gb(final PAGMNativeAdInfo pAGMNativeAdInfo, final Context context) {
        if (pAGMNativeAdInfo.gb.equals(new PAGMBannerSize(Sdk.SDKError.Reason.WEBVIEW_ERROR_VALUE, 100))) {
            gb(context);
        } else if (pAGMNativeAdInfo.gb.equals(new PAGMBannerSize(300, ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION))) {
            pFY(context);
        } else {
            gb(context, pAGMNativeAdInfo.gb);
        }
        this.ax.setText(pAGMNativeAdInfo.pFY);
        this.ax.setSelected(true);
        this.gq.setText(pAGMNativeAdInfo.ax);
        this.gq.setSelected(true);
        this.jK.setText(pAGMNativeAdInfo.gq);
        if (pAGMNativeAdInfo.Czi != null) {
            this.cHk.addView(pAGMNativeAdInfo.Czi);
        }
        if (pAGMNativeAdInfo.Ofk != null) {
            this.Czi.addView(pAGMNativeAdInfo.Ofk);
        }
        if (!TextUtils.isEmpty(pAGMNativeAdInfo.jK)) {
            gq.Ofk().execute(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.adapter.feed.PAGMNativeAdBannerView.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        InputStream inputStreamOpenStream = new URL(pAGMNativeAdInfo.jK).openStream();
                        final BitmapDrawable bitmapDrawable = new BitmapDrawable(context.getResources(), BitmapFactory.decodeStream(inputStreamOpenStream));
                        inputStreamOpenStream.close();
                        PAGMNativeAdBannerView.this.gb.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.adapter.feed.PAGMNativeAdBannerView.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                PAGMNativeAdBannerView.this.gb.setImageDrawable(bitmapDrawable);
                            }
                        });
                    } catch (Throwable th) {
                        PAGMLog.e("PAGMNativeAdBannerView", "image fetching failed", th.getMessage());
                    }
                }
            });
        } else if (pAGMNativeAdInfo.cHk != null) {
            this.gb.setImageDrawable(pAGMNativeAdInfo.cHk);
        } else if (pAGMNativeAdInfo.gb.equals(new PAGMBannerSize(Sdk.SDKError.Reason.WEBVIEW_ERROR_VALUE, 100))) {
            this.gb.setVisibility(8);
            this.gq.setVisibility(0);
            this.ax.setGravity(16);
            ViewParent parent = this.gq.getParent();
            if (parent instanceof LinearLayout) {
                LinearLayout linearLayout = (LinearLayout) parent;
                linearLayout.setGravity(16);
                linearLayout.setPadding(Czi.gb(context, 3.0f), 0, 0, 0);
            }
        }
        if (pAGMNativeAdInfo.LQ) {
            this.pFY.setVisibility(0);
        } else {
            this.pFY.setVisibility(8);
        }
        if (pAGMNativeAdInfo.id != null) {
            this.Ofk.addView(pAGMNativeAdInfo.id);
        }
        setLayoutParams(new ViewGroup.LayoutParams(Czi.gb(context, pAGMNativeAdInfo.gb.getWidth()), Czi.gb(context, pAGMNativeAdInfo.gb.getHeight())));
    }

    private void pFY(Context context) {
        int iGb = Czi.gb(context, 5.0f);
        int iGb2 = Czi.gb(context, 10.0f);
        int iGb3 = Czi.gb(context, 12.0f);
        int iGb4 = Czi.gb(context, 14.0f);
        int iGb5 = Czi.gb(context, 15.0f);
        int iGb6 = Czi.gb(context, 20.0f);
        int iGb7 = Czi.gb(context, 28.0f);
        int iGb8 = Czi.gb(context, 29.0f);
        int iGb9 = Czi.gb(context, 36.0f);
        int iGb10 = Czi.gb(context, 50.0f);
        int iGb11 = Czi.gb(context, 68.0f);
        int iGb12 = Czi.gb(context, 140.0f);
        int iGb13 = Czi.gb(context, 280.0f);
        FrameLayout frameLayout = new FrameLayout(context);
        this.cHk = frameLayout;
        frameLayout.setId(520093702);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(iGb13, iGb12);
        layoutParams.setMargins(iGb2, iGb2, iGb2, iGb2);
        this.cHk.setLayoutParams(layoutParams);
        ImageView imageView = new ImageView(context);
        this.pFY = imageView;
        imageView.setId(520093698);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(iGb5, iGb5);
        layoutParams2.addRule(11);
        layoutParams2.addRule(21);
        layoutParams2.addRule(10);
        layoutParams2.rightMargin = iGb6;
        layoutParams2.topMargin = iGb6;
        this.pFY.setLayoutParams(layoutParams2);
        this.pFY.setImageResource(R.drawable.pagm_dislike);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.Czi = frameLayout2;
        frameLayout2.setId(520093703);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(iGb8, iGb3);
        layoutParams3.addRule(18, 520093702);
        layoutParams3.addRule(5, 520093702);
        layoutParams3.addRule(8, 520093702);
        this.Czi.setLayoutParams(layoutParams3);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.Ofk = frameLayout3;
        frameLayout3.setId(520093704);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(iGb4, iGb4);
        layoutParams4.addRule(19, 520093702);
        layoutParams4.addRule(7, 520093702);
        layoutParams4.addRule(8, 520093702);
        this.Ofk.setLayoutParams(layoutParams4);
        ImageView imageView2 = new ImageView(context);
        this.gb = imageView2;
        imageView2.setId(520093697);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(iGb10, iGb10);
        layoutParams5.addRule(9);
        layoutParams5.addRule(12);
        layoutParams5.setMargins(iGb2, 0, 0, iGb7);
        layoutParams5.addRule(20);
        layoutParams5.setMarginStart(iGb2);
        this.gb.setLayoutParams(layoutParams5);
        Button button = new Button(context);
        this.jK = button;
        button.setId(520093701);
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(iGb11, iGb7);
        layoutParams6.setMargins(0, 0, iGb2, iGb9);
        layoutParams6.addRule(12);
        layoutParams6.addRule(11);
        layoutParams6.addRule(21);
        layoutParams6.setMarginEnd(iGb2);
        this.jK.setPadding(iGb2, iGb, iGb2, iGb);
        this.jK.setLayoutParams(layoutParams6);
        this.jK.setTextColor(Color.parseColor("#FFFFFF"));
        this.jK.setTextSize(1, 10.0f);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(Color.parseColor("#FF142C"));
        gradientDrawable.setCornerRadius(90.0f);
        this.jK.setBackground(gradientDrawable);
        this.jK.setLines(1);
        this.jK.setEllipsize(TextUtils.TruncateAt.END);
        LinearLayout linearLayout = new LinearLayout(context);
        RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(-1, iGb10);
        layoutParams7.setMargins(iGb, iGb, iGb, iGb7);
        layoutParams7.addRule(0, 520093701);
        layoutParams7.addRule(1, 520093697);
        layoutParams7.addRule(12);
        layoutParams7.addRule(16, 520093701);
        layoutParams7.addRule(17, 520093697);
        linearLayout.setLayoutParams(layoutParams7);
        linearLayout.setGravity(16);
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        this.ax = textView;
        textView.setId(520093699);
        gb(this.ax);
        this.ax.setTextSize(1, 13.0f);
        this.ax.setTextColor(Color.parseColor("#3E3E3E"));
        this.ax.setTypeface(null, 1);
        TextView textView2 = new TextView(context);
        this.gq = textView2;
        textView2.setId(520093700);
        gb(this.gq);
        this.gq.setTextSize(1, 11.0f);
        this.gq.setTextColor(Color.parseColor("#AEAEAE"));
        linearLayout.addView(this.ax);
        linearLayout.addView(this.gq);
        addView(this.cHk);
        addView(this.pFY);
        addView(this.Czi);
        addView(this.gb);
        addView(this.jK);
        addView(linearLayout);
    }

    public Button getCallToActionButtonView() {
        return this.jK;
    }

    public TextView getDescriptionTextView() {
        return this.gq;
    }

    public ImageView getDislikeView() {
        return this.pFY;
    }

    public ImageView getIconImageView() {
        return this.gb;
    }

    public ViewGroup getLogoViewContainer() {
        return this.Czi;
    }

    public ViewGroup getMediaContentViewGroup() {
        return this.cHk;
    }

    public TextView getTitleTextView() {
        return this.ax;
    }

    public PAGMNativeAdBannerView(@NonNull PAGMNativeAdInfo pAGMNativeAdInfo, Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        gb(pAGMNativeAdInfo, context);
    }

    private void gb(Context context, PAGMBannerSize pAGMBannerSize) {
        int iGb = Czi.gb(context, 50.0f);
        int iGb2 = Czi.gb(context, 3.0f);
        int iGb3 = Czi.gb(context, 18.0f);
        int iGb4 = Czi.gb(context, 5.0f);
        int iGb5 = Czi.gb(context, 6.0f);
        int iGb6 = Czi.gb(context, 9.0f);
        int iGb7 = Czi.gb(context, 10.0f);
        int iGb8 = Czi.gb(context, 14.0f);
        int iGb9 = Czi.gb(context, 15.0f);
        int iGb10 = Czi.gb(context, 70.0f);
        int iGb11 = Czi.gb(context, 25.0f);
        int iGb12 = Czi.gb(context, 22.0f);
        ImageView imageView = new ImageView(context);
        this.gb = imageView;
        imageView.setId(520093697);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(iGb, iGb);
        layoutParams.addRule(13);
        layoutParams.addRule(9);
        layoutParams.addRule(20);
        this.gb.setLayoutParams(layoutParams);
        FrameLayout frameLayout = new FrameLayout(context);
        this.Czi = frameLayout;
        frameLayout.setId(520093703);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(iGb12, iGb6);
        layoutParams2.addRule(21);
        layoutParams2.addRule(11);
        layoutParams2.addRule(12);
        layoutParams2.bottomMargin = iGb2;
        layoutParams2.rightMargin = iGb2;
        this.Czi.setLayoutParams(layoutParams2);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.Ofk = frameLayout2;
        frameLayout2.setId(520093704);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(iGb8, iGb8);
        layoutParams3.addRule(20);
        layoutParams3.addRule(9);
        layoutParams3.addRule(12);
        layoutParams3.bottomMargin = iGb2;
        layoutParams3.leftMargin = iGb2;
        this.Ofk.setLayoutParams(layoutParams3);
        ImageView imageView2 = new ImageView(context);
        this.pFY = imageView2;
        imageView2.setId(520093698);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(iGb9, iGb9);
        layoutParams4.addRule(13);
        layoutParams4.addRule(11);
        layoutParams4.addRule(21);
        layoutParams4.addRule(10);
        layoutParams4.rightMargin = iGb2;
        layoutParams4.topMargin = iGb2;
        this.pFY.setLayoutParams(layoutParams4);
        this.pFY.setImageResource(R.drawable.pagm_dislike);
        Button button = new Button(context);
        this.jK = button;
        button.setId(520093701);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(iGb10, iGb11);
        layoutParams5.addRule(13);
        layoutParams5.addRule(11);
        layoutParams5.addRule(21);
        layoutParams5.setMarginEnd(iGb3);
        layoutParams5.rightMargin = iGb3;
        this.jK.setPadding(iGb7, iGb4, iGb7, iGb4);
        this.jK.setLayoutParams(layoutParams5);
        this.jK.setMaxLines(1);
        this.jK.setTextColor(Color.parseColor("#FFFFFF"));
        this.jK.setTextSize(1, 10.0f);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        int width = pAGMBannerSize.getWidth();
        int height = pAGMBannerSize.getHeight();
        if ((width == 728 && height == 90) || (width == 468 && height == 60)) {
            gradientDrawable.setColor(Color.parseColor("#1A73E8"));
            gradientDrawable.setCornerRadius(10.0f);
            layoutParams5.width = Czi.gb(context, 124.0f);
            layoutParams5.height = Czi.gb(context, 40.0f);
        } else {
            gradientDrawable.setColor(Color.parseColor("#FF142C"));
            gradientDrawable.setCornerRadius(90.0f);
        }
        this.jK.setBackground(gradientDrawable);
        this.jK.setLines(1);
        this.jK.setEllipsize(TextUtils.TruncateAt.END);
        LinearLayout linearLayout = new LinearLayout(context);
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams6.addRule(0, 520093701);
        layoutParams6.addRule(1, 520093697);
        layoutParams6.addRule(16, 520093701);
        layoutParams6.addRule(17, 520093697);
        linearLayout.setLayoutParams(layoutParams6);
        LinearLayout linearLayout2 = new LinearLayout(context);
        LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(0, -1);
        layoutParams7.weight = 1.0f;
        layoutParams7.setMargins(iGb5, iGb5, 0, iGb5);
        linearLayout2.setGravity(16);
        linearLayout2.setOrientation(1);
        linearLayout2.setLayoutParams(layoutParams7);
        TextView textView = new TextView(context);
        this.ax = textView;
        textView.setId(520093699);
        gb(this.ax);
        this.ax.setTextSize(1, 13.0f);
        this.ax.setTextColor(Color.parseColor("#3E3E3E"));
        this.ax.setTypeface(null, 1);
        TextView textView2 = new TextView(context);
        this.gq = textView2;
        textView2.setId(520093700);
        gb(this.gq);
        this.gq.setTextSize(1, 11.0f);
        this.gq.setTextColor(Color.parseColor("#AEAEAE"));
        linearLayout2.addView(this.ax);
        linearLayout2.addView(this.gq);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.cHk = frameLayout3;
        frameLayout3.setId(520093702);
        LinearLayout.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(0, -1);
        layoutParams8.weight = 1.0f;
        this.cHk.setLayoutParams(layoutParams8);
        linearLayout.addView(linearLayout2);
        linearLayout.addView(this.cHk);
        addView(this.gb);
        addView(this.Czi);
        addView(this.pFY);
        addView(this.jK);
        addView(linearLayout);
    }

    private void gb(Context context) {
        int iGb = Czi.gb(context, 3.0f);
        int iGb2 = Czi.gb(context, 10.0f);
        int iGb3 = Czi.gb(context, 12.0f);
        int iGb4 = Czi.gb(context, 14.0f);
        int iGb5 = Czi.gb(context, 15.0f);
        int iGb6 = Czi.gb(context, 25.0f);
        int iGb7 = Czi.gb(context, 29.0f);
        int iGb8 = Czi.gb(context, 32.0f);
        int iGb9 = Czi.gb(context, 71.0f);
        int iGb10 = Czi.gb(context, 100.0f);
        int iGb11 = Czi.gb(context, 178.0f);
        FrameLayout frameLayout = new FrameLayout(context);
        this.cHk = frameLayout;
        frameLayout.setId(520093702);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(iGb11, iGb10);
        layoutParams.addRule(9);
        layoutParams.addRule(20);
        this.cHk.setLayoutParams(layoutParams);
        ImageView imageView = new ImageView(context);
        this.pFY = imageView;
        imageView.setId(520093698);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(iGb5, iGb5);
        layoutParams2.addRule(21);
        layoutParams2.addRule(11);
        layoutParams2.addRule(10);
        layoutParams2.rightMargin = iGb2;
        layoutParams2.topMargin = iGb2;
        this.pFY.setLayoutParams(layoutParams2);
        this.pFY.setImageResource(R.drawable.pagm_dislike);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.Czi = frameLayout2;
        frameLayout2.setId(520093703);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(iGb7, iGb3);
        layoutParams3.addRule(20);
        layoutParams3.addRule(9);
        layoutParams3.addRule(12);
        this.Czi.setLayoutParams(layoutParams3);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.Ofk = frameLayout3;
        frameLayout3.setId(520093704);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(iGb4, iGb4);
        layoutParams4.addRule(21);
        layoutParams4.addRule(11);
        layoutParams4.addRule(12);
        layoutParams4.bottomMargin = iGb;
        layoutParams4.rightMargin = iGb;
        this.Ofk.setLayoutParams(layoutParams4);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-1, iGb10);
        layoutParams5.addRule(1, 520093702);
        layoutParams5.addRule(17, 520093702);
        linearLayout.setGravity(17);
        linearLayout.setLayoutParams(layoutParams5);
        ImageView imageView2 = new ImageView(context);
        this.gb = imageView2;
        imageView2.setId(520093697);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(iGb8, iGb8);
        layoutParams6.setMargins(0, 0, 0, iGb);
        this.gb.setLayoutParams(layoutParams6);
        TextView textView = new TextView(context);
        this.ax = textView;
        textView.setId(520093699);
        gb(this.ax);
        this.ax.setTextSize(1, 13.0f);
        this.ax.setTextColor(Color.parseColor("#3E3E3E"));
        this.ax.setTypeface(null, 1);
        this.ax.setGravity(17);
        TextView textView2 = new TextView(context);
        this.gq = textView2;
        textView2.setId(520093700);
        gb(this.gq);
        this.gq.setTextSize(1, 11.0f);
        this.gq.setTextColor(Color.parseColor("#AEAEAE"));
        this.gq.setVisibility(8);
        Button button = new Button(context);
        this.jK = button;
        button.setId(520093701);
        LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(iGb9, iGb6);
        layoutParams7.setMargins(0, iGb, 0, iGb2);
        this.jK.setPadding(0, 0, 0, 0);
        this.jK.setLayoutParams(layoutParams7);
        this.jK.setTextColor(Color.parseColor("#FFFFFF"));
        this.jK.setTextSize(1, 10.0f);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(Color.parseColor("#FF142C"));
        gradientDrawable.setCornerRadius(90.0f);
        this.jK.setBackground(gradientDrawable);
        this.jK.setLines(1);
        this.jK.setEllipsize(TextUtils.TruncateAt.END);
        linearLayout.addView(this.gb);
        linearLayout.addView(this.ax);
        linearLayout.addView(this.gq);
        linearLayout.addView(this.jK);
        addView(this.cHk);
        addView(this.pFY);
        addView(this.Czi);
        addView(linearLayout);
    }

    private void gb(TextView textView) {
        textView.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        textView.setEllipsize(TextUtils.TruncateAt.MARQUEE);
        textView.setFocusable(true);
        textView.setFocusableInTouchMode(true);
        textView.setMarqueeRepeatLimit(-1);
        textView.setHorizontallyScrolling(true);
        textView.setSingleLine(true);
    }
}
