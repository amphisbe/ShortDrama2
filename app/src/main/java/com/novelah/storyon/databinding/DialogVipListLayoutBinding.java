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
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.widget.MaxHeightRelativeLayout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class DialogVipListLayoutBinding implements ViewBinding {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final TextView f11238I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final RelativeLayout f11239IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final TextView f11240ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final MaxHeightRelativeLayout f11241L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final TextView f28493LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final RecyclerView f11242LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final TextView f11243iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final LinearLayout f11244ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final TextView f11245lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ImageView f11246;

    @NonNull
    public static DialogVipListLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DialogVipListLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.dialog_vip_list_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f11244ill;
    }

    public DialogVipListLayoutBinding(LinearLayout linearLayout, ImageView imageView, MaxHeightRelativeLayout maxHeightRelativeLayout, RecyclerView recyclerView, RelativeLayout relativeLayout, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5) {
        this.f11244ill = linearLayout;
        this.f11246 = imageView;
        this.f11241L11 = maxHeightRelativeLayout;
        this.f11242LlIl = recyclerView;
        this.f11239IIiI = relativeLayout;
        this.f11245lliiI1 = textView;
        this.f28493LLL = textView2;
        this.f11243iI1iI = textView3;
        this.f11238I1L11L = textView4;
        this.f11240ILLIi = textView5;
    }

    @NonNull
    public static DialogVipListLayoutBinding bind(@NonNull View view) {
        int i = R$id.iv_close_dialog;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_close_dialog);
        if (imageView != null) {
            i = R$id.maxRl;
            MaxHeightRelativeLayout maxHeightRelativeLayout = (MaxHeightRelativeLayout) ViewBindings.findChildViewById(view, R$id.maxRl);
            if (maxHeightRelativeLayout != null) {
                i = R$id.recyclerView;
                RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, R$id.recyclerView);
                if (recyclerView != null) {
                    i = R$id.rl_all;
                    RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, R$id.rl_all);
                    if (relativeLayout != null) {
                        i = R$id.tv_all;
                        TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_all);
                        if (textView != null) {
                            i = R$id.tv_automatically;
                            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_automatically);
                            if (textView2 != null) {
                                i = R$id.tv_can_cancle;
                                TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_can_cancle);
                                if (textView3 != null) {
                                    i = R$id.tv_continue;
                                    TextView textView4 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_continue);
                                    if (textView4 != null) {
                                        i = R$id.tv_vip_title;
                                        TextView textView5 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_vip_title);
                                        if (textView5 != null) {
                                            return new DialogVipListLayoutBinding((LinearLayout) view, imageView, maxHeightRelativeLayout, recyclerView, relativeLayout, textView, textView2, textView3, textView4, textView5);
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
