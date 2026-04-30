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
public final class ItemErrorRewardedVoteContentLayoutBinding implements ViewBinding {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final TextView f11784IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final RelativeLayout f11785L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final TextView f11786LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final RelativeLayout f11787ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ImageView f11788;

    @NonNull
    public static ItemErrorRewardedVoteContentLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemErrorRewardedVoteContentLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.item_error_rewarded_vote_content_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.f11787ill;
    }

    public ItemErrorRewardedVoteContentLayoutBinding(RelativeLayout relativeLayout, ImageView imageView, RelativeLayout relativeLayout2, TextView textView, TextView textView2) {
        this.f11787ill = relativeLayout;
        this.f11788 = imageView;
        this.f11785L11 = relativeLayout2;
        this.f11786LlIl = textView;
        this.f11784IIiI = textView2;
    }

    @NonNull
    public static ItemErrorRewardedVoteContentLayoutBinding bind(@NonNull View view) {
        int i = R$id.iv_vote_select;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_vote_select);
        if (imageView != null) {
            RelativeLayout relativeLayout = (RelativeLayout) view;
            i = R$id.tv_paragraph_content;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_paragraph_content);
            if (textView != null) {
                i = R$id.tv_vote_num;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_vote_num);
                if (textView2 != null) {
                    return new ItemErrorRewardedVoteContentLayoutBinding(relativeLayout, imageView, relativeLayout, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
