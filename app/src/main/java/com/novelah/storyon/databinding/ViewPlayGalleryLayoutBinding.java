package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.youth.banner.Banner;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class ViewPlayGalleryLayoutBinding implements ViewBinding {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final RelativeLayout f13013IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final ImageView f13014L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final TextView f28852LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final LinearLayout f13015LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final TextView f13016iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final RelativeLayout f13017ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final RelativeLayout f13018lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final Banner f13019;

    @NonNull
    public static ViewPlayGalleryLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewPlayGalleryLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.view_play_gallery_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.f13017ill;
    }

    public ViewPlayGalleryLayoutBinding(RelativeLayout relativeLayout, Banner banner, ImageView imageView, LinearLayout linearLayout, RelativeLayout relativeLayout2, RelativeLayout relativeLayout3, TextView textView, TextView textView2) {
        this.f13017ill = relativeLayout;
        this.f13019 = banner;
        this.f13014L11 = imageView;
        this.f13015LlIl = linearLayout;
        this.f13013IIiI = relativeLayout2;
        this.f13018lliiI1 = relativeLayout3;
        this.f28852LLL = textView;
        this.f13016iI1iI = textView2;
    }

    @NonNull
    public static ViewPlayGalleryLayoutBinding bind(@NonNull View view) {
        int i = R$id.banner;
        Banner banner = (Banner) ViewBindings.findChildViewById(view, R$id.banner);
        if (banner != null) {
            i = R$id.iv_close;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_close);
            if (imageView != null) {
                i = R$id.ll_close;
                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R$id.ll_close);
                if (linearLayout != null) {
                    i = R$id.rl_play;
                    RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, R$id.rl_play);
                    if (relativeLayout != null) {
                        RelativeLayout relativeLayout2 = (RelativeLayout) view;
                        i = R$id.tv_playlet_name;
                        TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_playlet_name);
                        if (textView != null) {
                            i = R$id.tv_type_name;
                            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_type_name);
                            if (textView2 != null) {
                                return new ViewPlayGalleryLayoutBinding(relativeLayout2, banner, imageView, linearLayout, relativeLayout, relativeLayout2, textView, textView2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
