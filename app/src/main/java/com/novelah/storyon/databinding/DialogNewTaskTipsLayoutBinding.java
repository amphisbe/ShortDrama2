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
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class DialogNewTaskTipsLayoutBinding implements ViewBinding {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final TextView f10984IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final LinearLayout f10985L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final TextView f10986LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final RelativeLayout f10987ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final TextView f10988lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ImageView f10989;

    @NonNull
    public static DialogNewTaskTipsLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DialogNewTaskTipsLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.dialog_new_task_tips_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.f10987ill;
    }

    public DialogNewTaskTipsLayoutBinding(RelativeLayout relativeLayout, ImageView imageView, LinearLayout linearLayout, TextView textView, TextView textView2, TextView textView3) {
        this.f10987ill = relativeLayout;
        this.f10989 = imageView;
        this.f10985L11 = linearLayout;
        this.f10986LlIl = textView;
        this.f10984IIiI = textView2;
        this.f10988lliiI1 = textView3;
    }

    @NonNull
    public static DialogNewTaskTipsLayoutBinding bind(@NonNull View view) {
        int i = R$id.iv_dlg_close;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_dlg_close);
        if (imageView != null) {
            i = R$id.ll_do_it;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R$id.ll_do_it);
            if (linearLayout != null) {
                i = R$id.tv_being_banned;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_being_banned);
                if (textView != null) {
                    i = R$id.tv_mute_tip;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_mute_tip);
                    if (textView2 != null) {
                        i = R$id.tv_open;
                        TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_open);
                        if (textView3 != null) {
                            return new DialogNewTaskTipsLayoutBinding((RelativeLayout) view, imageView, linearLayout, textView, textView2, textView3);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
