package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public final class DialogPaidPointsLayoutBinding implements ViewBinding {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final TextView f11014IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final LinearLayout f11015L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final TextView f28463LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final TextView f11016LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final LinearLayout f11017ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final TextView f11018lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ImageView f11019;

    public static DialogPaidPointsLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DialogPaidPointsLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.dialog_paid_points_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f11017ill;
    }

    public DialogPaidPointsLayoutBinding(LinearLayout linearLayout, ImageView imageView, LinearLayout linearLayout2, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        this.f11017ill = linearLayout;
        this.f11019 = imageView;
        this.f11015L11 = linearLayout2;
        this.f11016LlIl = textView;
        this.f11014IIiI = textView2;
        this.f11018lliiI1 = textView3;
        this.f28463LLL = textView4;
    }

    public static DialogPaidPointsLayoutBinding bind(View view) {
        int i = R$id.iv_close_dialog;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_close_dialog);
        if (imageView != null) {
            i = R$id.ll_bg_paid_points;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R$id.ll_bg_paid_points);
            if (linearLayout != null) {
                i = R$id.tv_complet_task_earn_point;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_complet_task_earn_point);
                if (textView != null) {
                    i = R$id.tv_my_point;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_my_point);
                    if (textView2 != null) {
                        i = R$id.tv_need_point;
                        TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_need_point);
                        if (textView3 != null) {
                            i = R$id.tv_paid_points_tip;
                            TextView textView4 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_paid_points_tip);
                            if (textView4 != null) {
                                return new DialogPaidPointsLayoutBinding((LinearLayout) view, imageView, linearLayout, textView, textView2, textView3, textView4);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
