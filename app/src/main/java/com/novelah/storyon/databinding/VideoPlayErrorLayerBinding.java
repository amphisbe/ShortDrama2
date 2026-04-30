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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class VideoPlayErrorLayerBinding implements ViewBinding {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final TextView f12687IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final LinearLayout f12688L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final TextView f12689LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final RelativeLayout f12690ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ImageView f12691;

    @NonNull
    public static VideoPlayErrorLayerBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static VideoPlayErrorLayerBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.video_play_error_layer, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.f12690ill;
    }

    public VideoPlayErrorLayerBinding(RelativeLayout relativeLayout, ImageView imageView, LinearLayout linearLayout, TextView textView, TextView textView2) {
        this.f12690ill = relativeLayout;
        this.f12691 = imageView;
        this.f12688L11 = linearLayout;
        this.f12689LlIl = textView;
        this.f12687IIiI = textView2;
    }

    @NonNull
    public static VideoPlayErrorLayerBinding bind(@NonNull View view) {
        int i = R$id.iv_start;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_start);
        if (imageView != null) {
            i = R$id.ll_error;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R$id.ll_error);
            if (linearLayout != null) {
                i = R$id.pssdk_error_btn;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.pssdk_error_btn);
                if (textView != null) {
                    i = R$id.pssdk_error_tip;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.pssdk_error_tip);
                    if (textView2 != null) {
                        return new VideoPlayErrorLayerBinding((RelativeLayout) view, imageView, linearLayout, textView, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
