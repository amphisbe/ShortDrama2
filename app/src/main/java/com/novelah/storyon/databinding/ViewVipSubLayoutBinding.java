package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class ViewVipSubLayoutBinding implements ViewBinding {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final TextView f13069IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final RelativeLayout f13070L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final TextView f13071LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final RelativeLayout f13072ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final TextView f13073lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final LinearLayout f13074;

    @NonNull
    public static ViewVipSubLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewVipSubLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.view_vip_sub_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.f13072ill;
    }

    public ViewVipSubLayoutBinding(RelativeLayout relativeLayout, LinearLayout linearLayout, RelativeLayout relativeLayout2, TextView textView, TextView textView2, TextView textView3) {
        this.f13072ill = relativeLayout;
        this.f13074 = linearLayout;
        this.f13070L11 = relativeLayout2;
        this.f13071LlIl = textView;
        this.f13069IIiI = textView2;
        this.f13073lliiI1 = textView3;
    }

    @NonNull
    public static ViewVipSubLayoutBinding bind(@NonNull View view) {
        int i = R$id.ll_ad_free;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R$id.ll_ad_free);
        if (linearLayout != null) {
            i = R$id.rl_subscri;
            RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, R$id.rl_subscri);
            if (relativeLayout != null) {
                i = R$id.tv_free;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_free);
                if (textView != null) {
                    i = R$id.tv_next;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_next);
                    if (textView2 != null) {
                        i = R$id.tv_vip_info;
                        TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_vip_info);
                        if (textView3 != null) {
                            return new ViewVipSubLayoutBinding((RelativeLayout) view, linearLayout, relativeLayout, textView, textView2, textView3);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
