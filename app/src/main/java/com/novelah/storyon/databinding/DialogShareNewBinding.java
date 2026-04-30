package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class DialogShareNewBinding implements ViewBinding {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final TextView f11182I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final LinearLayout f11183IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final TextView f11184ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final ImageView f11185L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final RelativeLayout f28487LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final LinearLayout f11186LlIl;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public final View f28488i1;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final TextView f11187iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public final TextView f28489iIilII1;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public final View f11188ili11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final RelativeLayout f11189ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final RecyclerView f11190lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final TextView f11191li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final CheckBox f11192;

    @NonNull
    public static DialogShareNewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DialogShareNewBinding bind(@NonNull View view) {
        int i = R$id.iv_checkbox;
        CheckBox checkBox = (CheckBox) ViewBindings.findChildViewById(view, R$id.iv_checkbox);
        if (checkBox != null) {
            i = R$id.iv_close_dialog;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_close_dialog);
            if (imageView != null) {
                i = R$id.ll_checkbox;
                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R$id.ll_checkbox);
                if (linearLayout != null) {
                    i = R$id.ll_content;
                    LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, R$id.ll_content);
                    if (linearLayout2 != null) {
                        i = R$id.recycler_view;
                        RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, R$id.recycler_view);
                        if (recyclerView != null) {
                            RelativeLayout relativeLayout = (RelativeLayout) view;
                            i = R$id.tv_checkbox;
                            TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_checkbox);
                            if (textView != null) {
                                i = R$id.tv_share_content;
                                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_share_content);
                                if (textView2 != null) {
                                    i = R$id.tv_share_explain;
                                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_share_explain);
                                    if (textView3 != null) {
                                        i = R$id.tv_share_type;
                                        TextView textView4 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_share_type);
                                        if (textView4 != null) {
                                            i = R$id.tv_title;
                                            TextView textView5 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_title);
                                            if (textView5 != null) {
                                                i = R$id.v;
                                                View viewFindChildViewById = ViewBindings.findChildViewById(view, R$id.v);
                                                if (viewFindChildViewById != null) {
                                                    i = R$id.v1;
                                                    View viewFindChildViewById2 = ViewBindings.findChildViewById(view, R$id.v1);
                                                    if (viewFindChildViewById2 != null) {
                                                        return new DialogShareNewBinding(relativeLayout, checkBox, imageView, linearLayout, linearLayout2, recyclerView, relativeLayout, textView, textView2, textView3, textView4, textView5, viewFindChildViewById, viewFindChildViewById2);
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
    public static DialogShareNewBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.dialog_share_new, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.f11189ill;
    }

    public DialogShareNewBinding(RelativeLayout relativeLayout, CheckBox checkBox, ImageView imageView, LinearLayout linearLayout, LinearLayout linearLayout2, RecyclerView recyclerView, RelativeLayout relativeLayout2, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, View view, View view2) {
        this.f11189ill = relativeLayout;
        this.f11192 = checkBox;
        this.f11185L11 = imageView;
        this.f11186LlIl = linearLayout;
        this.f11183IIiI = linearLayout2;
        this.f11190lliiI1 = recyclerView;
        this.f28487LLL = relativeLayout2;
        this.f11187iI1iI = textView;
        this.f11182I1L11L = textView2;
        this.f11184ILLIi = textView3;
        this.f11191li11 = textView4;
        this.f28489iIilII1 = textView5;
        this.f28488i1 = view;
        this.f11188ili11 = view2;
    }
}
