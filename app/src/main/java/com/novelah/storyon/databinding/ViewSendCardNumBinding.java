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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class ViewSendCardNumBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final TextView f13033ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public CardRecordFragment.Header f13034;

    public static ViewSendCardNumBinding Ilil(LayoutInflater layoutInflater, Object obj) {
        return (ViewSendCardNumBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.view_send_card_num, null, false, obj);
    }

    @NonNull
    public static ViewSendCardNumBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return I1I(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ViewSendCardNumBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return Ilil(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public ViewSendCardNumBinding(Object obj, View view, int i, TextView textView) {
        super(obj, view, i);
        this.f13033ill = textView;
    }

    public static ViewSendCardNumBinding I1I(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ViewSendCardNumBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.view_send_card_num, viewGroup, z, obj);
    }

    public static ViewSendCardNumBinding IL1Iii(View view, Object obj) {
        return (ViewSendCardNumBinding) ViewDataBinding.bind(obj, view, R$layout.view_send_card_num);
    }

    public static ViewSendCardNumBinding bind(@NonNull View view) {
        return IL1Iii(view, DataBindingUtil.getDefaultComponent());
    }
}
