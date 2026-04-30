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
import com.novelah.page.read.BookView;
import com.novelah.page.read.view.BalanceAdequateView;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.widget.RewardAdFreeView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class ViewBookBinding implements ViewBinding {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final RewardAdFreeView f12752IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final BookView f12753L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final RelativeLayout f28808LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final ImageView f12754LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final TextView f12755iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final RelativeLayout f12756ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final RelativeLayout f12757lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final BalanceAdequateView f12758;

    @NonNull
    public static ViewBookBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewBookBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.view_book, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.f12756ill;
    }

    public ViewBookBinding(RelativeLayout relativeLayout, BalanceAdequateView balanceAdequateView, BookView bookView, ImageView imageView, RewardAdFreeView rewardAdFreeView, RelativeLayout relativeLayout2, RelativeLayout relativeLayout3, TextView textView) {
        this.f12756ill = relativeLayout;
        this.f12758 = balanceAdequateView;
        this.f12753L11 = bookView;
        this.f12754LlIl = imageView;
        this.f12752IIiI = rewardAdFreeView;
        this.f12757lliiI1 = relativeLayout2;
        this.f28808LLL = relativeLayout3;
        this.f12755iI1iI = textView;
    }

    @NonNull
    public static ViewBookBinding bind(@NonNull View view) {
        int i = R$id.balanceAdequateView;
        BalanceAdequateView balanceAdequateView = (BalanceAdequateView) ViewBindings.findChildViewById(view, R$id.balanceAdequateView);
        if (balanceAdequateView != null) {
            i = R$id.bookView;
            BookView bookView = (BookView) ViewBindings.findChildViewById(view, R$id.bookView);
            if (bookView != null) {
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
                                return new ViewBookBinding(relativeLayout, balanceAdequateView, bookView, imageView, rewardAdFreeView, relativeLayout, relativeLayout2, textView);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
