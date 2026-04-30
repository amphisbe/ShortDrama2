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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class DialogRankRewardGoldNoDemeteLayoutBinding implements ViewBinding {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final TextView f11073IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final ImageView f11074L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final TextView f28469LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final LinearLayout f11075LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final AppCompatTextView f11076iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final RelativeLayout f11077ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final TextView f11078lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ImageView f11079;

    @NonNull
    public static DialogRankRewardGoldNoDemeteLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DialogRankRewardGoldNoDemeteLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.dialog_rank_reward_gold_no_demete_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.f11077ill;
    }

    public DialogRankRewardGoldNoDemeteLayoutBinding(RelativeLayout relativeLayout, ImageView imageView, ImageView imageView2, LinearLayout linearLayout, TextView textView, TextView textView2, TextView textView3, AppCompatTextView appCompatTextView) {
        this.f11077ill = relativeLayout;
        this.f11079 = imageView;
        this.f11074L11 = imageView2;
        this.f11075LlIl = linearLayout;
        this.f11073IIiI = textView;
        this.f11078lliiI1 = textView2;
        this.f28469LLL = textView3;
        this.f11076iI1iI = appCompatTextView;
    }

    @NonNull
    public static DialogRankRewardGoldNoDemeteLayoutBinding bind(@NonNull View view) {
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
                                    return new DialogRankRewardGoldNoDemeteLayoutBinding((RelativeLayout) view, imageView, imageView2, linearLayout, textView, textView2, textView3, appCompatTextView);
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
