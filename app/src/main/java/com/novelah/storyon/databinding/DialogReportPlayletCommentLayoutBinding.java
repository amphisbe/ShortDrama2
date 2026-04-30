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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class DialogReportPlayletCommentLayoutBinding implements ViewBinding {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final TextView f11118IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final TextView f11119L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final TextView f28479LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final TextView f11120LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final LinearLayout f11121ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final TextView f11122lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final LinearLayout f11123;

    @NonNull
    public static DialogReportPlayletCommentLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DialogReportPlayletCommentLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.dialog_report_playlet_comment_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f11121ill;
    }

    public DialogReportPlayletCommentLayoutBinding(LinearLayout linearLayout, LinearLayout linearLayout2, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5) {
        this.f11121ill = linearLayout;
        this.f11123 = linearLayout2;
        this.f11119L11 = textView;
        this.f11120LlIl = textView2;
        this.f11118IIiI = textView3;
        this.f11122lliiI1 = textView4;
        this.f28479LLL = textView5;
    }

    @NonNull
    public static DialogReportPlayletCommentLayoutBinding bind(@NonNull View view) {
        int i = R$id.ll_container;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R$id.ll_container);
        if (linearLayout != null) {
            i = R$id.tv_cancel_dialog;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_cancel_dialog);
            if (textView != null) {
                i = R$id.tv_comment_content;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_comment_content);
                if (textView2 != null) {
                    i = R$id.tv_delete_comment;
                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_delete_comment);
                    if (textView3 != null) {
                        i = R$id.tv_report_comment;
                        TextView textView4 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_report_comment);
                        if (textView4 != null) {
                            i = R$id.tv_report_publisher;
                            TextView textView5 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_report_publisher);
                            if (textView5 != null) {
                                return new DialogReportPlayletCommentLayoutBinding((LinearLayout) view, linearLayout, textView, textView2, textView3, textView4, textView5);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
