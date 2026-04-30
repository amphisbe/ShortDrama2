package com.novelah.storyon.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import com.novelah.net.response.GetNovelShareUrlResp;
import com.novelah.util.databinding.BindingHelper;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class ItemHomeReadShareBindingImpl extends ItemHomeReadShareBinding {

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public static final SparseIntArray f28618LLL = null;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public static final ViewDataBinding.IncludedLayouts f11871lliiI1 = null;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public long f11872IIiI;

    public ItemHomeReadShareBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 3, f11871lliiI1, f28618LLL));
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        long j;
        String str;
        String str2;
        synchronized (this) {
            j = this.f11872IIiI;
            this.f11872IIiI = 0L;
        }
        GetNovelShareUrlResp.Origin origin = this.f11868LlIl;
        long j2 = j & 3;
        if (j2 == 0 || origin == null) {
            str = null;
            str2 = null;
        } else {
            str = origin.originName;
            str2 = origin.originCode;
        }
        if (j2 != 0) {
            BindingHelper.loadImage(this.f11869ill, str2);
            TextViewBindingAdapter.setText(this.f11867L11, str);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f11872IIiI != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f11872IIiI = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        if (2 != i) {
            return false;
        }
        m8500iILLL1((GetNovelShareUrlResp.Origin) obj);
        return true;
    }

    public ItemHomeReadShareBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ImageView) objArr[1], (LinearLayout) objArr[0], (TextView) objArr[2]);
        this.f11872IIiI = -1L;
        this.f11869ill.setTag(null);
        this.f11870.setTag(null);
        this.f11867L11.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m8500iILLL1(GetNovelShareUrlResp.Origin origin) {
        this.f11868LlIl = origin;
        synchronized (this) {
            this.f11872IIiI |= 1;
        }
        notifyPropertyChanged(2);
        super.requestRebind();
    }
}
