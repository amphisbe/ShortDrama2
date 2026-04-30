package com.novelah.storyon.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.novelah.storyon.R$id;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class ActivityErrorRewardedLayoutBindingImpl extends ActivityErrorRewardedLayoutBinding {

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public static final SparseIntArray f10264LlLiLL;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public static final ViewDataBinding.IncludedLayouts f28269iI = null;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public long f10265LIl;

    public ActivityErrorRewardedLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 13, f28269iI, f10264LlLiLL));
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.f10265LIl = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f10265LIl != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f10265LIl = 2L;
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
        m8448iILLL1((String) obj);
        return true;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f10264LlLiLL = sparseIntArray;
        sparseIntArray.put(R$id.top_title_view, 1);
        sparseIntArray.put(R$id.fl_article_list, 2);
        sparseIntArray.put(R$id.tv_original_content_tip, 3);
        sparseIntArray.put(R$id.tv_original_content, 4);
        sparseIntArray.put(R$id.v_original_split, 5);
        sparseIntArray.put(R$id.ll_copy_original, 6);
        sparseIntArray.put(R$id.tv_correct_tip, 7);
        sparseIntArray.put(R$id.tv_copy_original, 8);
        sparseIntArray.put(R$id.et_you_content, 9);
        sparseIntArray.put(R$id.tv_submit_content, 10);
        sparseIntArray.put(R$id.tv_tip_improve_quality_content, 11);
        sparseIntArray.put(R$id.tv_tip_improve_quality_content_next, 12);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ActivityErrorRewardedLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        EditText editText = (EditText) objArr[9];
        RelativeLayout relativeLayout = (RelativeLayout) objArr[2];
        LinearLayout linearLayout = (LinearLayout) objArr[6];
        LinearLayout linearLayout2 = (LinearLayout) objArr[0];
        Object obj = objArr[1];
        super(dataBindingComponent, view, 0, editText, relativeLayout, linearLayout, linearLayout2, obj != null ? UicompTitleBarWhiteBgHomeBinding.bind((View) obj) : null, (TextView) objArr[8], (TextView) objArr[7], (TextView) objArr[4], (TextView) objArr[3], (TextView) objArr[10], (TextView) objArr[11], (TextView) objArr[12], (View) objArr[5]);
        this.f10265LIl = -1L;
        this.f10257LlIl.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m8448iILLL1(String str) {
        this.f10259ili11 = str;
    }
}
