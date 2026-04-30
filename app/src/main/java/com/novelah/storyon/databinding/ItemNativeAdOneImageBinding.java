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
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class ItemNativeAdOneImageBinding implements ViewBinding {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final RelativeLayout f12020I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final ImageView f12021IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final TextView f12022ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final ConstraintLayout f12023L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final LinearLayout f28673LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final ImageView f12024LlIl;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public final View f28674i1;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final RelativeLayout f12025iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public final TextView f28675iIilII1;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final LinearLayout f12026ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final LinearLayout f12027lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final TextView f12028li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final TextView f12029;

    @NonNull
    public static ItemNativeAdOneImageBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemNativeAdOneImageBinding bind(@NonNull View view) {
        int i = 2131361885;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, 2131361885);
        if (textView != null) {
            i = 2131362432;
            ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, 2131362432);
            if (constraintLayout != null) {
                i = 2131362451;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, 2131362451);
                if (imageView != null) {
                    i = 2131362454;
                    ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, 2131362454);
                    if (imageView2 != null) {
                        i = 2131362707;
                        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, 2131362707);
                        if (linearLayout != null) {
                            LinearLayout linearLayout2 = (LinearLayout) view;
                            i = 2131363423;
                            RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, 2131363423);
                            if (relativeLayout != null) {
                                i = 2131363424;
                                RelativeLayout relativeLayout2 = (RelativeLayout) ViewBindings.findChildViewById(view, 2131363424);
                                if (relativeLayout2 != null) {
                                    i = 2131364356;
                                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, 2131364356);
                                    if (textView2 != null) {
                                        i = 2131364362;
                                        TextView textView3 = (TextView) ViewBindings.findChildViewById(view, 2131364362);
                                        if (textView3 != null) {
                                            i = 2131364437;
                                            TextView textView4 = (TextView) ViewBindings.findChildViewById(view, 2131364437);
                                            if (textView4 != null) {
                                                i = 2131364918;
                                                View viewFindChildViewById = ViewBindings.findChildViewById(view, 2131364918);
                                                if (viewFindChildViewById != null) {
                                                    return new ItemNativeAdOneImageBinding(linearLayout2, textView, constraintLayout, imageView, imageView2, linearLayout, linearLayout2, relativeLayout, relativeLayout2, textView2, textView3, textView4, viewFindChildViewById);
                                                }
                                            }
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

    @NonNull
    public static ItemNativeAdOneImageBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131558741, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f12026ill;
    }

    public ItemNativeAdOneImageBinding(LinearLayout linearLayout, TextView textView, ConstraintLayout constraintLayout, ImageView imageView, ImageView imageView2, LinearLayout linearLayout2, LinearLayout linearLayout3, RelativeLayout relativeLayout, RelativeLayout relativeLayout2, TextView textView2, TextView textView3, TextView textView4, View view) {
        this.f12026ill = linearLayout;
        this.f12029 = textView;
        this.f12023L11 = constraintLayout;
        this.f12024LlIl = imageView;
        this.f12021IIiI = imageView2;
        this.f12027lliiI1 = linearLayout2;
        this.f28673LLL = linearLayout3;
        this.f12025iI1iI = relativeLayout;
        this.f12020I1L11L = relativeLayout2;
        this.f12022ILLIi = textView2;
        this.f12028li11 = textView3;
        this.f28675iIilII1 = textView4;
        this.f28674i1 = view;
    }
}
