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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class DialogAddToCollectBinding implements ViewBinding {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final TextView f10628L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final TextView f10629LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final LinearLayout f10630ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final TextView f10631;

    @NonNull
    public static DialogAddToCollectBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DialogAddToCollectBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.dialog_add_to_collect, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f10630ill;
    }

    public DialogAddToCollectBinding(LinearLayout linearLayout, TextView textView, TextView textView2, TextView textView3) {
        this.f10630ill = linearLayout;
        this.f10631 = textView;
        this.f10628L11 = textView2;
        this.f10629LlIl = textView3;
    }

    @NonNull
    public static DialogAddToCollectBinding bind(@NonNull View view) {
        int i = R$id.cancel_tv;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.cancel_tv);
        if (textView != null) {
            i = R$id.dialog_title_tv;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.dialog_title_tv);
            if (textView2 != null) {
                i = R$id.ok_tv;
                TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R$id.ok_tv);
                if (textView3 != null) {
                    return new DialogAddToCollectBinding((LinearLayout) view, textView, textView2, textView3);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
