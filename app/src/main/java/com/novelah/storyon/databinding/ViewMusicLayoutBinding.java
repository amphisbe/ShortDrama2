package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class ViewMusicLayoutBinding implements ViewBinding {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final ImageView f13005L11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final RelativeLayout f13006ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ImageView f13007;

    @NonNull
    public static ViewMusicLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewMusicLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.view_music_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.f13006ill;
    }

    public ViewMusicLayoutBinding(RelativeLayout relativeLayout, ImageView imageView, ImageView imageView2) {
        this.f13006ill = relativeLayout;
        this.f13007 = imageView;
        this.f13005L11 = imageView2;
    }

    @NonNull
    public static ViewMusicLayoutBinding bind(@NonNull View view) {
        int i = R$id.iv_music_bg;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_music_bg);
        if (imageView != null) {
            i = R$id.iv_music_line;
            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_music_line);
            if (imageView2 != null) {
                return new ViewMusicLayoutBinding((RelativeLayout) view, imageView, imageView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
