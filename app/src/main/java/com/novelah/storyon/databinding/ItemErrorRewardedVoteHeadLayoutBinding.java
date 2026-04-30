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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class ItemErrorRewardedVoteHeadLayoutBinding implements ViewBinding {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final RelativeLayout f11795IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final ImageView f11796L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final RelativeLayout f11797LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final RelativeLayout f11798ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final TextView f11799lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ImageView f11800;

    @NonNull
    public static ItemErrorRewardedVoteHeadLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemErrorRewardedVoteHeadLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.item_error_rewarded_vote_head_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.f11798ill;
    }

    public ItemErrorRewardedVoteHeadLayoutBinding(RelativeLayout relativeLayout, ImageView imageView, ImageView imageView2, RelativeLayout relativeLayout2, RelativeLayout relativeLayout3, TextView textView) {
        this.f11798ill = relativeLayout;
        this.f11800 = imageView;
        this.f11796L11 = imageView2;
        this.f11797LlIl = relativeLayout2;
        this.f11795IIiI = relativeLayout3;
        this.f11799lliiI1 = textView;
    }

    @NonNull
    public static ItemErrorRewardedVoteHeadLayoutBinding bind(@NonNull View view) {
        int i = R$id.iv_original;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_original);
        if (imageView != null) {
            i = R$id.iv_vote_select_head;
            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_vote_select_head);
            if (imageView2 != null) {
                RelativeLayout relativeLayout = (RelativeLayout) view;
                i = R$id.rl_vote_bg_head;
                RelativeLayout relativeLayout2 = (RelativeLayout) ViewBindings.findChildViewById(view, R$id.rl_vote_bg_head);
                if (relativeLayout2 != null) {
                    i = R$id.tv_original_content_head;
                    TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_original_content_head);
                    if (textView != null) {
                        return new ItemErrorRewardedVoteHeadLayoutBinding(relativeLayout, imageView, imageView2, relativeLayout, relativeLayout2, textView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
