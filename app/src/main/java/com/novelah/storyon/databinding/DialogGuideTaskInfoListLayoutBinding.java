package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class DialogGuideTaskInfoListLayoutBinding implements ViewBinding {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final View f10885I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final RelativeLayout f10886IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final ImageView f10887L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final TextView f28440LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final RelativeLayout f10888LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final TextView f10889iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final RelativeLayout f10890ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final RecyclerView f10891lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ImageView f10892;

    @NonNull
    public static DialogGuideTaskInfoListLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DialogGuideTaskInfoListLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.dialog_guide_task_info_list_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.f10890ill;
    }

    public DialogGuideTaskInfoListLayoutBinding(RelativeLayout relativeLayout, ImageView imageView, ImageView imageView2, RelativeLayout relativeLayout2, RelativeLayout relativeLayout3, RecyclerView recyclerView, TextView textView, TextView textView2, View view) {
        this.f10890ill = relativeLayout;
        this.f10892 = imageView;
        this.f10887L11 = imageView2;
        this.f10888LlIl = relativeLayout2;
        this.f10886IIiI = relativeLayout3;
        this.f10891lliiI1 = recyclerView;
        this.f28440LLL = textView;
        this.f10889iI1iI = textView2;
        this.f10885I1L11L = view;
    }

    @NonNull
    public static DialogGuideTaskInfoListLayoutBinding bind(@NonNull View view) {
        int i = R$id.iv_close_task_dialog;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_close_task_dialog);
        if (imageView != null) {
            i = R$id.iv_task_gold;
            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_task_gold);
            if (imageView2 != null) {
                i = R$id.ll_task_gold;
                RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, R$id.ll_task_gold);
                if (relativeLayout != null) {
                    i = R$id.ll_task_top;
                    RelativeLayout relativeLayout2 = (RelativeLayout) ViewBindings.findChildViewById(view, R$id.ll_task_top);
                    if (relativeLayout2 != null) {
                        i = R$id.srv_task_list;
                        RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, R$id.srv_task_list);
                        if (recyclerView != null) {
                            i = R$id.tv_task_gold;
                            TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_task_gold);
                            if (textView != null) {
                                i = R$id.tv_task_tip;
                                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_task_tip);
                                if (textView2 != null) {
                                    i = R$id.v_task_center;
                                    View viewFindChildViewById = ViewBindings.findChildViewById(view, R$id.v_task_center);
                                    if (viewFindChildViewById != null) {
                                        return new DialogGuideTaskInfoListLayoutBinding((RelativeLayout) view, imageView, imageView2, relativeLayout, relativeLayout2, recyclerView, textView, textView2, viewFindChildViewById);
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
