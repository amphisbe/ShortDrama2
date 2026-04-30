package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class OldEmptyViewBinding implements ViewBinding {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final TextView f12599I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final LinearLayout f12600IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final TextView f12601ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final ImageView f12602L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final LinearLayout f28790LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final LinearLayout f12603LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final ProgressBar f12604iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final RelativeLayout f12605ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final LinearLayout f12606lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final TextView f12607li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final RelativeLayout f12608;

    @NonNull
    public static OldEmptyViewBinding bind(@NonNull View view) {
        RelativeLayout relativeLayout = (RelativeLayout) view;
        int i = R$id.iv_null;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_null);
        if (imageView != null) {
            i = R$id.ll_empty_bg;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R$id.ll_empty_bg);
            if (linearLayout != null) {
                i = R$id.ll_null_data_info;
                LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, R$id.ll_null_data_info);
                if (linearLayout2 != null) {
                    i = R$id.ll_placeholder;
                    LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(view, R$id.ll_placeholder);
                    if (linearLayout3 != null) {
                        i = R$id.ll_topic_null;
                        LinearLayout linearLayout4 = (LinearLayout) ViewBindings.findChildViewById(view, R$id.ll_topic_null);
                        if (linearLayout4 != null) {
                            i = R$id.pb_loading;
                            ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(view, R$id.pb_loading);
                            if (progressBar != null) {
                                i = R$id.textView1;
                                TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.textView1);
                                if (textView != null) {
                                    i = R$id.tv_null;
                                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_null);
                                    if (textView2 != null) {
                                        i = R$id.tv_null_info;
                                        TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_null_info);
                                        if (textView3 != null) {
                                            return new OldEmptyViewBinding(relativeLayout, relativeLayout, imageView, linearLayout, linearLayout2, linearLayout3, linearLayout4, progressBar, textView, textView2, textView3);
                                        }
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

    @NonNull
    public static OldEmptyViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static OldEmptyViewBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.old_empty_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.f12605ill;
    }

    public OldEmptyViewBinding(RelativeLayout relativeLayout, RelativeLayout relativeLayout2, ImageView imageView, LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, LinearLayout linearLayout4, ProgressBar progressBar, TextView textView, TextView textView2, TextView textView3) {
        this.f12605ill = relativeLayout;
        this.f12608 = relativeLayout2;
        this.f12602L11 = imageView;
        this.f12603LlIl = linearLayout;
        this.f12600IIiI = linearLayout2;
        this.f12606lliiI1 = linearLayout3;
        this.f28790LLL = linearLayout4;
        this.f12604iI1iI = progressBar;
        this.f12599I1L11L = textView;
        this.f12601ILLIi = textView2;
        this.f12607li11 = textView3;
    }
}
