package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.widget.ExposureLayout;
import com.novelah.widget.RoundImageView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class ItemGridManagementNewBinding implements ViewBinding {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final TextView f11843IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final RoundImageView f11844L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final TextView f28613LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final LinearLayout f11845LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final ExposureLayout f11846ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final TextView f11847lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ExposureLayout f11848;

    @NonNull
    public static ItemGridManagementNewBinding bind(@NonNull View view) {
        ExposureLayout exposureLayout = (ExposureLayout) view;
        int i = R$id.iv_pic;
        RoundImageView roundImageView = (RoundImageView) ViewBindings.findChildViewById(view, R$id.iv_pic);
        if (roundImageView != null) {
            i = R$id.ll_root;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R$id.ll_root);
            if (linearLayout != null) {
                i = R$id.tv_bookid;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_bookid);
                if (textView != null) {
                    i = R$id.tv_bookname;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_bookname);
                    if (textView2 != null) {
                        i = R$id.tv_hot;
                        TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_hot);
                        if (textView3 != null) {
                            return new ItemGridManagementNewBinding(exposureLayout, exposureLayout, roundImageView, linearLayout, textView, textView2, textView3);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ItemGridManagementNewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemGridManagementNewBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.item_grid_management_new, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public ExposureLayout getRoot() {
        return this.f11846ill;
    }

    public ItemGridManagementNewBinding(ExposureLayout exposureLayout, ExposureLayout exposureLayout2, RoundImageView roundImageView, LinearLayout linearLayout, TextView textView, TextView textView2, TextView textView3) {
        this.f11846ill = exposureLayout;
        this.f11848 = exposureLayout2;
        this.f11844L11 = roundImageView;
        this.f11845LlIl = linearLayout;
        this.f11843IIiI = textView;
        this.f11847lliiI1 = textView2;
        this.f28613LLL = textView3;
    }
}
