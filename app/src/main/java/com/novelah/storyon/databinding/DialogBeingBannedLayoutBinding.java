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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class DialogBeingBannedLayoutBinding implements ViewBinding {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final TextView f10661IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final ImageView f10662L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final TextView f28423LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final RelativeLayout f10663LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final RelativeLayout f10664ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final TextView f10665lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ImageView f10666;

    @NonNull
    public static DialogBeingBannedLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DialogBeingBannedLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.dialog_being_banned_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.f10664ill;
    }

    public DialogBeingBannedLayoutBinding(RelativeLayout relativeLayout, ImageView imageView, ImageView imageView2, RelativeLayout relativeLayout2, TextView textView, TextView textView2, TextView textView3) {
        this.f10664ill = relativeLayout;
        this.f10666 = imageView;
        this.f10662L11 = imageView2;
        this.f10663LlIl = relativeLayout2;
        this.f10661IIiI = textView;
        this.f10665lliiI1 = textView2;
        this.f28423LLL = textView3;
    }

    @NonNull
    public static DialogBeingBannedLayoutBinding bind(@NonNull View view) {
        int i = R$id.iv_dlg_close;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_dlg_close);
        if (imageView != null) {
            i = R$id.iv_notification_tip;
            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_notification_tip);
            if (imageView2 != null) {
                RelativeLayout relativeLayout = (RelativeLayout) view;
                i = R$id.tv_being_banned;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_being_banned);
                if (textView != null) {
                    i = R$id.tv_mute_tip;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_mute_tip);
                    if (textView2 != null) {
                        i = R$id.tv_open;
                        TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_open);
                        if (textView3 != null) {
                            return new DialogBeingBannedLayoutBinding(relativeLayout, imageView, imageView2, relativeLayout, textView, textView2, textView3);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
