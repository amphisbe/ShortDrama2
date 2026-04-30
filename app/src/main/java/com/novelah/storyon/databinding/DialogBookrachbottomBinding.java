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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class DialogBookrachbottomBinding implements ViewBinding {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final TextView f10667L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final TextView f10668LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final LinearLayout f10669ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final TextView f10670;

    @NonNull
    public static DialogBookrachbottomBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DialogBookrachbottomBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.dialog_bookrachbottom, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f10669ill;
    }

    public DialogBookrachbottomBinding(LinearLayout linearLayout, TextView textView, TextView textView2, TextView textView3) {
        this.f10669ill = linearLayout;
        this.f10670 = textView;
        this.f10667L11 = textView2;
        this.f10668LlIl = textView3;
    }

    @NonNull
    public static DialogBookrachbottomBinding bind(@NonNull View view) {
        int i = R$id.tv_cancel;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_cancel);
        if (textView != null) {
            i = R$id.tv_del;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_del);
            if (textView2 != null) {
                i = R$id.tv_detail;
                TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_detail);
                if (textView3 != null) {
                    return new DialogBookrachbottomBinding((LinearLayout) view, textView, textView2, textView3);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
