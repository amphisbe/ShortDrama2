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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class ViewItemFollowBinding implements ViewBinding {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final TextView f12937I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final RelativeLayout f12938IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final TextView f12939ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final RoundImageView f12940L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final RelativeLayout f28850LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final ImageView f12941LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final TextView f12942iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final RelativeLayout f12943ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final RelativeLayout f12944lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final TextView f12945li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ImageView f12946;

    @NonNull
    public static ViewItemFollowBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewItemFollowBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.view_item_follow, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.f12943ill;
    }

    public ViewItemFollowBinding(RelativeLayout relativeLayout, ImageView imageView, RoundImageView roundImageView, ImageView imageView2, RelativeLayout relativeLayout2, RelativeLayout relativeLayout3, RelativeLayout relativeLayout4, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        this.f12943ill = relativeLayout;
        this.f12946 = imageView;
        this.f12940L11 = roundImageView;
        this.f12941LlIl = imageView2;
        this.f12938IIiI = relativeLayout2;
        this.f12944lliiI1 = relativeLayout3;
        this.f28850LLL = relativeLayout4;
        this.f12942iI1iI = textView;
        this.f12937I1L11L = textView2;
        this.f12939ILLIi = textView3;
        this.f12945li11 = textView4;
    }

    @NonNull
    public static ViewItemFollowBinding bind(@NonNull View view) {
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
                                i = R$id.tv_funs;
                                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_funs);
                                if (textView2 != null) {
                                    i = R$id.tv_name;
                                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_name);
                                    if (textView3 != null) {
                                        i = R$id.tv_summary;
                                        TextView textView4 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_summary);
                                        if (textView4 != null) {
                                            return new ViewItemFollowBinding(relativeLayout3, imageView, roundImageView, imageView2, relativeLayout, relativeLayout2, relativeLayout3, textView, textView2, textView3, textView4);
                                        }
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
