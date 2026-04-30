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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class FragmentEmailRegistLayoutBindingImpl extends FragmentEmailRegistLayoutBinding {

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public static final SparseIntArray f11386I;

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public static final ViewDataBinding.IncludedLayouts f11387LlLiLL = null;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public final LinearLayout f11388LIl;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public long f28522iI;

    public FragmentEmailRegistLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 14, f11387LlLiLL, f11386I));
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.f28522iI = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f28522iI != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f28522iI = 2L;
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
        m8476iILLL1((String) obj);
        return true;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f11386I = sparseIntArray;
        sparseIntArray.put(R$id.top_title_view, 1);
        sparseIntArray.put(R$id.title_top_view, 2);
        sparseIntArray.put(R$id.et_email, 3);
        sparseIntArray.put(R$id.et_email_vcode, 4);
        sparseIntArray.put(R$id.tv_send_vcode, 5);
        sparseIntArray.put(R$id.tv_email_regist_not_accept, 6);
        sparseIntArray.put(R$id.et_password_regist, 7);
        sparseIntArray.put(R$id.iv_password_show, 8);
        sparseIntArray.put(R$id.et_password_again, 9);
        sparseIntArray.put(R$id.iv_password_show_again, 10);
        sparseIntArray.put(R$id.tv_user_protocol, 11);
        sparseIntArray.put(R$id.ll_next, 12);
        sparseIntArray.put(R$id.tv_login, 13);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public FragmentEmailRegistLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        EditText editText = (EditText) objArr[3];
        EditText editText2 = (EditText) objArr[4];
        EditText editText3 = (EditText) objArr[9];
        EditText editText4 = (EditText) objArr[7];
        ImageView imageView = (ImageView) objArr[8];
        ImageView imageView2 = (ImageView) objArr[10];
        LinearLayout linearLayout = (LinearLayout) objArr[12];
        View view2 = (View) objArr[2];
        Object obj = objArr[1];
        super(dataBindingComponent, view, 0, editText, editText2, editText3, editText4, imageView, imageView2, linearLayout, view2, obj != null ? UicompTitleBarWhiteBgBinding.bind((View) obj) : null, (TextView) objArr[6], (TextView) objArr[13], (TextView) objArr[5], (TextView) objArr[11]);
        this.f28522iI = -1L;
        LinearLayout linearLayout2 = (LinearLayout) objArr[0];
        this.f11388LIl = linearLayout2;
        linearLayout2.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m8476iILLL1(String str) {
        this.f11381ili11 = str;
    }
}
