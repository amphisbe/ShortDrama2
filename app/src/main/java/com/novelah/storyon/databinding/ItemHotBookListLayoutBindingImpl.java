package com.novelah.storyon.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import com.novelah.net.response.NovelBean;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$string;
import com.novelah.util.databinding.BindingHelper;
import com.novelah.widget.ExposureLayout;
import com.novelah.widget.RoundImageView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class ItemHotBookListLayoutBindingImpl extends ItemHotBookListLayoutBinding {

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public static final SparseIntArray f28635i1;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public static final ViewDataBinding.IncludedLayouts f28636iIilII1 = null;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public long f11918li11;

    public ItemHotBookListLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 9, f28636iIilII1, f28635i1));
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        long j;
        String str;
        String str2;
        String name;
        String author;
        int i;
        String str3;
        String photo;
        String str4;
        boolean z = false;
        synchronized (this) {
            j = this.f11918li11;
            this.f11918li11 = 0L;
        }
        NovelBean novelBean = this.f11911ILLIi;
        long j2 = j & 3;
        String str5 = null;
        if (j2 != 0) {
            if (novelBean != null) {
                str5 = novelBean.chapterNo;
                str3 = novelBean.chapterTitle;
                photo = novelBean.getPhoto();
                i = novelBean.contractOnlyOne;
                str4 = novelBean.openTime;
                author = novelBean.getAuthor();
                name = novelBean.getName();
            } else {
                i = 0;
                str3 = null;
                photo = null;
                name = null;
                str4 = null;
                author = null;
            }
            String string = this.f28634LLL.getResources().getString(R$string.update_to_chapter, str5);
            boolean z2 = i == 1;
            str2 = this.f11909I1L11L.getResources().getString(R$string.update_time) + ": " + str4;
            z = z2;
            str = (string + "  ") + str3;
            str5 = photo;
        } else {
            str = null;
            str2 = null;
            name = null;
            author = null;
        }
        if (j2 != 0) {
            BindingHelper.loadImage(this.f11917, str5);
            com.novelah.util.databinding.DataBindingComponent.setVisibleOrGone(this.f11912L11, z);
            TextViewBindingAdapter.setText(this.f11916lliiI1, author);
            TextViewBindingAdapter.setText(this.f28634LLL, str);
            TextViewBindingAdapter.setText(this.f11914iI1iI, name);
            this.f11909I1L11L.setText(str2);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f11918li11 != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f11918li11 = 2L;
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
        m8501iILLL1((NovelBean) obj);
        return true;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f28635i1 = sparseIntArray;
        sparseIntArray.put(R$id.rl_center, 7);
        sparseIntArray.put(R$id.ll_auther, 8);
    }

    public ItemHotBookListLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ExposureLayout) objArr[0], (RoundImageView) objArr[1], (ImageView) objArr[2], (LinearLayout) objArr[8], (RelativeLayout) objArr[7], (TextView) objArr[6], (TextView) objArr[4], (TextView) objArr[3], (TextView) objArr[5]);
        this.f11918li11 = -1L;
        this.f11915ill.setTag(null);
        this.f11917.setTag(null);
        this.f11912L11.setTag(null);
        this.f11916lliiI1.setTag(null);
        this.f28634LLL.setTag(null);
        this.f11914iI1iI.setTag(null);
        this.f11909I1L11L.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m8501iILLL1(NovelBean novelBean) {
        this.f11911ILLIi = novelBean;
        synchronized (this) {
            this.f11918li11 |= 1;
        }
        notifyPropertyChanged(2);
        super.requestRebind();
    }
}
