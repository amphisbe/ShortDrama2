package com.novelah.storyon.databinding;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.ViewBindingAdapter;
import com.novelah.net.response.WordCard;
import com.novelah.storyon.R$drawable;
import com.novelah.util.databinding.BindingHelper;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class ItemCollectCardRecordNoOpenBindingImpl extends ItemCollectCardRecordNoOpenBinding {

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public static final SparseIntArray f28593LLL = null;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public static final ViewDataBinding.IncludedLayouts f11747lliiI1 = null;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public long f11748IIiI;

    public ItemCollectCardRecordNoOpenBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 3, f11747lliiI1, f28593LLL));
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        long j;
        Drawable drawable;
        synchronized (this) {
            j = this.f11748IIiI;
            this.f11748IIiI = 0L;
        }
        WordCard wordCard = this.f11744LlIl;
        long j2 = j & 3;
        if (j2 != 0) {
            boolean z = (wordCard != null ? wordCard.giftStatus : 0) == 0;
            if (j2 != 0) {
                j |= z ? 8L : 4L;
            }
            drawable = AppCompatResources.getDrawable(this.f11746.getContext(), z ? R$drawable.bg_card_grey : R$drawable.bg_card_no_open);
        } else {
            drawable = null;
        }
        if ((j & 3) != 0) {
            ViewBindingAdapter.setBackground(this.f11746, drawable);
            BindingHelper.setGiftName(this.f11743L11, wordCard);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f11748IIiI != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f11748IIiI = 2L;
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
        mo8498iILLL1((WordCard) obj);
        return true;
    }

    public ItemCollectCardRecordNoOpenBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (RelativeLayout) objArr[0], (RelativeLayout) objArr[1], (TextView) objArr[2]);
        this.f11748IIiI = -1L;
        this.f11745ill.setTag(null);
        this.f11746.setTag(null);
        this.f11743L11.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // com.novelah.storyon.databinding.ItemCollectCardRecordNoOpenBinding
    /* JADX INFO: renamed from: iI丨LLL1 */
    public void mo8498iILLL1(WordCard wordCard) {
        this.f11744LlIl = wordCard;
        synchronized (this) {
            this.f11748IIiI |= 1;
        }
        notifyPropertyChanged(2);
        super.requestRebind();
    }
}
