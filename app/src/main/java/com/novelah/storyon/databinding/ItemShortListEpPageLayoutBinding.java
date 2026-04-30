package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import androidx.viewpager2.widget.ViewPager2;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import net.lucode.hackware.magicindicator.MagicIndicator;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class ItemShortListEpPageLayoutBinding implements ViewBinding {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final ViewPager2 f12208L11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final LinearLayout f12209ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final MagicIndicator f12210;

    @NonNull
    public static ItemShortListEpPageLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemShortListEpPageLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.item_short_list_ep_page_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f12209ill;
    }

    public ItemShortListEpPageLayoutBinding(LinearLayout linearLayout, MagicIndicator magicIndicator, ViewPager2 viewPager2) {
        this.f12209ill = linearLayout;
        this.f12210 = magicIndicator;
        this.f12208L11 = viewPager2;
    }

    @NonNull
    public static ItemShortListEpPageLayoutBinding bind(@NonNull View view) {
        int i = R$id.magic_indicator;
        MagicIndicator magicIndicator = (MagicIndicator) ViewBindings.findChildViewById(view, R$id.magic_indicator);
        if (magicIndicator != null) {
            i = R$id.vp_video;
            ViewPager2 viewPager2 = (ViewPager2) ViewBindings.findChildViewById(view, R$id.vp_video);
            if (viewPager2 != null) {
                return new ItemShortListEpPageLayoutBinding((LinearLayout) view, magicIndicator, viewPager2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
