package com.google.android.flexbox;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import com.google.android.flexbox.I1I;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class FlexboxLayout extends ViewGroup implements IL1Iii {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public int f6293I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public int f6294IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public int f6295ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public int f6296L11;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public I1I f6297LIl;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public Drawable f26368LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public int f6298LlIl;

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public I1I.ILil f6299LlLiLL;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public int[] f26369i1;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public List f26370iI;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public Drawable f6300iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public int f26371iIilII1;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public SparseIntArray f6301ili11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public int f6302ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public int f6303lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public int f6304li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public int f6305;

    public static class LayoutParams extends ViewGroup.MarginLayoutParams implements FlexItem {
        public static final Parcelable.Creator<LayoutParams> CREATOR = new IL1Iii();

        /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
        public int f6306I1L11L;

        /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
        public float f6307IIiI;

        /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
        public boolean f6308ILLIi;

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public float f6309L11;

        /* JADX INFO: renamed from: LLL, reason: collision with root package name */
        public int f26372LLL;

        /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
        public int f6310LlIl;

        /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
        public int f6311iI1iI;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public int f6312ill;

        /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
        public int f6313lliiI1;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public float f6314;

        public static class IL1Iii implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
            public LayoutParams createFromParcel(Parcel parcel) {
                return new LayoutParams(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: ILil, reason: merged with bridge method [inline-methods] */
            public LayoutParams[] newArray(int i) {
                return new LayoutParams[i];
            }
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f6312ill = 1;
            this.f6314 = 0.0f;
            this.f6309L11 = 1.0f;
            this.f6310LlIl = -1;
            this.f6307IIiI = -1.0f;
            this.f6313lliiI1 = -1;
            this.f26372LLL = -1;
            this.f6311iI1iI = ViewCompat.MEASURED_SIZE_MASK;
            this.f6306I1L11L = ViewCompat.MEASURED_SIZE_MASK;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.FlexboxLayout_Layout);
            this.f6312ill = typedArrayObtainStyledAttributes.getInt(R$styleable.FlexboxLayout_Layout_layout_order, 1);
            this.f6314 = typedArrayObtainStyledAttributes.getFloat(R$styleable.FlexboxLayout_Layout_layout_flexGrow, 0.0f);
            this.f6309L11 = typedArrayObtainStyledAttributes.getFloat(R$styleable.FlexboxLayout_Layout_layout_flexShrink, 1.0f);
            this.f6310LlIl = typedArrayObtainStyledAttributes.getInt(R$styleable.FlexboxLayout_Layout_layout_alignSelf, -1);
            this.f6307IIiI = typedArrayObtainStyledAttributes.getFraction(R$styleable.FlexboxLayout_Layout_layout_flexBasisPercent, 1, 1, -1.0f);
            this.f6313lliiI1 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.FlexboxLayout_Layout_layout_minWidth, -1);
            this.f26372LLL = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.FlexboxLayout_Layout_layout_minHeight, -1);
            this.f6311iI1iI = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.FlexboxLayout_Layout_layout_maxWidth, ViewCompat.MEASURED_SIZE_MASK);
            this.f6306I1L11L = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.FlexboxLayout_Layout_layout_maxHeight, ViewCompat.MEASURED_SIZE_MASK);
            this.f6308ILLIi = typedArrayObtainStyledAttributes.getBoolean(R$styleable.FlexboxLayout_Layout_layout_wrapBefore, false);
            typedArrayObtainStyledAttributes.recycle();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // com.google.android.flexbox.FlexItem
        public float I11li1() {
            return this.f6309L11;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* JADX INFO: renamed from: IIi丨丨I */
        public int mo5520IIiI() {
            return ((ViewGroup.MarginLayoutParams) this).leftMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* JADX INFO: renamed from: ILL丨Ii */
        public int mo5521ILLIi() {
            return this.f6306I1L11L;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int ILil() {
            return this.f6313lliiI1;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* JADX INFO: renamed from: I丨Ii */
        public int mo5522IIi() {
            return this.f6311iI1iI;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* JADX INFO: renamed from: I丨L */
        public int mo5523IL() {
            return ((ViewGroup.MarginLayoutParams) this).topMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* JADX INFO: renamed from: L11丨丨丨1 */
        public float mo5524L111() {
            return this.f6307IIiI;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int LLL() {
            return this.f26372LLL;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int Lil() {
            return ((ViewGroup.MarginLayoutParams) this).bottomMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* JADX INFO: renamed from: L丨1l */
        public boolean mo5525L1l() {
            return this.f6308ILLIi;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* JADX INFO: renamed from: L丨lLLL */
        public float mo5526LlLLL() {
            return this.f6314;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getHeight() {
            return ((ViewGroup.MarginLayoutParams) this).height;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getOrder() {
            return this.f6312ill;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getWidth() {
            return ((ViewGroup.MarginLayoutParams) this).width;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int iIi1() {
            return this.f6310LlIl;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* JADX INFO: renamed from: l丨liiI1 */
        public int mo5527lliiI1() {
            return ((ViewGroup.MarginLayoutParams) this).rightMargin;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.f6312ill);
            parcel.writeFloat(this.f6314);
            parcel.writeFloat(this.f6309L11);
            parcel.writeInt(this.f6310LlIl);
            parcel.writeFloat(this.f6307IIiI);
            parcel.writeInt(this.f6313lliiI1);
            parcel.writeInt(this.f26372LLL);
            parcel.writeInt(this.f6311iI1iI);
            parcel.writeInt(this.f6306I1L11L);
            parcel.writeByte(this.f6308ILLIi ? (byte) 1 : (byte) 0);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).bottomMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).leftMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).rightMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).topMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).height);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).width);
        }

        @Override // com.google.android.flexbox.FlexItem
        /* JADX INFO: renamed from: 丨l丨 */
        public void mo5528l(int i) {
            this.f26372LLL = i;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* JADX INFO: renamed from: 丨丨丨丨 */
        public void mo5529(int i) {
            this.f6313lliiI1 = i;
        }

        public LayoutParams(LayoutParams layoutParams) {
            super((ViewGroup.MarginLayoutParams) layoutParams);
            this.f6312ill = 1;
            this.f6314 = 0.0f;
            this.f6309L11 = 1.0f;
            this.f6310LlIl = -1;
            this.f6307IIiI = -1.0f;
            this.f6313lliiI1 = -1;
            this.f26372LLL = -1;
            this.f6311iI1iI = ViewCompat.MEASURED_SIZE_MASK;
            this.f6306I1L11L = ViewCompat.MEASURED_SIZE_MASK;
            this.f6312ill = layoutParams.f6312ill;
            this.f6314 = layoutParams.f6314;
            this.f6309L11 = layoutParams.f6309L11;
            this.f6310LlIl = layoutParams.f6310LlIl;
            this.f6307IIiI = layoutParams.f6307IIiI;
            this.f6313lliiI1 = layoutParams.f6313lliiI1;
            this.f26372LLL = layoutParams.f26372LLL;
            this.f6311iI1iI = layoutParams.f6311iI1iI;
            this.f6306I1L11L = layoutParams.f6306I1L11L;
            this.f6308ILLIi = layoutParams.f6308ILLIi;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f6312ill = 1;
            this.f6314 = 0.0f;
            this.f6309L11 = 1.0f;
            this.f6310LlIl = -1;
            this.f6307IIiI = -1.0f;
            this.f6313lliiI1 = -1;
            this.f26372LLL = -1;
            this.f6311iI1iI = ViewCompat.MEASURED_SIZE_MASK;
            this.f6306I1L11L = ViewCompat.MEASURED_SIZE_MASK;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f6312ill = 1;
            this.f6314 = 0.0f;
            this.f6309L11 = 1.0f;
            this.f6310LlIl = -1;
            this.f6307IIiI = -1.0f;
            this.f6313lliiI1 = -1;
            this.f26372LLL = -1;
            this.f6311iI1iI = ViewCompat.MEASURED_SIZE_MASK;
            this.f6306I1L11L = ViewCompat.MEASURED_SIZE_MASK;
        }

        public LayoutParams(Parcel parcel) {
            super(0, 0);
            this.f6312ill = 1;
            this.f6314 = 0.0f;
            this.f6309L11 = 1.0f;
            this.f6310LlIl = -1;
            this.f6307IIiI = -1.0f;
            this.f6313lliiI1 = -1;
            this.f26372LLL = -1;
            this.f6311iI1iI = ViewCompat.MEASURED_SIZE_MASK;
            this.f6306I1L11L = ViewCompat.MEASURED_SIZE_MASK;
            this.f6312ill = parcel.readInt();
            this.f6314 = parcel.readFloat();
            this.f6309L11 = parcel.readFloat();
            this.f6310LlIl = parcel.readInt();
            this.f6307IIiI = parcel.readFloat();
            this.f6313lliiI1 = parcel.readInt();
            this.f26372LLL = parcel.readInt();
            this.f6311iI1iI = parcel.readInt();
            this.f6306I1L11L = parcel.readInt();
            this.f6308ILLIi = parcel.readByte() != 0;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).leftMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).rightMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).topMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).height = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).width = parcel.readInt();
        }
    }

    public FlexboxLayout(Context context) {
        this(context, null);
    }

    public final boolean I11li1(int i) {
        if (i >= 0 && i < this.f26370iI.size()) {
            for (int i2 = i + 1; i2 < this.f26370iI.size(); i2++) {
                if (((ILil) this.f26370iI.get(i2)).I1I() > 0) {
                    return false;
                }
            }
            if (mo5544il()) {
                return (this.f6293I1L11L & 4) != 0;
            }
            if ((this.f6295ILLIi & 4) != 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean ILL(int i) {
        for (int i2 = 0; i2 < i; i2++) {
            if (((ILil) this.f26370iI.get(i2)).I1I() > 0) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.android.flexbox.IL1Iii
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public int mo5534IL(View view) {
        return 0;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final boolean m5536Ll1(int i, int i2) {
        for (int i3 = 1; i3 <= i2; i3++) {
            View viewM5541lIlii = m5541lIlii(i - i3);
            if (viewM5541lIlii != null && viewM5541lIlii.getVisibility() != 8) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.android.flexbox.IL1Iii
    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public void mo5537L11I(int i, View view) {
    }

    public final boolean iIlLiL(int i) {
        if (i >= 0 && i < this.f26370iI.size()) {
            if (ILL(i)) {
                return mo5544il() ? (this.f6293I1L11L & 1) != 0 : (this.f6295ILLIi & 1) != 0;
            }
            if (mo5544il()) {
                return (this.f6293I1L11L & 2) != 0;
            }
            if ((this.f6295ILLIi & 2) != 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00d8  */
    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m5545lL(boolean r25, int r26, int r27, int r28, int r29) {
        /*
            Method dump skipped, instruction units count: 523
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayout.m5545lL(boolean, int, int, int, int):void");
    }

    public FlexboxLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00d9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void I11L(boolean r25, boolean r26, int r27, int r28, int r29, int r30) {
        /*
            Method dump skipped, instruction units count: 505
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayout.I11L(boolean, boolean, int, int, int, int):void");
    }

    public final void Lil(Canvas canvas, int i, int i2, int i3) {
        Drawable drawable = this.f26368LLL;
        if (drawable == null) {
            return;
        }
        drawable.setBounds(i, i2, i3 + i, this.f6304li11 + i2);
        this.f26368LLL.draw(canvas);
    }

    public final void LlLI1(Canvas canvas, int i, int i2, int i3) {
        Drawable drawable = this.f6300iI1iI;
        if (drawable == null) {
            return;
        }
        drawable.setBounds(i, i2, this.f26371iIilII1 + i, i3 + i2);
        this.f6300iI1iI.draw(canvas);
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public final void m5538LlLLL() {
        if (this.f26368LLL == null && this.f6300iI1iI == null) {
            setWillNotDraw(true);
        } else {
            setWillNotDraw(false);
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (this.f6301ili11 == null) {
            this.f6301ili11 = new SparseIntArray(getChildCount());
        }
        this.f26369i1 = this.f6297LIl.m5611ILl(view, i, layoutParams, this.f6301ili11);
        super.addView(view, i, layoutParams);
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams ? new LayoutParams((LayoutParams) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams) : new LayoutParams(layoutParams);
    }

    @Override // com.google.android.flexbox.IL1Iii
    public int getAlignContent() {
        return this.f6294IIiI;
    }

    @Override // com.google.android.flexbox.IL1Iii
    public int getAlignItems() {
        return this.f6298LlIl;
    }

    @Nullable
    public Drawable getDividerDrawableHorizontal() {
        return this.f26368LLL;
    }

    @Nullable
    public Drawable getDividerDrawableVertical() {
        return this.f6300iI1iI;
    }

    @Override // com.google.android.flexbox.IL1Iii
    public int getFlexDirection() {
        return this.f6302ill;
    }

    public List<ILil> getFlexLines() {
        ArrayList arrayList = new ArrayList(this.f26370iI.size());
        for (ILil iLil : this.f26370iI) {
            if (iLil.I1I() != 0) {
                arrayList.add(iLil);
            }
        }
        return arrayList;
    }

    @Override // com.google.android.flexbox.IL1Iii
    public List<ILil> getFlexLinesInternal() {
        return this.f26370iI;
    }

    @Override // com.google.android.flexbox.IL1Iii
    public int getFlexWrap() {
        return this.f6305;
    }

    public int getJustifyContent() {
        return this.f6296L11;
    }

    @Override // com.google.android.flexbox.IL1Iii
    public int getLargestMainSize() {
        Iterator it = this.f26370iI.iterator();
        int iMax = Integer.MIN_VALUE;
        while (it.hasNext()) {
            iMax = Math.max(iMax, ((ILil) it.next()).f26402Ilil);
        }
        return iMax;
    }

    @Override // com.google.android.flexbox.IL1Iii
    public int getMaxLine() {
        return this.f6303lliiI1;
    }

    public int getShowDividerHorizontal() {
        return this.f6293I1L11L;
    }

    public int getShowDividerVertical() {
        return this.f6295ILLIi;
    }

    @Override // com.google.android.flexbox.IL1Iii
    public int getSumOfCrossSize() {
        int size = this.f26370iI.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            ILil iLil = (ILil) this.f26370iI.get(i2);
            if (iIlLiL(i2)) {
                i += mo5544il() ? this.f6304li11 : this.f26371iIilII1;
            }
            if (I11li1(i2)) {
                i += mo5544il() ? this.f6304li11 : this.f26371iIilII1;
            }
            i += iLil.f6360iILLL1;
        }
        return i;
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public View m5541lIlii(int i) {
        if (i < 0) {
            return null;
        }
        int[] iArr = this.f26369i1;
        if (i >= iArr.length) {
            return null;
        }
        return getChildAt(iArr[i]);
    }

    public final void llliI(int i, int i2) {
        this.f26370iI.clear();
        this.f6299LlLiLL.IL1Iii();
        this.f6297LIl.I1I(this.f6299LlLiLL, i, i2);
        this.f26370iI = this.f6299LlLiLL.f26396IL1Iii;
        this.f6297LIl.LlLI1(i, i2);
        if (this.f6298LlIl == 3) {
            for (ILil iLil : this.f26370iI) {
                int iMax = Integer.MIN_VALUE;
                for (int i3 = 0; i3 < iLil.f6357IiL; i3++) {
                    View viewM5541lIlii = m5541lIlii(iLil.f26403Lil + i3);
                    if (viewM5541lIlii != null && viewM5541lIlii.getVisibility() != 8) {
                        LayoutParams layoutParams = (LayoutParams) viewM5541lIlii.getLayoutParams();
                        iMax = this.f6305 != 2 ? Math.max(iMax, viewM5541lIlii.getMeasuredHeight() + Math.max(iLil.f6358Ll1 - viewM5541lIlii.getBaseline(), ((ViewGroup.MarginLayoutParams) layoutParams).topMargin) + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin) : Math.max(iMax, viewM5541lIlii.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + Math.max((iLil.f6358Ll1 - viewM5541lIlii.getMeasuredHeight()) + viewM5541lIlii.getBaseline(), ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin));
                    }
                }
                iLil.f6360iILLL1 = iMax;
            }
        }
        this.f6297LIl.Lil(i, i2, getPaddingTop() + getPaddingBottom());
        this.f6297LIl.iIilII1();
        m55471(this.f6302ill, i, i2, this.f6299LlLiLL.f26397ILil);
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.f6300iI1iI == null && this.f26368LLL == null) {
            return;
        }
        if (this.f6293I1L11L == 0 && this.f6295ILLIi == 0) {
            return;
        }
        int layoutDirection = ViewCompat.getLayoutDirection(this);
        int i = this.f6302ill;
        if (i == 0) {
            m5540lIiI(canvas, layoutDirection == 1, this.f6305 == 2);
            return;
        }
        if (i == 1) {
            m5540lIiI(canvas, layoutDirection != 1, this.f6305 == 2);
            return;
        }
        if (i == 2) {
            boolean z = layoutDirection == 1;
            if (this.f6305 == 2) {
                z = !z;
            }
            m5533ILl(canvas, z, false);
            return;
        }
        if (i != 3) {
            return;
        }
        boolean z2 = layoutDirection == 1;
        if (this.f6305 == 2) {
            z2 = !z2;
        }
        m5533ILl(canvas, z2, true);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        if (this.f6301ili11 == null) {
            this.f6301ili11 = new SparseIntArray(getChildCount());
        }
        if (this.f6297LIl.m5615L11(this.f6301ili11)) {
            this.f26369i1 = this.f6297LIl.m5628lIiI(this.f6301ili11);
        }
        int i3 = this.f6302ill;
        if (i3 == 0 || i3 == 1) {
            llliI(i, i2);
            return;
        }
        if (i3 == 2 || i3 == 3) {
            m5546l(i, i2);
            return;
        }
        throw new IllegalStateException("Invalid value for the flex direction is set: " + this.f6302ill);
    }

    public void setAlignContent(int i) {
        if (this.f6294IIiI != i) {
            this.f6294IIiI = i;
            requestLayout();
        }
    }

    public void setAlignItems(int i) {
        if (this.f6298LlIl != i) {
            this.f6298LlIl = i;
            requestLayout();
        }
    }

    public void setDividerDrawableHorizontal(@Nullable Drawable drawable) {
        if (drawable == this.f26368LLL) {
            return;
        }
        this.f26368LLL = drawable;
        if (drawable != null) {
            this.f6304li11 = drawable.getIntrinsicHeight();
        } else {
            this.f6304li11 = 0;
        }
        m5538LlLLL();
        requestLayout();
    }

    public void setDividerDrawableVertical(@Nullable Drawable drawable) {
        if (drawable == this.f6300iI1iI) {
            return;
        }
        this.f6300iI1iI = drawable;
        if (drawable != null) {
            this.f26371iIilII1 = drawable.getIntrinsicWidth();
        } else {
            this.f26371iIilII1 = 0;
        }
        m5538LlLLL();
        requestLayout();
    }

    public void setFlexDirection(int i) {
        if (this.f6302ill != i) {
            this.f6302ill = i;
            requestLayout();
        }
    }

    @Override // com.google.android.flexbox.IL1Iii
    public void setFlexLines(List<ILil> list) {
        this.f26370iI = list;
    }

    public void setFlexWrap(int i) {
        if (this.f6305 != i) {
            this.f6305 = i;
            requestLayout();
        }
    }

    public void setJustifyContent(int i) {
        if (this.f6296L11 != i) {
            this.f6296L11 = i;
            requestLayout();
        }
    }

    public void setMaxLine(int i) {
        if (this.f6303lliiI1 != i) {
            this.f6303lliiI1 = i;
            requestLayout();
        }
    }

    public void setShowDividerHorizontal(int i) {
        if (i != this.f6293I1L11L) {
            this.f6293I1L11L = i;
            requestLayout();
        }
    }

    public void setShowDividerVertical(int i) {
        if (i != this.f6295ILLIi) {
            this.f6295ILLIi = i;
            requestLayout();
        }
    }

    @Override // com.google.android.flexbox.IL1Iii
    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public boolean mo5544il() {
        int i = this.f6302ill;
        return i == 0 || i == 1;
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public final void m5546l(int i, int i2) {
        this.f26370iI.clear();
        this.f6299LlLiLL.IL1Iii();
        this.f6297LIl.m5632lLi1LL(this.f6299LlLiLL, i, i2);
        this.f26370iI = this.f6299LlLiLL.f26396IL1Iii;
        this.f6297LIl.LlLI1(i, i2);
        this.f6297LIl.Lil(i, i2, getPaddingLeft() + getPaddingRight());
        this.f6297LIl.iIilII1();
        m55471(this.f6302ill, i, i2, this.f6299LlLiLL.f26397ILil);
    }

    public FlexboxLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f6303lliiI1 = -1;
        this.f6297LIl = new I1I(this);
        this.f26370iI = new ArrayList();
        this.f6299LlLiLL = new I1I.ILil();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.FlexboxLayout, i, 0);
        this.f6302ill = typedArrayObtainStyledAttributes.getInt(R$styleable.FlexboxLayout_flexDirection, 0);
        this.f6305 = typedArrayObtainStyledAttributes.getInt(R$styleable.FlexboxLayout_flexWrap, 0);
        this.f6296L11 = typedArrayObtainStyledAttributes.getInt(R$styleable.FlexboxLayout_justifyContent, 0);
        this.f6298LlIl = typedArrayObtainStyledAttributes.getInt(R$styleable.FlexboxLayout_alignItems, 0);
        this.f6294IIiI = typedArrayObtainStyledAttributes.getInt(R$styleable.FlexboxLayout_alignContent, 0);
        this.f6303lliiI1 = typedArrayObtainStyledAttributes.getInt(R$styleable.FlexboxLayout_maxLine, -1);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(R$styleable.FlexboxLayout_dividerDrawable);
        if (drawable != null) {
            setDividerDrawableHorizontal(drawable);
            setDividerDrawableVertical(drawable);
        }
        Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(R$styleable.FlexboxLayout_dividerDrawableHorizontal);
        if (drawable2 != null) {
            setDividerDrawableHorizontal(drawable2);
        }
        Drawable drawable3 = typedArrayObtainStyledAttributes.getDrawable(R$styleable.FlexboxLayout_dividerDrawableVertical);
        if (drawable3 != null) {
            setDividerDrawableVertical(drawable3);
        }
        int i2 = typedArrayObtainStyledAttributes.getInt(R$styleable.FlexboxLayout_showDivider, 0);
        if (i2 != 0) {
            this.f6295ILLIi = i2;
            this.f6293I1L11L = i2;
        }
        int i3 = typedArrayObtainStyledAttributes.getInt(R$styleable.FlexboxLayout_showDividerVertical, 0);
        if (i3 != 0) {
            this.f6295ILLIi = i3;
        }
        int i4 = typedArrayObtainStyledAttributes.getInt(R$styleable.FlexboxLayout_showDividerHorizontal, 0);
        if (i4 != 0) {
            this.f6293I1L11L = i4;
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // com.google.android.flexbox.IL1Iii
    public int I1I(int i, int i2, int i3) {
        return ViewGroup.getChildMeasureSpec(i, i2, i3);
    }

    @Override // com.google.android.flexbox.IL1Iii
    public void IL1Iii(View view, int i, int i2, ILil iLil) {
        if (iIi1(i, i2)) {
            if (mo5544il()) {
                int i3 = iLil.f26402Ilil;
                int i4 = this.f26371iIilII1;
                iLil.f26402Ilil = i3 + i4;
                iLil.f6364lLi1LL += i4;
                return;
            }
            int i5 = iLil.f26402Ilil;
            int i6 = this.f6304li11;
            iLil.f26402Ilil = i5 + i6;
            iLil.f6364lLi1LL += i6;
        }
    }

    @Override // com.google.android.flexbox.IL1Iii
    public View ILil(int i) {
        return getChildAt(i);
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public final void m5533ILl(Canvas canvas, boolean z, boolean z2) {
        int i;
        int i2;
        int bottom;
        int top2;
        int paddingTop = getPaddingTop();
        int iMax = Math.max(0, (getHeight() - getPaddingBottom()) - paddingTop);
        int size = this.f26370iI.size();
        for (int i3 = 0; i3 < size; i3++) {
            ILil iLil = (ILil) this.f26370iI.get(i3);
            for (int i4 = 0; i4 < iLil.f6357IiL; i4++) {
                int i5 = iLil.f26403Lil + i4;
                View viewM5541lIlii = m5541lIlii(i5);
                if (viewM5541lIlii != null && viewM5541lIlii.getVisibility() != 8) {
                    LayoutParams layoutParams = (LayoutParams) viewM5541lIlii.getLayoutParams();
                    if (iIi1(i5, i4)) {
                        if (z2) {
                            top2 = viewM5541lIlii.getBottom() + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
                        } else {
                            top2 = (viewM5541lIlii.getTop() - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin) - this.f6304li11;
                        }
                        Lil(canvas, iLil.f26399IL1Iii, top2, iLil.f6360iILLL1);
                    }
                    if (i4 == iLil.f6357IiL - 1 && (this.f6293I1L11L & 4) > 0) {
                        if (z2) {
                            bottom = (viewM5541lIlii.getTop() - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin) - this.f6304li11;
                        } else {
                            bottom = viewM5541lIlii.getBottom() + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
                        }
                        Lil(canvas, iLil.f26399IL1Iii, bottom, iLil.f6360iILLL1);
                    }
                }
            }
            if (iIlLiL(i3)) {
                if (z) {
                    i2 = iLil.f26398I1I;
                } else {
                    i2 = iLil.f26399IL1Iii - this.f26371iIilII1;
                }
                LlLI1(canvas, i2, paddingTop, iMax);
            }
            if (I11li1(i3) && (this.f6295ILLIi & 4) > 0) {
                if (z) {
                    i = iLil.f26399IL1Iii - this.f26371iIilII1;
                } else {
                    i = iLil.f26398I1I;
                }
                LlLI1(canvas, i, paddingTop, iMax);
            }
        }
    }

    @Override // com.google.android.flexbox.IL1Iii
    public View Ilil(int i) {
        return m5541lIlii(i);
    }

    @Override // com.google.android.flexbox.IL1Iii
    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public void mo5535IiL(ILil iLil) {
        if (mo5544il()) {
            if ((this.f6295ILLIi & 4) > 0) {
                int i = iLil.f26402Ilil;
                int i2 = this.f26371iIilII1;
                iLil.f26402Ilil = i + i2;
                iLil.f6364lLi1LL += i2;
                return;
            }
            return;
        }
        if ((this.f6293I1L11L & 4) > 0) {
            int i3 = iLil.f26402Ilil;
            int i4 = this.f6304li11;
            iLil.f26402Ilil = i3 + i4;
            iLil.f6364lLi1LL += i4;
        }
    }

    @Override // com.google.android.flexbox.IL1Iii
    public int getFlexItemCount() {
        return getChildCount();
    }

    public final boolean iIi1(int i, int i2) {
        if (m5536Ll1(i, i2)) {
            if (mo5544il()) {
                if ((this.f6295ILLIi & 1) == 0) {
                    return false;
                }
                return true;
            }
            if ((this.f6293I1L11L & 1) == 0) {
                return false;
            }
            return true;
        }
        if (mo5544il()) {
            if ((this.f6295ILLIi & 2) == 0) {
                return false;
            }
            return true;
        }
        if ((this.f6293I1L11L & 2) == 0) {
            return false;
        }
        return true;
    }

    @Override // com.google.android.flexbox.IL1Iii
    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public int mo5539iILLL1(int i, int i2, int i3) {
        return ViewGroup.getChildMeasureSpec(i, i2, i3);
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final void m5540lIiI(Canvas canvas, boolean z, boolean z2) {
        int i;
        int i2;
        int right;
        int left;
        int paddingLeft = getPaddingLeft();
        int iMax = Math.max(0, (getWidth() - getPaddingRight()) - paddingLeft);
        int size = this.f26370iI.size();
        for (int i3 = 0; i3 < size; i3++) {
            ILil iLil = (ILil) this.f26370iI.get(i3);
            for (int i4 = 0; i4 < iLil.f6357IiL; i4++) {
                int i5 = iLil.f26403Lil + i4;
                View viewM5541lIlii = m5541lIlii(i5);
                if (viewM5541lIlii != null && viewM5541lIlii.getVisibility() != 8) {
                    LayoutParams layoutParams = (LayoutParams) viewM5541lIlii.getLayoutParams();
                    if (iIi1(i5, i4)) {
                        if (z) {
                            left = viewM5541lIlii.getRight() + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
                        } else {
                            left = (viewM5541lIlii.getLeft() - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin) - this.f26371iIilII1;
                        }
                        LlLI1(canvas, left, iLil.f26401ILil, iLil.f6360iILLL1);
                    }
                    if (i4 == iLil.f6357IiL - 1 && (this.f6295ILLIi & 4) > 0) {
                        if (z) {
                            right = (viewM5541lIlii.getLeft() - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin) - this.f26371iIilII1;
                        } else {
                            right = viewM5541lIlii.getRight() + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
                        }
                        LlLI1(canvas, right, iLil.f26401ILil, iLil.f6360iILLL1);
                    }
                }
            }
            if (iIlLiL(i3)) {
                if (z2) {
                    i2 = iLil.f6356IL;
                } else {
                    i2 = iLil.f26401ILil - this.f6304li11;
                }
                Lil(canvas, paddingLeft, i2, iMax);
            }
            if (I11li1(i3) && (this.f6293I1L11L & 4) > 0) {
                if (z2) {
                    i = iLil.f26401ILil - this.f6304li11;
                } else {
                    i = iLil.f6356IL;
                }
                Lil(canvas, paddingLeft, i, iMax);
            }
        }
    }

    @Override // com.google.android.flexbox.IL1Iii
    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public int mo5543lLi1LL(View view, int i, int i2) {
        int i3;
        int i4 = 0;
        if (mo5544il()) {
            if (iIi1(i, i2)) {
                i4 = this.f26371iIilII1;
            }
            if ((this.f6295ILLIi & 4) > 0) {
                i3 = this.f26371iIilII1;
            } else {
                return i4;
            }
        } else {
            if (iIi1(i, i2)) {
                i4 = this.f6304li11;
            }
            if ((this.f6293I1L11L & 4) > 0) {
                i3 = this.f6304li11;
            } else {
                return i4;
            }
        }
        return i4 + i3;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        FlexboxLayout flexboxLayout;
        int i5;
        int i6;
        int i7;
        int i8;
        boolean z3;
        FlexboxLayout flexboxLayout2;
        int i9;
        int i10;
        int i11;
        int i12;
        int layoutDirection = ViewCompat.getLayoutDirection(this);
        int i13 = this.f6302ill;
        boolean z4 = false;
        if (i13 != 0) {
            if (i13 != 1) {
                if (i13 != 2) {
                    if (i13 == 3) {
                        if (layoutDirection == 1) {
                            z4 = true;
                        }
                        if (this.f6305 == 2) {
                            z4 = !z4;
                        }
                        I11L(z4, true, i, i2, i3, i4);
                        return;
                    }
                    throw new IllegalStateException("Invalid flex direction is set: " + this.f6302ill);
                }
                if (layoutDirection == 1) {
                    z4 = true;
                }
                if (this.f6305 == 2) {
                    z4 = !z4;
                }
                I11L(z4, false, i, i2, i3, i4);
                return;
            }
            if (layoutDirection != 1) {
                z3 = true;
                flexboxLayout2 = this;
                i9 = i;
                i12 = i2;
                i11 = i4;
                i10 = i3;
            } else {
                z3 = false;
                flexboxLayout2 = this;
                i9 = i;
                i10 = i3;
                i11 = i4;
                i12 = i2;
            }
            flexboxLayout2.m5545lL(z3, i9, i12, i10, i11);
            return;
        }
        if (layoutDirection == 1) {
            z2 = true;
            flexboxLayout = this;
            i5 = i;
            i8 = i2;
            i7 = i4;
            i6 = i3;
        } else {
            z2 = false;
            flexboxLayout = this;
            i5 = i;
            i6 = i3;
            i7 = i4;
            i8 = i2;
        }
        flexboxLayout.m5545lL(z2, i5, i8, i6, i7);
    }

    public void setDividerDrawable(Drawable drawable) {
        setDividerDrawableHorizontal(drawable);
        setDividerDrawableVertical(drawable);
    }

    public void setShowDivider(int i) {
        setShowDividerVertical(i);
        setShowDividerHorizontal(i);
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public final void m55471(int i, int i2, int i3, int i4) {
        int sumOfCrossSize;
        int largestMainSize;
        int iResolveSizeAndState;
        int iResolveSizeAndState2;
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i3);
        int size2 = View.MeasureSpec.getSize(i3);
        if (i != 0 && i != 1) {
            if (i != 2 && i != 3) {
                throw new IllegalArgumentException("Invalid flex direction: " + i);
            }
            sumOfCrossSize = getLargestMainSize();
            largestMainSize = getSumOfCrossSize() + getPaddingLeft() + getPaddingRight();
        } else {
            sumOfCrossSize = getSumOfCrossSize() + getPaddingTop() + getPaddingBottom();
            largestMainSize = getLargestMainSize();
        }
        if (mode != Integer.MIN_VALUE) {
            if (mode != 0) {
                if (mode == 1073741824) {
                    if (size < largestMainSize) {
                        i4 = View.combineMeasuredStates(i4, 16777216);
                    }
                    iResolveSizeAndState = View.resolveSizeAndState(size, i2, i4);
                } else {
                    throw new IllegalStateException("Unknown width mode is set: " + mode);
                }
            } else {
                iResolveSizeAndState = View.resolveSizeAndState(largestMainSize, i2, i4);
            }
        } else {
            if (size < largestMainSize) {
                i4 = View.combineMeasuredStates(i4, 16777216);
            } else {
                size = largestMainSize;
            }
            iResolveSizeAndState = View.resolveSizeAndState(size, i2, i4);
        }
        if (mode2 != Integer.MIN_VALUE) {
            if (mode2 != 0) {
                if (mode2 == 1073741824) {
                    if (size2 < sumOfCrossSize) {
                        i4 = View.combineMeasuredStates(i4, 256);
                    }
                    iResolveSizeAndState2 = View.resolveSizeAndState(size2, i3, i4);
                } else {
                    throw new IllegalStateException("Unknown height mode is set: " + mode2);
                }
            } else {
                iResolveSizeAndState2 = View.resolveSizeAndState(sumOfCrossSize, i3, i4);
            }
        } else {
            if (size2 < sumOfCrossSize) {
                i4 = View.combineMeasuredStates(i4, 256);
            } else {
                size2 = sumOfCrossSize;
            }
            iResolveSizeAndState2 = View.resolveSizeAndState(size2, i3, i4);
        }
        setMeasuredDimension(iResolveSizeAndState, iResolveSizeAndState2);
    }
}
