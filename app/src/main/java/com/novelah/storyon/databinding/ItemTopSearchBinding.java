package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.widget.ExposureLayout;
import com.novelah.widget.RoundImageView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class ItemTopSearchBinding implements ViewBinding {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final TextView f12423IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final RoundImageView f12424L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final TextView f28761LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final LinearLayout f12425LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final ExposureLayout f12426ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final TextView f12427lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ExposureLayout f12428;

    @NonNull
    public static ItemTopSearchBinding bind(@NonNull View view) {
        ExposureLayout exposureLayout = (ExposureLayout) view;
        int i = R$id.iv_img;
        RoundImageView roundImageView = (RoundImageView) ViewBindings.findChildViewById(view, R$id.iv_img);
        if (roundImageView != null) {
            i = R$id.ll_root;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R$id.ll_root);
            if (linearLayout != null) {
                i = R$id.tv_author;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_author);
                if (textView != null) {
                    i = R$id.tv_book_name;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_book_name);
                    if (textView2 != null) {
                        i = R$id.tv_video_count;
                        TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_video_count);
                        if (textView3 != null) {
                            return new ItemTopSearchBinding(exposureLayout, exposureLayout, roundImageView, linearLayout, textView, textView2, textView3);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ItemTopSearchBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemTopSearchBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.item_top_search, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public ExposureLayout getRoot() {
        return this.f12426ill;
    }

    public ItemTopSearchBinding(ExposureLayout exposureLayout, ExposureLayout exposureLayout2, RoundImageView roundImageView, LinearLayout linearLayout, TextView textView, TextView textView2, TextView textView3) {
        this.f12426ill = exposureLayout;
        this.f12428 = exposureLayout2;
        this.f12424L11 = roundImageView;
        this.f12425LlIl = linearLayout;
        this.f12423IIiI = textView;
        this.f12427lliiI1 = textView2;
        this.f28761LLL = textView3;
    }
}
