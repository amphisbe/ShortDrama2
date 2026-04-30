package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class DialogImportBooksLocalLayoutBinding implements ViewBinding {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final RelativeLayout f10930IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final RelativeLayout f10931L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final TextView f28451LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final RelativeLayout f10932LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final View f10933iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final RelativeLayout f10934ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final TextView f10935lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ImageView f10936;

    @NonNull
    public static DialogImportBooksLocalLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DialogImportBooksLocalLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.dialog_import_books_local_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.f10934ill;
    }

    public DialogImportBooksLocalLayoutBinding(RelativeLayout relativeLayout, ImageView imageView, RelativeLayout relativeLayout2, RelativeLayout relativeLayout3, RelativeLayout relativeLayout4, TextView textView, TextView textView2, View view) {
        this.f10934ill = relativeLayout;
        this.f10936 = imageView;
        this.f10931L11 = relativeLayout2;
        this.f10932LlIl = relativeLayout3;
        this.f10930IIiI = relativeLayout4;
        this.f10935lliiI1 = textView;
        this.f28451LLL = textView2;
        this.f10933iI1iI = view;
    }

    @NonNull
    public static DialogImportBooksLocalLayoutBinding bind(@NonNull View view) {
        int i = R$id.iv_top_triangle;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_top_triangle);
        if (imageView != null) {
            i = R$id.main_base_layout;
            RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, R$id.main_base_layout);
            if (relativeLayout != null) {
                i = R$id.rl_home;
                RelativeLayout relativeLayout2 = (RelativeLayout) ViewBindings.findChildViewById(view, R$id.rl_home);
                if (relativeLayout2 != null) {
                    i = R$id.rl_readtool;
                    RelativeLayout relativeLayout3 = (RelativeLayout) ViewBindings.findChildViewById(view, R$id.rl_readtool);
                    if (relativeLayout3 != null) {
                        i = R$id.tv_home;
                        TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_home);
                        if (textView != null) {
                            i = R$id.tv_impot;
                            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_impot);
                            if (textView2 != null) {
                                i = R$id.v_line;
                                View viewFindChildViewById = ViewBindings.findChildViewById(view, R$id.v_line);
                                if (viewFindChildViewById != null) {
                                    return new DialogImportBooksLocalLayoutBinding((RelativeLayout) view, imageView, relativeLayout, relativeLayout2, relativeLayout3, textView, textView2, viewFindChildViewById);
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
