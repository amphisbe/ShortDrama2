package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.drake.brv.PageRefreshLayout;
import com.novelah.storyon.R$layout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public abstract class FragmentCardRecordBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public String f11348L11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final PageRefreshLayout f11349ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final RecyclerView f11350;

    public static FragmentCardRecordBinding Ilil(LayoutInflater layoutInflater, Object obj) {
        return (FragmentCardRecordBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.fragment_card_record, null, false, obj);
    }

    @NonNull
    public static FragmentCardRecordBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return I1I(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static FragmentCardRecordBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return Ilil(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public FragmentCardRecordBinding(Object obj, View view, int i, PageRefreshLayout pageRefreshLayout, RecyclerView recyclerView) {
        super(obj, view, i);
        this.f11349ill = pageRefreshLayout;
        this.f11350 = recyclerView;
    }

    public static FragmentCardRecordBinding I1I(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (FragmentCardRecordBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.fragment_card_record, viewGroup, z, obj);
    }

    public static FragmentCardRecordBinding IL1Iii(View view, Object obj) {
        return (FragmentCardRecordBinding) ViewDataBinding.bind(obj, view, R$layout.fragment_card_record);
    }

    public static FragmentCardRecordBinding bind(@NonNull View view) {
        return IL1Iii(view, DataBindingUtil.getDefaultComponent());
    }
}
