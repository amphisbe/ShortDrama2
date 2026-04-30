package com.novelah.storyon.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.novelah.storyon.R$id;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class LanguageChooseLayoutBindingImpl extends LanguageChooseLayoutBinding {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public static final ViewDataBinding.IncludedLayouts f12489IIiI = null;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public static final SparseIntArray f12490lliiI1;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final UicompTitleBarWhiteBgBinding f12491L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public long f12492LlIl;

    public LanguageChooseLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 3, f12489IIiI, f12490lliiI1));
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.f12492LlIl = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f12492LlIl != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f12492LlIl = 1L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        return true;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f12490lliiI1 = sparseIntArray;
        sparseIntArray.put(R$id.language_choose_recycler, 2);
    }

    public LanguageChooseLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (RecyclerView) objArr[2], (LinearLayout) objArr[0]);
        this.f12492LlIl = -1L;
        Object obj = objArr[1];
        this.f12491L11 = obj != null ? UicompTitleBarWhiteBgBinding.bind((View) obj) : null;
        this.f12488.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
