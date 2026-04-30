package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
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
public final class DialogRightsDescVipLayoutBinding implements ViewBinding {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final RelativeLayout f11155I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final RelativeLayout f11156IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final MaxHeightScrollView f11157ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final RelativeLayout f11158L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final FrameLayout f28483LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final RelativeLayout f11159LlIl;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public final TextView f28484i1;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final RelativeLayout f11160iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public final TextView f28485iIilII1;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final FrameLayout f11161ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final RelativeLayout f11162lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final TextView f11163li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ImageView f11164;

    @NonNull
    public static DialogRightsDescVipLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DialogRightsDescVipLayoutBinding bind(@NonNull View view) {
        int i = R$id.iv_dlg_close;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_dlg_close);
        if (imageView != null) {
            i = R$id.rl_ad_free;
            RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, R$id.rl_ad_free);
            if (relativeLayout != null) {
                i = R$id.rl_noble_log0;
                RelativeLayout relativeLayout2 = (RelativeLayout) ViewBindings.findChildViewById(view, R$id.rl_noble_log0);
                if (relativeLayout2 != null) {
                    i = R$id.rl_novel;
                    RelativeLayout relativeLayout3 = (RelativeLayout) ViewBindings.findChildViewById(view, R$id.rl_novel);
                    if (relativeLayout3 != null) {
                        i = R$id.rl_offline_download;
                        RelativeLayout relativeLayout4 = (RelativeLayout) ViewBindings.findChildViewById(view, R$id.rl_offline_download);
                        if (relativeLayout4 != null) {
                            FrameLayout frameLayout = (FrameLayout) view;
                            i = R$id.rl_short;
                            RelativeLayout relativeLayout5 = (RelativeLayout) ViewBindings.findChildViewById(view, R$id.rl_short);
                            if (relativeLayout5 != null) {
                                i = R$id.rl_vip_rights;
                                RelativeLayout relativeLayout6 = (RelativeLayout) ViewBindings.findChildViewById(view, R$id.rl_vip_rights);
                                if (relativeLayout6 != null) {
                                    i = R$id.scroll_view;
                                    MaxHeightScrollView maxHeightScrollView = (MaxHeightScrollView) ViewBindings.findChildViewById(view, R$id.scroll_view);
                                    if (maxHeightScrollView != null) {
                                        i = R$id.tv_read_book_num;
                                        TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_read_book_num);
                                        if (textView != null) {
                                            i = R$id.tv_short_num;
                                            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_short_num);
                                            if (textView2 != null) {
                                                i = R$id.tv_vip_title;
                                                TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_vip_title);
                                                if (textView3 != null) {
                                                    return new DialogRightsDescVipLayoutBinding(frameLayout, imageView, relativeLayout, relativeLayout2, relativeLayout3, relativeLayout4, frameLayout, relativeLayout5, relativeLayout6, maxHeightScrollView, textView, textView2, textView3);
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
    public static DialogRightsDescVipLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.dialog_rights_desc_vip_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.f11161ill;
    }

    public DialogRightsDescVipLayoutBinding(FrameLayout frameLayout, ImageView imageView, RelativeLayout relativeLayout, RelativeLayout relativeLayout2, RelativeLayout relativeLayout3, RelativeLayout relativeLayout4, FrameLayout frameLayout2, RelativeLayout relativeLayout5, RelativeLayout relativeLayout6, MaxHeightScrollView maxHeightScrollView, TextView textView, TextView textView2, TextView textView3) {
        this.f11161ill = frameLayout;
        this.f11164 = imageView;
        this.f11158L11 = relativeLayout;
        this.f11159LlIl = relativeLayout2;
        this.f11156IIiI = relativeLayout3;
        this.f11162lliiI1 = relativeLayout4;
        this.f28483LLL = frameLayout2;
        this.f11160iI1iI = relativeLayout5;
        this.f11155I1L11L = relativeLayout6;
        this.f11157ILLIi = maxHeightScrollView;
        this.f11163li11 = textView;
        this.f28485iIilII1 = textView2;
        this.f28484i1 = textView3;
    }
}
