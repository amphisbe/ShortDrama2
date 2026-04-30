package com.novelah.storyon.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.novelah.storyon.R$id;
import com.novelah.widget.CircleImageView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class ActivityUserInfoLayoutBindingImpl extends ActivityUserInfoLayoutBinding {

    /* JADX INFO: renamed from: LII, reason: collision with root package name */
    public static final SparseIntArray f28373LII;

    /* JADX INFO: renamed from: 丨1丨iIl, reason: contains not printable characters */
    public static final ViewDataBinding.IncludedLayouts f105401iIl = null;

    /* JADX INFO: renamed from: ILI1Ll, reason: collision with root package name */
    public final LinearLayout f28374ILI1Ll;

    /* JADX INFO: renamed from: l丨, reason: contains not printable characters */
    public long f10541l;

    public ActivityUserInfoLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 38, f105401iIl, f28373LII));
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.f10541l = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f10541l != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f10541l = 2L;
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
        m8463iILLL1((String) obj);
        return true;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f28373LII = sparseIntArray;
        sparseIntArray.put(R$id.top_title_view, 2);
        sparseIntArray.put(R$id.fl_content, 3);
        sparseIntArray.put(R$id.ll_nickname, 4);
        sparseIntArray.put(R$id.tv_nickname, 5);
        sparseIntArray.put(R$id.iv_nickname, 6);
        sparseIntArray.put(R$id.ll_connectData, 7);
        sparseIntArray.put(R$id.civ_userphoto, 8);
        sparseIntArray.put(R$id.ll_gender, 9);
        sparseIntArray.put(R$id.iv_sex, 10);
        sparseIntArray.put(R$id.tv_gender, 11);
        sparseIntArray.put(R$id.ll_birthday, 12);
        sparseIntArray.put(R$id.tv_birthday, 13);
        sparseIntArray.put(R$id.ll_modifycountryurl, 14);
        sparseIntArray.put(R$id.tv_country, 15);
        sparseIntArray.put(R$id.tv_country_note_userinfo, 16);
        sparseIntArray.put(R$id.ll_bingphone, 17);
        sparseIntArray.put(R$id.iv_mobile_lock, 18);
        sparseIntArray.put(R$id.tv_mobile, 19);
        sparseIntArray.put(R$id.iv_mobile_right, 20);
        sparseIntArray.put(R$id.v_line_bind_phone, 21);
        sparseIntArray.put(R$id.ll_bindemail, 22);
        sparseIntArray.put(R$id.iv_email_lock, 23);
        sparseIntArray.put(R$id.tv_email, 24);
        sparseIntArray.put(R$id.iv_email_right, 25);
        sparseIntArray.put(R$id.v_line_bind_email, 26);
        sparseIntArray.put(R$id.ll_google_bind, 27);
        sparseIntArray.put(R$id.iv_google_lock, 28);
        sparseIntArray.put(R$id.tv_google, 29);
        sparseIntArray.put(R$id.iv_google_right, 30);
        sparseIntArray.put(R$id.ll_facebook_bind, 31);
        sparseIntArray.put(R$id.iv_facebook_lock, 32);
        sparseIntArray.put(R$id.tv_faceboobk, 33);
        sparseIntArray.put(R$id.iv_facebook_right, 34);
        sparseIntArray.put(R$id.ll_un_register, 35);
        sparseIntArray.put(R$id.ll_login_show, 36);
        sparseIntArray.put(R$id.tv_logout, 37);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ActivityUserInfoLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        CircleImageView circleImageView = (CircleImageView) objArr[8];
        FrameLayout frameLayout = (FrameLayout) objArr[3];
        ImageView imageView = (ImageView) objArr[23];
        ImageView imageView2 = (ImageView) objArr[25];
        ImageView imageView3 = (ImageView) objArr[32];
        ImageView imageView4 = (ImageView) objArr[34];
        ImageView imageView5 = (ImageView) objArr[28];
        ImageView imageView6 = (ImageView) objArr[30];
        ImageView imageView7 = (ImageView) objArr[18];
        ImageView imageView8 = (ImageView) objArr[20];
        ImageView imageView9 = (ImageView) objArr[6];
        ImageView imageView10 = (ImageView) objArr[10];
        LinearLayout linearLayout = (LinearLayout) objArr[22];
        LinearLayout linearLayout2 = (LinearLayout) objArr[17];
        LinearLayout linearLayout3 = (LinearLayout) objArr[12];
        LinearLayout linearLayout4 = (LinearLayout) objArr[7];
        LinearLayout linearLayout5 = (LinearLayout) objArr[31];
        LinearLayout linearLayout6 = (LinearLayout) objArr[9];
        LinearLayout linearLayout7 = (LinearLayout) objArr[27];
        LinearLayout linearLayout8 = (LinearLayout) objArr[36];
        LinearLayout linearLayout9 = (LinearLayout) objArr[14];
        LinearLayout linearLayout10 = (LinearLayout) objArr[4];
        LinearLayout linearLayout11 = (LinearLayout) objArr[35];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        Object obj = objArr[2];
        super(dataBindingComponent, view, 0, circleImageView, frameLayout, imageView, imageView2, imageView3, imageView4, imageView5, imageView6, imageView7, imageView8, imageView9, imageView10, linearLayout, linearLayout2, linearLayout3, linearLayout4, linearLayout5, linearLayout6, linearLayout7, linearLayout8, linearLayout9, linearLayout10, linearLayout11, constraintLayout, obj != null ? UicompTitleBarWhiteBgBinding.bind((View) obj) : null, (TextView) objArr[13], (TextView) objArr[15], (TextView) objArr[16], (TextView) objArr[24], (TextView) objArr[33], (TextView) objArr[11], (TextView) objArr[29], (TextView) objArr[37], (TextView) objArr[19], (TextView) objArr[5], (View) objArr[26], (View) objArr[21]);
        this.f10541l = -1L;
        LinearLayout linearLayout12 = (LinearLayout) objArr[1];
        this.f28374ILI1Ll = linearLayout12;
        linearLayout12.setTag(null);
        this.f28372lL.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m8463iILLL1(String str) {
        this.f10532iILiiLl = str;
    }
}
