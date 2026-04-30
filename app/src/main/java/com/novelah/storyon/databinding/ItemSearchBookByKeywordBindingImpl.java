package com.novelah.storyon.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.novelah.net.response.ShortVideoPlay;
import com.novelah.storyon.R$id;
import com.novelah.util.databinding.BindingHelper;
import com.novelah.widget.RoundImageView;
import com.novelah.widget.TagView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class ItemSearchBookByKeywordBindingImpl extends ItemSearchBookByKeywordBinding {

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public static final ViewDataBinding.IncludedLayouts f12176LIl = null;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public static final SparseIntArray f28707iI;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public long f12177ili11;

    public ItemSearchBookByKeywordBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 12, f12176LIl, f28707iI));
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        long j;
        synchronized (this) {
            j = this.f12177ili11;
            this.f12177ili11 = 0L;
        }
        ShortVideoPlay shortVideoPlay = this.f28705i1;
        long j2 = j & 3;
        String photo = (j2 == 0 || shortVideoPlay == null) ? null : shortVideoPlay.getPhoto();
        if (j2 != 0) {
            BindingHelper.loadImage(this.f12172ill, photo);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f12177ili11 != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f12177ili11 = 2L;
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
        m8504iILLL1((ShortVideoPlay) obj);
        return true;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f28707iI = sparseIntArray;
        sparseIntArray.put(R$id.tv_video_count, 2);
        sparseIntArray.put(R$id.ll_auther, 3);
        sparseIntArray.put(R$id.tv_bookauthor, 4);
        sparseIntArray.put(R$id.ll_tag, 5);
        sparseIntArray.put(R$id.tv_state_serialization, 6);
        sparseIntArray.put(R$id.tv_state_free, 7);
        sparseIntArray.put(R$id.tv_state_end, 8);
        sparseIntArray.put(R$id.tagView, 9);
        sparseIntArray.put(R$id.tv_bookname, 10);
        sparseIntArray.put(R$id.tv_bookdesc, 11);
    }

    public ItemSearchBookByKeywordBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (RoundImageView) objArr[1], (LinearLayout) objArr[3], (LinearLayout) objArr[0], (LinearLayout) objArr[5], (TagView) objArr[9], (TextView) objArr[4], (TextView) objArr[11], (TextView) objArr[10], (TextView) objArr[8], (TextView) objArr[7], (TextView) objArr[6], (TextView) objArr[2]);
        this.f12177ili11 = -1L;
        this.f12172ill.setTag(null);
        this.f12169L11.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m8504iILLL1(ShortVideoPlay shortVideoPlay) {
        this.f28705i1 = shortVideoPlay;
        synchronized (this) {
            this.f12177ili11 |= 1;
        }
        notifyPropertyChanged(2);
        super.requestRebind();
    }
}
