package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class ActivityReadPreferenceBinding implements ViewBinding {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final TextView f10416I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final TextView f10417IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final TextView f10418L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final TextView f28324LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final TextView f10419LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final TextView f10420iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final LinearLayout f10421ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final TextView f10422lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ImageView f10423;

    @NonNull
    public static ActivityReadPreferenceBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ActivityReadPreferenceBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.activity_read_preference, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f10421ill;
    }

    public ActivityReadPreferenceBinding(LinearLayout linearLayout, ImageView imageView, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7) {
        this.f10421ill = linearLayout;
        this.f10423 = imageView;
        this.f10418L11 = textView;
        this.f10419LlIl = textView2;
        this.f10417IIiI = textView3;
        this.f10422lliiI1 = textView4;
        this.f28324LLL = textView5;
        this.f10420iI1iI = textView6;
        this.f10416I1L11L = textView7;
    }

    @NonNull
    public static ActivityReadPreferenceBinding bind(@NonNull View view) {
        int i = R$id.title_iv_left_image;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R$id.title_iv_left_image);
        if (imageView != null) {
            i = R$id.title_tv_title;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.title_tv_title);
            if (textView != null) {
                i = R$id.tv_female;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_female);
                if (textView2 != null) {
                    i = R$id.tv_male;
                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_male);
                    if (textView3 != null) {
                        i = R$id.tv_other;
                        TextView textView4 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_other);
                        if (textView4 != null) {
                            i = R$id.tv_tip_1;
                            TextView textView5 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_tip_1);
                            if (textView5 != null) {
                                i = R$id.tv_tip_2;
                                TextView textView6 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_tip_2);
                                if (textView6 != null) {
                                    i = R$id.tv_tip_3;
                                    TextView textView7 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_tip_3);
                                    if (textView7 != null) {
                                        return new ActivityReadPreferenceBinding((LinearLayout) view, imageView, textView, textView2, textView3, textView4, textView5, textView6, textView7);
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
