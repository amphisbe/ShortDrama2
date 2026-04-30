package com.smartdigimkt.expressad.video.dynview.widget;

import android.R;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ScaleDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.smartdigimkt.v0.k;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class AnyThinkSegmentsProgressBar extends LinearLayout {
    private final String e0;
    private int f0;
    private int g0;
    private int h0;
    private int i0;
    private int j0;
    private int k0;
    private int l0;
    private List<ProgressBar> m0;
    private TextView n0;
    private String o0;
    private boolean p0;

    public class a implements Animation.AnimationListener {
        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }

        public a() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            AnyThinkSegmentsProgressBar.this.setVisibility(8);
        }
    }

    public AnyThinkSegmentsProgressBar(Context context) {
        super(context);
        this.e0 = "AnyThinkSegmentsProgressBar";
        this.g0 = 1;
        this.h0 = 20;
        this.i0 = 10;
        this.j0 = 1;
        this.k0 = -1711276033;
        this.l0 = -1;
        this.m0 = new ArrayList();
        this.p0 = false;
    }

    private void a() {
        Drawable drawable;
        try {
            if (this.g0 == 1) {
                setOrientation(1);
                if (TextUtils.isEmpty(this.o0)) {
                    this.o0 = getContext().getString(k.a(getContext(), "sdm_cm_segment_process_bar_hint_text", "string"));
                }
            }
            if (this.g0 == 2) {
                setOrientation(0);
                if (TextUtils.isEmpty(this.o0)) {
                    this.o0 = getContext().getString(k.a(getContext(), "sdm_cm_segment_process_bar_hint_text_lite", "string"));
                }
            }
            this.m0.clear();
            removeAllViews();
            setBackgroundDrawable(getBackgroundDrawable());
            TextView textView = new TextView(getContext());
            this.n0 = textView;
            textView.setTextColor(-1);
            this.n0.setTextSize(12.0f);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            this.n0.setLayoutParams(layoutParams);
            if (this.g0 == 1) {
                layoutParams.gravity = 5;
                TextView textView2 = this.n0;
                int i = this.h0;
                textView2.setPadding(i / 2, 15, i / 2, 5);
            }
            if (this.g0 == 2) {
                this.n0.setGravity(16);
                TextView textView3 = this.n0;
                int i2 = this.h0;
                textView3.setPadding(i2 / 2, 0, i2 / 2, 0);
            }
            try {
                int iA = k.a(getContext(), "sdm_reward_video_icon", k.d);
                if (iA != 0 && (drawable = getContext().getResources().getDrawable(iA)) != null) {
                    drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
                    this.n0.setCompoundDrawables(drawable, null, null, null);
                    this.n0.setCompoundDrawablePadding(5);
                }
            } catch (Throwable th) {
                th.getMessage();
            }
            this.n0.setText(a(this.j0));
            LinearLayout linearLayout = new LinearLayout(getContext());
            linearLayout.setOrientation(0);
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, 25);
            linearLayout.setLayoutParams(layoutParams2);
            for (int i3 = 0; i3 < this.f0; i3++) {
                ProgressBar progressBar = new ProgressBar(getContext(), null, R.attr.progressBarStyleHorizontal);
                progressBar.setMax(100);
                progressBar.setProgress(0);
                progressBar.setProgressDrawable(getSegmentLayerDrawable());
                LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(0, 20, 1.0f);
                int i4 = this.h0;
                layoutParams3.leftMargin = i4 / 2;
                layoutParams3.rightMargin = i4 / 2;
                progressBar.setLayoutParams(layoutParams3);
                linearLayout.addView(progressBar);
                this.m0.add(progressBar);
            }
            int i5 = this.g0;
            if (i5 == 1) {
                setPadding(15, 10, 15, 25);
                addView(this.n0);
                addView(linearLayout);
            } else {
                if (i5 != 2) {
                    addView(linearLayout);
                    return;
                }
                setPadding(15, 0, 15, 25);
                layoutParams2.gravity = 16;
                layoutParams2.weight = 1.0f;
                addView(linearLayout);
                addView(this.n0);
            }
        } catch (Throwable th2) {
            th2.getMessage();
        }
    }

    public void init(int i, int i2) {
        this.f0 = i;
        this.g0 = i2;
        a();
    }

    private GradientDrawable getBackgroundDrawable() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setGradientType(0);
        gradientDrawable.setDither(true);
        try {
            gradientDrawable.setOrientation(GradientDrawable.Orientation.TOP_BOTTOM);
            gradientDrawable.setColors(new int[]{0, 1291845632});
        } catch (Throwable unused) {
        }
        return gradientDrawable;
    }

    private LayerDrawable getSegmentLayerDrawable() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(this.i0);
        gradientDrawable.setColor(this.k0);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setShape(0);
        gradientDrawable2.setCornerRadius(this.i0);
        gradientDrawable2.setColor(this.l0);
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{gradientDrawable, new ScaleDrawable(gradientDrawable2, 3, 1.0f, -1.0f)});
        layerDrawable.setId(0, R.id.background);
        layerDrawable.setId(1, R.id.progress);
        return layerDrawable;
    }

    public void dismiss() {
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation.setDuration(1000L);
        alphaAnimation.setAnimationListener(new a());
        startAnimation(alphaAnimation);
    }

    public void setIndicatorText(String str) {
        this.o0 = str;
    }

    public void setProgress(int i, int i2) {
        try {
            if (this.m0.size() == 0) {
                return;
            }
            if (i2 < this.m0.size()) {
                this.m0.get(i2).setProgress(i);
            }
            int i3 = i2 + 1;
            if (i3 > this.j0) {
                this.j0 = i3;
                TextView textView = this.n0;
                if (textView != null) {
                    textView.setText(a(i3));
                }
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public void init(int i, int i2, int i3, int i4) {
        this.f0 = i;
        this.g0 = i2;
        this.l0 = i3;
        this.k0 = i4;
        a();
    }

    public void init(int i, int i2, int i3, int i4, int i5, int i6) {
        this.f0 = i;
        this.g0 = i2;
        this.l0 = i3;
        this.k0 = i4;
        this.h0 = i5;
        this.i0 = i6;
        a();
    }

    public AnyThinkSegmentsProgressBar(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.e0 = "AnyThinkSegmentsProgressBar";
        this.g0 = 1;
        this.h0 = 20;
        this.i0 = 10;
        this.j0 = 1;
        this.k0 = -1711276033;
        this.l0 = -1;
        this.m0 = new ArrayList();
        this.p0 = false;
    }

    public AnyThinkSegmentsProgressBar(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.e0 = "AnyThinkSegmentsProgressBar";
        this.g0 = 1;
        this.h0 = 20;
        this.i0 = 10;
        this.j0 = 1;
        this.k0 = -1711276033;
        this.l0 = -1;
        this.m0 = new ArrayList();
        this.p0 = false;
    }

    @RequiresApi(api = 21)
    public AnyThinkSegmentsProgressBar(Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.e0 = "AnyThinkSegmentsProgressBar";
        this.g0 = 1;
        this.h0 = 20;
        this.i0 = 10;
        this.j0 = 1;
        this.k0 = -1711276033;
        this.l0 = -1;
        this.m0 = new ArrayList();
        this.p0 = false;
    }

    private StringBuilder a(int i) {
        StringBuilder sb = new StringBuilder();
        try {
            sb.append(String.format(this.o0, Integer.valueOf(i), Integer.valueOf(this.f0)));
            return sb;
        } catch (Throwable th) {
            sb.append(this.f0);
            sb.append("videos, the");
            sb.append(i);
            sb.append(" is playing.");
            th.getMessage();
            return sb;
        }
    }
}
