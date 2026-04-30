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
import androidx.appcompat.widget.AppCompatTextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class DialogRankRewardGoldDemeteLayoutBinding implements ViewBinding {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final TextView f11066IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final ImageView f11067L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final TextView f28468LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final LinearLayout f11068LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final AppCompatTextView f11069iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final RelativeLayout f11070ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final TextView f11071lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ImageView f11072;

    @NonNull
    public static DialogRankRewardGoldDemeteLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DialogRankRewardGoldDemeteLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.dialog_rank_reward_gold_demete_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.f11070ill;
    }

    public DialogRankRewardGoldDemeteLayoutBinding(RelativeLayout relativeLayout, ImageView imageView, ImageView imageView2, LinearLayout linearLayout, TextView textView, TextView textView2, TextView textView3, AppCompatTextView appCompatTextView) {
        this.f11070ill = relativeLayout;
        this.f11072 = imageView;
        this.f11067L11 = imageView2;
        this.f11068LlIl = linearLayout;
        this.f11066IIiI = textView;
        this.f11071lliiI1 = textView2;
        this.f28468LLL = textView3;
        this.f11069iI1iI = appCompatTextView;
    }

    @NonNull
    public static DialogRankRewardGoldDemeteLayoutBinding bind(@NonNull View view) {
        int i = R$id.iv_dlg_close;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_dlg_close);
        if (imageView != null) {
            i = R$id.iv_notification_tip;
            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_notification_tip);
            if (imageView2 != null) {
                i = R$id.ll_do_it;
                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R$id.ll_do_it);
                if (linearLayout != null) {
                    i = R$id.tv_being_banned;
                    TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_being_banned);
                    if (textView != null) {
                        i = R$id.tv_cash_num;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_cash_num);
                        if (textView2 != null) {
                            i = R$id.tv_mute_tip;
                            TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_mute_tip);
                            if (textView3 != null) {
                                i = R$id.tv_open;
                                AppCompatTextView appCompatTextView = (AppCompatTextView) ViewBindings.findChildViewById(view, R$id.tv_open);
                                if (appCompatTextView != null) {
                                    return new DialogRankRewardGoldDemeteLayoutBinding((RelativeLayout) view, imageView, imageView2, linearLayout, textView, textView2, textView3, appCompatTextView);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
