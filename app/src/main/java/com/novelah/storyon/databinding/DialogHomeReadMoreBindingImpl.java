package com.novelah.storyon.databinding;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.ViewBindingAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$id;
import com.novelah.util.databinding.BindingHelper;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class DialogHomeReadMoreBindingImpl extends DialogHomeReadMoreBinding {

    /* JADX INFO: renamed from: I1IILIIL, reason: collision with root package name */
    public static final SparseIntArray f28447I1IILIIL;

    /* JADX INFO: renamed from: l1Lll, reason: collision with root package name */
    public static final ViewDataBinding.IncludedLayouts f28448l1Lll = null;

    /* JADX INFO: renamed from: lL, reason: collision with root package name */
    public long f28449lL;

    public DialogHomeReadMoreBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 20, f28448l1Lll, f28447I1IILIIL));
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f28449lL != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f28449lL = 8L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        if (3 == i) {
            m8467L11I((Boolean) obj);
            return true;
        }
        if (4 == i) {
            mo8466iILLL1((Integer) obj);
            return true;
        }
        if (5 != i) {
            return false;
        }
        mo8465IiL((Integer) obj);
        return true;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f28447I1IILIIL = sparseIntArray;
        sparseIntArray.put(R$id.v_guide, 11);
        sparseIntArray.put(R$id.tv_1, 12);
        sparseIntArray.put(R$id.rv, 13);
        sparseIntArray.put(R$id.v_line, 14);
        sparseIntArray.put(R$id.tv_2, 15);
        sparseIntArray.put(R$id.v_line2, 16);
        sparseIntArray.put(R$id.tv_3, 17);
        sparseIntArray.put(R$id.v_line3, 18);
        sparseIntArray.put(R$id.tv_cancel, 19);
    }

    public DialogHomeReadMoreBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ConstraintLayout) objArr[0], (RecyclerView) objArr[13], (TextView) objArr[8], (TextView) objArr[7], (TextView) objArr[6], (TextView) objArr[9], (TextView) objArr[10], (TextView) objArr[1], (TextView) objArr[2], (TextView) objArr[3], (TextView) objArr[4], (TextView) objArr[5], (TextView) objArr[12], (TextView) objArr[15], (TextView) objArr[17], (TextView) objArr[19], (View) objArr[11], (View) objArr[14], (View) objArr[16], (View) objArr[18]);
        this.f28449lL = -1L;
        this.f10914ill.setTag(null);
        this.f10906L11.setTag(null);
        this.f10908LlIl.setTag(null);
        this.f10903IIiI.setTag(null);
        this.f10915lliiI1.setTag(null);
        this.f28443LLL.setTag(null);
        this.f10910iI1iI.setTag(null);
        this.f10902I1L11L.setTag(null);
        this.f10904ILLIi.setTag(null);
        this.f10916li11.setTag(null);
        this.f28446iIilII1.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // com.novelah.storyon.databinding.DialogHomeReadMoreBinding
    /* JADX INFO: renamed from: I丨iL */
    public void mo8465IiL(Integer num) {
        this.f10917i11i = num;
        synchronized (this) {
            this.f28449lL |= 4;
        }
        notifyPropertyChanged(5);
        super.requestRebind();
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public void m8467L11I(Boolean bool) {
        this.f28441I1 = bool;
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        long j;
        long j2;
        Integer num;
        Drawable drawable;
        Drawable drawable2;
        Drawable drawable3;
        Drawable drawable4;
        Drawable drawable5;
        boolean z;
        boolean z2;
        boolean z3;
        int color;
        boolean z4;
        int color2;
        int color3;
        int color4;
        int color5;
        boolean z5;
        boolean z6;
        boolean z7;
        Drawable drawable6;
        boolean z8;
        Drawable drawable7;
        int i;
        Drawable drawable8;
        int i2;
        int i3;
        Drawable drawable9;
        int i4;
        Drawable drawable10;
        Drawable drawable11;
        Drawable drawable12;
        Drawable drawable13;
        Drawable drawable14;
        int i5;
        boolean z9;
        boolean z10;
        int i6;
        boolean z11;
        int i7;
        boolean z12;
        int color6;
        boolean z13;
        int color7;
        Drawable drawable15;
        long j3;
        int i8;
        int i9;
        synchronized (this) {
            j = this.f28449lL;
            this.f28449lL = 0L;
        }
        Integer num2 = this.f28442L1iI1;
        Integer num3 = this.f10917i11i;
        long j4 = j & 10;
        if (j4 != 0) {
            int iSafeUnbox = ViewDataBinding.safeUnbox(num2);
            boolean z14 = iSafeUnbox == 2;
            boolean z15 = iSafeUnbox == 5;
            boolean z16 = iSafeUnbox == 4;
            boolean z17 = iSafeUnbox == 1;
            z = iSafeUnbox == 3;
            if (j4 != 0) {
                j |= z14 ? 134219776L : 67109888L;
            }
            if ((j & 10) != 0) {
                j |= z15 ? 2181038080L : 1090519040L;
            }
            if ((j & 10) != 0) {
                j |= z16 ? 2748779069440L : 1374389534720L;
            }
            if ((j & 10) != 0) {
                j |= z17 ? 33280L : 16640L;
            }
            if ((j & 10) != 0) {
                j |= z ? 34359869440L : 17179934720L;
            }
            int i10 = z14 ? 2131099875 : 2131099802;
            int i11 = z14 ? 2131231226 : 2131231227;
            int i12 = z15 ? R$drawable.bg_speed_right_select : R$drawable.bg_speed_right_unselect;
            int i13 = z15 ? 2131099875 : 2131099802;
            int i14 = z16 ? 2131099875 : 2131099802;
            int i15 = z16 ? 2131231226 : 2131231227;
            int i16 = z17 ? R$drawable.bg_speed_left_select : R$drawable.bg_speed_left_unselect;
            int i17 = z17 ? 2131099875 : 2131099802;
            int i18 = z ? 2131231226 : 2131231227;
            int i19 = z ? 2131099875 : 2131099802;
            color2 = ContextCompat.getColor(getRoot().getContext(), i10);
            drawable3 = ContextCompat.getDrawable(getRoot().getContext(), i11);
            drawable4 = ContextCompat.getDrawable(getRoot().getContext(), i12);
            color3 = ContextCompat.getColor(getRoot().getContext(), i13);
            color4 = ContextCompat.getColor(getRoot().getContext(), i14);
            drawable5 = ContextCompat.getDrawable(getRoot().getContext(), i15);
            drawable = ContextCompat.getDrawable(getRoot().getContext(), i16);
            color5 = ContextCompat.getColor(getRoot().getContext(), i17);
            drawable2 = ContextCompat.getDrawable(getRoot().getContext(), i18);
            color = ContextCompat.getColor(getRoot().getContext(), i19);
            z5 = z14;
            boolean z18 = z16;
            num = num3;
            z4 = z17;
            long j5 = j;
            z2 = z15;
            j2 = j5;
            z3 = z18;
        } else {
            j2 = j;
            num = num3;
            drawable = null;
            drawable2 = null;
            drawable3 = null;
            drawable4 = null;
            drawable5 = null;
            z = false;
            z2 = false;
            z3 = false;
            color = 0;
            z4 = false;
            color2 = 0;
            color3 = 0;
            color4 = 0;
            color5 = 0;
            z5 = false;
        }
        long j6 = j2 & 12;
        if (j6 != 0) {
            i2 = color3;
            int iSafeUnbox2 = ViewDataBinding.safeUnbox(num);
            drawable8 = drawable4;
            boolean z19 = iSafeUnbox2 == 3;
            boolean z20 = iSafeUnbox2 == 2;
            boolean z21 = iSafeUnbox2 == 1;
            boolean z22 = iSafeUnbox2 == 4;
            boolean z23 = iSafeUnbox2 == 5;
            if (j6 != 0) {
                j3 = j2 | (z19 ? 8796629893120L : 4398314946560L);
            } else {
                j3 = j2;
            }
            if ((j3 & 12) != 0) {
                j3 |= z20 ? 8396800L : 4198400L;
            }
            if ((j3 & 12) != 0) {
                j3 |= z21 ? 524320L : 262160L;
            }
            if ((j3 & 12) != 0) {
                j3 |= z22 ? 137441050624L : 68720525312L;
            }
            if ((j3 & 12) != 0) {
                j3 |= z23 ? 8589934720L : 4294967360L;
            }
            j2 = j3;
            int i20 = z19 ? 2131099875 : 2131099802;
            int i21 = z19 ? 2131231226 : 2131231227;
            z6 = z2;
            int i22 = z20 ? 2131099875 : 2131099802;
            i3 = color4;
            int i23 = z20 ? 2131231226 : 2131231227;
            drawable9 = drawable5;
            int i24 = z21 ? R$drawable.bg_speed_left_select : R$drawable.bg_speed_left_unselect;
            z7 = z3;
            int i25 = z21 ? 2131099875 : 2131099802;
            if (z22) {
                i4 = color5;
                i8 = 2131231226;
            } else {
                i4 = color5;
                i8 = 2131231227;
            }
            drawable6 = drawable;
            int i26 = z22 ? 2131099875 : 2131099802;
            z8 = z4;
            int i27 = z23 ? R$drawable.bg_speed_right_select : R$drawable.bg_speed_right_unselect;
            if (z23) {
                i = color2;
                i9 = 2131099875;
            } else {
                i = color2;
                i9 = 2131099802;
            }
            drawable7 = drawable3;
            int color8 = ContextCompat.getColor(getRoot().getContext(), i20);
            Drawable drawable16 = ContextCompat.getDrawable(getRoot().getContext(), i21);
            int color9 = ContextCompat.getColor(getRoot().getContext(), i22);
            Drawable drawable17 = ContextCompat.getDrawable(getRoot().getContext(), i23);
            Drawable drawable18 = ContextCompat.getDrawable(getRoot().getContext(), i24);
            int color10 = ContextCompat.getColor(getRoot().getContext(), i25);
            drawable12 = ContextCompat.getDrawable(getRoot().getContext(), i8);
            color7 = ContextCompat.getColor(getRoot().getContext(), i26);
            drawable14 = ContextCompat.getDrawable(getRoot().getContext(), i27);
            color6 = ContextCompat.getColor(getRoot().getContext(), i9);
            drawable13 = drawable16;
            z11 = z19;
            z9 = z20;
            z13 = z23;
            i6 = color9;
            i5 = color10;
            drawable10 = drawable17;
            drawable11 = drawable18;
            z12 = z22;
            i7 = color8;
            z10 = z21;
        } else {
            z6 = z2;
            z7 = z3;
            drawable6 = drawable;
            z8 = z4;
            drawable7 = drawable3;
            i = color2;
            drawable8 = drawable4;
            i2 = color3;
            i3 = color4;
            drawable9 = drawable5;
            i4 = color5;
            drawable10 = null;
            drawable11 = null;
            drawable12 = null;
            drawable13 = null;
            drawable14 = null;
            i5 = 0;
            z9 = false;
            z10 = false;
            i6 = 0;
            z11 = false;
            i7 = 0;
            z12 = false;
            color6 = 0;
            z13 = false;
            color7 = 0;
        }
        if ((j2 & 10) != 0) {
            drawable15 = drawable12;
            BindingHelper.setBold(this.f10906L11, z);
            ViewBindingAdapter.setBackground(this.f10906L11, drawable2);
            this.f10906L11.setTextColor(color);
            BindingHelper.setBold(this.f10908LlIl, z5);
            ViewBindingAdapter.setBackground(this.f10908LlIl, drawable7);
            this.f10908LlIl.setTextColor(i);
            BindingHelper.setBold(this.f10903IIiI, z8);
            ViewBindingAdapter.setBackground(this.f10903IIiI, drawable6);
            this.f10903IIiI.setTextColor(i4);
            BindingHelper.setBold(this.f10915lliiI1, z7);
            ViewBindingAdapter.setBackground(this.f10915lliiI1, drawable9);
            this.f10915lliiI1.setTextColor(i3);
            BindingHelper.setBold(this.f28443LLL, z6);
            ViewBindingAdapter.setBackground(this.f28443LLL, drawable8);
            this.f28443LLL.setTextColor(i2);
        } else {
            drawable15 = drawable12;
        }
        if ((j2 & 12) != 0) {
            BindingHelper.setBold(this.f10910iI1iI, z10);
            ViewBindingAdapter.setBackground(this.f10910iI1iI, drawable11);
            this.f10910iI1iI.setTextColor(i5);
            BindingHelper.setBold(this.f10902I1L11L, z9);
            ViewBindingAdapter.setBackground(this.f10902I1L11L, drawable10);
            this.f10902I1L11L.setTextColor(i6);
            BindingHelper.setBold(this.f10904ILLIi, z11);
            ViewBindingAdapter.setBackground(this.f10904ILLIi, drawable13);
            this.f10904ILLIi.setTextColor(i7);
            BindingHelper.setBold(this.f10916li11, z12);
            ViewBindingAdapter.setBackground(this.f10916li11, drawable15);
            this.f10916li11.setTextColor(color7);
            BindingHelper.setBold(this.f28446iIilII1, z13);
            ViewBindingAdapter.setBackground(this.f28446iIilII1, drawable14);
            this.f28446iIilII1.setTextColor(color6);
        }
    }

    @Override // com.novelah.storyon.databinding.DialogHomeReadMoreBinding
    /* JADX INFO: renamed from: iI丨LLL1 */
    public void mo8466iILLL1(Integer num) {
        this.f28442L1iI1 = num;
        synchronized (this) {
            this.f28449lL |= 2;
        }
        notifyPropertyChanged(4);
        super.requestRebind();
    }
}
