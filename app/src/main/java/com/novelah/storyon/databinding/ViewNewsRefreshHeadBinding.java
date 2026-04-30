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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class ViewNewsRefreshHeadBinding implements ViewBinding {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final TextView f13008L11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final LinearLayout f13009ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ImageView f13010;

    @NonNull
    public static ViewNewsRefreshHeadBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewNewsRefreshHeadBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.view_news_refresh_head, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f13009ill;
    }

    public ViewNewsRefreshHeadBinding(LinearLayout linearLayout, ImageView imageView, TextView textView) {
        this.f13009ill = linearLayout;
        this.f13010 = imageView;
        this.f13008L11 = textView;
    }

    @NonNull
    public static ViewNewsRefreshHeadBinding bind(@NonNull View view) {
        int i = R$id.iv_logo;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_logo);
        if (imageView != null) {
            i = R$id.tv_hint;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_hint);
            if (textView != null) {
                return new ViewNewsRefreshHeadBinding((LinearLayout) view, imageView, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
