package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.novelah.storyon.R$layout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class ItemTaskcenterShiwanTaskEarnPointLayoutBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public String f12348I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final TextView f12349IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final RelativeLayout f12350L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final TextView f28734LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final LinearLayout f12351LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final AppCompatTextView f12352iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final RecyclerView f12353ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final TextView f12354lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final RelativeLayout f12355;

    public static ItemTaskcenterShiwanTaskEarnPointLayoutBinding Ilil(LayoutInflater layoutInflater, Object obj) {
        return (ItemTaskcenterShiwanTaskEarnPointLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.item_taskcenter_shiwan_task_earn_point_layout, null, false, obj);
    }

    @NonNull
    public static ItemTaskcenterShiwanTaskEarnPointLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return I1I(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ItemTaskcenterShiwanTaskEarnPointLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return Ilil(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public ItemTaskcenterShiwanTaskEarnPointLayoutBinding(Object obj, View view, int i, RecyclerView recyclerView, RelativeLayout relativeLayout, RelativeLayout relativeLayout2, LinearLayout linearLayout, TextView textView, TextView textView2, TextView textView3, AppCompatTextView appCompatTextView) {
        super(obj, view, i);
        this.f12353ill = recyclerView;
        this.f12355 = relativeLayout;
        this.f12350L11 = relativeLayout2;
        this.f12351LlIl = linearLayout;
        this.f12349IIiI = textView;
        this.f12354lliiI1 = textView2;
        this.f28734LLL = textView3;
        this.f12352iI1iI = appCompatTextView;
    }

    public static ItemTaskcenterShiwanTaskEarnPointLayoutBinding I1I(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ItemTaskcenterShiwanTaskEarnPointLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.item_taskcenter_shiwan_task_earn_point_layout, viewGroup, z, obj);
    }

    public static ItemTaskcenterShiwanTaskEarnPointLayoutBinding IL1Iii(View view, Object obj) {
        return (ItemTaskcenterShiwanTaskEarnPointLayoutBinding) ViewDataBinding.bind(obj, view, R$layout.item_taskcenter_shiwan_task_earn_point_layout);
    }

    public static ItemTaskcenterShiwanTaskEarnPointLayoutBinding bind(@NonNull View view) {
        return IL1Iii(view, DataBindingUtil.getDefaultComponent());
    }
}
