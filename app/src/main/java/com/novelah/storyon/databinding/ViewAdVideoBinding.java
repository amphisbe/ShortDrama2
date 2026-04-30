package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class ViewAdVideoBinding implements ViewBinding {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final RelativeLayout f12719IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final ImageView f12720L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final TextView f28806LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final RelativeLayout f12721LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final RelativeLayout f12722ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final TextView f12723lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ImageView f12724;

    @NonNull
    public static ViewAdVideoBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewAdVideoBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.view_ad_video, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.f12722ill;
    }

    public ViewAdVideoBinding(RelativeLayout relativeLayout, ImageView imageView, ImageView imageView2, RelativeLayout relativeLayout2, RelativeLayout relativeLayout3, TextView textView, TextView textView2) {
        this.f12722ill = relativeLayout;
        this.f12724 = imageView;
        this.f12720L11 = imageView2;
        this.f12721LlIl = relativeLayout2;
        this.f12719IIiI = relativeLayout3;
        this.f12723lliiI1 = textView;
        this.f28806LLL = textView2;
    }

    @NonNull
    public static ViewAdVideoBinding bind(@NonNull View view) {
        int i = R$id.iv_cover;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_cover);
        if (imageView != null) {
            i = R$id.iv_cover2;
            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_cover2);
            if (imageView2 != null) {
                RelativeLayout relativeLayout = (RelativeLayout) view;
                i = R$id.rl_container;
                RelativeLayout relativeLayout2 = (RelativeLayout) ViewBindings.findChildViewById(view, R$id.rl_container);
                if (relativeLayout2 != null) {
                    i = R$id.tv_info;
                    TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_info);
                    if (textView != null) {
                        i = R$id.tv_watch_ad_video;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_watch_ad_video);
                        if (textView2 != null) {
                            return new ViewAdVideoBinding(relativeLayout, imageView, imageView2, relativeLayout, relativeLayout2, textView, textView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
