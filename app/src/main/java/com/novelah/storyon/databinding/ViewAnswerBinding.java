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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class ViewAnswerBinding implements ViewBinding {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final View f12732I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final RelativeLayout f12733IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final LinearLayout f12734L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final TextView f28807LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final RecyclerView f12735LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final TextView f12736iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final RelativeLayout f12737ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final RelativeLayout f12738lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ImageView f12739;

    @NonNull
    public static ViewAnswerBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewAnswerBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.view_answer, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.f12737ill;
    }

    public ViewAnswerBinding(RelativeLayout relativeLayout, ImageView imageView, LinearLayout linearLayout, RecyclerView recyclerView, RelativeLayout relativeLayout2, RelativeLayout relativeLayout3, TextView textView, TextView textView2, View view) {
        this.f12737ill = relativeLayout;
        this.f12739 = imageView;
        this.f12734L11 = linearLayout;
        this.f12735LlIl = recyclerView;
        this.f12733IIiI = relativeLayout2;
        this.f12738lliiI1 = relativeLayout3;
        this.f28807LLL = textView;
        this.f12736iI1iI = textView2;
        this.f12732I1L11L = view;
    }

    @NonNull
    public static ViewAnswerBinding bind(@NonNull View view) {
        int i = R$id.iv_gold;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_gold);
        if (imageView != null) {
            i = R$id.f28221ll;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R$id.f28221ll);
            if (linearLayout != null) {
                i = R$id.recycler_view;
                RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, R$id.recycler_view);
                if (recyclerView != null) {
                    RelativeLayout relativeLayout = (RelativeLayout) view;
                    i = R$id.rl_top;
                    RelativeLayout relativeLayout2 = (RelativeLayout) ViewBindings.findChildViewById(view, R$id.rl_top);
                    if (relativeLayout2 != null) {
                        i = R$id.tv_title;
                        TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_title);
                        if (textView != null) {
                            i = R$id.tv_top;
                            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_top);
                            if (textView2 != null) {
                                i = R$id.view;
                                View viewFindChildViewById = ViewBindings.findChildViewById(view, R$id.view);
                                if (viewFindChildViewById != null) {
                                    return new ViewAnswerBinding(relativeLayout, imageView, linearLayout, recyclerView, relativeLayout, relativeLayout2, textView, textView2, viewFindChildViewById);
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
