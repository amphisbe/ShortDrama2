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
import com.novelah.widget.RoundImageView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class ItemTaskcenterShiwanItemLayoutBinding implements ViewBinding {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final TextView f12343IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final RelativeLayout f12344L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final AppCompatTextView f12345LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final RelativeLayout f12346ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final RoundImageView f12347;

    @NonNull
    public static ItemTaskcenterShiwanItemLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemTaskcenterShiwanItemLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.item_taskcenter_shiwan_item_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.f12346ill;
    }

    public ItemTaskcenterShiwanItemLayoutBinding(RelativeLayout relativeLayout, RoundImageView roundImageView, RelativeLayout relativeLayout2, AppCompatTextView appCompatTextView, TextView textView) {
        this.f12346ill = relativeLayout;
        this.f12347 = roundImageView;
        this.f12344L11 = relativeLayout2;
        this.f12345LlIl = appCompatTextView;
        this.f12343IIiI = textView;
    }

    @NonNull
    public static ItemTaskcenterShiwanItemLayoutBinding bind(@NonNull View view) {
        int i = R$id.riv_task_photo;
        RoundImageView roundImageView = (RoundImageView) ViewBindings.findChildViewById(view, R$id.riv_task_photo);
        if (roundImageView != null) {
            RelativeLayout relativeLayout = (RelativeLayout) view;
            i = R$id.tv_task_item_tag;
            AppCompatTextView appCompatTextView = (AppCompatTextView) ViewBindings.findChildViewById(view, R$id.tv_task_item_tag);
            if (appCompatTextView != null) {
                i = R$id.tv_task_name;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_task_name);
                if (textView != null) {
                    return new ItemTaskcenterShiwanItemLayoutBinding(relativeLayout, roundImageView, relativeLayout, appCompatTextView, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
