package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class DialogReportAllLayoutBinding implements ViewBinding {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final LinearLayout f11084I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final ImageView f11085IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final LinearLayout f11086ILLIi;

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public final View f11087I;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final ImageView f11088L11;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public final TextView f11089LIl;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final LinearLayout f28470LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final ImageView f11090LlIl;

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public final View f11091LlLiLL;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public final TextView f28471i1;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public final View f28472iI;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final LinearLayout f11092iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public final TextView f28473iIilII1;

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public final View f11093iiIIi11;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public final TextView f11094ili11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final LinearLayout f11095ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final LinearLayout f11096lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final TextView f11097li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ImageView f11098;

    @NonNull
    public static DialogReportAllLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DialogReportAllLayoutBinding bind(@NonNull View view) {
        int i = R$id.iv_Block_content;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_Block_content);
        if (imageView != null) {
            i = R$id.iv_Block_publisher;
            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_Block_publisher);
            if (imageView2 != null) {
                i = R$id.iv_comment_report;
                ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_comment_report);
                if (imageView3 != null) {
                    i = R$id.iv_Report_the_publisher;
                    ImageView imageView4 = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_Report_the_publisher);
                    if (imageView4 != null) {
                        i = R$id.ll_Block_content;
                        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R$id.ll_Block_content);
                        if (linearLayout != null) {
                            i = R$id.ll_Block_publisher;
                            LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, R$id.ll_Block_publisher);
                            if (linearLayout2 != null) {
                                i = R$id.ll_comment_report;
                                LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(view, R$id.ll_comment_report);
                                if (linearLayout3 != null) {
                                    i = R$id.ll_container;
                                    LinearLayout linearLayout4 = (LinearLayout) ViewBindings.findChildViewById(view, R$id.ll_container);
                                    if (linearLayout4 != null) {
                                        i = R$id.ll_Report_the_publisher;
                                        LinearLayout linearLayout5 = (LinearLayout) ViewBindings.findChildViewById(view, R$id.ll_Report_the_publisher);
                                        if (linearLayout5 != null) {
                                            i = R$id.tv_Block_content;
                                            TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_Block_content);
                                            if (textView != null) {
                                                i = R$id.tv_Block_publisher;
                                                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_Block_publisher);
                                                if (textView2 != null) {
                                                    i = R$id.tv_cancel_dialog;
                                                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_cancel_dialog);
                                                    if (textView3 != null) {
                                                        i = R$id.tv_comment_report;
                                                        TextView textView4 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_comment_report);
                                                        if (textView4 != null) {
                                                            i = R$id.tv_Report_the_publisher;
                                                            TextView textView5 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_Report_the_publisher);
                                                            if (textView5 != null) {
                                                                i = R$id.v_line;
                                                                View viewFindChildViewById = ViewBindings.findChildViewById(view, R$id.v_line);
                                                                if (viewFindChildViewById != null) {
                                                                    i = R$id.v_line1;
                                                                    View viewFindChildViewById2 = ViewBindings.findChildViewById(view, R$id.v_line1);
                                                                    if (viewFindChildViewById2 != null) {
                                                                        i = R$id.v_line2;
                                                                        View viewFindChildViewById3 = ViewBindings.findChildViewById(view, R$id.v_line2);
                                                                        if (viewFindChildViewById3 != null) {
                                                                            i = R$id.v_line3;
                                                                            View viewFindChildViewById4 = ViewBindings.findChildViewById(view, R$id.v_line3);
                                                                            if (viewFindChildViewById4 != null) {
                                                                                return new DialogReportAllLayoutBinding((LinearLayout) view, imageView, imageView2, imageView3, imageView4, linearLayout, linearLayout2, linearLayout3, linearLayout4, linearLayout5, textView, textView2, textView3, textView4, textView5, viewFindChildViewById, viewFindChildViewById2, viewFindChildViewById3, viewFindChildViewById4);
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static DialogReportAllLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.dialog_report_all_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f11095ill;
    }

    public DialogReportAllLayoutBinding(LinearLayout linearLayout, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, LinearLayout linearLayout2, LinearLayout linearLayout3, LinearLayout linearLayout4, LinearLayout linearLayout5, LinearLayout linearLayout6, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, View view, View view2, View view3, View view4) {
        this.f11095ill = linearLayout;
        this.f11098 = imageView;
        this.f11088L11 = imageView2;
        this.f11090LlIl = imageView3;
        this.f11085IIiI = imageView4;
        this.f11096lliiI1 = linearLayout2;
        this.f28470LLL = linearLayout3;
        this.f11092iI1iI = linearLayout4;
        this.f11084I1L11L = linearLayout5;
        this.f11086ILLIi = linearLayout6;
        this.f11097li11 = textView;
        this.f28473iIilII1 = textView2;
        this.f28471i1 = textView3;
        this.f11094ili11 = textView4;
        this.f11089LIl = textView5;
        this.f28472iI = view;
        this.f11091LlLiLL = view2;
        this.f11087I = view3;
        this.f11093iiIIi11 = view4;
    }
}
