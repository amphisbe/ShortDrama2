package com.google.android.flexbox;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.OrientationHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.flexbox.I1I;
import java.util.ArrayList;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class FlexboxLayoutManager extends RecyclerView.LayoutManager implements com.google.android.flexbox.IL1Iii, RecyclerView.SmoothScroller.ScrollVectorProvider {

    /* JADX INFO: renamed from: ill1LI1l, reason: collision with root package name */
    public static final Rect f26373ill1LI1l = new Rect();

    /* JADX INFO: renamed from: I1, reason: collision with root package name */
    public boolean f26374I1;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public RecyclerView.Recycler f6317ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public int f6319L11;

    /* JADX INFO: renamed from: L1iI1, reason: collision with root package name */
    public final Context f26376L1iI1;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public OrientationHelper f6320LIl;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public boolean f26377LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public int f6321LlIl;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public SavedState f26379iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public I1I f26380iIilII1;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public OrientationHelper f6326ili11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public int f6327ill;

    /* JADX INFO: renamed from: lL, reason: collision with root package name */
    public View f26382lL;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public boolean f6328lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public RecyclerView.State f6329li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public int f6331;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public int f6316IIiI = -1;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public List f6323iI1iI = new ArrayList();

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final com.google.android.flexbox.I1I f6315I1L11L = new com.google.android.flexbox.I1I(this);

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public ILil f26378i1 = new ILil();

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public int f6322LlLiLL = -1;

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public int f6318I = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public int f6325iiIIi11 = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public int f6324iILilI = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public SparseArray f6330i11i = new SparseArray();

    /* JADX INFO: renamed from: l1Lll, reason: collision with root package name */
    public int f26381l1Lll = -1;

    /* JADX INFO: renamed from: I1IILIIL, reason: collision with root package name */
    public I1I.ILil f26375I1IILIIL = new I1I.ILil();

    public static class I1I {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public int f26383I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public int f26384IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public boolean f26385ILil;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public int f26386Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public int f6332IL;

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public int f6333IiL;

        /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public int f6334L11I;

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public int f6335iILLL1;

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public int f6336lLi1LL;

        /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
        public boolean f6337il;

        public I1I() {
            this.f6333IiL = 1;
            this.f6334L11I = 1;
        }

        /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public static /* synthetic */ int m5585L11I(I1I i1i) {
            int i = i1i.f26383I1I;
            i1i.f26383I1I = i + 1;
            return i;
        }

        /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
        public static /* synthetic */ int m5591il(I1I i1i) {
            int i = i1i.f26383I1I;
            i1i.f26383I1I = i - 1;
            return i;
        }

        public final boolean I11L(RecyclerView.State state, List list) {
            int i;
            int i2 = this.f6332IL;
            return i2 >= 0 && i2 < state.getItemCount() && (i = this.f26383I1I) >= 0 && i < list.size();
        }

        public String toString() {
            return "LayoutState{mAvailable=" + this.f26384IL1Iii + ", mFlexLinePosition=" + this.f26383I1I + ", mPosition=" + this.f6332IL + ", mOffset=" + this.f26386Ilil + ", mScrollingOffset=" + this.f6336lLi1LL + ", mLastScrollDelta=" + this.f6335iILLL1 + ", mItemDirection=" + this.f6333IiL + ", mLayoutDirection=" + this.f6334L11I + AbstractJsonLexerKt.END_OBJ;
        }
    }

    public class ILil {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public int f26387I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public int f26388IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public int f26389ILil;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public boolean f26390Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public int f6338IL;

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public boolean f6340iILLL1;

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public boolean f6341lLi1LL;

        public ILil() {
            this.f6338IL = 0;
        }

        public final void iIi1() {
            this.f26388IL1Iii = -1;
            this.f26389ILil = -1;
            this.f26387I1I = Integer.MIN_VALUE;
            this.f6341lLi1LL = false;
            this.f6340iILLL1 = false;
            if (FlexboxLayoutManager.this.mo5544il()) {
                if (FlexboxLayoutManager.this.f6331 == 0) {
                    this.f26390Ilil = FlexboxLayoutManager.this.f6327ill == 1;
                    return;
                } else {
                    this.f26390Ilil = FlexboxLayoutManager.this.f6331 == 2;
                    return;
                }
            }
            if (FlexboxLayoutManager.this.f6331 == 0) {
                this.f26390Ilil = FlexboxLayoutManager.this.f6327ill == 3;
            } else {
                this.f26390Ilil = FlexboxLayoutManager.this.f6331 == 2;
            }
        }

        /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
        public final void m5602lIlii(View view) {
            OrientationHelper orientationHelper = FlexboxLayoutManager.this.f6331 == 0 ? FlexboxLayoutManager.this.f6320LIl : FlexboxLayoutManager.this.f6326ili11;
            if (FlexboxLayoutManager.this.mo5544il() || !FlexboxLayoutManager.this.f6328lliiI1) {
                if (this.f26390Ilil) {
                    this.f26387I1I = orientationHelper.getDecoratedEnd(view) + orientationHelper.getTotalSpaceChange();
                } else {
                    this.f26387I1I = orientationHelper.getDecoratedStart(view);
                }
            } else if (this.f26390Ilil) {
                this.f26387I1I = orientationHelper.getDecoratedStart(view) + orientationHelper.getTotalSpaceChange();
            } else {
                this.f26387I1I = orientationHelper.getDecoratedEnd(view);
            }
            this.f26388IL1Iii = FlexboxLayoutManager.this.getPosition(view);
            this.f6340iILLL1 = false;
            int[] iArr = FlexboxLayoutManager.this.f6315I1L11L.f26392I1I;
            int i = this.f26388IL1Iii;
            if (i == -1) {
                i = 0;
            }
            int i2 = iArr[i];
            this.f26389ILil = i2 != -1 ? i2 : 0;
            if (FlexboxLayoutManager.this.f6323iI1iI.size() > this.f26389ILil) {
                this.f26388IL1Iii = ((com.google.android.flexbox.ILil) FlexboxLayoutManager.this.f6323iI1iI.get(this.f26389ILil)).f26403Lil;
            }
        }

        /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
        public final void m5603llL1ii() {
            if (FlexboxLayoutManager.this.mo5544il() || !FlexboxLayoutManager.this.f6328lliiI1) {
                this.f26387I1I = this.f26390Ilil ? FlexboxLayoutManager.this.f6326ili11.getEndAfterPadding() : FlexboxLayoutManager.this.f6326ili11.getStartAfterPadding();
            } else {
                this.f26387I1I = this.f26390Ilil ? FlexboxLayoutManager.this.f6326ili11.getEndAfterPadding() : FlexboxLayoutManager.this.getWidth() - FlexboxLayoutManager.this.f6326ili11.getStartAfterPadding();
            }
        }

        public String toString() {
            return "AnchorInfo{mPosition=" + this.f26388IL1Iii + ", mFlexLinePosition=" + this.f26389ILil + ", mCoordinate=" + this.f26387I1I + ", mPerpendicularCoordinate=" + this.f6338IL + ", mLayoutFromEnd=" + this.f26390Ilil + ", mValid=" + this.f6341lLi1LL + ", mAssignedFromSavedState=" + this.f6340iILLL1 + AbstractJsonLexerKt.END_OBJ;
        }
    }

    public static class LayoutParams extends RecyclerView.LayoutParams implements FlexItem {
        public static final Parcelable.Creator<LayoutParams> CREATOR = new IL1Iii();

        /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
        public boolean f6342I1L11L;

        /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
        public int f6343IIiI;

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public int f6344L11;

        /* JADX INFO: renamed from: LLL, reason: collision with root package name */
        public int f26391LLL;

        /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
        public float f6345LlIl;

        /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
        public int f6346iI1iI;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public float f6347ill;

        /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
        public int f6348lliiI1;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public float f6349;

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
            this.f6347ill = 0.0f;
            this.f6349 = 1.0f;
            this.f6344L11 = -1;
            this.f6345LlIl = -1.0f;
            this.f26391LLL = ViewCompat.MEASURED_SIZE_MASK;
            this.f6346iI1iI = ViewCompat.MEASURED_SIZE_MASK;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getOrder() {
            return 1;
        }

        @Override // com.google.android.flexbox.FlexItem
        public float I11li1() {
            return this.f6349;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* JADX INFO: renamed from: IIi丨丨I */
        public int mo5520IIiI() {
            return ((ViewGroup.MarginLayoutParams) this).leftMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* JADX INFO: renamed from: ILL丨Ii */
        public int mo5521ILLIi() {
            return this.f6346iI1iI;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int ILil() {
            return this.f6343IIiI;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* JADX INFO: renamed from: I丨Ii */
        public int mo5522IIi() {
            return this.f26391LLL;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* JADX INFO: renamed from: I丨L */
        public int mo5523IL() {
            return ((ViewGroup.MarginLayoutParams) this).topMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* JADX INFO: renamed from: L11丨丨丨1 */
        public float mo5524L111() {
            return this.f6345LlIl;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int LLL() {
            return this.f6348lliiI1;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int Lil() {
            return ((ViewGroup.MarginLayoutParams) this).bottomMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* JADX INFO: renamed from: L丨1l */
        public boolean mo5525L1l() {
            return this.f6342I1L11L;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* JADX INFO: renamed from: L丨lLLL */
        public float mo5526LlLLL() {
            return this.f6347ill;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getHeight() {
            return ((ViewGroup.MarginLayoutParams) this).height;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getWidth() {
            return ((ViewGroup.MarginLayoutParams) this).width;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int iIi1() {
            return this.f6344L11;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* JADX INFO: renamed from: l丨liiI1 */
        public int mo5527lliiI1() {
            return ((ViewGroup.MarginLayoutParams) this).rightMargin;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeFloat(this.f6347ill);
            parcel.writeFloat(this.f6349);
            parcel.writeInt(this.f6344L11);
            parcel.writeFloat(this.f6345LlIl);
            parcel.writeInt(this.f6343IIiI);
            parcel.writeInt(this.f6348lliiI1);
            parcel.writeInt(this.f26391LLL);
            parcel.writeInt(this.f6346iI1iI);
            parcel.writeByte(this.f6342I1L11L ? (byte) 1 : (byte) 0);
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
            this.f6348lliiI1 = i;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* JADX INFO: renamed from: 丨丨丨丨 */
        public void mo5529(int i) {
            this.f6343IIiI = i;
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
            this.f6347ill = 0.0f;
            this.f6349 = 1.0f;
            this.f6344L11 = -1;
            this.f6345LlIl = -1.0f;
            this.f26391LLL = ViewCompat.MEASURED_SIZE_MASK;
            this.f6346iI1iI = ViewCompat.MEASURED_SIZE_MASK;
        }

        public LayoutParams(Parcel parcel) {
            super(-2, -2);
            this.f6347ill = 0.0f;
            this.f6349 = 1.0f;
            this.f6344L11 = -1;
            this.f6345LlIl = -1.0f;
            this.f26391LLL = ViewCompat.MEASURED_SIZE_MASK;
            this.f6346iI1iI = ViewCompat.MEASURED_SIZE_MASK;
            this.f6347ill = parcel.readFloat();
            this.f6349 = parcel.readFloat();
            this.f6344L11 = parcel.readInt();
            this.f6345LlIl = parcel.readFloat();
            this.f6343IIiI = parcel.readInt();
            this.f6348lliiI1 = parcel.readInt();
            this.f26391LLL = parcel.readInt();
            this.f6346iI1iI = parcel.readInt();
            this.f6342I1L11L = parcel.readByte() != 0;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).leftMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).rightMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).topMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).height = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).width = parcel.readInt();
        }
    }

    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new IL1Iii();

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public int f6350ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public int f6351;

        public static class IL1Iii implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: ILil, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        }

        public final void ILL() {
            this.f6350ill = -1;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String toString() {
            return "SavedState{mAnchorPosition=" + this.f6350ill + ", mAnchorOffset=" + this.f6351 + AbstractJsonLexerKt.END_OBJ;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.f6350ill);
            parcel.writeInt(this.f6351);
        }

        /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
        public final boolean m5607il(int i) {
            int i2 = this.f6350ill;
            return i2 >= 0 && i2 < i;
        }

        public SavedState() {
        }

        public SavedState(Parcel parcel) {
            this.f6350ill = parcel.readInt();
            this.f6351 = parcel.readInt();
        }

        public SavedState(SavedState savedState) {
            this.f6350ill = savedState.f6350ill;
            this.f6351 = savedState.f6351;
        }
    }

    public FlexboxLayoutManager(Context context, int i, int i2) {
        m5552I1L11L(i);
        m5554ILLIi(i2);
        m5565iI1iI(4);
        setAutoMeasureEnabled(true);
        this.f26376L1iI1 = context;
    }

    public final View I11L(int i) {
        View viewM5570lIII = m5570lIII(0, getChildCount(), i);
        if (viewM5570lIII == null) {
            return null;
        }
        int i2 = this.f6315I1L11L.f26392I1I[getPosition(viewM5570lIII)];
        if (i2 == -1) {
            return null;
        }
        return llliI(viewM5570lIII, (com.google.android.flexbox.ILil) this.f6323iI1iI.get(i2));
    }

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public void m5554ILLIi(int i) {
        if (i == 2) {
            throw new UnsupportedOperationException("wrap_reverse is not supported in FlexboxLayoutManager");
        }
        int i2 = this.f6331;
        if (i2 != i) {
            if (i2 == 0 || i == 0) {
                removeAllViews();
                iIlLiL();
            }
            this.f6331 = i;
            this.f6326ili11 = null;
            this.f6320LIl = null;
            requestLayout();
        }
    }

    @Override // com.google.android.flexbox.IL1Iii
    /* JADX INFO: renamed from: I丨iL */
    public void mo5535IiL(com.google.android.flexbox.ILil iLil) {
    }

    public int findFirstVisibleItemPosition() {
        View viewM5564LlLLL = m5564LlLLL(0, getChildCount(), false);
        if (viewM5564LlLLL == null) {
            return -1;
        }
        return getPosition(viewM5564LlLLL);
    }

    @Override // com.google.android.flexbox.IL1Iii
    public int getAlignContent() {
        return 5;
    }

    public final View getChildClosestToStart() {
        return getChildAt(0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsUpdated(RecyclerView recyclerView, int i, int i2, Object obj) {
        super.onItemsUpdated(recyclerView, i, i2, obj);
        m5559LIl(i);
    }

    private void ensureLayoutState() {
        if (this.f26380iIilII1 == null) {
            this.f26380iIilII1 = new I1I();
        }
    }

    public final void I11li1() {
        if (this.f6326ili11 != null) {
            return;
        }
        if (mo5544il()) {
            if (this.f6331 == 0) {
                this.f6326ili11 = OrientationHelper.createHorizontalHelper(this);
                this.f6320LIl = OrientationHelper.createVerticalHelper(this);
                return;
            } else {
                this.f6326ili11 = OrientationHelper.createVerticalHelper(this);
                this.f6320LIl = OrientationHelper.createHorizontalHelper(this);
                return;
            }
        }
        if (this.f6331 == 0) {
            this.f6326ili11 = OrientationHelper.createVerticalHelper(this);
            this.f6320LIl = OrientationHelper.createHorizontalHelper(this);
        } else {
            this.f6326ili11 = OrientationHelper.createHorizontalHelper(this);
            this.f6320LIl = OrientationHelper.createVerticalHelper(this);
        }
    }

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public void m5552I1L11L(int i) {
        if (this.f6327ill != i) {
            removeAllViews();
            this.f6327ill = i;
            this.f6326ili11 = null;
            this.f6320LIl = null;
            iIlLiL();
            requestLayout();
        }
    }

    @Override // com.google.android.flexbox.IL1Iii
    public void IL1Iii(View view, int i, int i2, com.google.android.flexbox.ILil iLil) {
        calculateItemDecorationsForChild(view, f26373ill1LI1l);
        if (mo5544il()) {
            int leftDecorationWidth = getLeftDecorationWidth(view) + getRightDecorationWidth(view);
            iLil.f26402Ilil += leftDecorationWidth;
            iLil.f6364lLi1LL += leftDecorationWidth;
        } else {
            int topDecorationHeight = getTopDecorationHeight(view) + getBottomDecorationHeight(view);
            iLil.f26402Ilil += topDecorationHeight;
            iLil.f6364lLi1LL += topDecorationHeight;
        }
    }

    @Override // com.google.android.flexbox.IL1Iii
    public View ILil(int i) {
        View view = (View) this.f6330i11i.get(i);
        return view != null ? view : this.f6317ILLIi.getViewForPosition(i);
    }

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public final void m5555I(ILil iLil, boolean z, boolean z2) {
        if (z2) {
            m5572lliiI1();
        } else {
            this.f26380iIilII1.f26385ILil = false;
        }
        if (mo5544il() || !this.f6328lliiI1) {
            this.f26380iIilII1.f26384IL1Iii = this.f6326ili11.getEndAfterPadding() - iLil.f26387I1I;
        } else {
            this.f26380iIilII1.f26384IL1Iii = iLil.f26387I1I - getPaddingRight();
        }
        this.f26380iIilII1.f6332IL = iLil.f26388IL1Iii;
        this.f26380iIilII1.f6333IiL = 1;
        this.f26380iIilII1.f6334L11I = 1;
        this.f26380iIilII1.f26386Ilil = iLil.f26387I1I;
        this.f26380iIilII1.f6336lLi1LL = Integer.MIN_VALUE;
        this.f26380iIilII1.f26383I1I = iLil.f26389ILil;
        if (!z || this.f6323iI1iI.size() <= 1 || iLil.f26389ILil < 0 || iLil.f26389ILil >= this.f6323iI1iI.size() - 1) {
            return;
        }
        com.google.android.flexbox.ILil iLil2 = (com.google.android.flexbox.ILil) this.f6323iI1iI.get(iLil.f26389ILil);
        I1I.m5585L11I(this.f26380iIilII1);
        this.f26380iIilII1.f6332IL += iLil2.ILil();
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public final void m5562LlLiLL(int i, int i2) {
        this.f26380iIilII1.f6334L11I = i;
        boolean zMo5544il = mo5544il();
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getWidth(), getWidthMode());
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getHeight(), getHeightMode());
        boolean z = !zMo5544il && this.f6328lliiI1;
        if (i == 1) {
            View childAt = getChildAt(getChildCount() - 1);
            this.f26380iIilII1.f26386Ilil = this.f6326ili11.getDecoratedEnd(childAt);
            int position = getPosition(childAt);
            View viewM55791 = m55791(childAt, (com.google.android.flexbox.ILil) this.f6323iI1iI.get(this.f6315I1L11L.f26392I1I[position]));
            this.f26380iIilII1.f6333IiL = 1;
            I1I i1i = this.f26380iIilII1;
            i1i.f6332IL = position + i1i.f6333IiL;
            if (this.f6315I1L11L.f26392I1I.length <= this.f26380iIilII1.f6332IL) {
                this.f26380iIilII1.f26383I1I = -1;
            } else {
                I1I i1i2 = this.f26380iIilII1;
                i1i2.f26383I1I = this.f6315I1L11L.f26392I1I[i1i2.f6332IL];
            }
            if (z) {
                this.f26380iIilII1.f26386Ilil = this.f6326ili11.getDecoratedStart(viewM55791);
                this.f26380iIilII1.f6336lLi1LL = (-this.f6326ili11.getDecoratedStart(viewM55791)) + this.f6326ili11.getStartAfterPadding();
                I1I i1i3 = this.f26380iIilII1;
                i1i3.f6336lLi1LL = i1i3.f6336lLi1LL >= 0 ? this.f26380iIilII1.f6336lLi1LL : 0;
            } else {
                this.f26380iIilII1.f26386Ilil = this.f6326ili11.getDecoratedEnd(viewM55791);
                this.f26380iIilII1.f6336lLi1LL = this.f6326ili11.getDecoratedEnd(viewM55791) - this.f6326ili11.getEndAfterPadding();
            }
            if ((this.f26380iIilII1.f26383I1I == -1 || this.f26380iIilII1.f26383I1I > this.f6323iI1iI.size() - 1) && this.f26380iIilII1.f6332IL <= getFlexItemCount()) {
                int i3 = i2 - this.f26380iIilII1.f6336lLi1LL;
                this.f26375I1IILIIL.IL1Iii();
                if (i3 > 0) {
                    if (zMo5544il) {
                        this.f6315I1L11L.m5613IL(this.f26375I1IILIIL, iMakeMeasureSpec, iMakeMeasureSpec2, i3, this.f26380iIilII1.f6332IL, this.f6323iI1iI);
                    } else {
                        this.f6315I1L11L.m5624iILLL1(this.f26375I1IILIIL, iMakeMeasureSpec, iMakeMeasureSpec2, i3, this.f26380iIilII1.f6332IL, this.f6323iI1iI);
                    }
                    this.f6315I1L11L.m5631llL1ii(iMakeMeasureSpec, iMakeMeasureSpec2, this.f26380iIilII1.f6332IL);
                    this.f6315I1L11L.i1(this.f26380iIilII1.f6332IL);
                }
            }
        } else {
            View childAt2 = getChildAt(0);
            this.f26380iIilII1.f26386Ilil = this.f6326ili11.getDecoratedStart(childAt2);
            int position2 = getPosition(childAt2);
            View viewLlliI = llliI(childAt2, (com.google.android.flexbox.ILil) this.f6323iI1iI.get(this.f6315I1L11L.f26392I1I[position2]));
            this.f26380iIilII1.f6333IiL = 1;
            int i4 = this.f6315I1L11L.f26392I1I[position2];
            if (i4 == -1) {
                i4 = 0;
            }
            if (i4 > 0) {
                this.f26380iIilII1.f6332IL = position2 - ((com.google.android.flexbox.ILil) this.f6323iI1iI.get(i4 - 1)).ILil();
            } else {
                this.f26380iIilII1.f6332IL = -1;
            }
            this.f26380iIilII1.f26383I1I = i4 > 0 ? i4 - 1 : 0;
            if (z) {
                this.f26380iIilII1.f26386Ilil = this.f6326ili11.getDecoratedEnd(viewLlliI);
                this.f26380iIilII1.f6336lLi1LL = this.f6326ili11.getDecoratedEnd(viewLlliI) - this.f6326ili11.getEndAfterPadding();
                I1I i1i4 = this.f26380iIilII1;
                i1i4.f6336lLi1LL = i1i4.f6336lLi1LL >= 0 ? this.f26380iIilII1.f6336lLi1LL : 0;
            } else {
                this.f26380iIilII1.f26386Ilil = this.f6326ili11.getDecoratedStart(viewLlliI);
                this.f26380iIilII1.f6336lLi1LL = (-this.f6326ili11.getDecoratedStart(viewLlliI)) + this.f6326ili11.getStartAfterPadding();
            }
        }
        I1I i1i5 = this.f26380iIilII1;
        i1i5.f26384IL1Iii = i2 - i1i5.f6336lLi1LL;
    }

    @Override // com.google.android.flexbox.IL1Iii
    /* JADX INFO: renamed from: L丨1丨1丨I */
    public void mo5537L11I(int i, View view) {
        this.f6330i11i.put(i, view);
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public final View m5564LlLLL(int i, int i2, boolean z) {
        int i3 = i2 > i ? 1 : -1;
        while (i != i2) {
            View childAt = getChildAt(i);
            if (m5556IIi(childAt, z)) {
                return childAt;
            }
            i += i3;
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean canScrollHorizontally() {
        if (this.f6331 == 0) {
            return mo5544il();
        }
        if (!mo5544il()) {
            return true;
        }
        int width = getWidth();
        View view = this.f26382lL;
        return width > (view != null ? view.getWidth() : 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean canScrollVertically() {
        if (this.f6331 == 0) {
            return !mo5544il();
        }
        if (!mo5544il()) {
            int height = getHeight();
            View view = this.f26382lL;
            if (height <= (view != null ? view.getHeight() : 0)) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean checkLayoutParams(RecyclerView.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.LayoutParams generateLayoutParams(Context context, AttributeSet attributeSet) {
        return new LayoutParams(context, attributeSet);
    }

    @Override // com.google.android.flexbox.IL1Iii
    public int getAlignItems() {
        return this.f6321LlIl;
    }

    @Override // com.google.android.flexbox.IL1Iii
    public int getFlexDirection() {
        return this.f6327ill;
    }

    @Override // com.google.android.flexbox.IL1Iii
    public int getFlexItemCount() {
        return this.f6329li11.getItemCount();
    }

    @Override // com.google.android.flexbox.IL1Iii
    public List getFlexLinesInternal() {
        return this.f6323iI1iI;
    }

    @Override // com.google.android.flexbox.IL1Iii
    public int getFlexWrap() {
        return this.f6331;
    }

    @Override // com.google.android.flexbox.IL1Iii
    public int getLargestMainSize() {
        if (this.f6323iI1iI.size() == 0) {
            return 0;
        }
        int size = this.f6323iI1iI.size();
        int iMax = Integer.MIN_VALUE;
        for (int i = 0; i < size; i++) {
            iMax = Math.max(iMax, ((com.google.android.flexbox.ILil) this.f6323iI1iI.get(i)).f26402Ilil);
        }
        return iMax;
    }

    @Override // com.google.android.flexbox.IL1Iii
    public int getMaxLine() {
        return this.f6316IIiI;
    }

    @Override // com.google.android.flexbox.IL1Iii
    public int getSumOfCrossSize() {
        int size = this.f6323iI1iI.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += ((com.google.android.flexbox.ILil) this.f6323iI1iI.get(i2)).f6360iILLL1;
        }
        return i;
    }

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public void m5565iI1iI(int i) {
        int i2 = this.f6321LlIl;
        if (i2 != i) {
            if (i2 == 4 || i == 4) {
                removeAllViews();
                iIlLiL();
            }
            this.f6321LlIl = i;
            requestLayout();
        }
    }

    public final void iIlLiL() {
        this.f6323iI1iI.clear();
        this.f26378i1.iIi1();
        this.f26378i1.f6338IL = 0;
    }

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public final void m5566iiIIi11(ILil iLil, boolean z, boolean z2) {
        if (z2) {
            m5572lliiI1();
        } else {
            this.f26380iIilII1.f26385ILil = false;
        }
        if (mo5544il() || !this.f6328lliiI1) {
            this.f26380iIilII1.f26384IL1Iii = iLil.f26387I1I - this.f6326ili11.getStartAfterPadding();
        } else {
            this.f26380iIilII1.f26384IL1Iii = (this.f26382lL.getWidth() - iLil.f26387I1I) - this.f6326ili11.getStartAfterPadding();
        }
        this.f26380iIilII1.f6332IL = iLil.f26388IL1Iii;
        this.f26380iIilII1.f6333IiL = 1;
        this.f26380iIilII1.f6334L11I = -1;
        this.f26380iIilII1.f26386Ilil = iLil.f26387I1I;
        this.f26380iIilII1.f6336lLi1LL = Integer.MIN_VALUE;
        this.f26380iIilII1.f26383I1I = iLil.f26389ILil;
        if (!z || iLil.f26389ILil <= 0 || this.f6323iI1iI.size() <= iLil.f26389ILil) {
            return;
        }
        com.google.android.flexbox.ILil iLil2 = (com.google.android.flexbox.ILil) this.f6323iI1iI.get(iLil.f26389ILil);
        I1I.m5591il(this.f26380iIilII1);
        this.f26380iIilII1.f6332IL -= iLil2.ILil();
    }

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public final void m5567ili11(RecyclerView.State state, ILil iLil) {
        if (i1(state, iLil, this.f26379iI) || iIilII1(state, iLil)) {
            return;
        }
        iLil.m5603llL1ii();
        iLil.f26388IL1Iii = 0;
        iLil.f26389ILil = 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00cc  */
    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int m5568ill(com.google.android.flexbox.ILil r18, com.google.android.flexbox.FlexboxLayoutManager.I1I r19) {
        /*
            Method dump skipped, instruction units count: 419
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayoutManager.m5568ill(com.google.android.flexbox.ILil, com.google.android.flexbox.FlexboxLayoutManager$I1I):int");
    }

    public boolean isLayoutRtl() {
        return this.f6328lliiI1;
    }

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public int m5569l1IIi1(int i) {
        return this.f6315I1L11L.f26392I1I[i];
    }

    public List llI() {
        ArrayList arrayList = new ArrayList(this.f6323iI1iI.size());
        int size = this.f6323iI1iI.size();
        for (int i = 0; i < size; i++) {
            com.google.android.flexbox.ILil iLil = (com.google.android.flexbox.ILil) this.f6323iI1iI.get(i);
            if (iLil.ILil() != 0) {
                arrayList.add(iLil);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public void m5573li11(int i) {
        if (this.f6319L11 != i) {
            this.f6319L11 = i;
            requestLayout();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        int i;
        int i2;
        this.f6317ILLIi = recycler;
        this.f6329li11 = state;
        int itemCount = state.getItemCount();
        if (itemCount == 0 && state.isPreLayout()) {
            return;
        }
        LLL();
        I11li1();
        ensureLayoutState();
        this.f6315I1L11L.iIlLiL(itemCount);
        this.f6315I1L11L.I11li1(itemCount);
        this.f6315I1L11L.iIi1(itemCount);
        this.f26380iIilII1.f6337il = false;
        SavedState savedState = this.f26379iI;
        if (savedState != null && savedState.m5607il(itemCount)) {
            this.f6322LlLiLL = this.f26379iI.f6350ill;
        }
        if (!this.f26378i1.f6341lLi1LL || this.f6322LlLiLL != -1 || this.f26379iI != null) {
            this.f26378i1.iIi1();
            m5567ili11(state, this.f26378i1);
            this.f26378i1.f6341lLi1LL = true;
        }
        detachAndScrapAttachedViews(recycler);
        if (this.f26378i1.f26390Ilil) {
            m5566iiIIi11(this.f26378i1, false, true);
        } else {
            m5555I(this.f26378i1, false, true);
        }
        iI(itemCount);
        if (this.f26378i1.f26390Ilil) {
            m5575lL(recycler, state, this.f26380iIilII1);
            i2 = this.f26380iIilII1.f26386Ilil;
            m5555I(this.f26378i1, true, false);
            m5575lL(recycler, state, this.f26380iIilII1);
            i = this.f26380iIilII1.f26386Ilil;
        } else {
            m5575lL(recycler, state, this.f26380iIilII1);
            i = this.f26380iIilII1.f26386Ilil;
            m5566iiIIi11(this.f26378i1, true, false);
            m5575lL(recycler, state, this.f26380iIilII1);
            i2 = this.f26380iIilII1.f26386Ilil;
        }
        if (getChildCount() > 0) {
            if (this.f26378i1.f26390Ilil) {
                fixLayoutStartGap(i2 + fixLayoutEndGap(i, recycler, state, true), recycler, state, false);
            } else {
                fixLayoutEndGap(i + fixLayoutStartGap(i2, recycler, state, true), recycler, state, false);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            this.f26379iI = (SavedState) parcelable;
            requestLayout();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public Parcelable onSaveInstanceState() {
        if (this.f26379iI != null) {
            return new SavedState(this.f26379iI);
        }
        SavedState savedState = new SavedState();
        if (getChildCount() <= 0) {
            savedState.ILL();
            return savedState;
        }
        View childClosestToStart = getChildClosestToStart();
        savedState.f6350ill = getPosition(childClosestToStart);
        savedState.f6351 = this.f6326ili11.getDecoratedStart(childClosestToStart) - this.f6326ili11.getStartAfterPadding();
        return savedState;
    }

    public final void recycleChildren(RecyclerView.Recycler recycler, int i, int i2) {
        while (i2 >= i) {
            removeAndRecycleViewAt(i2, recycler);
            i2--;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void scrollToPosition(int i) {
        this.f6322LlLiLL = i;
        this.f6318I = Integer.MIN_VALUE;
        SavedState savedState = this.f26379iI;
        if (savedState != null) {
            savedState.ILL();
        }
        requestLayout();
    }

    @Override // com.google.android.flexbox.IL1Iii
    public void setFlexLines(List list) {
        this.f6323iI1iI = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int i) {
        LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller(recyclerView.getContext());
        linearSmoothScroller.setTargetPosition(i);
        startSmoothScroll(linearSmoothScroller);
    }

    @Override // com.google.android.flexbox.IL1Iii
    /* JADX INFO: renamed from: 丨il */
    public boolean mo5544il() {
        int i = this.f6327ill;
        return i == 0 || i == 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00d2  */
    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int m5580(com.google.android.flexbox.ILil r21, com.google.android.flexbox.FlexboxLayoutManager.I1I r22) {
        /*
            Method dump skipped, instruction units count: 516
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayoutManager.m5580(com.google.android.flexbox.ILil, com.google.android.flexbox.FlexboxLayoutManager$I1I):int");
    }

    public static boolean isMeasurementUpToDate(int i, int i2, int i3) {
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        if (i3 > 0 && i != i3) {
            return false;
        }
        if (mode != Integer.MIN_VALUE) {
            if (mode == 0) {
                return true;
            }
            if (mode != 1073741824 || size != i) {
                return false;
            }
            return true;
        }
        if (size < i) {
            return false;
        }
        return true;
    }

    private boolean shouldMeasureChild(View view, int i, int i2, RecyclerView.LayoutParams layoutParams) {
        if (!view.isLayoutRequested() && isMeasurementCacheEnabled() && isMeasurementUpToDate(view.getWidth(), i, ((ViewGroup.MarginLayoutParams) layoutParams).width) && isMeasurementUpToDate(view.getHeight(), i2, ((ViewGroup.MarginLayoutParams) layoutParams).height)) {
            return false;
        }
        return true;
    }

    @Override // com.google.android.flexbox.IL1Iii
    public int I1I(int i, int i2, int i3) {
        return RecyclerView.LayoutManager.getChildMeasureSpec(getHeight(), getHeightMode(), i2, i3, canScrollVertically());
    }

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final void m5553IIiI(RecyclerView.Recycler recycler, I1I i1i) {
        int childCount;
        if (i1i.f6336lLi1LL >= 0 && (childCount = getChildCount()) != 0) {
            int i = this.f6315I1L11L.f26392I1I[getPosition(getChildAt(0))];
            int i2 = -1;
            if (i == -1) {
                return;
            }
            com.google.android.flexbox.ILil iLil = (com.google.android.flexbox.ILil) this.f6323iI1iI.get(i);
            int i3 = 0;
            while (true) {
                if (i3 >= childCount) {
                    break;
                }
                View childAt = getChildAt(i3);
                if (!iIi1(childAt, i1i.f6336lLi1LL)) {
                    break;
                }
                if (iLil.f26404LlLI1 == getPosition(childAt)) {
                    if (i >= this.f6323iI1iI.size() - 1) {
                        i2 = i3;
                        break;
                    } else {
                        i += i1i.f6334L11I;
                        iLil = (com.google.android.flexbox.ILil) this.f6323iI1iI.get(i);
                        i2 = i3;
                    }
                }
                i3++;
            }
            recycleChildren(recycler, 0, i2);
        }
    }

    @Override // com.google.android.flexbox.IL1Iii
    public View Ilil(int i) {
        return ILil(i);
    }

    /* JADX INFO: renamed from: I丨Ii, reason: contains not printable characters */
    public final boolean m5556IIi(View view, boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int width = getWidth() - getPaddingRight();
        int height = getHeight() - getPaddingBottom();
        int iM5558L111 = m5558L111(view);
        int iM5577 = m5577(view);
        int iM5578LLlI1 = m5578LLlI1(view);
        int iLL1IL = LL1IL(view);
        if (paddingLeft <= iM5558L111 && width >= iM5578LLlI1) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (iM5558L111 < width && iM5578LLlI1 < paddingLeft) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (paddingTop <= iM5577 && height >= iLL1IL) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (iM5577 < height && iLL1IL < paddingTop) {
            z5 = false;
        } else {
            z5 = true;
        }
        if (z) {
            if (z2 && z4) {
                return true;
            }
            return false;
        }
        if (z3 && z5) {
            return true;
        }
        return false;
    }

    @Override // com.google.android.flexbox.IL1Iii
    /* JADX INFO: renamed from: I丨L */
    public int mo5534IL(View view) {
        int leftDecorationWidth;
        int rightDecorationWidth;
        if (mo5544il()) {
            leftDecorationWidth = getTopDecorationHeight(view);
            rightDecorationWidth = getBottomDecorationHeight(view);
        } else {
            leftDecorationWidth = getLeftDecorationWidth(view);
            rightDecorationWidth = getRightDecorationWidth(view);
        }
        return leftDecorationWidth + rightDecorationWidth;
    }

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final void m5557L11(RecyclerView.Recycler recycler, I1I i1i) {
        if (!i1i.f6337il) {
            return;
        }
        if (i1i.f6334L11I == -1) {
            m5561LlIl(recycler, i1i);
        } else {
            m5553IIiI(recycler, i1i);
        }
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public final int m5558L111(View view) {
        return getDecoratedLeft(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) view.getLayoutParams())).leftMargin;
    }

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public final void m5559LIl(int i) {
        if (i < findLastVisibleItemPosition()) {
            int childCount = getChildCount();
            this.f6315I1L11L.iIlLiL(childCount);
            this.f6315I1L11L.I11li1(childCount);
            this.f6315I1L11L.iIi1(childCount);
            if (i < this.f6315I1L11L.f26392I1I.length) {
                this.f26381l1Lll = i;
                View childClosestToStart = getChildClosestToStart();
                if (childClosestToStart == null) {
                    return;
                }
                this.f6322LlLiLL = getPosition(childClosestToStart);
                if (!mo5544il() && this.f6328lliiI1) {
                    this.f6318I = this.f6326ili11.getDecoratedEnd(childClosestToStart) + this.f6326ili11.getEndPadding();
                } else {
                    this.f6318I = this.f6326ili11.getDecoratedStart(childClosestToStart) - this.f6326ili11.getStartAfterPadding();
                }
            }
        }
    }

    /* JADX INFO: renamed from: LI丨丨l丨l, reason: contains not printable characters */
    public final int m5560LIll(com.google.android.flexbox.ILil iLil, I1I i1i) {
        if (mo5544il()) {
            return m5568ill(iLil, i1i);
        }
        return m5580(iLil, i1i);
    }

    public final int LL1IL(View view) {
        return getDecoratedBottom(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) view.getLayoutParams())).bottomMargin;
    }

    public final void LLL() {
        boolean z;
        boolean z2;
        boolean z3;
        int layoutDirection = getLayoutDirection();
        int i = this.f6327ill;
        boolean z4 = false;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        this.f6328lliiI1 = false;
                        this.f26377LLL = false;
                        return;
                    }
                    if (layoutDirection == 1) {
                        z4 = true;
                    }
                    this.f6328lliiI1 = z4;
                    if (this.f6331 == 2) {
                        this.f6328lliiI1 = !z4;
                    }
                    this.f26377LLL = true;
                    return;
                }
                if (layoutDirection == 1) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                this.f6328lliiI1 = z3;
                if (this.f6331 == 2) {
                    this.f6328lliiI1 = !z3;
                }
                this.f26377LLL = false;
                return;
            }
            if (layoutDirection != 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.f6328lliiI1 = z2;
            if (this.f6331 == 2) {
                z4 = true;
            }
            this.f26377LLL = z4;
            return;
        }
        if (layoutDirection == 1) {
            z = true;
        } else {
            z = false;
        }
        this.f6328lliiI1 = z;
        if (this.f6331 == 2) {
            z4 = true;
        }
        this.f26377LLL = z4;
    }

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final void m5561LlIl(RecyclerView.Recycler recycler, I1I i1i) {
        if (i1i.f6336lLi1LL >= 0) {
            this.f6326ili11.getEnd();
            int unused = i1i.f6336lLi1LL;
            int childCount = getChildCount();
            if (childCount != 0) {
                int i = childCount - 1;
                int i2 = this.f6315I1L11L.f26392I1I[getPosition(getChildAt(i))];
                if (i2 == -1) {
                    return;
                }
                com.google.android.flexbox.ILil iLil = (com.google.android.flexbox.ILil) this.f6323iI1iI.get(i2);
                int i3 = i;
                while (true) {
                    if (i3 < 0) {
                        break;
                    }
                    View childAt = getChildAt(i3);
                    if (!m5571lIlii(childAt, i1i.f6336lLi1LL)) {
                        break;
                    }
                    if (iLil.f26403Lil == getPosition(childAt)) {
                        if (i2 <= 0) {
                            childCount = i3;
                            break;
                        } else {
                            i2 += i1i.f6334L11I;
                            iLil = (com.google.android.flexbox.ILil) this.f6323iI1iI.get(i2);
                            childCount = i3;
                        }
                    }
                    i3--;
                }
                recycleChildren(recycler, childCount, i);
            }
        }
    }

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public final int m5563L1l(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        boolean z;
        if (getChildCount() == 0 || i == 0) {
            return 0;
        }
        I11li1();
        int i2 = 1;
        this.f26380iIilII1.f6337il = true;
        if (!mo5544il() && this.f6328lliiI1) {
            z = true;
        } else {
            z = false;
        }
        if (!z ? i <= 0 : i >= 0) {
            i2 = -1;
        }
        int iAbs = Math.abs(i);
        m5562LlLiLL(i2, iAbs);
        int iM5575lL = this.f26380iIilII1.f6336lLi1LL + m5575lL(recycler, state, this.f26380iIilII1);
        if (iM5575lL < 0) {
            return 0;
        }
        if (z) {
            if (iAbs > iM5575lL) {
                i = (-i2) * iM5575lL;
            }
        } else if (iAbs > iM5575lL) {
            i = i2 * iM5575lL;
        }
        this.f6326ili11.offsetChildren(-i);
        this.f26380iIilII1.f6335iILLL1 = i;
        return i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollExtent(RecyclerView.State state) {
        return computeScrollExtent(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollOffset(RecyclerView.State state) {
        return computeScrollOffset(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollRange(RecyclerView.State state) {
        return computeScrollRange(state);
    }

    public final int computeScrollExtent(RecyclerView.State state) {
        if (getChildCount() == 0) {
            return 0;
        }
        int itemCount = state.getItemCount();
        I11li1();
        View viewI11L = I11L(itemCount);
        View viewM5576l = m5576l(itemCount);
        if (state.getItemCount() == 0 || viewI11L == null || viewM5576l == null) {
            return 0;
        }
        return Math.min(this.f6326ili11.getTotalSpace(), this.f6326ili11.getDecoratedEnd(viewM5576l) - this.f6326ili11.getDecoratedStart(viewI11L));
    }

    public final int computeScrollOffset(RecyclerView.State state) {
        if (getChildCount() == 0) {
            return 0;
        }
        int itemCount = state.getItemCount();
        View viewI11L = I11L(itemCount);
        View viewM5576l = m5576l(itemCount);
        if (state.getItemCount() != 0 && viewI11L != null && viewM5576l != null) {
            int position = getPosition(viewI11L);
            int position2 = getPosition(viewM5576l);
            int iAbs = Math.abs(this.f6326ili11.getDecoratedEnd(viewM5576l) - this.f6326ili11.getDecoratedStart(viewI11L));
            int i = this.f6315I1L11L.f26392I1I[position];
            if (i != 0 && i != -1) {
                return Math.round((i * (iAbs / ((r4[position2] - i) + 1))) + (this.f6326ili11.getStartAfterPadding() - this.f6326ili11.getDecoratedStart(viewI11L)));
            }
        }
        return 0;
    }

    public final int computeScrollRange(RecyclerView.State state) {
        if (getChildCount() == 0) {
            return 0;
        }
        int itemCount = state.getItemCount();
        View viewI11L = I11L(itemCount);
        View viewM5576l = m5576l(itemCount);
        if (state.getItemCount() == 0 || viewI11L == null || viewM5576l == null) {
            return 0;
        }
        int iFindFirstVisibleItemPosition = findFirstVisibleItemPosition();
        return (int) ((Math.abs(this.f6326ili11.getDecoratedEnd(viewM5576l) - this.f6326ili11.getDecoratedStart(viewI11L)) / ((findLastVisibleItemPosition() - iFindFirstVisibleItemPosition) + 1)) * state.getItemCount());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller.ScrollVectorProvider
    public PointF computeScrollVectorForPosition(int i) {
        int i2;
        if (getChildCount() == 0) {
            return null;
        }
        if (i < getPosition(getChildAt(0))) {
            i2 = -1;
        } else {
            i2 = 1;
        }
        if (mo5544il()) {
            return new PointF(0.0f, i2);
        }
        return new PointF(i2, 0.0f);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollExtent(RecyclerView.State state) {
        return computeScrollExtent(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollOffset(RecyclerView.State state) {
        return computeScrollOffset(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollRange(RecyclerView.State state) {
        return computeScrollRange(state);
    }

    public int findLastVisibleItemPosition() {
        View viewM5564LlLLL = m5564LlLLL(getChildCount() - 1, -1, false);
        if (viewM5564LlLLL == null) {
            return -1;
        }
        return getPosition(viewM5564LlLLL);
    }

    public final int fixLayoutEndGap(int i, RecyclerView.Recycler recycler, RecyclerView.State state, boolean z) {
        int iM5563L1l;
        int endAfterPadding;
        if (!mo5544il() && this.f6328lliiI1) {
            int startAfterPadding = i - this.f6326ili11.getStartAfterPadding();
            if (startAfterPadding <= 0) {
                return 0;
            }
            iM5563L1l = m5563L1l(startAfterPadding, recycler, state);
        } else {
            int endAfterPadding2 = this.f6326ili11.getEndAfterPadding() - i;
            if (endAfterPadding2 <= 0) {
                return 0;
            }
            iM5563L1l = -m5563L1l(-endAfterPadding2, recycler, state);
        }
        int i2 = i + iM5563L1l;
        if (z && (endAfterPadding = this.f6326ili11.getEndAfterPadding() - i2) > 0) {
            this.f6326ili11.offsetChildren(endAfterPadding);
            return endAfterPadding + iM5563L1l;
        }
        return iM5563L1l;
    }

    public final int fixLayoutStartGap(int i, RecyclerView.Recycler recycler, RecyclerView.State state, boolean z) {
        int iM5563L1l;
        int startAfterPadding;
        if (!mo5544il() && this.f6328lliiI1) {
            int endAfterPadding = this.f6326ili11.getEndAfterPadding() - i;
            if (endAfterPadding <= 0) {
                return 0;
            }
            iM5563L1l = m5563L1l(-endAfterPadding, recycler, state);
        } else {
            int startAfterPadding2 = i - this.f6326ili11.getStartAfterPadding();
            if (startAfterPadding2 <= 0) {
                return 0;
            }
            iM5563L1l = -m5563L1l(startAfterPadding2, recycler, state);
        }
        int i2 = i + iM5563L1l;
        if (z && (startAfterPadding = i2 - this.f6326ili11.getStartAfterPadding()) > 0) {
            this.f6326ili11.offsetChildren(-startAfterPadding);
            return iM5563L1l - startAfterPadding;
        }
        return iM5563L1l;
    }

    public final boolean i1(RecyclerView.State state, ILil iLil, SavedState savedState) {
        int i;
        int decoratedStart;
        boolean z = false;
        if (!state.isPreLayout() && (i = this.f6322LlLiLL) != -1) {
            if (i >= 0 && i < state.getItemCount()) {
                iLil.f26388IL1Iii = this.f6322LlLiLL;
                iLil.f26389ILil = this.f6315I1L11L.f26392I1I[iLil.f26388IL1Iii];
                SavedState savedState2 = this.f26379iI;
                if (savedState2 != null && savedState2.m5607il(state.getItemCount())) {
                    iLil.f26387I1I = this.f6326ili11.getStartAfterPadding() + savedState.f6351;
                    iLil.f6340iILLL1 = true;
                    iLil.f26389ILil = -1;
                    return true;
                }
                if (this.f6318I == Integer.MIN_VALUE) {
                    View viewFindViewByPosition = findViewByPosition(this.f6322LlLiLL);
                    if (viewFindViewByPosition != null) {
                        if (this.f6326ili11.getDecoratedMeasurement(viewFindViewByPosition) > this.f6326ili11.getTotalSpace()) {
                            iLil.m5603llL1ii();
                            return true;
                        }
                        if (this.f6326ili11.getDecoratedStart(viewFindViewByPosition) - this.f6326ili11.getStartAfterPadding() < 0) {
                            iLil.f26387I1I = this.f6326ili11.getStartAfterPadding();
                            iLil.f26390Ilil = false;
                            return true;
                        }
                        if (this.f6326ili11.getEndAfterPadding() - this.f6326ili11.getDecoratedEnd(viewFindViewByPosition) < 0) {
                            iLil.f26387I1I = this.f6326ili11.getEndAfterPadding();
                            iLil.f26390Ilil = true;
                            return true;
                        }
                        if (iLil.f26390Ilil) {
                            decoratedStart = this.f6326ili11.getDecoratedEnd(viewFindViewByPosition) + this.f6326ili11.getTotalSpaceChange();
                        } else {
                            decoratedStart = this.f6326ili11.getDecoratedStart(viewFindViewByPosition);
                        }
                        iLil.f26387I1I = decoratedStart;
                    } else {
                        if (getChildCount() > 0) {
                            if (this.f6322LlLiLL < getPosition(getChildAt(0))) {
                                z = true;
                            }
                            iLil.f26390Ilil = z;
                        }
                        iLil.m5603llL1ii();
                    }
                    return true;
                }
                if (mo5544il() || !this.f6328lliiI1) {
                    iLil.f26387I1I = this.f6326ili11.getStartAfterPadding() + this.f6318I;
                } else {
                    iLil.f26387I1I = this.f6318I - this.f6326ili11.getEndPadding();
                }
                return true;
            }
            this.f6322LlLiLL = -1;
            this.f6318I = Integer.MIN_VALUE;
        }
        return false;
    }

    public final void iI(int i) {
        int i2;
        int iMin;
        int i3;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getWidth(), getWidthMode());
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getHeight(), getHeightMode());
        int width = getWidth();
        int height = getHeight();
        boolean z = false;
        if (mo5544il()) {
            int i4 = this.f6325iiIIi11;
            if (i4 != Integer.MIN_VALUE && i4 != width) {
                z = true;
            }
            i2 = this.f26380iIilII1.f26385ILil ? this.f26376L1iI1.getResources().getDisplayMetrics().heightPixels : this.f26380iIilII1.f26384IL1Iii;
        } else {
            int i5 = this.f6324iILilI;
            if (i5 != Integer.MIN_VALUE && i5 != height) {
                z = true;
            }
            if (!this.f26380iIilII1.f26385ILil) {
                i2 = this.f26380iIilII1.f26384IL1Iii;
            } else {
                i2 = this.f26376L1iI1.getResources().getDisplayMetrics().widthPixels;
            }
        }
        int i6 = i2;
        this.f6325iiIIi11 = width;
        this.f6324iILilI = height;
        int i7 = this.f26381l1Lll;
        if (i7 == -1 && (this.f6322LlLiLL != -1 || z)) {
            if (this.f26378i1.f26390Ilil) {
                return;
            }
            this.f6323iI1iI.clear();
            this.f26375I1IILIIL.IL1Iii();
            if (mo5544il()) {
                this.f6315I1L11L.Ilil(this.f26375I1IILIIL, iMakeMeasureSpec, iMakeMeasureSpec2, i6, this.f26378i1.f26388IL1Iii, this.f6323iI1iI);
            } else {
                this.f6315I1L11L.m5614IiL(this.f26375I1IILIIL, iMakeMeasureSpec, iMakeMeasureSpec2, i6, this.f26378i1.f26388IL1Iii, this.f6323iI1iI);
            }
            this.f6323iI1iI = this.f26375I1IILIIL.f26396IL1Iii;
            this.f6315I1L11L.LlLI1(iMakeMeasureSpec, iMakeMeasureSpec2);
            this.f6315I1L11L.iIilII1();
            ILil iLil = this.f26378i1;
            iLil.f26389ILil = this.f6315I1L11L.f26392I1I[iLil.f26388IL1Iii];
            this.f26380iIilII1.f26383I1I = this.f26378i1.f26389ILil;
            return;
        }
        if (i7 == -1) {
            iMin = this.f26378i1.f26388IL1Iii;
        } else {
            iMin = Math.min(i7, this.f26378i1.f26388IL1Iii);
        }
        int i8 = iMin;
        this.f26375I1IILIIL.IL1Iii();
        if (mo5544il()) {
            if (this.f6323iI1iI.size() > 0) {
                this.f6315I1L11L.m5636il(this.f6323iI1iI, i8);
                this.f6315I1L11L.ILil(this.f26375I1IILIIL, iMakeMeasureSpec, iMakeMeasureSpec2, i6, i8, this.f26378i1.f26388IL1Iii, this.f6323iI1iI);
                i3 = i8;
            } else {
                i3 = i8;
                this.f6315I1L11L.iIi1(i);
                this.f6315I1L11L.m5613IL(this.f26375I1IILIIL, iMakeMeasureSpec, iMakeMeasureSpec2, i6, 0, this.f6323iI1iI);
            }
        } else {
            i3 = i8;
            if (this.f6323iI1iI.size() > 0) {
                this.f6315I1L11L.m5636il(this.f6323iI1iI, i3);
                i8 = i3;
                this.f6315I1L11L.ILil(this.f26375I1IILIIL, iMakeMeasureSpec2, iMakeMeasureSpec, i6, i8, this.f26378i1.f26388IL1Iii, this.f6323iI1iI);
                iMakeMeasureSpec2 = iMakeMeasureSpec2;
                iMakeMeasureSpec = iMakeMeasureSpec;
                i3 = i8;
            } else {
                this.f6315I1L11L.iIi1(i);
                this.f6315I1L11L.m5624iILLL1(this.f26375I1IILIIL, iMakeMeasureSpec, iMakeMeasureSpec2, i6, 0, this.f6323iI1iI);
            }
        }
        this.f6323iI1iI = this.f26375I1IILIIL.f26396IL1Iii;
        this.f6315I1L11L.m5631llL1ii(iMakeMeasureSpec, iMakeMeasureSpec2, i3);
        this.f6315I1L11L.i1(i3);
    }

    public final boolean iIi1(View view, int i) {
        if (!mo5544il() && this.f6328lliiI1) {
            if (this.f6326ili11.getEnd() - this.f6326ili11.getDecoratedStart(view) > i) {
                return false;
            }
            return true;
        }
        if (this.f6326ili11.getDecoratedEnd(view) > i) {
            return false;
        }
        return true;
    }

    public final boolean iIilII1(RecyclerView.State state, ILil iLil) {
        View viewI11L;
        int startAfterPadding;
        if (getChildCount() == 0) {
            return false;
        }
        if (iLil.f26390Ilil) {
            viewI11L = m5576l(state.getItemCount());
        } else {
            viewI11L = I11L(state.getItemCount());
        }
        if (viewI11L != null) {
            iLil.m5602lIlii(viewI11L);
            if (!state.isPreLayout() && supportsPredictiveItemAnimations()) {
                if (this.f6326ili11.getDecoratedStart(viewI11L) >= this.f6326ili11.getEndAfterPadding() || this.f6326ili11.getDecoratedEnd(viewI11L) < this.f6326ili11.getStartAfterPadding()) {
                    if (iLil.f26390Ilil) {
                        startAfterPadding = this.f6326ili11.getEndAfterPadding();
                    } else {
                        startAfterPadding = this.f6326ili11.getStartAfterPadding();
                    }
                    iLil.f26387I1I = startAfterPadding;
                    return true;
                }
                return true;
            }
            return true;
        }
        return false;
    }

    @Override // com.google.android.flexbox.IL1Iii
    /* JADX INFO: renamed from: iI丨LLL1 */
    public int mo5539iILLL1(int i, int i2, int i3) {
        return RecyclerView.LayoutManager.getChildMeasureSpec(getWidth(), getWidthMode(), i2, i3, canScrollHorizontally());
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public final View m5570lIII(int i, int i2, int i3) {
        int i4;
        I11li1();
        ensureLayoutState();
        int startAfterPadding = this.f6326ili11.getStartAfterPadding();
        int endAfterPadding = this.f6326ili11.getEndAfterPadding();
        if (i2 > i) {
            i4 = 1;
        } else {
            i4 = -1;
        }
        View view = null;
        View view2 = null;
        while (i != i2) {
            View childAt = getChildAt(i);
            int position = getPosition(childAt);
            if (position >= 0 && position < i3) {
                if (((RecyclerView.LayoutParams) childAt.getLayoutParams()).isItemRemoved()) {
                    if (view2 == null) {
                        view2 = childAt;
                    }
                } else {
                    if (this.f6326ili11.getDecoratedStart(childAt) >= startAfterPadding && this.f6326ili11.getDecoratedEnd(childAt) <= endAfterPadding) {
                        return childAt;
                    }
                    if (view == null) {
                        view = childAt;
                    }
                }
            }
            i += i4;
        }
        if (view != null) {
            return view;
        }
        return view2;
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public final boolean m5571lIlii(View view, int i) {
        if (!mo5544il() && this.f6328lliiI1) {
            if (this.f6326ili11.getDecoratedEnd(view) > i) {
                return false;
            }
            return true;
        }
        if (this.f6326ili11.getDecoratedStart(view) < this.f6326ili11.getEnd() - i) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.view.View llliI(android.view.View r6, com.google.android.flexbox.ILil r7) {
        /*
            r5 = this;
            boolean r0 = r5.mo5544il()
            int r7 = r7.f6357IiL
            r1 = 1
        L7:
            if (r1 >= r7) goto L3f
            android.view.View r2 = r5.getChildAt(r1)
            if (r2 == 0) goto L3c
            int r3 = r2.getVisibility()
            r4 = 8
            if (r3 != r4) goto L18
            goto L3c
        L18:
            boolean r3 = r5.f6328lliiI1
            if (r3 == 0) goto L2d
            if (r0 != 0) goto L2d
            androidx.recyclerview.widget.OrientationHelper r3 = r5.f6326ili11
            int r3 = r3.getDecoratedEnd(r6)
            androidx.recyclerview.widget.OrientationHelper r4 = r5.f6326ili11
            int r4 = r4.getDecoratedEnd(r2)
            if (r3 >= r4) goto L3c
            goto L3b
        L2d:
            androidx.recyclerview.widget.OrientationHelper r3 = r5.f6326ili11
            int r3 = r3.getDecoratedStart(r6)
            androidx.recyclerview.widget.OrientationHelper r4 = r5.f6326ili11
            int r4 = r4.getDecoratedStart(r2)
            if (r3 <= r4) goto L3c
        L3b:
            r6 = r2
        L3c:
            int r1 = r1 + 1
            goto L7
        L3f:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayoutManager.llliI(android.view.View, com.google.android.flexbox.ILil):android.view.View");
    }

    @Override // com.google.android.flexbox.IL1Iii
    /* JADX INFO: renamed from: l丨Li1LL */
    public int mo5543lLi1LL(View view, int i, int i2) {
        int topDecorationHeight;
        int bottomDecorationHeight;
        if (mo5544il()) {
            topDecorationHeight = getLeftDecorationWidth(view);
            bottomDecorationHeight = getRightDecorationWidth(view);
        } else {
            topDecorationHeight = getTopDecorationHeight(view);
            bottomDecorationHeight = getBottomDecorationHeight(view);
        }
        return topDecorationHeight + bottomDecorationHeight;
    }

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final void m5572lliiI1() {
        int widthMode;
        boolean z;
        if (mo5544il()) {
            widthMode = getHeightMode();
        } else {
            widthMode = getWidthMode();
        }
        I1I i1i = this.f26380iIilII1;
        if (widthMode != 0 && widthMode != Integer.MIN_VALUE) {
            z = false;
        } else {
            z = true;
        }
        i1i.f26385ILil = z;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onAdapterChanged(RecyclerView.Adapter adapter, RecyclerView.Adapter adapter2) {
        removeAllViews();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onAttachedToWindow(RecyclerView recyclerView) {
        super.onAttachedToWindow(recyclerView);
        this.f26382lL = (View) recyclerView.getParent();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onDetachedFromWindow(RecyclerView recyclerView, RecyclerView.Recycler recycler) {
        super.onDetachedFromWindow(recyclerView, recycler);
        if (this.f26374I1) {
            removeAndRecycleAllViews(recycler);
            recycler.clear();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsAdded(RecyclerView recyclerView, int i, int i2) {
        super.onItemsAdded(recyclerView, i, i2);
        m5559LIl(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsMoved(RecyclerView recyclerView, int i, int i2, int i3) {
        super.onItemsMoved(recyclerView, i, i2, i3);
        m5559LIl(Math.min(i, i2));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsRemoved(RecyclerView recyclerView, int i, int i2) {
        super.onItemsRemoved(recyclerView, i, i2);
        m5559LIl(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsUpdated(RecyclerView recyclerView, int i, int i2) {
        super.onItemsUpdated(recyclerView, i, i2);
        m5559LIl(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutCompleted(RecyclerView.State state) {
        super.onLayoutCompleted(state);
        this.f26379iI = null;
        this.f6322LlLiLL = -1;
        this.f6318I = Integer.MIN_VALUE;
        this.f26381l1Lll = -1;
        this.f26378i1.iIi1();
        this.f6330i11i.clear();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollHorizontallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (mo5544il() && (this.f6331 != 0 || !mo5544il())) {
            int iM5574iILLl = m5574iILLl(i);
            this.f26378i1.f6338IL += iM5574iILLl;
            this.f6320LIl.offsetChildren(-iM5574iILLl);
            return iM5574iILLl;
        }
        int iM5563L1l = m5563L1l(i, recycler, state);
        this.f6330i11i.clear();
        return iM5563L1l;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollVerticallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (!mo5544il() && (this.f6331 != 0 || mo5544il())) {
            int iM5574iILLl = m5574iILLl(i);
            this.f26378i1.f6338IL += iM5574iILLl;
            this.f6320LIl.offsetChildren(-iM5574iILLl);
            return iM5574iILLl;
        }
        int iM5563L1l = m5563L1l(i, recycler, state);
        this.f6330i11i.clear();
        return iM5563L1l;
    }

    /* JADX INFO: renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public final int m5574iILLl(int i) {
        int height;
        int height2;
        if (getChildCount() != 0 && i != 0) {
            I11li1();
            boolean zMo5544il = mo5544il();
            View view = this.f26382lL;
            if (zMo5544il) {
                height = view.getWidth();
            } else {
                height = view.getHeight();
            }
            if (zMo5544il) {
                height2 = getWidth();
            } else {
                height2 = getHeight();
            }
            if (getLayoutDirection() == 1) {
                int iAbs = Math.abs(i);
                if (i < 0) {
                    return -Math.min((height2 + this.f26378i1.f6338IL) - height, iAbs);
                }
                if (this.f26378i1.f6338IL + i > 0) {
                    return -this.f26378i1.f6338IL;
                }
            } else {
                if (i > 0) {
                    return Math.min((height2 - this.f26378i1.f6338IL) - height, i);
                }
                if (this.f26378i1.f6338IL + i < 0) {
                    return -this.f26378i1.f6338IL;
                }
            }
            return i;
        }
        return 0;
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public final int m5575lL(RecyclerView.Recycler recycler, RecyclerView.State state, I1I i1i) {
        if (i1i.f6336lLi1LL != Integer.MIN_VALUE) {
            if (i1i.f26384IL1Iii < 0) {
                i1i.f6336lLi1LL += i1i.f26384IL1Iii;
            }
            m5557L11(recycler, i1i);
        }
        int i = i1i.f26384IL1Iii;
        int iIL1Iii = i1i.f26384IL1Iii;
        boolean zMo5544il = mo5544il();
        int iM5560LIll = 0;
        while (true) {
            if ((iIL1Iii <= 0 && !this.f26380iIilII1.f26385ILil) || !i1i.I11L(state, this.f6323iI1iI)) {
                break;
            }
            com.google.android.flexbox.ILil iLil = (com.google.android.flexbox.ILil) this.f6323iI1iI.get(i1i.f26383I1I);
            i1i.f6332IL = iLil.f26403Lil;
            iM5560LIll += m5560LIll(iLil, i1i);
            if (zMo5544il || !this.f6328lliiI1) {
                i1i.f26386Ilil += iLil.IL1Iii() * i1i.f6334L11I;
            } else {
                i1i.f26386Ilil -= iLil.IL1Iii() * i1i.f6334L11I;
            }
            iIL1Iii -= iLil.IL1Iii();
        }
        i1i.f26384IL1Iii -= iM5560LIll;
        if (i1i.f6336lLi1LL != Integer.MIN_VALUE) {
            i1i.f6336lLi1LL += iM5560LIll;
            if (i1i.f26384IL1Iii < 0) {
                i1i.f6336lLi1LL += i1i.f26384IL1Iii;
            }
            m5557L11(recycler, i1i);
        }
        return i - i1i.f26384IL1Iii;
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public final View m5576l(int i) {
        View viewM5570lIII = m5570lIII(getChildCount() - 1, -1, i);
        if (viewM5570lIII == null) {
            return null;
        }
        return m55791(viewM5570lIII, (com.google.android.flexbox.ILil) this.f6323iI1iI.get(this.f6315I1L11L.f26392I1I[getPosition(viewM5570lIII)]));
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public final int m5577(View view) {
        return getDecoratedTop(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) view.getLayoutParams())).topMargin;
    }

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public final int m5578LLlI1(View view) {
        return getDecoratedRight(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) view.getLayoutParams())).rightMargin;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0047  */
    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.view.View m55791(android.view.View r6, com.google.android.flexbox.ILil r7) {
        /*
            r5 = this;
            boolean r0 = r5.mo5544il()
            int r1 = r5.getChildCount()
            int r1 = r1 + (-2)
            int r2 = r5.getChildCount()
            int r7 = r7.f6357IiL
            int r2 = r2 - r7
            int r2 = r2 + (-1)
        L13:
            if (r1 <= r2) goto L4b
            android.view.View r7 = r5.getChildAt(r1)
            if (r7 == 0) goto L48
            int r3 = r7.getVisibility()
            r4 = 8
            if (r3 != r4) goto L24
            goto L48
        L24:
            boolean r3 = r5.f6328lliiI1
            if (r3 == 0) goto L39
            if (r0 != 0) goto L39
            androidx.recyclerview.widget.OrientationHelper r3 = r5.f6326ili11
            int r3 = r3.getDecoratedStart(r6)
            androidx.recyclerview.widget.OrientationHelper r4 = r5.f6326ili11
            int r4 = r4.getDecoratedStart(r7)
            if (r3 <= r4) goto L48
            goto L47
        L39:
            androidx.recyclerview.widget.OrientationHelper r3 = r5.f6326ili11
            int r3 = r3.getDecoratedEnd(r6)
            androidx.recyclerview.widget.OrientationHelper r4 = r5.f6326ili11
            int r4 = r4.getDecoratedEnd(r7)
            if (r3 >= r4) goto L48
        L47:
            r6 = r7
        L48:
            int r1 = r1 + (-1)
            goto L13
        L4b:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayoutManager.m55791(android.view.View, com.google.android.flexbox.ILil):android.view.View");
    }

    public FlexboxLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        RecyclerView.LayoutManager.Properties properties = RecyclerView.LayoutManager.getProperties(context, attributeSet, i, i2);
        int i3 = properties.orientation;
        if (i3 != 0) {
            if (i3 == 1) {
                if (properties.reverseLayout) {
                    m5552I1L11L(3);
                } else {
                    m5552I1L11L(2);
                }
            }
        } else if (properties.reverseLayout) {
            m5552I1L11L(1);
        } else {
            m5552I1L11L(0);
        }
        m5554ILLIi(1);
        m5565iI1iI(4);
        setAutoMeasureEnabled(true);
        this.f26376L1iI1 = context;
    }
}
