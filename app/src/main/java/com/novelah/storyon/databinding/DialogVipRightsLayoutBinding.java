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
import com.novelah.widget.MaxHeightScrollView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class DialogVipRightsLayoutBinding implements ViewBinding {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final RelativeLayout f11257I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final RelativeLayout f11258IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final MaxHeightScrollView f11259ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final RelativeLayout f11260L11;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public final TextView f11261LIl;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final RelativeLayout f28497LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final RelativeLayout f11262LlIl;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public final TextView f28498i1;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final RelativeLayout f11263iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public final TextView f28499iIilII1;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public final TextView f11264ili11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final LinearLayout f11265ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final RelativeLayout f11266lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final TextView f11267li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ImageView f11268;

    @NonNull
    public static DialogVipRightsLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DialogVipRightsLayoutBinding bind(@NonNull View view) {
        int i = R$id.iv_close_dialog;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_close_dialog);
        if (imageView != null) {
            i = R$id.rl_ad_free;
            RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, R$id.rl_ad_free);
            if (relativeLayout != null) {
                i = R$id.rl_bottom;
                RelativeLayout relativeLayout2 = (RelativeLayout) ViewBindings.findChildViewById(view, R$id.rl_bottom);
                if (relativeLayout2 != null) {
                    i = R$id.rl_noble_log0;
                    RelativeLayout relativeLayout3 = (RelativeLayout) ViewBindings.findChildViewById(view, R$id.rl_noble_log0);
                    if (relativeLayout3 != null) {
                        i = R$id.rl_novel;
                        RelativeLayout relativeLayout4 = (RelativeLayout) ViewBindings.findChildViewById(view, R$id.rl_novel);
                        if (relativeLayout4 != null) {
                            i = R$id.rl_offline_download;
                            RelativeLayout relativeLayout5 = (RelativeLayout) ViewBindings.findChildViewById(view, R$id.rl_offline_download);
                            if (relativeLayout5 != null) {
                                i = R$id.rl_short;
                                RelativeLayout relativeLayout6 = (RelativeLayout) ViewBindings.findChildViewById(view, R$id.rl_short);
                                if (relativeLayout6 != null) {
                                    i = R$id.rl_vip_rights;
                                    RelativeLayout relativeLayout7 = (RelativeLayout) ViewBindings.findChildViewById(view, R$id.rl_vip_rights);
                                    if (relativeLayout7 != null) {
                                        i = R$id.scroll_view;
                                        MaxHeightScrollView maxHeightScrollView = (MaxHeightScrollView) ViewBindings.findChildViewById(view, R$id.scroll_view);
                                        if (maxHeightScrollView != null) {
                                            i = R$id.tv_continue;
                                            TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_continue);
                                            if (textView != null) {
                                                i = R$id.tv_no_thanks;
                                                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_no_thanks);
                                                if (textView2 != null) {
                                                    i = R$id.tv_read_book_num;
                                                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_read_book_num);
                                                    if (textView3 != null) {
                                                        i = R$id.tv_short_num;
                                                        TextView textView4 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_short_num);
                                                        if (textView4 != null) {
                                                            i = R$id.tv_vip_title;
                                                            TextView textView5 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_vip_title);
                                                            if (textView5 != null) {
                                                                return new DialogVipRightsLayoutBinding((LinearLayout) view, imageView, relativeLayout, relativeLayout2, relativeLayout3, relativeLayout4, relativeLayout5, relativeLayout6, relativeLayout7, maxHeightScrollView, textView, textView2, textView3, textView4, textView5);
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
    public static DialogVipRightsLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.dialog_vip_rights_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f11265ill;
    }

    public DialogVipRightsLayoutBinding(LinearLayout linearLayout, ImageView imageView, RelativeLayout relativeLayout, RelativeLayout relativeLayout2, RelativeLayout relativeLayout3, RelativeLayout relativeLayout4, RelativeLayout relativeLayout5, RelativeLayout relativeLayout6, RelativeLayout relativeLayout7, MaxHeightScrollView maxHeightScrollView, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5) {
        this.f11265ill = linearLayout;
        this.f11268 = imageView;
        this.f11260L11 = relativeLayout;
        this.f11262LlIl = relativeLayout2;
        this.f11258IIiI = relativeLayout3;
        this.f11266lliiI1 = relativeLayout4;
        this.f28497LLL = relativeLayout5;
        this.f11263iI1iI = relativeLayout6;
        this.f11257I1L11L = relativeLayout7;
        this.f11259ILLIi = maxHeightScrollView;
        this.f11267li11 = textView;
        this.f28499iIilII1 = textView2;
        this.f28498i1 = textView3;
        this.f11264ili11 = textView4;
        this.f11261LIl = textView5;
    }
}
