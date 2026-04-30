package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.widget.CircleImageView;
import com.novelah.widget.ExposureLayout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class ItemOffertaskMainLayoutBinding implements ViewBinding {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final TextView f12106IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final CircleImageView f12107L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final RelativeLayout f12108LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final ExposureLayout f12109ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final AppCompatTextView f12110lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ExposureLayout f12111;

    @NonNull
    public static ItemOffertaskMainLayoutBinding bind(@NonNull View view) {
        ExposureLayout exposureLayout = (ExposureLayout) view;
        int i = R$id.iv_task_icon;
        CircleImageView circleImageView = (CircleImageView) ViewBindings.findChildViewById(view, R$id.iv_task_icon);
        if (circleImageView != null) {
            i = R$id.rl_root;
            RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, R$id.rl_root);
            if (relativeLayout != null) {
                i = R$id.tv_task_name;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_task_name);
                if (textView != null) {
                    i = R$id.tv_task_tag;
                    AppCompatTextView appCompatTextView = (AppCompatTextView) ViewBindings.findChildViewById(view, R$id.tv_task_tag);
                    if (appCompatTextView != null) {
                        return new ItemOffertaskMainLayoutBinding(exposureLayout, exposureLayout, circleImageView, relativeLayout, textView, appCompatTextView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ItemOffertaskMainLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemOffertaskMainLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.item_offertask_main_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public ExposureLayout getRoot() {
        return this.f12109ill;
    }

    public ItemOffertaskMainLayoutBinding(ExposureLayout exposureLayout, ExposureLayout exposureLayout2, CircleImageView circleImageView, RelativeLayout relativeLayout, TextView textView, AppCompatTextView appCompatTextView) {
        this.f12109ill = exposureLayout;
        this.f12111 = exposureLayout2;
        this.f12107L11 = circleImageView;
        this.f12108LlIl = relativeLayout;
        this.f12106IIiI = textView;
        this.f12110lliiI1 = appCompatTextView;
    }
}
