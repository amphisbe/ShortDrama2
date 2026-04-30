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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class ItemNativeAdThreeImageBinding implements ViewBinding {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final LinearLayout f12039I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final ImageView f12040IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final LinearLayout f12041ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final ConstraintLayout f12042L11;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public final View f12043LIl;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final ImageView f28677LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final ImageView f12044LlIl;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public final TextView f28678i1;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final LinearLayout f12045iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public final TextView f28679iIilII1;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public final TextView f12046ili11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final LinearLayout f12047ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final ImageView f12048lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final RelativeLayout f12049li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final TextView f12050;

    @NonNull
    public static ItemNativeAdThreeImageBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemNativeAdThreeImageBinding bind(@NonNull View view) {
        int i = 2131361886;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, 2131361886);
        if (textView != null) {
            i = 2131362431;
            ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, 2131362431);
            if (constraintLayout != null) {
                i = 2131362452;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, 2131362452);
                if (imageView != null) {
                    i = 2131362455;
                    ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, 2131362455);
                    if (imageView2 != null) {
                        i = 2131362456;
                        ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view, 2131362456);
                        if (imageView3 != null) {
                            i = 2131362457;
                            ImageView imageView4 = (ImageView) ViewBindings.findChildViewById(view, 2131362457);
                            if (imageView4 != null) {
                                i = 2131362772;
                                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, 2131362772);
                                if (linearLayout != null) {
                                    LinearLayout linearLayout2 = (LinearLayout) view;
                                    i = 2131362814;
                                    LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(view, 2131362814);
                                    if (linearLayout3 != null) {
                                        i = 2131363426;
                                        RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, 2131363426);
                                        if (relativeLayout != null) {
                                            i = 2131364357;
                                            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, 2131364357);
                                            if (textView2 != null) {
                                                i = 2131364363;
                                                TextView textView3 = (TextView) ViewBindings.findChildViewById(view, 2131364363);
                                                if (textView3 != null) {
                                                    i = 2131364439;
                                                    TextView textView4 = (TextView) ViewBindings.findChildViewById(view, 2131364439);
                                                    if (textView4 != null) {
                                                        i = 2131364916;
                                                        View viewFindChildViewById = ViewBindings.findChildViewById(view, 2131364916);
                                                        if (viewFindChildViewById != null) {
                                                            return new ItemNativeAdThreeImageBinding(linearLayout2, textView, constraintLayout, imageView, imageView2, imageView3, imageView4, linearLayout, linearLayout2, linearLayout3, relativeLayout, textView2, textView3, textView4, viewFindChildViewById);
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
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ItemNativeAdThreeImageBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131558744, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f12047ill;
    }

    public ItemNativeAdThreeImageBinding(LinearLayout linearLayout, TextView textView, ConstraintLayout constraintLayout, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, LinearLayout linearLayout2, LinearLayout linearLayout3, LinearLayout linearLayout4, RelativeLayout relativeLayout, TextView textView2, TextView textView3, TextView textView4, View view) {
        this.f12047ill = linearLayout;
        this.f12050 = textView;
        this.f12042L11 = constraintLayout;
        this.f12044LlIl = imageView;
        this.f12040IIiI = imageView2;
        this.f12048lliiI1 = imageView3;
        this.f28677LLL = imageView4;
        this.f12045iI1iI = linearLayout2;
        this.f12039I1L11L = linearLayout3;
        this.f12041ILLIi = linearLayout4;
        this.f12049li11 = relativeLayout;
        this.f28679iIilII1 = textView2;
        this.f28678i1 = textView3;
        this.f12046ili11 = textView4;
        this.f12043LIl = view;
    }
}
