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
public class ViewSendCardNumBindingImpl extends ViewSendCardNumBinding {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public static final ViewDataBinding.IncludedLayouts f13035IIiI = null;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public static final SparseIntArray f13036lliiI1 = null;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final RelativeLayout f13037L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public long f13038LlIl;

    public ViewSendCardNumBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 2, f13035IIiI, f13036lliiI1));
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        long j;
        synchronized (this) {
            j = this.f13038LlIl;
            this.f13038LlIl = 0L;
        }
        CardRecordFragment.Header header = this.f13034;
        long j2 = j & 3;
        String cardSend = (j2 == 0 || header == null) ? null : header.getCardSend();
        if (j2 != 0) {
            TextViewBindingAdapter.setText(this.f13033ill, cardSend);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f13038LlIl != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f13038LlIl = 2L;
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
        m8513iILLL1((CardRecordFragment.Header) obj);
        return true;
    }

    public ViewSendCardNumBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TextView) objArr[1]);
        this.f13038LlIl = -1L;
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.f13037L11 = relativeLayout;
        relativeLayout.setTag(null);
        this.f13033ill.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m8513iILLL1(CardRecordFragment.Header header) {
        this.f13034 = header;
        synchronized (this) {
            this.f13038LlIl |= 1;
        }
        notifyPropertyChanged(2);
        super.requestRebind();
    }
}
