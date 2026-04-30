package com.novelah.storyon.databinding;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.databinding.adapters.ViewBindingAdapter;
import com.novelah.net.response.WordCard;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$id;
import com.novelah.util.databinding.BindingHelper;
import com.novelah.widget.RoundImageView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class ItemCollectCardRecordOpenBindingImpl extends ItemCollectCardRecordOpenBinding {

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public static final SparseIntArray f28595iIilII1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public static final ViewDataBinding.IncludedLayouts f11757li11 = null;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public long f11758ILLIi;

    public ItemCollectCardRecordOpenBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 8, f11757li11, f28595iIilII1));
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f11758ILLIi != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f11758ILLIi = 2L;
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
        mo8499iILLL1((WordCard) obj);
        return true;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f28595iIilII1 = sparseIntArray;
        sparseIntArray.put(R$id.rl_my_card_book_img, 7);
    }

    public ItemCollectCardRecordOpenBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (RoundImageView) objArr[2], (RelativeLayout) objArr[0], (RelativeLayout) objArr[1], (RelativeLayout) objArr[7], (TextView) objArr[5], (TextView) objArr[4], (TextView) objArr[6], (TextView) objArr[3]);
        this.f11758ILLIi = -1L;
        this.f11754ill.setTag(null);
        this.f11756.setTag(null);
        this.f11751L11.setTag(null);
        this.f11750IIiI.setTag(null);
        this.f11755lliiI1.setTag(null);
        this.f28594LLL.setTag(null);
        this.f11753iI1iI.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        long j;
        Drawable drawable;
        String str;
        String str2;
        int i;
        String str3;
        synchronized (this) {
            j = this.f11758ILLIi;
            this.f11758ILLIi = 0L;
        }
        WordCard wordCard = this.f11749I1L11L;
        long j2 = j & 3;
        String str4 = null;
        if (j2 != 0) {
            if (wordCard != null) {
                str4 = wordCard.cardCode;
                i = wordCard.giftStatus;
                str2 = wordCard.cardName;
                str3 = wordCard.itemImage;
            } else {
                i = 0;
                str2 = null;
                str3 = null;
            }
            boolean z = i == 0;
            z = i != 0;
            if (j2 != 0) {
                j |= z ? 8L : 4L;
            }
            drawable = ContextCompat.getDrawable(getRoot().getContext(), z ? R$drawable.bg_card_grey : R$drawable.bg_card_open);
            str = str4;
            str4 = str3;
        } else {
            drawable = null;
            str = null;
            str2 = null;
        }
        if ((j & 3) != 0) {
            BindingHelper.loadImage(this.f11754ill, str4);
            ViewBindingAdapter.setBackground(this.f11751L11, drawable);
            TextViewBindingAdapter.setText(this.f11750IIiI, str);
            BindingHelper.setGiftName(this.f11755lliiI1, wordCard);
            TextViewBindingAdapter.setText(this.f28594LLL, str2);
            com.novelah.util.databinding.DataBindingComponent.setVisibleOrGone(this.f11753iI1iI, z);
        }
    }

    @Override // com.novelah.storyon.databinding.ItemCollectCardRecordOpenBinding
    /* JADX INFO: renamed from: iI丨LLL1 */
    public void mo8499iILLL1(WordCard wordCard) {
        this.f11749I1L11L = wordCard;
        synchronized (this) {
            this.f11758ILLIi |= 1;
        }
        notifyPropertyChanged(2);
        super.requestRebind();
    }
}
