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
public final class DialogUpdateCommentConfirmBinding implements ViewBinding {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final TextView f11232L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final TextView f11233LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final LinearLayout f11234ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final TextView f11235;

    @NonNull
    public static DialogUpdateCommentConfirmBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DialogUpdateCommentConfirmBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.dialog_update_comment_confirm, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f11234ill;
    }

    public DialogUpdateCommentConfirmBinding(LinearLayout linearLayout, TextView textView, TextView textView2, TextView textView3) {
        this.f11234ill = linearLayout;
        this.f11235 = textView;
        this.f11232L11 = textView2;
        this.f11233LlIl = textView3;
    }

    @NonNull
    public static DialogUpdateCommentConfirmBinding bind(@NonNull View view) {
        int i = R$id.cancel_tv;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.cancel_tv);
        if (textView != null) {
            i = R$id.dialog_title_tv;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.dialog_title_tv);
            if (textView2 != null) {
                i = R$id.ok_tv;
                TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R$id.ok_tv);
                if (textView3 != null) {
                    return new DialogUpdateCommentConfirmBinding((LinearLayout) view, textView, textView2, textView3);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
