package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.widget.MaxHeightRelativeLayout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class DialogPrivacyUpdateBinding implements ViewBinding {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final TextView f11044IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final MaxHeightRelativeLayout f11045L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final WebView f28465LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final TextView f11046LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final RelativeLayout f11047ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final TextView f11048lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final RelativeLayout f11049;

    @NonNull
    public static DialogPrivacyUpdateBinding bind(@NonNull View view) {
        RelativeLayout relativeLayout = (RelativeLayout) view;
        int i = R$id.mhrl_temp;
        MaxHeightRelativeLayout maxHeightRelativeLayout = (MaxHeightRelativeLayout) ViewBindings.findChildViewById(view, R$id.mhrl_temp);
        if (maxHeightRelativeLayout != null) {
            i = R$id.tv_agree;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_agree);
            if (textView != null) {
                i = R$id.tv_reject;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_reject);
                if (textView2 != null) {
                    i = R$id.tv_title;
                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_title);
                    if (textView3 != null) {
                        i = R$id.v_webview;
                        WebView webView = (WebView) ViewBindings.findChildViewById(view, R$id.v_webview);
                        if (webView != null) {
                            return new DialogPrivacyUpdateBinding(relativeLayout, relativeLayout, maxHeightRelativeLayout, textView, textView2, textView3, webView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static DialogPrivacyUpdateBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DialogPrivacyUpdateBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.dialog_privacy_update, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.f11047ill;
    }

    public DialogPrivacyUpdateBinding(RelativeLayout relativeLayout, RelativeLayout relativeLayout2, MaxHeightRelativeLayout maxHeightRelativeLayout, TextView textView, TextView textView2, TextView textView3, WebView webView) {
        this.f11047ill = relativeLayout;
        this.f11049 = relativeLayout2;
        this.f11045L11 = maxHeightRelativeLayout;
        this.f11046LlIl = textView;
        this.f11044IIiI = textView2;
        this.f11048lliiI1 = textView3;
        this.f28465LLL = webView;
    }
}
