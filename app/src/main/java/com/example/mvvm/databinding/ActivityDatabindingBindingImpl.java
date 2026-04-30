package com.example.mvvm.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.example.mvvm.R$id;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class ActivityDatabindingBindingImpl extends ActivityDatabindingBinding {

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public static final ViewDataBinding.IncludedLayouts f25038LLL = null;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public static final SparseIntArray f4723iI1iI;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final ConstraintLayout f4724IIiI;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public long f4725lliiI1;

    public ActivityDatabindingBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 5, f25038LLL, f4723iI1iI));
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.f4725lliiI1 = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f4725lliiI1 != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f4725lliiI1 = 1L;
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
        f4723iI1iI = sparseIntArray;
        sparseIntArray.put(R$id.ed_username, 1);
        sparseIntArray.put(R$id.et_password_regist, 2);
        sparseIntArray.put(R$id.btnLogin, 3);
        sparseIntArray.put(R$id.loading, 4);
    }

    public ActivityDatabindingBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (Button) objArr[3], (EditText) objArr[1], (EditText) objArr[2], (ProgressBar) objArr[4]);
        this.f4725lliiI1 = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f4724IIiI = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
