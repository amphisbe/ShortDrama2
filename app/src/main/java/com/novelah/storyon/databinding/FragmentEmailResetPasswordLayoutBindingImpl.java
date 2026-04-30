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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class FragmentEmailResetPasswordLayoutBindingImpl extends FragmentEmailResetPasswordLayoutBinding {

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public static final ViewDataBinding.IncludedLayouts f11411I = null;

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public static final SparseIntArray f11412iiIIi11;

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public long f11413LlLiLL;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public final LinearLayout f28528iI;

    public FragmentEmailResetPasswordLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 15, f11411I, f11412iiIIi11));
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.f11413LlLiLL = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f11413LlLiLL != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f11413LlLiLL = 2L;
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
        m8478iILLL1((String) obj);
        return true;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f11412iiIIi11 = sparseIntArray;
        sparseIntArray.put(R$id.top_title_view, 1);
        sparseIntArray.put(R$id.title_top_view, 2);
        sparseIntArray.put(R$id.tv_email_send_completed, 3);
        sparseIntArray.put(R$id.tv_email_address, 4);
        sparseIntArray.put(R$id.et_email_vcode, 5);
        sparseIntArray.put(R$id.tv_send_vcode, 6);
        sparseIntArray.put(R$id.tv_email_regist_not_accept, 7);
        sparseIntArray.put(R$id.et_password, 8);
        sparseIntArray.put(R$id.iv_password_show, 9);
        sparseIntArray.put(R$id.et_password_again, 10);
        sparseIntArray.put(R$id.iv_password_show_again, 11);
        sparseIntArray.put(R$id.tv_user_protocol, 12);
        sparseIntArray.put(R$id.ll_next, 13);
        sparseIntArray.put(R$id.tv_login, 14);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public FragmentEmailResetPasswordLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        EditText editText = (EditText) objArr[5];
        EditText editText2 = (EditText) objArr[8];
        EditText editText3 = (EditText) objArr[10];
        ImageView imageView = (ImageView) objArr[9];
        ImageView imageView2 = (ImageView) objArr[11];
        LinearLayout linearLayout = (LinearLayout) objArr[13];
        View view2 = (View) objArr[2];
        Object obj = objArr[1];
        super(dataBindingComponent, view, 0, editText, editText2, editText3, imageView, imageView2, linearLayout, view2, obj != null ? UicompTitleBarWhiteBgBinding.bind((View) obj) : null, (TextView) objArr[4], (TextView) objArr[7], (TextView) objArr[3], (TextView) objArr[14], (TextView) objArr[6], (TextView) objArr[12]);
        this.f11413LlLiLL = -1L;
        LinearLayout linearLayout2 = (LinearLayout) objArr[0];
        this.f28528iI = linearLayout2;
        linearLayout2.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m8478iILLL1(String str) {
        this.f11403LIl = str;
    }
}
