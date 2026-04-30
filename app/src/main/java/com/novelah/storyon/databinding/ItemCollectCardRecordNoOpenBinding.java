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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class ItemCollectCardRecordNoOpenBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final TextView f11743L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public WordCard f11744LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final RelativeLayout f11745ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final RelativeLayout f11746;

    public static ItemCollectCardRecordNoOpenBinding Ilil(LayoutInflater layoutInflater, Object obj) {
        return (ItemCollectCardRecordNoOpenBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.item_collect_card_record_no_open, null, false, obj);
    }

    @NonNull
    public static ItemCollectCardRecordNoOpenBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return I1I(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public abstract void mo8498iILLL1(WordCard wordCard);

    @NonNull
    public static ItemCollectCardRecordNoOpenBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return Ilil(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public ItemCollectCardRecordNoOpenBinding(Object obj, View view, int i, RelativeLayout relativeLayout, RelativeLayout relativeLayout2, TextView textView) {
        super(obj, view, i);
        this.f11745ill = relativeLayout;
        this.f11746 = relativeLayout2;
        this.f11743L11 = textView;
    }

    public static ItemCollectCardRecordNoOpenBinding I1I(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ItemCollectCardRecordNoOpenBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.item_collect_card_record_no_open, viewGroup, z, obj);
    }

    public static ItemCollectCardRecordNoOpenBinding IL1Iii(View view, Object obj) {
        return (ItemCollectCardRecordNoOpenBinding) ViewDataBinding.bind(obj, view, R$layout.item_collect_card_record_no_open);
    }

    public static ItemCollectCardRecordNoOpenBinding bind(@NonNull View view) {
        return IL1Iii(view, DataBindingUtil.getDefaultComponent());
    }
}
