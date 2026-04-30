package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.novelah.net.response.WordCard;
import com.novelah.storyon.R$layout;
import com.novelah.widget.RoundImageView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public abstract class ItemCollectCardRecordOpenBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public WordCard f11749I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final TextView f11750IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final RelativeLayout f11751L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final TextView f28594LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final RelativeLayout f11752LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final TextView f11753iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final RoundImageView f11754ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final TextView f11755lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final RelativeLayout f11756;

    public static ItemCollectCardRecordOpenBinding Ilil(LayoutInflater layoutInflater, Object obj) {
        return (ItemCollectCardRecordOpenBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.item_collect_card_record_open, null, false, obj);
    }

    @NonNull
    public static ItemCollectCardRecordOpenBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return I1I(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public abstract void mo8499iILLL1(WordCard wordCard);

    @NonNull
    public static ItemCollectCardRecordOpenBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return Ilil(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public ItemCollectCardRecordOpenBinding(Object obj, View view, int i, RoundImageView roundImageView, RelativeLayout relativeLayout, RelativeLayout relativeLayout2, RelativeLayout relativeLayout3, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        super(obj, view, i);
        this.f11754ill = roundImageView;
        this.f11756 = relativeLayout;
        this.f11751L11 = relativeLayout2;
        this.f11752LlIl = relativeLayout3;
        this.f11750IIiI = textView;
        this.f11755lliiI1 = textView2;
        this.f28594LLL = textView3;
        this.f11753iI1iI = textView4;
    }

    public static ItemCollectCardRecordOpenBinding I1I(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ItemCollectCardRecordOpenBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.item_collect_card_record_open, viewGroup, z, obj);
    }

    public static ItemCollectCardRecordOpenBinding IL1Iii(View view, Object obj) {
        return (ItemCollectCardRecordOpenBinding) ViewDataBinding.bind(obj, view, R$layout.item_collect_card_record_open);
    }

    public static ItemCollectCardRecordOpenBinding bind(@NonNull View view) {
        return IL1Iii(view, DataBindingUtil.getDefaultComponent());
    }
}
