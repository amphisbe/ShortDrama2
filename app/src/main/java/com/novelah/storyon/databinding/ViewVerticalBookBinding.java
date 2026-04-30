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
import com.novelah.page.read.view.BalanceAdequateView;
import com.novelah.page.read.view.VerticalBookView;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.widget.RewardAdFreeView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class ViewVerticalBookBinding implements ViewBinding {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final RewardAdFreeView f13057IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final VerticalBookView f13058L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final RelativeLayout f28854LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final ImageView f13059LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final TextView f13060iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final RelativeLayout f13061ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final RelativeLayout f13062lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final BalanceAdequateView f13063;

    @NonNull
    public static ViewVerticalBookBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewVerticalBookBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.view_vertical_book, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.f13061ill;
    }

    public ViewVerticalBookBinding(RelativeLayout relativeLayout, BalanceAdequateView balanceAdequateView, VerticalBookView verticalBookView, ImageView imageView, RewardAdFreeView rewardAdFreeView, RelativeLayout relativeLayout2, RelativeLayout relativeLayout3, TextView textView) {
        this.f13061ill = relativeLayout;
        this.f13063 = balanceAdequateView;
        this.f13058L11 = verticalBookView;
        this.f13059LlIl = imageView;
        this.f13057IIiI = rewardAdFreeView;
        this.f13062lliiI1 = relativeLayout2;
        this.f28854LLL = relativeLayout3;
        this.f13060iI1iI = textView;
    }

    @NonNull
    public static ViewVerticalBookBinding bind(@NonNull View view) {
        int i = R$id.balanceAdequateView;
        BalanceAdequateView balanceAdequateView = (BalanceAdequateView) ViewBindings.findChildViewById(view, R$id.balanceAdequateView);
        if (balanceAdequateView != null) {
            i = R$id.bookView;
            VerticalBookView verticalBookView = (VerticalBookView) ViewBindings.findChildViewById(view, R$id.bookView);
            if (verticalBookView != null) {
                i = R$id.iv_reward;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_reward);
                if (imageView != null) {
                    i = R$id.rewardAdFreeView;
                    RewardAdFreeView rewardAdFreeView = (RewardAdFreeView) ViewBindings.findChildViewById(view, R$id.rewardAdFreeView);
                    if (rewardAdFreeView != null) {
                        RelativeLayout relativeLayout = (RelativeLayout) view;
                        i = R$id.rl_reward;
                        RelativeLayout relativeLayout2 = (RelativeLayout) ViewBindings.findChildViewById(view, R$id.rl_reward);
                        if (relativeLayout2 != null) {
                            i = R$id.tv_reward;
                            TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_reward);
                            if (textView != null) {
                                return new ViewVerticalBookBinding(relativeLayout, balanceAdequateView, verticalBookView, imageView, rewardAdFreeView, relativeLayout, relativeLayout2, textView);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
