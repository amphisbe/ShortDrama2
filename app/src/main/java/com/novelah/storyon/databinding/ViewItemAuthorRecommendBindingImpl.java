package com.novelah.storyon.databinding;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.databinding.adapters.ViewBindingAdapter;
import com.novelah.net.response.GetFindRecommendAuthorListResp;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$string;
import com.novelah.util.databinding.BindingHelper;
import com.novelah.widget.ExposureLayout;
import com.novelah.widget.RoundImageView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class ViewItemAuthorRecommendBindingImpl extends ViewItemAuthorRecommendBinding {

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public static final SparseIntArray f12922LIl;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public static final ViewDataBinding.IncludedLayouts f12923ili11 = null;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public long f28849i1;

    public ViewItemAuthorRecommendBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 11, f12923ili11, f12922LIl));
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f28849i1 != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f28849i1 = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        if (2 != i) {
            return false;
        }
        m8511iILLL1((GetFindRecommendAuthorListResp.AuthorBean) obj);
        return true;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f12922LIl = sparseIntArray;
        sparseIntArray.put(R$id.rl, 10);
    }

    public ViewItemAuthorRecommendBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ExposureLayout) objArr[0], (ImageView) objArr[5], (RoundImageView) objArr[1], (RelativeLayout) objArr[10], (RelativeLayout) objArr[4], (TextView) objArr[6], (TextView) objArr[3], (TextView) objArr[2], (TextView) objArr[7], (TextView) objArr[8], (View) objArr[9]);
        this.f28849i1 = -1L;
        this.f12918ill.setTag(null);
        this.f12921.setTag(null);
        this.f12915L11.setTag(null);
        this.f12913IIiI.setTag(null);
        this.f12919lliiI1.setTag(null);
        this.f28847LLL.setTag(null);
        this.f12917iI1iI.setTag(null);
        this.f12912I1L11L.setTag(null);
        this.f12914ILLIi.setTag(null);
        this.f12920li11.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        long j;
        long j2;
        long j3;
        long j4;
        String str;
        String str2;
        String string;
        Drawable drawable;
        String str3;
        boolean z;
        int i;
        boolean z2;
        int color;
        boolean z3;
        String str4;
        int i2;
        int i3;
        Resources resources;
        int i4;
        synchronized (this) {
            j = this.f28849i1;
            this.f28849i1 = 0L;
        }
        GetFindRecommendAuthorListResp.AuthorBean authorBean = this.f28848iIilII1;
        long j5 = j & 3;
        String str5 = null;
        boolean z4 = false;
        if (j5 != 0) {
            if (authorBean != null) {
                str5 = authorBean.penName;
                i3 = authorBean.fansNum;
                str3 = authorBean.photo;
                j2 = 0;
                i = authorBean.updateState;
                str4 = authorBean.homePageIntro;
                j3 = 3;
                z2 = authorBean.isLast;
                i2 = authorBean.isFans;
            } else {
                j2 = 0;
                j3 = 3;
                str4 = null;
                str3 = null;
                i2 = 0;
                i = 0;
                z2 = false;
                i3 = 0;
            }
            String strValueOf = String.valueOf(i3);
            z3 = i == 1;
            z = i2 == 0;
            if (j5 != 0) {
                j = z3 ? j | 32 : j | 16;
            }
            if ((j & j3) != j2) {
                j |= z ? 648L : 324L;
            }
            if (z) {
                resources = this.f12919lliiI1.getResources();
                j4 = 16;
                i4 = R$string.follow;
            } else {
                j4 = 16;
                resources = this.f12919lliiI1.getResources();
                i4 = R$string.followed;
            }
            string = resources.getString(i4);
            int i5 = z ? R$drawable.bg_follow : R$drawable.bg_follow2;
            int i6 = z ? 2131101285 : 2131099907;
            drawable = ContextCompat.getDrawable(getRoot().getContext(), i5);
            color = ContextCompat.getColor(getRoot().getContext(), i6);
            str2 = str4;
            str = str5;
            str5 = strValueOf;
        } else {
            j2 = 0;
            j3 = 3;
            j4 = 16;
            str = null;
            str2 = null;
            string = null;
            drawable = null;
            str3 = null;
            z = false;
            i = 0;
            z2 = false;
            color = 0;
            z3 = false;
        }
        boolean z5 = (j & j4) != j2 && i == 0;
        long j6 = j & j3;
        if (j6 != j2) {
            z4 = z3 ? true : z5;
        }
        if (j6 != j2) {
            com.novelah.util.databinding.DataBindingComponent.setVisibleOrGone(this.f12921, z);
            BindingHelper.loadImage(this.f12915L11, str3);
            ViewBindingAdapter.setBackground(this.f12913IIiI, drawable);
            TextViewBindingAdapter.setText(this.f12919lliiI1, string);
            this.f12919lliiI1.setTextColor(color);
            TextViewBindingAdapter.setText(this.f28847LLL, str5);
            TextViewBindingAdapter.setText(this.f12917iI1iI, str);
            TextViewBindingAdapter.setText(this.f12912I1L11L, str2);
            com.novelah.util.databinding.DataBindingComponent.setVisibleOrGone(this.f12914ILLIi, z4);
            com.novelah.util.databinding.DataBindingComponent.setVisibleOrGone(this.f12920li11, z2);
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m8511iILLL1(GetFindRecommendAuthorListResp.AuthorBean authorBean) {
        this.f28848iIilII1 = authorBean;
        synchronized (this) {
            this.f28849i1 |= 1;
        }
        notifyPropertyChanged(2);
        super.requestRebind();
    }
}
