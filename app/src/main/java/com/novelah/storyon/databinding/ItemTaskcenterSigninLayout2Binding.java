package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class ItemTaskcenterSigninLayout2Binding implements ViewBinding {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final TextView f12378I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final RecyclerView f12379IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final View f12380ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final RelativeLayout f12381L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final TextView f28749LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final RelativeLayout f12382LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final TextView f12383iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final RelativeLayout f12384ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final AppCompatTextView f12385lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ImageView f12386;

    @NonNull
    public static ItemTaskcenterSigninLayout2Binding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemTaskcenterSigninLayout2Binding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.item_taskcenter_signin_layout2, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.f12384ill;
    }

    public ItemTaskcenterSigninLayout2Binding(RelativeLayout relativeLayout, ImageView imageView, RelativeLayout relativeLayout2, RelativeLayout relativeLayout3, RecyclerView recyclerView, AppCompatTextView appCompatTextView, TextView textView, TextView textView2, TextView textView3, View view) {
        this.f12384ill = relativeLayout;
        this.f12386 = imageView;
        this.f12381L11 = relativeLayout2;
        this.f12382LlIl = relativeLayout3;
        this.f12379IIiI = recyclerView;
        this.f12385lliiI1 = appCompatTextView;
        this.f28749LLL = textView;
        this.f12383iI1iI = textView2;
        this.f12378I1L11L = textView3;
        this.f12380ILLIi = view;
    }

    @NonNull
    public static ItemTaskcenterSigninLayout2Binding bind(@NonNull View view) {
        int i = R$id.iv_ad;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_ad);
        if (imageView != null) {
            i = R$id.ll_my_gold;
            RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, R$id.ll_my_gold);
            if (relativeLayout != null) {
                i = R$id.rl_btn;
                RelativeLayout relativeLayout2 = (RelativeLayout) ViewBindings.findChildViewById(view, R$id.rl_btn);
                if (relativeLayout2 != null) {
                    i = R$id.rv_check_list;
                    RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, R$id.rv_check_list);
                    if (recyclerView != null) {
                        i = R$id.tv_check;
                        AppCompatTextView appCompatTextView = (AppCompatTextView) ViewBindings.findChildViewById(view, R$id.tv_check);
                        if (appCompatTextView != null) {
                            i = R$id.tv_check_day;
                            TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_check_day);
                            if (textView != null) {
                                i = R$id.tv_check_gold;
                                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_check_gold);
                                if (textView2 != null) {
                                    i = R$id.tv_my_gold;
                                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_my_gold);
                                    if (textView3 != null) {
                                        i = R$id.view_red_dot;
                                        View viewFindChildViewById = ViewBindings.findChildViewById(view, R$id.view_red_dot);
                                        if (viewFindChildViewById != null) {
                                            return new ItemTaskcenterSigninLayout2Binding((RelativeLayout) view, imageView, relativeLayout, relativeLayout2, recyclerView, appCompatTextView, textView, textView2, textView3, viewFindChildViewById);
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
