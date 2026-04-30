package com.bytedance.adsdk.ugeno.jK;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import com.bytedance.adsdk.ugeno.Czi.Czi;
import com.bytedance.adsdk.ugeno.jK.gq;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class jK extends ViewGroup implements com.bytedance.adsdk.ugeno.jK.gb {
    private Drawable Czi;
    private int[] Db;
    private int Is;
    private int LQ;
    private Drawable Ofk;
    private int Rct;
    private List<ax> YM;
    private com.bytedance.adsdk.ugeno.gq ZMn;
    private int ax;
    private int cHk;
    private gq.gb fw;
    private int gb;
    private int gq;
    private int id;
    private int jK;
    private gq kf;
    private int pFY;
    private SparseIntArray pn;

    public static class gb extends ViewGroup.MarginLayoutParams implements pFY {
        public static final Parcelable.Creator<gb> CREATOR = new Parcelable.Creator<gb>() { // from class: com.bytedance.adsdk.ugeno.jK.jK.gb.1
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
            public gb createFromParcel(Parcel parcel) {
                return new gb(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
            public gb[] newArray(int i) {
                return new gb[i];
            }
        };
        private int Czi;
        private boolean LQ;
        private int Ofk;
        private float ax;
        private int cHk;
        private int gb;
        private int gq;
        private int id;
        private float jK;
        private float pFY;

        public gb(gb gbVar) {
            super((ViewGroup.MarginLayoutParams) gbVar);
            this.gb = 1;
            this.pFY = 0.0f;
            this.ax = 0.0f;
            this.gq = -1;
            this.jK = -1.0f;
            this.cHk = -1;
            this.Czi = -1;
            this.Ofk = ViewCompat.MEASURED_SIZE_MASK;
            this.id = ViewCompat.MEASURED_SIZE_MASK;
            this.gb = gbVar.gb;
            this.pFY = gbVar.pFY;
            this.ax = gbVar.ax;
            this.gq = gbVar.gq;
            this.jK = gbVar.jK;
            this.cHk = gbVar.cHk;
            this.Czi = gbVar.Czi;
            this.Ofk = gbVar.Ofk;
            this.id = gbVar.id;
            this.LQ = gbVar.LQ;
        }

        @Override // com.bytedance.adsdk.ugeno.jK.pFY
        public int ax() {
            return this.gb;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // com.bytedance.adsdk.ugeno.jK.pFY
        public int gb() {
            return ((ViewGroup.MarginLayoutParams) this).width;
        }

        @Override // com.bytedance.adsdk.ugeno.jK.pFY
        public float gq() {
            return this.pFY;
        }

        @Override // com.bytedance.adsdk.ugeno.jK.pFY
        public int pFY() {
            return ((ViewGroup.MarginLayoutParams) this).height;
        }

        @Override // com.bytedance.adsdk.ugeno.jK.pFY
        public int Czi() {
            return this.cHk;
        }

        @Override // com.bytedance.adsdk.ugeno.jK.pFY
        public int Db() {
            return ((ViewGroup.MarginLayoutParams) this).leftMargin;
        }

        @Override // com.bytedance.adsdk.ugeno.jK.pFY
        public boolean Is() {
            return this.LQ;
        }

        @Override // com.bytedance.adsdk.ugeno.jK.pFY
        public int LQ() {
            return this.id;
        }

        @Override // com.bytedance.adsdk.ugeno.jK.pFY
        public int Ofk() {
            return this.Czi;
        }

        @Override // com.bytedance.adsdk.ugeno.jK.pFY
        public float Rct() {
            return this.jK;
        }

        @Override // com.bytedance.adsdk.ugeno.jK.pFY
        public int YM() {
            return ((ViewGroup.MarginLayoutParams) this).bottomMargin;
        }

        public void ax(int i) {
            this.gb = i;
        }

        @Override // com.bytedance.adsdk.ugeno.jK.pFY
        public int cHk() {
            return this.gq;
        }

        public void gb(float f) {
            this.pFY = f;
        }

        public void gq(int i) {
            this.gq = i;
        }

        @Override // com.bytedance.adsdk.ugeno.jK.pFY
        public int id() {
            return this.Ofk;
        }

        @Override // com.bytedance.adsdk.ugeno.jK.pFY
        public float jK() {
            return this.ax;
        }

        @Override // com.bytedance.adsdk.ugeno.jK.pFY
        public int kf() {
            return ((ViewGroup.MarginLayoutParams) this).rightMargin;
        }

        public void pFY(float f) {
            this.ax = f;
        }

        @Override // com.bytedance.adsdk.ugeno.jK.pFY
        public int pn() {
            return ((ViewGroup.MarginLayoutParams) this).topMargin;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.gb);
            parcel.writeFloat(this.pFY);
            parcel.writeFloat(this.ax);
            parcel.writeInt(this.gq);
            parcel.writeFloat(this.jK);
            parcel.writeInt(this.cHk);
            parcel.writeInt(this.Czi);
            parcel.writeInt(this.Ofk);
            parcel.writeInt(this.id);
            parcel.writeByte(this.LQ ? (byte) 1 : (byte) 0);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).bottomMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).leftMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).rightMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).topMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).height);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).width);
        }

        public void ax(float f) {
            this.jK = f;
        }

        @Override // com.bytedance.adsdk.ugeno.jK.pFY
        public void gb(int i) {
            this.cHk = i;
        }

        @Override // com.bytedance.adsdk.ugeno.jK.pFY
        public void pFY(int i) {
            this.Czi = i;
        }

        public gb(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.gb = 1;
            this.pFY = 0.0f;
            this.ax = 0.0f;
            this.gq = -1;
            this.jK = -1.0f;
            this.cHk = -1;
            this.Czi = -1;
            this.Ofk = ViewCompat.MEASURED_SIZE_MASK;
            this.id = ViewCompat.MEASURED_SIZE_MASK;
        }

        public gb(int i, int i2) {
            super(new ViewGroup.LayoutParams(i, i2));
            this.gb = 1;
            this.pFY = 0.0f;
            this.ax = 0.0f;
            this.gq = -1;
            this.jK = -1.0f;
            this.cHk = -1;
            this.Czi = -1;
            this.Ofk = ViewCompat.MEASURED_SIZE_MASK;
            this.id = ViewCompat.MEASURED_SIZE_MASK;
        }

        public gb(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.gb = 1;
            this.pFY = 0.0f;
            this.ax = 0.0f;
            this.gq = -1;
            this.jK = -1.0f;
            this.cHk = -1;
            this.Czi = -1;
            this.Ofk = ViewCompat.MEASURED_SIZE_MASK;
            this.id = ViewCompat.MEASURED_SIZE_MASK;
        }

        public gb(Parcel parcel) {
            super(0, 0);
            this.gb = 1;
            this.pFY = 0.0f;
            this.ax = 0.0f;
            this.gq = -1;
            this.jK = -1.0f;
            this.cHk = -1;
            this.Czi = -1;
            this.Ofk = ViewCompat.MEASURED_SIZE_MASK;
            this.id = ViewCompat.MEASURED_SIZE_MASK;
            this.gb = parcel.readInt();
            this.pFY = parcel.readFloat();
            this.ax = parcel.readFloat();
            this.gq = parcel.readInt();
            this.jK = parcel.readFloat();
            this.cHk = parcel.readInt();
            this.Czi = parcel.readInt();
            this.Ofk = parcel.readInt();
            this.id = parcel.readInt();
            this.LQ = parcel.readByte() != 0;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).leftMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).rightMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).topMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).height = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).width = parcel.readInt();
        }
    }

    public jK(Context context) {
        super(context, null);
        this.cHk = -1;
        this.kf = new gq(this);
        this.YM = new ArrayList();
        this.fw = new gq.gb();
    }

    private boolean cHk(int i) {
        if (i >= 0 && i < this.YM.size()) {
            for (int i2 = i + 1; i2 < this.YM.size(); i2++) {
                if (this.YM.get(i2).pFY() > 0) {
                    return false;
                }
            }
            if (gb()) {
                return (this.id & 4) != 0;
            }
            if ((this.LQ & 4) != 0) {
                return true;
            }
        }
        return false;
    }

    private boolean gq(int i, int i2) {
        return jK(i, i2) ? gb() ? (this.LQ & 1) != 0 : (this.id & 1) != 0 : gb() ? (this.LQ & 2) != 0 : (this.id & 2) != 0;
    }

    private boolean jK(int i, int i2) {
        for (int i3 = 1; i3 <= i2; i3++) {
            View viewAx = ax(i - i3);
            if (viewAx != null && viewAx.getVisibility() != 8) {
                return false;
            }
        }
        return true;
    }

    public View ax(int i) {
        if (i < 0) {
            return null;
        }
        int[] iArr = this.Db;
        if (i >= iArr.length) {
            return null;
        }
        return getChildAt(iArr[i]);
    }

    @Override // com.bytedance.adsdk.ugeno.jK.gb
    public int gb(View view) {
        return 0;
    }

    @Override // com.bytedance.adsdk.ugeno.jK.gb
    public View pFY(int i) {
        return ax(i);
    }

    private void gb(int i, int i2) {
        if (this.pn == null) {
            this.pn = new SparseIntArray(getChildCount());
        }
        if (this.kf.pFY(this.pn)) {
            this.Db = this.kf.gb(this.pn);
        }
        int i3 = this.gb;
        if (i3 == 0 || i3 == 1) {
            pFY(i, i2);
        } else if (i3 == 2 || i3 == 3) {
            ax(i, i2);
        } else {
            throw new IllegalStateException("Invalid value for the flex direction is set: " + this.gb);
        }
    }

    private void pFY(int i, int i2) {
        this.YM.clear();
        this.fw.gb();
        this.kf.gb(this.fw, i, i2);
        this.YM = this.fw.gb;
        this.kf.gb(i, i2);
        if (this.gq == 3) {
            for (ax axVar : this.YM) {
                int iMax = Integer.MIN_VALUE;
                for (int i3 = 0; i3 < axVar.Ofk; i3++) {
                    View viewAx = ax(axVar.kf + i3);
                    if (viewAx != null && viewAx.getVisibility() != 8) {
                        gb gbVar = (gb) viewAx.getLayoutParams();
                        iMax = this.pFY != 2 ? Math.max(iMax, viewAx.getMeasuredHeight() + Math.max(axVar.Rct - viewAx.getBaseline(), ((ViewGroup.MarginLayoutParams) gbVar).topMargin) + ((ViewGroup.MarginLayoutParams) gbVar).bottomMargin) : Math.max(iMax, viewAx.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) gbVar).topMargin + Math.max((axVar.Rct - viewAx.getMeasuredHeight()) + viewAx.getBaseline(), ((ViewGroup.MarginLayoutParams) gbVar).bottomMargin));
                    }
                }
                axVar.Czi = iMax;
            }
        }
        this.kf.pFY(i, i2, getPaddingTop() + getPaddingBottom());
        this.kf.gb();
        gb(this.gb, i, i2, this.fw.pFY);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (this.pn == null) {
            this.pn = new SparseIntArray(getChildCount());
        }
        this.Db = this.kf.gb(view, i, layoutParams, this.pn);
        super.addView(view, i, layoutParams);
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof gb;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof gb ? new gb((gb) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new gb((ViewGroup.MarginLayoutParams) layoutParams) : new gb(layoutParams);
    }

    @Override // com.bytedance.adsdk.ugeno.jK.gb
    public int getAlignContent() {
        return this.jK;
    }

    @Override // com.bytedance.adsdk.ugeno.jK.gb
    public int getAlignItems() {
        return this.gq;
    }

    public Drawable getDividerDrawableHorizontal() {
        return this.Czi;
    }

    public Drawable getDividerDrawableVertical() {
        return this.Ofk;
    }

    @Override // com.bytedance.adsdk.ugeno.jK.gb
    public int getFlexDirection() {
        return this.gb;
    }

    public List<ax> getFlexLines() {
        ArrayList arrayList = new ArrayList(this.YM.size());
        for (ax axVar : this.YM) {
            if (axVar.pFY() != 0) {
                arrayList.add(axVar);
            }
        }
        return arrayList;
    }

    @Override // com.bytedance.adsdk.ugeno.jK.gb
    public List<ax> getFlexLinesInternal() {
        return this.YM;
    }

    @Override // com.bytedance.adsdk.ugeno.jK.gb
    public int getFlexWrap() {
        return this.pFY;
    }

    public int getJustifyContent() {
        return this.ax;
    }

    @Override // com.bytedance.adsdk.ugeno.jK.gb
    public int getLargestMainSize() {
        Iterator<ax> it = this.YM.iterator();
        int iMax = Integer.MIN_VALUE;
        while (it.hasNext()) {
            iMax = Math.max(iMax, it.next().jK);
        }
        return iMax;
    }

    @Override // com.bytedance.adsdk.ugeno.jK.gb
    public int getMaxLine() {
        return this.cHk;
    }

    public int getShowDividerHorizontal() {
        return this.id;
    }

    public int getShowDividerVertical() {
        return this.LQ;
    }

    @Override // com.bytedance.adsdk.ugeno.jK.gb
    public int getSumOfCrossSize() {
        int size = this.YM.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            ax axVar = this.YM.get(i2);
            if (gq(i2)) {
                i += gb() ? this.Is : this.Rct;
            }
            if (cHk(i2)) {
                i += gb() ? this.Is : this.Rct;
            }
            i += axVar.Czi;
        }
        return i;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.Ofk == null && this.Czi == null) {
            return;
        }
        if (this.id == 0 && this.LQ == 0) {
            return;
        }
        int iGb = Czi.gb(this);
        int i = this.gb;
        if (i == 0) {
            gb(canvas, iGb == 1, this.pFY == 2);
            return;
        }
        if (i == 1) {
            gb(canvas, iGb != 1, this.pFY == 2);
            return;
        }
        if (i == 2) {
            boolean z = iGb == 1;
            if (this.pFY == 2) {
                z = !z;
            }
            pFY(canvas, z, false);
            return;
        }
        if (i != 3) {
            return;
        }
        boolean z2 = iGb == 1;
        if (this.pFY == 2) {
            z2 = !z2;
        }
        pFY(canvas, z2, true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        jK jKVar;
        int i5;
        int i6;
        int i7;
        int i8;
        boolean z3;
        jK jKVar2;
        int i9;
        int i10;
        int i11;
        int i12;
        boolean z4;
        com.bytedance.adsdk.ugeno.gq gqVar = this.ZMn;
        if (gqVar != null) {
            gqVar.cHk();
        }
        int iGb = Czi.gb(this);
        int i13 = this.gb;
        if (i13 == 0) {
            if (iGb == 1) {
                z2 = true;
                jKVar = this;
                i5 = i;
                i8 = i2;
                i7 = i4;
                i6 = i3;
            } else {
                z2 = false;
                jKVar = this;
                i5 = i;
                i6 = i3;
                i7 = i4;
                i8 = i2;
            }
            jKVar.gb(z2, i5, i8, i6, i7);
        } else if (i13 == 1) {
            if (iGb != 1) {
                z3 = true;
                jKVar2 = this;
                i9 = i;
                i12 = i2;
                i11 = i4;
                i10 = i3;
            } else {
                z3 = false;
                jKVar2 = this;
                i9 = i;
                i10 = i3;
                i11 = i4;
                i12 = i2;
            }
            jKVar2.gb(z3, i9, i12, i10, i11);
        } else if (i13 == 2) {
            z4 = iGb == 1;
            if (this.pFY == 2) {
                z4 = !z4;
            }
            gb(z4, false, i, i2, i3, i4);
        } else {
            if (i13 != 3) {
                throw new IllegalStateException("Invalid flex direction is set: " + this.gb);
            }
            z4 = iGb == 1;
            if (this.pFY == 2) {
                z4 = !z4;
            }
            gb(z4, true, i, i2, i3, i4);
        }
        com.bytedance.adsdk.ugeno.gq gqVar2 = this.ZMn;
        if (gqVar2 != null) {
            gqVar2.gb(i, i2, i3, i4);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        com.bytedance.adsdk.ugeno.gq gqVar = this.ZMn;
        if (gqVar != null) {
            int[] iArrGb = gqVar.gb(i, i2);
            gb(iArrGb[0], iArrGb[1]);
        } else {
            gb(i, i2);
        }
        com.bytedance.adsdk.ugeno.gq gqVar2 = this.ZMn;
        if (gqVar2 != null) {
            gqVar2.jK();
        }
    }

    public void setAlignContent(int i) {
        if (this.jK != i) {
            this.jK = i;
            requestLayout();
        }
    }

    public void setAlignItems(int i) {
        if (this.gq != i) {
            this.gq = i;
            requestLayout();
        }
    }

    public void setDividerDrawableHorizontal(Drawable drawable) {
        if (drawable == this.Czi) {
            return;
        }
        this.Czi = drawable;
        if (drawable != null) {
            this.Is = drawable.getIntrinsicHeight();
        } else {
            this.Is = 0;
        }
        pFY();
        requestLayout();
    }

    public void setDividerDrawableVertical(Drawable drawable) {
        if (drawable == this.Ofk) {
            return;
        }
        this.Ofk = drawable;
        if (drawable != null) {
            this.Rct = drawable.getIntrinsicWidth();
        } else {
            this.Rct = 0;
        }
        pFY();
        requestLayout();
    }

    public void setFlexDirection(int i) {
        if (this.gb != i) {
            this.gb = i;
            requestLayout();
        }
    }

    @Override // com.bytedance.adsdk.ugeno.jK.gb
    public void setFlexLines(List<ax> list) {
        this.YM = list;
    }

    public void setFlexWrap(int i) {
        if (this.pFY != i) {
            this.pFY = i;
            requestLayout();
        }
    }

    public void setJustifyContent(int i) {
        if (this.ax != i) {
            this.ax = i;
            requestLayout();
        }
    }

    public void setMaxLine(int i) {
        if (this.cHk != i) {
            this.cHk = i;
            requestLayout();
        }
    }

    public void setShowDividerHorizontal(int i) {
        if (i != this.id) {
            this.id = i;
            requestLayout();
        }
    }

    public void setShowDividerVertical(int i) {
        if (i != this.LQ) {
            this.LQ = i;
            requestLayout();
        }
    }

    private void ax(int i, int i2) {
        this.YM.clear();
        this.fw.gb();
        this.kf.pFY(this.fw, i, i2);
        this.YM = this.fw.gb;
        this.kf.gb(i, i2);
        this.kf.pFY(i, i2, getPaddingLeft() + getPaddingRight());
        this.kf.gb();
        gb(this.gb, i, i2, this.fw.pFY);
    }

    private boolean jK(int i) {
        for (int i2 = 0; i2 < i; i2++) {
            if (this.YM.get(i2).pFY() > 0) {
                return false;
            }
        }
        return true;
    }

    @Override // com.bytedance.adsdk.ugeno.jK.gb
    public int getFlexItemCount() {
        return getChildCount();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.bytedance.adsdk.ugeno.gq gqVar = this.ZMn;
        if (gqVar != null) {
            gqVar.Czi();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.bytedance.adsdk.ugeno.gq gqVar = this.ZMn;
        if (gqVar != null) {
            gqVar.Ofk();
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        com.bytedance.adsdk.ugeno.gq gqVar = this.ZMn;
        if (gqVar != null) {
            gqVar.pFY(i, i2, i3, i4);
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
    }

    public void setDividerDrawable(Drawable drawable) {
        setDividerDrawableHorizontal(drawable);
        setDividerDrawableVertical(drawable);
    }

    public void setShowDivider(int i) {
        setShowDividerVertical(i);
        setShowDividerHorizontal(i);
    }

    private boolean gq(int i) {
        if (i >= 0 && i < this.YM.size()) {
            if (jK(i)) {
                return gb() ? (this.id & 1) != 0 : (this.LQ & 1) != 0;
            }
            if (gb()) {
                return (this.id & 2) != 0;
            }
            if ((this.LQ & 2) != 0) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.adsdk.ugeno.jK.gb
    public View gb(int i) {
        return getChildAt(i);
    }

    private void gb(int i, int i2, int i3, int i4) {
        int sumOfCrossSize;
        int largestMainSize;
        int iResolveSizeAndState;
        int iResolveSizeAndState2;
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i3);
        int size2 = View.MeasureSpec.getSize(i3);
        if (i == 0 || i == 1) {
            sumOfCrossSize = getSumOfCrossSize() + getPaddingTop() + getPaddingBottom();
            largestMainSize = getLargestMainSize();
        } else {
            if (i != 2 && i != 3) {
                throw new IllegalArgumentException("Invalid flex direction: ".concat(String.valueOf(i)));
            }
            sumOfCrossSize = getLargestMainSize();
            largestMainSize = getSumOfCrossSize() + getPaddingLeft() + getPaddingRight();
        }
        if (mode == Integer.MIN_VALUE) {
            if (size < largestMainSize) {
                i4 = View.combineMeasuredStates(i4, 16777216);
            } else {
                size = largestMainSize;
            }
            iResolveSizeAndState = View.resolveSizeAndState(size, i2, i4);
        } else if (mode == 0) {
            iResolveSizeAndState = View.resolveSizeAndState(largestMainSize, i2, i4);
        } else if (mode == 1073741824) {
            if (size < largestMainSize) {
                i4 = View.combineMeasuredStates(i4, 16777216);
            }
            iResolveSizeAndState = View.resolveSizeAndState(size, i2, i4);
        } else {
            throw new IllegalStateException("Unknown width mode is set: ".concat(String.valueOf(mode)));
        }
        if (mode2 == Integer.MIN_VALUE) {
            if (size2 < sumOfCrossSize) {
                i4 = View.combineMeasuredStates(i4, 256);
            } else {
                size2 = sumOfCrossSize;
            }
            iResolveSizeAndState2 = View.resolveSizeAndState(size2, i3, i4);
        } else if (mode2 == 0) {
            iResolveSizeAndState2 = View.resolveSizeAndState(sumOfCrossSize, i3, i4);
        } else if (mode2 == 1073741824) {
            if (size2 < sumOfCrossSize) {
                i4 = View.combineMeasuredStates(i4, 256);
            }
            iResolveSizeAndState2 = View.resolveSizeAndState(size2, i3, i4);
        } else {
            throw new IllegalStateException("Unknown height mode is set: ".concat(String.valueOf(mode2)));
        }
        setMeasuredDimension(iResolveSizeAndState, iResolveSizeAndState2);
    }

    private void pFY(Canvas canvas, boolean z, boolean z2) {
        int i;
        int i2;
        int bottom;
        int top2;
        int paddingTop = getPaddingTop();
        int iMax = Math.max(0, (getHeight() - getPaddingBottom()) - paddingTop);
        int size = this.YM.size();
        for (int i3 = 0; i3 < size; i3++) {
            ax axVar = this.YM.get(i3);
            for (int i4 = 0; i4 < axVar.Ofk; i4++) {
                int i5 = axVar.kf + i4;
                View viewAx = ax(i5);
                if (viewAx != null && viewAx.getVisibility() != 8) {
                    gb gbVar = (gb) viewAx.getLayoutParams();
                    if (gq(i5, i4)) {
                        if (z2) {
                            top2 = viewAx.getBottom() + ((ViewGroup.MarginLayoutParams) gbVar).bottomMargin;
                        } else {
                            top2 = (viewAx.getTop() - ((ViewGroup.MarginLayoutParams) gbVar).topMargin) - this.Is;
                        }
                        pFY(canvas, axVar.gb, top2, axVar.Czi);
                    }
                    if (i4 == axVar.Ofk - 1 && (this.id & 4) > 0) {
                        if (z2) {
                            bottom = (viewAx.getTop() - ((ViewGroup.MarginLayoutParams) gbVar).topMargin) - this.Is;
                        } else {
                            bottom = viewAx.getBottom() + ((ViewGroup.MarginLayoutParams) gbVar).bottomMargin;
                        }
                        pFY(canvas, axVar.gb, bottom, axVar.Czi);
                    }
                }
            }
            if (gq(i3)) {
                if (z) {
                    i2 = axVar.ax;
                } else {
                    i2 = axVar.gb - this.Rct;
                }
                gb(canvas, i2, paddingTop, iMax);
            }
            if (cHk(i3) && (this.LQ & 4) > 0) {
                if (z) {
                    i = axVar.gb - this.Rct;
                } else {
                    i = axVar.ax;
                }
                gb(canvas, i, paddingTop, iMax);
            }
        }
    }

    @Override // com.bytedance.adsdk.ugeno.jK.gb
    public boolean gb() {
        int i = this.gb;
        return i == 0 || i == 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00d5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void gb(boolean r25, int r26, int r27, int r28, int r29) {
        /*
            Method dump skipped, instruction units count: 518
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ugeno.jK.jK.gb(boolean, int, int, int, int):void");
    }

    private void pFY(Canvas canvas, int i, int i2, int i3) {
        Drawable drawable = this.Czi;
        if (drawable == null) {
            return;
        }
        drawable.setBounds(i, i2, i3 + i, this.Is + i2);
        this.Czi.draw(canvas);
    }

    @Override // com.bytedance.adsdk.ugeno.jK.gb
    public int pFY(int i, int i2, int i3) {
        return ViewGroup.getChildMeasureSpec(i, i2, i3);
    }

    private void pFY() {
        if (this.Czi == null && this.Ofk == null) {
            setWillNotDraw(true);
        } else {
            setWillNotDraw(false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00d6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void gb(boolean r25, boolean r26, int r27, int r28, int r29, int r30) {
        /*
            Method dump skipped, instruction units count: 500
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ugeno.jK.jK.gb(boolean, boolean, int, int, int, int):void");
    }

    private void gb(Canvas canvas, boolean z, boolean z2) {
        int i;
        int i2;
        int right;
        int left;
        int paddingLeft = getPaddingLeft();
        int iMax = Math.max(0, (getWidth() - getPaddingRight()) - paddingLeft);
        int size = this.YM.size();
        for (int i3 = 0; i3 < size; i3++) {
            ax axVar = this.YM.get(i3);
            for (int i4 = 0; i4 < axVar.Ofk; i4++) {
                int i5 = axVar.kf + i4;
                View viewAx = ax(i5);
                if (viewAx != null && viewAx.getVisibility() != 8) {
                    gb gbVar = (gb) viewAx.getLayoutParams();
                    if (gq(i5, i4)) {
                        if (z) {
                            left = viewAx.getRight() + ((ViewGroup.MarginLayoutParams) gbVar).rightMargin;
                        } else {
                            left = (viewAx.getLeft() - ((ViewGroup.MarginLayoutParams) gbVar).leftMargin) - this.Rct;
                        }
                        gb(canvas, left, axVar.pFY, axVar.Czi);
                    }
                    if (i4 == axVar.Ofk - 1 && (this.LQ & 4) > 0) {
                        if (z) {
                            right = (viewAx.getLeft() - ((ViewGroup.MarginLayoutParams) gbVar).leftMargin) - this.Rct;
                        } else {
                            right = viewAx.getRight() + ((ViewGroup.MarginLayoutParams) gbVar).rightMargin;
                        }
                        gb(canvas, right, axVar.pFY, axVar.Czi);
                    }
                }
            }
            if (gq(i3)) {
                if (z2) {
                    i2 = axVar.gq;
                } else {
                    i2 = axVar.pFY - this.Is;
                }
                pFY(canvas, paddingLeft, i2, iMax);
            }
            if (cHk(i3) && (this.id & 4) > 0) {
                if (z2) {
                    i = axVar.pFY - this.Is;
                } else {
                    i = axVar.gq;
                }
                pFY(canvas, paddingLeft, i, iMax);
            }
        }
    }

    private void gb(Canvas canvas, int i, int i2, int i3) {
        Drawable drawable = this.Ofk;
        if (drawable == null) {
            return;
        }
        drawable.setBounds(i, i2, this.Rct + i, i3 + i2);
        this.Ofk.draw(canvas);
    }

    @Override // com.bytedance.adsdk.ugeno.jK.gb
    public int gb(View view, int i, int i2) {
        int i3;
        int i4;
        if (gb()) {
            i3 = gq(i, i2) ? this.Rct : 0;
            if ((this.LQ & 4) <= 0) {
                return i3;
            }
            i4 = this.Rct;
        } else {
            i3 = gq(i, i2) ? this.Is : 0;
            if ((this.id & 4) <= 0) {
                return i3;
            }
            i4 = this.Is;
        }
        return i3 + i4;
    }

    @Override // com.bytedance.adsdk.ugeno.jK.gb
    public void gb(ax axVar) {
        if (gb()) {
            if ((this.LQ & 4) > 0) {
                int i = axVar.jK;
                int i2 = this.Rct;
                axVar.jK = i + i2;
                axVar.cHk += i2;
                return;
            }
            return;
        }
        if ((this.id & 4) > 0) {
            int i3 = axVar.jK;
            int i4 = this.Is;
            axVar.jK = i3 + i4;
            axVar.cHk += i4;
        }
    }

    @Override // com.bytedance.adsdk.ugeno.jK.gb
    public int gb(int i, int i2, int i3) {
        return ViewGroup.getChildMeasureSpec(i, i2, i3);
    }

    @Override // com.bytedance.adsdk.ugeno.jK.gb
    public void gb(View view, int i, int i2, ax axVar) {
        if (gq(i, i2)) {
            if (gb()) {
                int i3 = axVar.jK;
                int i4 = this.Rct;
                axVar.jK = i3 + i4;
                axVar.cHk += i4;
                return;
            }
            int i5 = axVar.jK;
            int i6 = this.Is;
            axVar.jK = i5 + i6;
            axVar.cHk += i6;
        }
    }

    public void gb(com.bytedance.adsdk.ugeno.pFY.ax axVar) {
        this.ZMn = axVar;
    }
}
