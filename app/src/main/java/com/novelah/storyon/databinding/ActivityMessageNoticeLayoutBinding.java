package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.viewpager2.widget.ViewPager2;
import com.novelah.storyon.R$layout;
import net.lucode.hackware.magicindicator.MagicIndicator;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class ActivityMessageNoticeLayoutBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final ViewPager2 f10339IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final ImageView f10340L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final TextView f10341LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final MagicIndicator f10342ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public String f10343lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final LinearLayout f10344;

    public static ActivityMessageNoticeLayoutBinding Ilil(LayoutInflater layoutInflater, Object obj) {
        return (ActivityMessageNoticeLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.activity_message_notice_layout, null, false, obj);
    }

    @NonNull
    public static ActivityMessageNoticeLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return I1I(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ActivityMessageNoticeLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return Ilil(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public ActivityMessageNoticeLayoutBinding(Object obj, View view, int i, MagicIndicator magicIndicator, LinearLayout linearLayout, ImageView imageView, TextView textView, ViewPager2 viewPager2) {
        super(obj, view, i);
        this.f10342ill = magicIndicator;
        this.f10344 = linearLayout;
        this.f10340L11 = imageView;
        this.f10341LlIl = textView;
        this.f10339IIiI = viewPager2;
    }

    public static ActivityMessageNoticeLayoutBinding I1I(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ActivityMessageNoticeLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.activity_message_notice_layout, viewGroup, z, obj);
    }

    public static ActivityMessageNoticeLayoutBinding IL1Iii(View view, Object obj) {
        return (ActivityMessageNoticeLayoutBinding) ViewDataBinding.bind(obj, view, R$layout.activity_message_notice_layout);
    }

    public static ActivityMessageNoticeLayoutBinding bind(@NonNull View view) {
        return IL1Iii(view, DataBindingUtil.getDefaultComponent());
    }
}
