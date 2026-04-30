package com.novelah.storyon.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.novelah.storyon.R$id;
import com.novelah.widget.RoundImageView;
import com.novelah.widget.expandText.ExpandTextView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class ActivityAuthorLayoutBindingImpl extends ActivityAuthorLayoutBinding {

    /* JADX INFO: renamed from: iIl1il丨, reason: contains not printable characters */
    public static final SparseIntArray f10156iIl1il;

    /* JADX INFO: renamed from: 丨i1丨1丨LL, reason: contains not printable characters */
    public static final ViewDataBinding.IncludedLayouts f10157i11LL = null;

    /* JADX INFO: renamed from: ill1LI1l, reason: collision with root package name */
    public final RelativeLayout f28233ill1LI1l;

    /* JADX INFO: renamed from: lIIiIlL丨, reason: contains not printable characters */
    public long f10158lIIiIlL;

    public ActivityAuthorLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 26, f10157i11LL, f10156iIl1il));
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.f10158lIIiIlL = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f10158lIIiIlL != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f10158lIIiIlL = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        if (1 != i) {
            return false;
        }
        m8440iILLL1((String) obj);
        return true;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f10156iIl1il = sparseIntArray;
        sparseIntArray.put(R$id.fl_content, 1);
        sparseIntArray.put(R$id.nestedScrollView, 2);
        sparseIntArray.put(R$id.rl_top, 3);
        sparseIntArray.put(R$id.ll_top, 4);
        sparseIntArray.put(R$id.f28221ll, 5);
        sparseIntArray.put(R$id.rl, 6);
        sparseIntArray.put(R$id.iv_avatar, 7);
        sparseIntArray.put(R$id.tv_name, 8);
        sparseIntArray.put(R$id.tv_funs, 9);
        sparseIntArray.put(R$id.rl_follow, 10);
        sparseIntArray.put(R$id.iv, 11);
        sparseIntArray.put(R$id.tv_follow, 12);
        sparseIntArray.put(R$id.tv_summary, 13);
        sparseIntArray.put(R$id.linearLayout, 14);
        sparseIntArray.put(R$id.tv_number, 15);
        sparseIntArray.put(R$id.recycler_view, 16);
        sparseIntArray.put(R$id.rlBottom, 17);
        sparseIntArray.put(R$id.iv_null, 18);
        sparseIntArray.put(R$id.tv_null, 19);
        sparseIntArray.put(R$id.rl_title, 20);
        sparseIntArray.put(R$id.ll_back, 21);
        sparseIntArray.put(R$id.iv_back, 22);
        sparseIntArray.put(R$id.tv_title, 23);
        sparseIntArray.put(R$id.ll_share, 24);
        sparseIntArray.put(R$id.iv_top_more, 25);
    }

    public ActivityAuthorLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (FrameLayout) objArr[1], (ImageView) objArr[11], (RoundImageView) objArr[7], (ImageView) objArr[22], (ImageView) objArr[18], (ImageView) objArr[25], (LinearLayout) objArr[14], (RelativeLayout) objArr[5], (LinearLayout) objArr[21], (LinearLayout) objArr[24], (RelativeLayout) objArr[4], (NestedScrollView) objArr[2], (RecyclerView) objArr[16], (RelativeLayout) objArr[6], (RelativeLayout) objArr[17], (RelativeLayout) objArr[10], (RelativeLayout) objArr[20], (RelativeLayout) objArr[3], (TextView) objArr[12], (TextView) objArr[9], (TextView) objArr[8], (TextView) objArr[19], (TextView) objArr[15], (ExpandTextView) objArr[13], (TextView) objArr[23]);
        this.f10158lIIiIlL = -1L;
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.f28233ill1LI1l = relativeLayout;
        relativeLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m8440iILLL1(String str) {
        this.f28225I1IILIIL = str;
    }
}
