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
import com.novelah.widget.RoundImageView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class ViewItemAuthorBinding implements ViewBinding {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final TextView f12887I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final RelativeLayout f12888IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final TextView f12889ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final RoundImageView f12890L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final RelativeLayout f28844LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final ImageView f12891LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final TextView f12892iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final RelativeLayout f12893ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final RelativeLayout f12894lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ImageView f12895;

    @NonNull
    public static ViewItemAuthorBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewItemAuthorBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.view_item_author, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.f12893ill;
    }

    public ViewItemAuthorBinding(RelativeLayout relativeLayout, ImageView imageView, RoundImageView roundImageView, ImageView imageView2, RelativeLayout relativeLayout2, RelativeLayout relativeLayout3, RelativeLayout relativeLayout4, TextView textView, TextView textView2, TextView textView3) {
        this.f12893ill = relativeLayout;
        this.f12895 = imageView;
        this.f12890L11 = roundImageView;
        this.f12891LlIl = imageView2;
        this.f12888IIiI = relativeLayout2;
        this.f12894lliiI1 = relativeLayout3;
        this.f28844LLL = relativeLayout4;
        this.f12892iI1iI = textView;
        this.f12887I1L11L = textView2;
        this.f12889ILLIi = textView3;
    }

    @NonNull
    public static ViewItemAuthorBinding bind(@NonNull View view) {
        int i = R$id.iv;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R$id.iv);
        if (imageView != null) {
            i = R$id.iv_avatar;
            RoundImageView roundImageView = (RoundImageView) ViewBindings.findChildViewById(view, R$id.iv_avatar);
            if (roundImageView != null) {
                i = R$id.iv_select;
                ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_select);
                if (imageView2 != null) {
                    i = R$id.rl;
                    RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, R$id.rl);
                    if (relativeLayout != null) {
                        i = R$id.rl_follow;
                        RelativeLayout relativeLayout2 = (RelativeLayout) ViewBindings.findChildViewById(view, R$id.rl_follow);
                        if (relativeLayout2 != null) {
                            RelativeLayout relativeLayout3 = (RelativeLayout) view;
                            i = R$id.tv_follow;
                            TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_follow);
                            if (textView != null) {
                                i = R$id.tv_name;
                                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_name);
                                if (textView2 != null) {
                                    i = R$id.tv_summary;
                                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_summary);
                                    if (textView3 != null) {
                                        return new ViewItemAuthorBinding(relativeLayout3, imageView, roundImageView, imageView2, relativeLayout, relativeLayout2, relativeLayout3, textView, textView2, textView3);
                                    }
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
