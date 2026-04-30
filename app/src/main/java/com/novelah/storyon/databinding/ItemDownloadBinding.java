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
public final class ItemDownloadBinding implements ViewBinding {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final RelativeLayout f11778IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final ImageView f11779L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final TextView f28597LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final LinearLayout f11780LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final LinearLayout f11781ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final TextView f11782lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ImageView f11783;

    @NonNull
    public static ItemDownloadBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemDownloadBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.item_download, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f11781ill;
    }

    public ItemDownloadBinding(LinearLayout linearLayout, ImageView imageView, ImageView imageView2, LinearLayout linearLayout2, RelativeLayout relativeLayout, TextView textView, TextView textView2) {
        this.f11781ill = linearLayout;
        this.f11783 = imageView;
        this.f11779L11 = imageView2;
        this.f11780LlIl = linearLayout2;
        this.f11778IIiI = relativeLayout;
        this.f11782lliiI1 = textView;
        this.f28597LLL = textView2;
    }

    @NonNull
    public static ItemDownloadBinding bind(@NonNull View view) {
        int i = R$id.iv_donwloaded;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_donwloaded);
        if (imageView != null) {
            i = R$id.iv_select;
            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_select);
            if (imageView2 != null) {
                LinearLayout linearLayout = (LinearLayout) view;
                i = R$id.rl;
                RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, R$id.rl);
                if (relativeLayout != null) {
                    i = R$id.tv_chapterName;
                    TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_chapterName);
                    if (textView != null) {
                        i = R$id.tv_jifen;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_jifen);
                        if (textView2 != null) {
                            return new ItemDownloadBinding(linearLayout, imageView, imageView2, linearLayout, relativeLayout, textView, textView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
