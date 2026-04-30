package com.novelah.storyon.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import com.novelah.page.wordCollectTask.record.CardRecordFragment;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class ViewReceiveCardBindingImpl extends ViewReceiveCardBinding {

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public static final SparseIntArray f28853LLL = null;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public static final ViewDataBinding.IncludedLayouts f13023lliiI1 = null;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public long f13024IIiI;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final RelativeLayout f13025LlIl;

    public ViewReceiveCardBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 3, f13023lliiI1, f28853LLL));
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        long j;
        String cardSend;
        String cardReceived;
        synchronized (this) {
            j = this.f13024IIiI;
            this.f13024IIiI = 0L;
        }
        CardRecordFragment.Header header = this.f13020L11;
        long j2 = j & 3;
        if (j2 == 0 || header == null) {
            cardSend = null;
            cardReceived = null;
        } else {
            cardSend = header.getCardSend();
            cardReceived = header.getCardReceived();
        }
        if (j2 != 0) {
            TextViewBindingAdapter.setText(this.f13021ill, cardReceived);
            TextViewBindingAdapter.setText(this.f13022, cardSend);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f13024IIiI != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f13024IIiI = 2L;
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
        m8512iILLL1((CardRecordFragment.Header) obj);
        return true;
    }

    public ViewReceiveCardBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TextView) objArr[1], (TextView) objArr[2]);
        this.f13024IIiI = -1L;
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.f13025LlIl = relativeLayout;
        relativeLayout.setTag(null);
        this.f13021ill.setTag(null);
        this.f13022.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m8512iILLL1(CardRecordFragment.Header header) {
        this.f13020L11 = header;
        synchronized (this) {
            this.f13024IIiI |= 1;
        }
        notifyPropertyChanged(2);
        super.requestRebind();
    }
}
