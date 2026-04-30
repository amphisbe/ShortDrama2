package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.novelah.net.response.WordCard;
import com.novelah.storyon.R$layout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public abstract class ItemCollectCardRecordLayoutBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final FrameLayout f11735L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public WordCard f11736LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final Button f11737ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final FrameLayout f11738;

    public static ItemCollectCardRecordLayoutBinding Ilil(LayoutInflater layoutInflater, Object obj) {
        return (ItemCollectCardRecordLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.item_collect_card_record_layout, null, false, obj);
    }

    @NonNull
    public static ItemCollectCardRecordLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return I1I(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ItemCollectCardRecordLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return Ilil(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public ItemCollectCardRecordLayoutBinding(Object obj, View view, int i, Button button, FrameLayout frameLayout, FrameLayout frameLayout2) {
        super(obj, view, i);
        this.f11737ill = button;
        this.f11738 = frameLayout;
        this.f11735L11 = frameLayout2;
    }

    public static ItemCollectCardRecordLayoutBinding I1I(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ItemCollectCardRecordLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.item_collect_card_record_layout, viewGroup, z, obj);
    }

    public static ItemCollectCardRecordLayoutBinding IL1Iii(View view, Object obj) {
        return (ItemCollectCardRecordLayoutBinding) ViewDataBinding.bind(obj, view, R$layout.item_collect_card_record_layout);
    }

    public static ItemCollectCardRecordLayoutBinding bind(@NonNull View view) {
        return IL1Iii(view, DataBindingUtil.getDefaultComponent());
    }
}
