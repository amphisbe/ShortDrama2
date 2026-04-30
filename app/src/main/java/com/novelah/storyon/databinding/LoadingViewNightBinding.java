package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class LoadingViewNightBinding implements ViewBinding {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final TextView f12535IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final ProgressBar f12536L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final RelativeLayout f12537LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final RelativeLayout f12538ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final LinearLayout f12539;

    @NonNull
    public static LoadingViewNightBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static LoadingViewNightBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.loading_view_night, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.f12538ill;
    }

    public LoadingViewNightBinding(RelativeLayout relativeLayout, LinearLayout linearLayout, ProgressBar progressBar, RelativeLayout relativeLayout2, TextView textView) {
        this.f12538ill = relativeLayout;
        this.f12539 = linearLayout;
        this.f12536L11 = progressBar;
        this.f12537LlIl = relativeLayout2;
        this.f12535IIiI = textView;
    }

    @NonNull
    public static LoadingViewNightBinding bind(@NonNull View view) {
        int i = R$id.ll_load_bg;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R$id.ll_load_bg);
        if (linearLayout != null) {
            i = R$id.pb_loading;
            ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(view, R$id.pb_loading);
            if (progressBar != null) {
                RelativeLayout relativeLayout = (RelativeLayout) view;
                i = R$id.tv_null;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_null);
                if (textView != null) {
                    return new LoadingViewNightBinding(relativeLayout, linearLayout, progressBar, relativeLayout, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
