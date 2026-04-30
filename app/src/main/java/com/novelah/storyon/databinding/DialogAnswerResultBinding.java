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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class DialogAnswerResultBinding implements ViewBinding {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final TextView f10632I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final TextView f10633IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final ImageView f10634L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final TextView f28416LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final RelativeLayout f10635LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final TextView f10636iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final RelativeLayout f10637ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final TextView f10638lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ImageView f10639;

    @NonNull
    public static DialogAnswerResultBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DialogAnswerResultBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.dialog_answer_result, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.f10637ill;
    }

    public DialogAnswerResultBinding(RelativeLayout relativeLayout, ImageView imageView, ImageView imageView2, RelativeLayout relativeLayout2, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5) {
        this.f10637ill = relativeLayout;
        this.f10639 = imageView;
        this.f10634L11 = imageView2;
        this.f10635LlIl = relativeLayout2;
        this.f10633IIiI = textView;
        this.f10638lliiI1 = textView2;
        this.f28416LLL = textView3;
        this.f10636iI1iI = textView4;
        this.f10632I1L11L = textView5;
    }

    @NonNull
    public static DialogAnswerResultBinding bind(@NonNull View view) {
        int i = R$id.iv_close;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_close);
        if (imageView != null) {
            i = R$id.iv_gold;
            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_gold);
            if (imageView2 != null) {
                RelativeLayout relativeLayout = (RelativeLayout) view;
                i = R$id.tv_read;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_read);
                if (textView != null) {
                    i = R$id.tv_reward_gold;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_reward_gold);
                    if (textView2 != null) {
                        i = R$id.tv_reward_gold1;
                        TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_reward_gold1);
                        if (textView3 != null) {
                            i = R$id.tv_tips;
                            TextView textView4 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_tips);
                            if (textView4 != null) {
                                i = R$id.tv_watch_ad;
                                TextView textView5 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_watch_ad);
                                if (textView5 != null) {
                                    return new DialogAnswerResultBinding(relativeLayout, imageView, imageView2, relativeLayout, textView, textView2, textView3, textView4, textView5);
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
