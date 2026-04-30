package com.novelah.storyon.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.novelah.storyon.R$id;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class FragmentEmailLoginLayoutBindingImpl extends FragmentEmailLoginLayoutBinding {

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public static final ViewDataBinding.IncludedLayouts f11373LIl = null;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public static final SparseIntArray f28517iI;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public final LinearLayout f28518i1;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public long f11374ili11;

    public FragmentEmailLoginLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 12, f11373LIl, f28517iI));
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.f11374ili11 = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f11374ili11 != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f11374ili11 = 2L;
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
        m8475iILLL1((String) obj);
        return true;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f28517iI = sparseIntArray;
        sparseIntArray.put(R$id.top_title_view, 1);
        sparseIntArray.put(R$id.title_top_view, 2);
        sparseIntArray.put(R$id.et_phone_email, 3);
        sparseIntArray.put(R$id.et_password, 4);
        sparseIntArray.put(R$id.iv_password_show, 5);
        sparseIntArray.put(R$id.tv_forgot_password, 6);
        sparseIntArray.put(R$id.ll_code_login, 7);
        sparseIntArray.put(R$id.tv_login, 8);
        sparseIntArray.put(R$id.ll_regist, 9);
        sparseIntArray.put(R$id.tv_creat_user, 10);
        sparseIntArray.put(R$id.tv_user_protocol, 11);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public FragmentEmailLoginLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        EditText editText = (EditText) objArr[4];
        EditText editText2 = (EditText) objArr[3];
        ImageView imageView = (ImageView) objArr[5];
        LinearLayout linearLayout = (LinearLayout) objArr[7];
        LinearLayout linearLayout2 = (LinearLayout) objArr[9];
        View view2 = (View) objArr[2];
        Object obj = objArr[1];
        super(dataBindingComponent, view, 0, editText, editText2, imageView, linearLayout, linearLayout2, view2, obj != null ? UicompTitleBarWhiteBgBinding.bind((View) obj) : null, (TextView) objArr[10], (TextView) objArr[6], (TextView) objArr[8], (TextView) objArr[11]);
        this.f11374ili11 = -1L;
        LinearLayout linearLayout3 = (LinearLayout) objArr[0];
        this.f28518i1 = linearLayout3;
        linearLayout3.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m8475iILLL1(String str) {
        this.f28516iIilII1 = str;
    }
}
