package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class NotifyUpdateLayoutBinding implements ViewBinding {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final ProgressBar f12593IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final ImageView f12594L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final TextView f12595LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final LinearLayout f12596ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final TextView f12597lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final Button f12598;

    @NonNull
    public static NotifyUpdateLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static NotifyUpdateLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.notify_update_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f12596ill;
    }

    public NotifyUpdateLayoutBinding(LinearLayout linearLayout, Button button, ImageView imageView, TextView textView, ProgressBar progressBar, TextView textView2) {
        this.f12596ill = linearLayout;
        this.f12598 = button;
        this.f12594L11 = imageView;
        this.f12595LlIl = textView;
        this.f12593IIiI = progressBar;
        this.f12597lliiI1 = textView2;
    }

    @NonNull
    public static NotifyUpdateLayoutBinding bind(@NonNull View view) {
        int i = R$id.cancle;
        Button button = (Button) ViewBindings.findChildViewById(view, R$id.cancle);
        if (button != null) {
            i = 2131362398;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, 2131362398);
            if (imageView != null) {
                i = R$id.name;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.name);
                if (textView != null) {
                    i = R$id.progressbar;
                    ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(view, R$id.progressbar);
                    if (progressBar != null) {
                        i = R$id.tv_progress;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_progress);
                        if (textView2 != null) {
                            return new NotifyUpdateLayoutBinding((LinearLayout) view, button, imageView, textView, progressBar, textView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
