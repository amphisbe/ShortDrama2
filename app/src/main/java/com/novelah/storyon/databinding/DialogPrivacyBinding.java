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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class DialogPrivacyBinding implements ViewBinding {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final TextView f11038IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final TextView f11039L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final TextView f11040LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final RelativeLayout f11041ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final TextView f11042lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final RelativeLayout f11043;

    @NonNull
    public static DialogPrivacyBinding bind(@NonNull View view) {
        RelativeLayout relativeLayout = (RelativeLayout) view;
        int i = R$id.tv_agree;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_agree);
        if (textView != null) {
            i = R$id.tv_info;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_info);
            if (textView2 != null) {
                i = R$id.tv_reject;
                TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_reject);
                if (textView3 != null) {
                    i = R$id.tv_title;
                    TextView textView4 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_title);
                    if (textView4 != null) {
                        return new DialogPrivacyBinding(relativeLayout, relativeLayout, textView, textView2, textView3, textView4);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static DialogPrivacyBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DialogPrivacyBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.dialog_privacy, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.f11041ill;
    }

    public DialogPrivacyBinding(RelativeLayout relativeLayout, RelativeLayout relativeLayout2, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        this.f11041ill = relativeLayout;
        this.f11043 = relativeLayout2;
        this.f11039L11 = textView;
        this.f11040LlIl = textView2;
        this.f11038IIiI = textView3;
        this.f11042lliiI1 = textView4;
    }
}
