package com.novelah.storyon.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.novelah.storyon.R$id;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class FragmentEmailFindLayoutBindingImpl extends FragmentEmailFindLayoutBinding {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public static final ViewDataBinding.IncludedLayouts f11360I1L11L = null;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public static final SparseIntArray f11361ILLIi;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final LinearLayout f28514LLL;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public long f11362iI1iI;

    public FragmentEmailFindLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 6, f11360I1L11L, f11361ILLIi));
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.f11362iI1iI = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f11362iI1iI != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f11362iI1iI = 2L;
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
        m8474iILLL1((String) obj);
        return true;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f11361ILLIi = sparseIntArray;
        sparseIntArray.put(R$id.top_title_view, 1);
        sparseIntArray.put(R$id.title_top_view, 2);
        sparseIntArray.put(R$id.et_email, 3);
        sparseIntArray.put(R$id.ll_email_find, 4);
        sparseIntArray.put(R$id.tv_login, 5);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public FragmentEmailFindLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        EditText editText = (EditText) objArr[3];
        LinearLayout linearLayout = (LinearLayout) objArr[4];
        View view2 = (View) objArr[2];
        Object obj = objArr[1];
        super(dataBindingComponent, view, 0, editText, linearLayout, view2, obj != null ? UicompTitleBarWhiteBgBinding.bind((View) obj) : null, (TextView) objArr[5]);
        this.f11362iI1iI = -1L;
        LinearLayout linearLayout2 = (LinearLayout) objArr[0];
        this.f28514LLL = linearLayout2;
        linearLayout2.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m8474iILLL1(String str) {
        this.f11358lliiI1 = str;
    }
}
