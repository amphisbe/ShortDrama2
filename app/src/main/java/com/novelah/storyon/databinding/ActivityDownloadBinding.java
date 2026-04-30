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
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.drake.statelayout.StateLayout;
import com.novelah.storyon.R$layout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class ActivityDownloadBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final TextView f10234I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final LinearLayout f10235IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final TextView f10236ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final RecyclerView f10237L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final ImageView f28261LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final RelativeLayout f10238LlIl;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public final TextView f28262i1;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final TextView f10239iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public final TextView f28263iIilII1;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public String f10240ili11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final TextView f10241ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final StateLayout f10242lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final TextView f10243li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final RelativeLayout f10244;

    public static ActivityDownloadBinding Ilil(LayoutInflater layoutInflater, Object obj) {
        return (ActivityDownloadBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.activity_download, null, false, obj);
    }

    @NonNull
    public static ActivityDownloadBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return I1I(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ActivityDownloadBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return Ilil(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public ActivityDownloadBinding(Object obj, View view, int i, TextView textView, RelativeLayout relativeLayout, RecyclerView recyclerView, RelativeLayout relativeLayout2, LinearLayout linearLayout, StateLayout stateLayout, ImageView imageView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7) {
        super(obj, view, i);
        this.f10241ill = textView;
        this.f10244 = relativeLayout;
        this.f10237L11 = recyclerView;
        this.f10238LlIl = relativeLayout2;
        this.f10235IIiI = linearLayout;
        this.f10242lliiI1 = stateLayout;
        this.f28261LLL = imageView;
        this.f10239iI1iI = textView2;
        this.f10234I1L11L = textView3;
        this.f10236ILLIi = textView4;
        this.f10243li11 = textView5;
        this.f28263iIilII1 = textView6;
        this.f28262i1 = textView7;
    }

    public static ActivityDownloadBinding I1I(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ActivityDownloadBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.activity_download, viewGroup, z, obj);
    }

    public static ActivityDownloadBinding IL1Iii(View view, Object obj) {
        return (ActivityDownloadBinding) ViewDataBinding.bind(obj, view, R$layout.activity_download);
    }

    public static ActivityDownloadBinding bind(@NonNull View view) {
        return IL1Iii(view, DataBindingUtil.getDefaultComponent());
    }
}
