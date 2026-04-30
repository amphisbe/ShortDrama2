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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class ViewAdVideo2Binding implements ViewBinding {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final TextView f12713IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final ImageView f12714L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final TextView f28805LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final RelativeLayout f12715LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final RelativeLayout f12716ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final TextView f12717lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ImageView f12718;

    @NonNull
    public static ViewAdVideo2Binding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewAdVideo2Binding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.view_ad_video2, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.f12716ill;
    }

    public ViewAdVideo2Binding(RelativeLayout relativeLayout, ImageView imageView, ImageView imageView2, RelativeLayout relativeLayout2, TextView textView, TextView textView2, TextView textView3) {
        this.f12716ill = relativeLayout;
        this.f12718 = imageView;
        this.f12714L11 = imageView2;
        this.f12715LlIl = relativeLayout2;
        this.f12713IIiI = textView;
        this.f12717lliiI1 = textView2;
        this.f28805LLL = textView3;
    }

    @NonNull
    public static ViewAdVideo2Binding bind(@NonNull View view) {
        int i = R$id.iv_cover;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_cover);
        if (imageView != null) {
            i = R$id.iv_cover2;
            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_cover2);
            if (imageView2 != null) {
                RelativeLayout relativeLayout = (RelativeLayout) view;
                i = R$id.tv_info1;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_info1);
                if (textView != null) {
                    i = R$id.tv_info2;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_info2);
                    if (textView2 != null) {
                        i = R$id.tv_watch_ad_video;
                        TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_watch_ad_video);
                        if (textView3 != null) {
                            return new ViewAdVideo2Binding(relativeLayout, imageView, imageView2, relativeLayout, textView, textView2, textView3);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
