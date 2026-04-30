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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class DialogEditSexLayoutBinding implements ViewBinding {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final TextView f10763IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final TextView f10764L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final TextView f10765LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final LinearLayout f10766ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final TextView f10767;

    @NonNull
    public static DialogEditSexLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DialogEditSexLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.dialog_edit_sex_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f10766ill;
    }

    public DialogEditSexLayoutBinding(LinearLayout linearLayout, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        this.f10766ill = linearLayout;
        this.f10767 = textView;
        this.f10764L11 = textView2;
        this.f10765LlIl = textView3;
        this.f10763IIiI = textView4;
    }

    @NonNull
    public static DialogEditSexLayoutBinding bind(@NonNull View view) {
        int i = R$id.tv_cancel;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_cancel);
        if (textView != null) {
            i = R$id.tv_man;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_man);
            if (textView2 != null) {
                i = R$id.tv_not_show;
                TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_not_show);
                if (textView3 != null) {
                    i = R$id.tv_woman;
                    TextView textView4 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_woman);
                    if (textView4 != null) {
                        return new DialogEditSexLayoutBinding((LinearLayout) view, textView, textView2, textView3, textView4);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
