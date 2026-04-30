package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.novelah.page.wordCollectTask.record.CardRecordFragment;
import com.novelah.storyon.R$layout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public abstract class ViewReceiveCardBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public CardRecordFragment.Header f13020L11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final TextView f13021ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final TextView f13022;

    public static ViewReceiveCardBinding Ilil(LayoutInflater layoutInflater, Object obj) {
        return (ViewReceiveCardBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.view_receive_card, null, false, obj);
    }

    @NonNull
    public static ViewReceiveCardBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return I1I(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ViewReceiveCardBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return Ilil(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public ViewReceiveCardBinding(Object obj, View view, int i, TextView textView, TextView textView2) {
        super(obj, view, i);
        this.f13021ill = textView;
        this.f13022 = textView2;
    }

    public static ViewReceiveCardBinding I1I(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ViewReceiveCardBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.view_receive_card, viewGroup, z, obj);
    }

    public static ViewReceiveCardBinding IL1Iii(View view, Object obj) {
        return (ViewReceiveCardBinding) ViewDataBinding.bind(obj, view, R$layout.view_receive_card);
    }

    public static ViewReceiveCardBinding bind(@NonNull View view) {
        return IL1Iii(view, DataBindingUtil.getDefaultComponent());
    }
}
