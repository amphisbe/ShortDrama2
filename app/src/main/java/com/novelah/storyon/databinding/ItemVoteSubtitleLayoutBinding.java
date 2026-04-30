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
public final class ItemVoteSubtitleLayoutBinding implements ViewBinding {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final TextView f12478IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final LinearLayout f12479L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final TextView f12480LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final LinearLayout f12481ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ImageView f12482;

    @NonNull
    public static ItemVoteSubtitleLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemVoteSubtitleLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.item_vote_subtitle_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f12481ill;
    }

    public ItemVoteSubtitleLayoutBinding(LinearLayout linearLayout, ImageView imageView, LinearLayout linearLayout2, TextView textView, TextView textView2) {
        this.f12481ill = linearLayout;
        this.f12482 = imageView;
        this.f12479L11 = linearLayout2;
        this.f12480LlIl = textView;
        this.f12478IIiI = textView2;
    }

    @NonNull
    public static ItemVoteSubtitleLayoutBinding bind(@NonNull View view) {
        int i = R$id.iv_subtitle_select;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_subtitle_select);
        if (imageView != null) {
            LinearLayout linearLayout = (LinearLayout) view;
            i = R$id.tv_subtitle;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_subtitle);
            if (textView != null) {
                i = R$id.tv_vote_num;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_vote_num);
                if (textView2 != null) {
                    return new ItemVoteSubtitleLayoutBinding(linearLayout, imageView, linearLayout, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
