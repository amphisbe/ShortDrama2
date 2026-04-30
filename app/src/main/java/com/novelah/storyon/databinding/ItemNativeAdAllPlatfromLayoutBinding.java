package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class ItemNativeAdAllPlatfromLayoutBinding implements ViewBinding {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final RelativeLayout f12001I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final ItemNativeAdPubnativeBinding f12002IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final RelativeLayout f12003ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final ItemNativeAdBigImageBinding f12004L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final RelativeLayout f28670LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final ItemNativeAdOneImageBinding f12005LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final LinearLayout f12006iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final RelativeLayout f12007ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final ItemNativeAdThreeImageBinding f12008lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ItemNativeAdAdmobBinding f12009;

    @NonNull
    public static ItemNativeAdAllPlatfromLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemNativeAdAllPlatfromLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.item_native_ad_all_platfrom_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.f12007ill;
    }

    public ItemNativeAdAllPlatfromLayoutBinding(RelativeLayout relativeLayout, ItemNativeAdAdmobBinding itemNativeAdAdmobBinding, ItemNativeAdBigImageBinding itemNativeAdBigImageBinding, ItemNativeAdOneImageBinding itemNativeAdOneImageBinding, ItemNativeAdPubnativeBinding itemNativeAdPubnativeBinding, ItemNativeAdThreeImageBinding itemNativeAdThreeImageBinding, RelativeLayout relativeLayout2, LinearLayout linearLayout, RelativeLayout relativeLayout3, RelativeLayout relativeLayout4) {
        this.f12007ill = relativeLayout;
        this.f12009 = itemNativeAdAdmobBinding;
        this.f12004L11 = itemNativeAdBigImageBinding;
        this.f12005LlIl = itemNativeAdOneImageBinding;
        this.f12002IIiI = itemNativeAdPubnativeBinding;
        this.f12008lliiI1 = itemNativeAdThreeImageBinding;
        this.f28670LLL = relativeLayout2;
        this.f12006iI1iI = linearLayout;
        this.f12001I1L11L = relativeLayout3;
        this.f12003ILLIi = relativeLayout4;
    }

    @NonNull
    public static ItemNativeAdAllPlatfromLayoutBinding bind(@NonNull View view) {
        int i = R$id.il_native_admob;
        View viewFindChildViewById = ViewBindings.findChildViewById(view, R$id.il_native_admob);
        if (viewFindChildViewById != null) {
            ItemNativeAdAdmobBinding itemNativeAdAdmobBindingBind = ItemNativeAdAdmobBinding.bind(viewFindChildViewById);
            i = R$id.il_native_big_image;
            View viewFindChildViewById2 = ViewBindings.findChildViewById(view, R$id.il_native_big_image);
            if (viewFindChildViewById2 != null) {
                ItemNativeAdBigImageBinding itemNativeAdBigImageBindingBind = ItemNativeAdBigImageBinding.bind(viewFindChildViewById2);
                i = R$id.il_native_one_image;
                View viewFindChildViewById3 = ViewBindings.findChildViewById(view, R$id.il_native_one_image);
                if (viewFindChildViewById3 != null) {
                    ItemNativeAdOneImageBinding itemNativeAdOneImageBindingBind = ItemNativeAdOneImageBinding.bind(viewFindChildViewById3);
                    i = R$id.il_native_pubnative;
                    View viewFindChildViewById4 = ViewBindings.findChildViewById(view, R$id.il_native_pubnative);
                    if (viewFindChildViewById4 != null) {
                        ItemNativeAdPubnativeBinding itemNativeAdPubnativeBindingBind = ItemNativeAdPubnativeBinding.bind(viewFindChildViewById4);
                        i = R$id.il_native_three_image;
                        View viewFindChildViewById5 = ViewBindings.findChildViewById(view, R$id.il_native_three_image);
                        if (viewFindChildViewById5 != null) {
                            ItemNativeAdThreeImageBinding itemNativeAdThreeImageBindingBind = ItemNativeAdThreeImageBinding.bind(viewFindChildViewById5);
                            RelativeLayout relativeLayout = (RelativeLayout) view;
                            i = R$id.ll_nativead_mopub_or_pangle;
                            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R$id.ll_nativead_mopub_or_pangle);
                            if (linearLayout != null) {
                                i = R$id.rl_left_click;
                                RelativeLayout relativeLayout2 = (RelativeLayout) ViewBindings.findChildViewById(view, R$id.rl_left_click);
                                if (relativeLayout2 != null) {
                                    i = R$id.rl_right_click;
                                    RelativeLayout relativeLayout3 = (RelativeLayout) ViewBindings.findChildViewById(view, R$id.rl_right_click);
                                    if (relativeLayout3 != null) {
                                        return new ItemNativeAdAllPlatfromLayoutBinding(relativeLayout, itemNativeAdAdmobBindingBind, itemNativeAdBigImageBindingBind, itemNativeAdOneImageBindingBind, itemNativeAdPubnativeBindingBind, itemNativeAdThreeImageBindingBind, relativeLayout, linearLayout, relativeLayout2, relativeLayout3);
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
}
