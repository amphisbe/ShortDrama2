package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.viewpager.widget.ViewPager;
import com.novelah.storyon.R$layout;
import net.lucode.hackware.magicindicator.MagicIndicator;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public abstract class ActivityCardRecordBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public String f10201IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final LinearLayout f10202L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final ViewPager f10203LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final View f10204ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final MagicIndicator f10205;

    public static ActivityCardRecordBinding Ilil(LayoutInflater layoutInflater, Object obj) {
        return (ActivityCardRecordBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.activity_card_record, null, false, obj);
    }

    @NonNull
    public static ActivityCardRecordBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return I1I(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ActivityCardRecordBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return Ilil(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public ActivityCardRecordBinding(Object obj, View view, int i, View view2, MagicIndicator magicIndicator, LinearLayout linearLayout, ViewPager viewPager) {
        super(obj, view, i);
        this.f10204ill = view2;
        this.f10205 = magicIndicator;
        this.f10202L11 = linearLayout;
        this.f10203LlIl = viewPager;
    }

    public static ActivityCardRecordBinding I1I(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ActivityCardRecordBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.activity_card_record, viewGroup, z, obj);
    }

    public static ActivityCardRecordBinding IL1Iii(View view, Object obj) {
        return (ActivityCardRecordBinding) ViewDataBinding.bind(obj, view, R$layout.activity_card_record);
    }

    public static ActivityCardRecordBinding bind(@NonNull View view) {
        return IL1Iii(view, DataBindingUtil.getDefaultComponent());
    }
}
