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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class DialogJoinReadBinding implements ViewBinding {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final TextView f10965IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final TextView f10966L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final TextView f28459LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final TextView f10967LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final RelativeLayout f10968ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final TextView f10969lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final TextView f10970;

    @NonNull
    public static DialogJoinReadBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DialogJoinReadBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.dialog_join_read, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.f10968ill;
    }

    public DialogJoinReadBinding(RelativeLayout relativeLayout, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6) {
        this.f10968ill = relativeLayout;
        this.f10970 = textView;
        this.f10966L11 = textView2;
        this.f10967LlIl = textView3;
        this.f10965IIiI = textView4;
        this.f10969lliiI1 = textView5;
        this.f28459LLL = textView6;
    }

    @NonNull
    public static DialogJoinReadBinding bind(@NonNull View view) {
        int i = R$id.tips;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tips);
        if (textView != null) {
            i = R$id.tv_daily_chall;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_daily_chall);
            if (textView2 != null) {
                i = R$id.tv_daily_point;
                TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_daily_point);
                if (textView3 != null) {
                    i = R$id.tv_hours;
                    TextView textView4 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_hours);
                    if (textView4 != null) {
                        i = R$id.tv_ok;
                        TextView textView5 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_ok);
                        if (textView5 != null) {
                            i = R$id.tv_tips2;
                            TextView textView6 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_tips2);
                            if (textView6 != null) {
                                return new DialogJoinReadBinding((RelativeLayout) view, textView, textView2, textView3, textView4, textView5, textView6);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
