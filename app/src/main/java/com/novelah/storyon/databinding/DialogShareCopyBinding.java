package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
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
public final class DialogShareCopyBinding implements ViewBinding {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final TextView f11175IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final LinearLayout f11176L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final TextView f28486LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final RelativeLayout f11177LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final TextView f11178iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final RelativeLayout f11179ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final TextView f11180lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final CheckBox f11181;

    @NonNull
    public static DialogShareCopyBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DialogShareCopyBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.dialog_share_copy, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.f11179ill;
    }

    public DialogShareCopyBinding(RelativeLayout relativeLayout, CheckBox checkBox, LinearLayout linearLayout, RelativeLayout relativeLayout2, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        this.f11179ill = relativeLayout;
        this.f11181 = checkBox;
        this.f11176L11 = linearLayout;
        this.f11177LlIl = relativeLayout2;
        this.f11175IIiI = textView;
        this.f11180lliiI1 = textView2;
        this.f28486LLL = textView3;
        this.f11178iI1iI = textView4;
    }

    @NonNull
    public static DialogShareCopyBinding bind(@NonNull View view) {
        int i = R$id.iv_checkbox;
        CheckBox checkBox = (CheckBox) ViewBindings.findChildViewById(view, R$id.iv_checkbox);
        if (checkBox != null) {
            i = R$id.ll_checkbox;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R$id.ll_checkbox);
            if (linearLayout != null) {
                RelativeLayout relativeLayout = (RelativeLayout) view;
                i = R$id.tv_checkbox;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_checkbox);
                if (textView != null) {
                    i = R$id.tv_ok;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_ok);
                    if (textView2 != null) {
                        i = R$id.tv_title;
                        TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_title);
                        if (textView3 != null) {
                            i = R$id.tv_type;
                            TextView textView4 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_type);
                            if (textView4 != null) {
                                return new DialogShareCopyBinding(relativeLayout, checkBox, linearLayout, relativeLayout, textView, textView2, textView3, textView4);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
