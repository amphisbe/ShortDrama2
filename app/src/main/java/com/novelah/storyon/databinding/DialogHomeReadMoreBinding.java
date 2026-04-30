package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.novelah.storyon.R$layout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class DialogHomeReadMoreBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: I1, reason: collision with root package name */
    public Boolean f28441I1;

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final TextView f10902I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final TextView f10903IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final TextView f10904ILLIi;

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public final View f10905I;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final TextView f10906L11;

    /* JADX INFO: renamed from: L1iI1, reason: collision with root package name */
    public Integer f28442L1iI1;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public final TextView f10907LIl;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final TextView f28443LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final TextView f10908LlIl;

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public final View f10909LlLiLL;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public final TextView f28444i1;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public final TextView f28445iI;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final TextView f10910iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public final TextView f28446iIilII1;

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public final View f10911iILilI;

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public final View f10912iiIIi11;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public final TextView f10913ili11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final ConstraintLayout f10914ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final TextView f10915lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final TextView f10916li11;

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public Integer f10917i11i;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final RecyclerView f10918;

    public static DialogHomeReadMoreBinding Ilil(LayoutInflater layoutInflater, Object obj) {
        return (DialogHomeReadMoreBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.dialog_home_read_more, null, false, obj);
    }

    @NonNull
    public static DialogHomeReadMoreBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return I1I(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public abstract void mo8465IiL(Integer num);

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public abstract void mo8466iILLL1(Integer num);

    @NonNull
    public static DialogHomeReadMoreBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return Ilil(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public DialogHomeReadMoreBinding(Object obj, View view, int i, ConstraintLayout constraintLayout, RecyclerView recyclerView, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9, TextView textView10, TextView textView11, TextView textView12, TextView textView13, TextView textView14, View view2, View view3, View view4, View view5) {
        super(obj, view, i);
        this.f10914ill = constraintLayout;
        this.f10918 = recyclerView;
        this.f10906L11 = textView;
        this.f10908LlIl = textView2;
        this.f10903IIiI = textView3;
        this.f10915lliiI1 = textView4;
        this.f28443LLL = textView5;
        this.f10910iI1iI = textView6;
        this.f10902I1L11L = textView7;
        this.f10904ILLIi = textView8;
        this.f10916li11 = textView9;
        this.f28446iIilII1 = textView10;
        this.f28444i1 = textView11;
        this.f10913ili11 = textView12;
        this.f10907LIl = textView13;
        this.f28445iI = textView14;
        this.f10909LlLiLL = view2;
        this.f10905I = view3;
        this.f10912iiIIi11 = view4;
        this.f10911iILilI = view5;
    }

    public static DialogHomeReadMoreBinding I1I(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (DialogHomeReadMoreBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.dialog_home_read_more, viewGroup, z, obj);
    }

    public static DialogHomeReadMoreBinding IL1Iii(View view, Object obj) {
        return (DialogHomeReadMoreBinding) ViewDataBinding.bind(obj, view, R$layout.dialog_home_read_more);
    }

    public static DialogHomeReadMoreBinding bind(@NonNull View view) {
        return IL1Iii(view, DataBindingUtil.getDefaultComponent());
    }
}
