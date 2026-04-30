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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public final class ItemErrorRewardedVoteFootLayoutBinding implements ViewBinding {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final TextView f11789IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final RelativeLayout f11790L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final RelativeLayout f11791LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final RelativeLayout f11792ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final TextView f11793lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ImageView f11794;

    @NonNull
    public static ItemErrorRewardedVoteFootLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemErrorRewardedVoteFootLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.item_error_rewarded_vote_foot_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.f11792ill;
    }

    public ItemErrorRewardedVoteFootLayoutBinding(RelativeLayout relativeLayout, ImageView imageView, RelativeLayout relativeLayout2, RelativeLayout relativeLayout3, TextView textView, TextView textView2) {
        this.f11792ill = relativeLayout;
        this.f11794 = imageView;
        this.f11790L11 = relativeLayout2;
        this.f11791LlIl = relativeLayout3;
        this.f11789IIiI = textView;
        this.f11793lliiI1 = textView2;
    }

    @NonNull
    public static ItemErrorRewardedVoteFootLayoutBinding bind(@NonNull View view) {
        int i = R$id.iv_vote_select;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_vote_select);
        if (imageView != null) {
            RelativeLayout relativeLayout = (RelativeLayout) view;
            i = R$id.rl_vote_bg;
            RelativeLayout relativeLayout2 = (RelativeLayout) ViewBindings.findChildViewById(view, R$id.rl_vote_bg);
            if (relativeLayout2 != null) {
                i = R$id.tv_paragraph_content_foot;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_paragraph_content_foot);
                if (textView != null) {
                    i = R$id.tv_vote_num_foot;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_vote_num_foot);
                    if (textView2 != null) {
                        return new ItemErrorRewardedVoteFootLayoutBinding(relativeLayout, imageView, relativeLayout, relativeLayout2, textView, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
