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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class NotifyRightImageLayoutBinding implements ViewBinding {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final TextView f12565L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final TextView f12566LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final RelativeLayout f12567ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ImageView f12568;

    @NonNull
    public static NotifyRightImageLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static NotifyRightImageLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.notify_right_image_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.f12567ill;
    }

    public NotifyRightImageLayoutBinding(RelativeLayout relativeLayout, ImageView imageView, TextView textView, TextView textView2) {
        this.f12567ill = relativeLayout;
        this.f12568 = imageView;
        this.f12565L11 = textView;
        this.f12566LlIl = textView2;
    }

    @NonNull
    public static NotifyRightImageLayoutBinding bind(@NonNull View view) {
        int i = R$id.iv_notify_small;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_notify_small);
        if (imageView != null) {
            i = R$id.tv_notify_content_small;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_notify_content_small);
            if (textView != null) {
                i = R$id.tv_notify_title_small;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_notify_title_small);
                if (textView2 != null) {
                    return new NotifyRightImageLayoutBinding((RelativeLayout) view, imageView, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
