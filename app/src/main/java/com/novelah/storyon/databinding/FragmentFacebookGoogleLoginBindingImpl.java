package com.novelah.storyon.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.novelah.storyon.R$id;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class FragmentFacebookGoogleLoginBindingImpl extends FragmentFacebookGoogleLoginBinding {

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public static final SparseIntArray f28537i1;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public static final ViewDataBinding.IncludedLayouts f28538iIilII1 = null;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final LinearLayout f11439ILLIi;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public long f11440li11;

    public FragmentFacebookGoogleLoginBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 9, f28538iIilII1, f28537i1));
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.f11440li11 = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f11440li11 != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f11440li11 = 2L;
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
        m8480iILLL1((String) obj);
        return true;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f28537i1 = sparseIntArray;
        sparseIntArray.put(R$id.top_title_view, 1);
        sparseIntArray.put(R$id.title_top_view, 2);
        sparseIntArray.put(R$id.ll_google_login_top, 3);
        sparseIntArray.put(R$id.v_center, 4);
        sparseIntArray.put(R$id.ll_login_facebook, 5);
        sparseIntArray.put(R$id.ll_login_google, 6);
        sparseIntArray.put(R$id.tv_go_to_email_login, 7);
        sparseIntArray.put(R$id.tv_user_protocol, 8);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public FragmentFacebookGoogleLoginBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        LinearLayout linearLayout = (LinearLayout) objArr[3];
        LinearLayout linearLayout2 = (LinearLayout) objArr[5];
        LinearLayout linearLayout3 = (LinearLayout) objArr[6];
        View view2 = (View) objArr[2];
        Object obj = objArr[1];
        super(dataBindingComponent, view, 0, linearLayout, linearLayout2, linearLayout3, view2, obj != null ? UicompTitleBarWhiteBgBinding.bind((View) obj) : null, (TextView) objArr[7], (TextView) objArr[8], (View) objArr[4]);
        this.f11440li11 = -1L;
        LinearLayout linearLayout4 = (LinearLayout) objArr[0];
        this.f11439ILLIi = linearLayout4;
        linearLayout4.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m8480iILLL1(String str) {
        this.f11431I1L11L = str;
    }
}
