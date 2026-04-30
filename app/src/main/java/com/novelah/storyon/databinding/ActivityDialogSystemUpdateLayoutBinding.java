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
public final class ActivityDialogSystemUpdateLayoutBinding implements ViewBinding {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final TextView f10229IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final TextView f10230L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final TextView f10231LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final LinearLayout f10232ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final LinearLayout f10233;

    @NonNull
    public static ActivityDialogSystemUpdateLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ActivityDialogSystemUpdateLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.activity_dialog_system_update_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f10232ill;
    }

    public ActivityDialogSystemUpdateLayoutBinding(LinearLayout linearLayout, LinearLayout linearLayout2, TextView textView, TextView textView2, TextView textView3) {
        this.f10232ill = linearLayout;
        this.f10233 = linearLayout2;
        this.f10230L11 = textView;
        this.f10231LlIl = textView2;
        this.f10229IIiI = textView3;
    }

    @NonNull
    public static ActivityDialogSystemUpdateLayoutBinding bind(@NonNull View view) {
        int i = R$id.ll_ok_finsh;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R$id.ll_ok_finsh);
        if (linearLayout != null) {
            i = R$id.tv_agree;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_agree);
            if (textView != null) {
                i = R$id.tv_update_msg;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_update_msg);
                if (textView2 != null) {
                    i = R$id.tv_update_time;
                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_update_time);
                    if (textView3 != null) {
                        return new ActivityDialogSystemUpdateLayoutBinding((LinearLayout) view, linearLayout, textView, textView2, textView3);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
