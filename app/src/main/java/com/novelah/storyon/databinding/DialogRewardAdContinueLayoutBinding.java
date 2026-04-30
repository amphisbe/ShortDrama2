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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class DialogRewardAdContinueLayoutBinding implements ViewBinding {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final TextView f11136IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final LinearLayout f11137L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final AppCompatTextView f28481LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final TextView f11138LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final RelativeLayout f11139ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final TextView f11140lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ImageView f11141;

    @NonNull
    public static DialogRewardAdContinueLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DialogRewardAdContinueLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.dialog_reward_ad_continue_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.f11139ill;
    }

    public DialogRewardAdContinueLayoutBinding(RelativeLayout relativeLayout, ImageView imageView, LinearLayout linearLayout, TextView textView, TextView textView2, TextView textView3, AppCompatTextView appCompatTextView) {
        this.f11139ill = relativeLayout;
        this.f11141 = imageView;
        this.f11137L11 = linearLayout;
        this.f11138LlIl = textView;
        this.f11136IIiI = textView2;
        this.f11140lliiI1 = textView3;
        this.f28481LLL = appCompatTextView;
    }

    @NonNull
    public static DialogRewardAdContinueLayoutBinding bind(@NonNull View view) {
        int i = R$id.iv_notification_tip;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_notification_tip);
        if (imageView != null) {
            i = R$id.ll_do_it;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R$id.ll_do_it);
            if (linearLayout != null) {
                i = R$id.tv_being_banned;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_being_banned);
                if (textView != null) {
                    i = R$id.tv_exit;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_exit);
                    if (textView2 != null) {
                        i = R$id.tv_mute_tip;
                        TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_mute_tip);
                        if (textView3 != null) {
                            i = R$id.tv_open;
                            AppCompatTextView appCompatTextView = (AppCompatTextView) ViewBindings.findChildViewById(view, R$id.tv_open);
                            if (appCompatTextView != null) {
                                return new DialogRewardAdContinueLayoutBinding((RelativeLayout) view, imageView, linearLayout, textView, textView2, textView3, appCompatTextView);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
