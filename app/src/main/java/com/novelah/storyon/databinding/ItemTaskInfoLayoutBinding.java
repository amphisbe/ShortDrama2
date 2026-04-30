package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class ItemTaskInfoLayoutBinding implements ViewBinding {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final TextView f12267IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final TextView f12268L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final TextView f12269LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final RelativeLayout f12270ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final RelativeLayout f12271;

    @NonNull
    public static ItemTaskInfoLayoutBinding bind(@NonNull View view) {
        RelativeLayout relativeLayout = (RelativeLayout) view;
        int i = R$id.tv_task_info_intro;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_task_info_intro);
        if (textView != null) {
            i = R$id.tv_task_info_right;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_task_info_right);
            if (textView2 != null) {
                i = R$id.tv_task_info_title;
                TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_task_info_title);
                if (textView3 != null) {
                    return new ItemTaskInfoLayoutBinding(relativeLayout, relativeLayout, textView, textView2, textView3);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ItemTaskInfoLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemTaskInfoLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.item_task_info_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.f12270ill;
    }

    public ItemTaskInfoLayoutBinding(RelativeLayout relativeLayout, RelativeLayout relativeLayout2, TextView textView, TextView textView2, TextView textView3) {
        this.f12270ill = relativeLayout;
        this.f12271 = relativeLayout2;
        this.f12268L11 = textView;
        this.f12269LlIl = textView2;
        this.f12267IIiI = textView3;
    }
}
