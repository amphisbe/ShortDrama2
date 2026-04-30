package com.novelah.storyon.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LifecycleOwner;
import com.novelah.net.response.WordCard;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class ItemCollectCardRecordLayoutBindingImpl extends ItemCollectCardRecordLayoutBinding {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public static final SparseIntArray f11739I1L11L;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public static final ViewDataBinding.IncludedLayouts f11740iI1iI;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final ItemCollectCardRecordOpenBinding f11741IIiI;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public long f28592LLL;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final ItemCollectCardRecordNoOpenBinding f11742lliiI1;

    public ItemCollectCardRecordLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 5, f11740iI1iI, f11739I1L11L));
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        long j;
        boolean z;
        boolean z2;
        int i;
        boolean z3;
        synchronized (this) {
            j = this.f28592LLL;
            this.f28592LLL = 0L;
        }
        WordCard wordCard = this.f11736LlIl;
        long j2 = j & 3;
        if (j2 != 0) {
            if (wordCard != null) {
                i = wordCard.giftStatus;
                z3 = wordCard.mIsShowBack;
            } else {
                i = 0;
                z3 = false;
            }
            z = i == 0;
            z = !z3;
            boolean z4 = z3;
            z2 = z;
            z = z4;
        } else {
            z = false;
            z2 = false;
        }
        if (j2 != 0) {
            com.novelah.util.databinding.DataBindingComponent.setVisibleOrGone(this.f11741IIiI.getRoot(), z);
            this.f11741IIiI.mo8499iILLL1(wordCard);
            com.novelah.util.databinding.DataBindingComponent.setVisibleOrGone(this.f11742lliiI1.getRoot(), z);
            this.f11742lliiI1.mo8498iILLL1(wordCard);
            com.novelah.util.databinding.DataBindingComponent.setVisibleOrGone(this.f11735L11, z2);
        }
        ViewDataBinding.executeBindingsOn(this.f11741IIiI);
        ViewDataBinding.executeBindingsOn(this.f11742lliiI1);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                if (this.f28592LLL != 0) {
                    return true;
                }
                return this.f11741IIiI.hasPendingBindings() || this.f11742lliiI1.hasPendingBindings();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f28592LLL = 2L;
        }
        this.f11741IIiI.invalidateAll();
        this.f11742lliiI1.invalidateAll();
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
        m8497iILLL1((WordCard) obj);
        return true;
    }

    static {
        ViewDataBinding.IncludedLayouts includedLayouts = new ViewDataBinding.IncludedLayouts(5);
        f11740iI1iI = includedLayouts;
        includedLayouts.setIncludes(0, new String[]{"item_collect_card_record_open", "item_collect_card_record_no_open"}, new int[]{2, 3}, new int[]{R$layout.item_collect_card_record_open, R$layout.item_collect_card_record_no_open});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f11739I1L11L = sparseIntArray;
        sparseIntArray.put(R$id.bt_open_all, 4);
    }

    public ItemCollectCardRecordLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (Button) objArr[4], (FrameLayout) objArr[0], (FrameLayout) objArr[1]);
        this.f28592LLL = -1L;
        this.f11738.setTag(null);
        ItemCollectCardRecordOpenBinding itemCollectCardRecordOpenBinding = (ItemCollectCardRecordOpenBinding) objArr[2];
        this.f11741IIiI = itemCollectCardRecordOpenBinding;
        setContainedBinding(itemCollectCardRecordOpenBinding);
        ItemCollectCardRecordNoOpenBinding itemCollectCardRecordNoOpenBinding = (ItemCollectCardRecordNoOpenBinding) objArr[3];
        this.f11742lliiI1 = itemCollectCardRecordNoOpenBinding;
        setContainedBinding(itemCollectCardRecordNoOpenBinding);
        this.f11735L11.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m8497iILLL1(WordCard wordCard) {
        this.f11736LlIl = wordCard;
        synchronized (this) {
            this.f28592LLL |= 1;
        }
        notifyPropertyChanged(2);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void setLifecycleOwner(LifecycleOwner lifecycleOwner) {
        super.setLifecycleOwner(lifecycleOwner);
        this.f11741IIiI.setLifecycleOwner(lifecycleOwner);
        this.f11742lliiI1.setLifecycleOwner(lifecycleOwner);
    }
}
