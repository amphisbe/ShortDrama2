package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.widget.CircularProgressBar;
import com.robinhood.ticker.TickerView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class ViewFloatVideoAwardLayoutBinding implements ViewBinding {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final AppCompatTextView f12795I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final ImageView f12796IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final TickerView f12797ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final CircularProgressBar f12798L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final ConstraintLayout f28810LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final ImageView f12799LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final TextView f12800iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final ConstraintLayout f12801ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final RelativeLayout f12802lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final View f12803;

    @NonNull
    public static ViewFloatVideoAwardLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewFloatVideoAwardLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.view_float_video_award_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f12801ill;
    }

    public ViewFloatVideoAwardLayoutBinding(ConstraintLayout constraintLayout, View view, CircularProgressBar circularProgressBar, ImageView imageView, ImageView imageView2, RelativeLayout relativeLayout, ConstraintLayout constraintLayout2, TextView textView, AppCompatTextView appCompatTextView, TickerView tickerView) {
        this.f12801ill = constraintLayout;
        this.f12803 = view;
        this.f12798L11 = circularProgressBar;
        this.f12799LlIl = imageView;
        this.f12796IIiI = imageView2;
        this.f12802lliiI1 = relativeLayout;
        this.f28810LLL = constraintLayout2;
        this.f12800iI1iI = textView;
        this.f12795I1L11L = appCompatTextView;
        this.f12797ILLIi = tickerView;
    }

    @NonNull
    public static ViewFloatVideoAwardLayoutBinding bind(@NonNull View view) {
        int i = R$id.bg_view;
        View viewFindChildViewById = ViewBindings.findChildViewById(view, R$id.bg_view);
        if (viewFindChildViewById != null) {
            i = R$id.circularProgressBar;
            CircularProgressBar circularProgressBar = (CircularProgressBar) ViewBindings.findChildViewById(view, R$id.circularProgressBar);
            if (circularProgressBar != null) {
                i = R$id.iv_gold_box;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_gold_box);
                if (imageView != null) {
                    i = R$id.iv_gold_box_grey;
                    ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_gold_box_grey);
                    if (imageView2 != null) {
                        i = R$id.rl_bg;
                        RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, R$id.rl_bg);
                        if (relativeLayout != null) {
                            ConstraintLayout constraintLayout = (ConstraintLayout) view;
                            i = R$id.tv_award_point;
                            TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_award_point);
                            if (textView != null) {
                                i = R$id.tv_get_point;
                                AppCompatTextView appCompatTextView = (AppCompatTextView) ViewBindings.findChildViewById(view, R$id.tv_get_point);
                                if (appCompatTextView != null) {
                                    i = R$id.tv_point;
                                    TickerView tickerView = (TickerView) ViewBindings.findChildViewById(view, R$id.tv_point);
                                    if (tickerView != null) {
                                        return new ViewFloatVideoAwardLayoutBinding(constraintLayout, viewFindChildViewById, circularProgressBar, imageView, imageView2, relativeLayout, constraintLayout, textView, appCompatTextView, tickerView);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
