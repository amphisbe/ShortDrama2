package com.mcs.viewpager;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.Interpolator;
import android.widget.Scroller;
import androidx.core.os.ParcelableCompat;
import androidx.core.os.ParcelableCompatCreatorCallbacks;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.KeyEventCompat;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.VelocityTrackerCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewConfigurationCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.accessibility.AccessibilityRecordCompat;
import androidx.core.widget.EdgeEffectCompat;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class OrientationViewPager extends ViewGroup {

    /* JADX INFO: renamed from: I1, reason: collision with root package name */
    public float f27783I1;

    /* JADX INFO: renamed from: I1IILIIL, reason: collision with root package name */
    public boolean f27784I1IILIIL;

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public Parcelable f8403I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final Rect f8404IIiI;

    /* JADX INFO: renamed from: ILI1Ll, reason: collision with root package name */
    public int f27785ILI1Ll;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public ClassLoader f8405ILLIi;

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public int f8406I;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final ArrayList f8407L11;

    /* JADX INFO: renamed from: L1iI1, reason: collision with root package name */
    public int f27786L1iI1;

    /* JADX INFO: renamed from: LI11, reason: collision with root package name */
    public int f27787LI11;

    /* JADX INFO: renamed from: LII, reason: collision with root package name */
    public int f27788LII;

    /* JADX INFO: renamed from: LIlLi, reason: collision with root package name */
    public boolean f27789LIlLi;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public Drawable f8408LIl;

    /* JADX INFO: renamed from: LL, reason: collision with root package name */
    public float f27790LL;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public int f27791LLL;

    /* JADX INFO: renamed from: Li1丨IL1, reason: contains not printable characters */
    public final Runnable f8409Li1IL1;

    /* JADX INFO: renamed from: LiL1, reason: collision with root package name */
    public int f27792LiL1;

    /* JADX INFO: renamed from: Liil1L1l, reason: collision with root package name */
    public float f27793Liil1L1l;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final IL f8410LlIl;

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public int f8411LlLiLL;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public int f27794i1;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public int f27795iI;

    /* JADX INFO: renamed from: iI1L1丨Ll, reason: contains not printable characters */
    public Method f8412iI1L1Ll;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public int f8413iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public C2536il f27796iIilII1;

    /* JADX INFO: renamed from: iIl1il丨, reason: contains not printable characters */
    public int f8414iIl1il;

    /* JADX INFO: renamed from: iIlL1, reason: collision with root package name */
    public boolean f27797iIlL1;

    /* JADX INFO: renamed from: iI丨1LI, reason: contains not printable characters */
    public float f8415iI1LI;

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public float f8416iILilI;

    /* JADX INFO: renamed from: iLiLI丨, reason: contains not printable characters */
    public int f8417iLiLI;

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public int f8418iiIIi11;

    /* JADX INFO: renamed from: iil1丨, reason: contains not printable characters */
    public boolean f8419iil1;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public int f8420ili11;

    /* JADX INFO: renamed from: ill1LI1l, reason: collision with root package name */
    public int f27798ill1LI1l;

    /* JADX INFO: renamed from: il丨iiL丨, reason: contains not printable characters */
    public int f8421iliiL;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public int f8422ill;

    /* JADX INFO: renamed from: i丨1I1I1l, reason: contains not printable characters */
    public float f8423i1I1I1l;

    /* JADX INFO: renamed from: i丨ILiiLl, reason: contains not printable characters */
    public VelocityTracker f8424iILiiLl;

    /* JADX INFO: renamed from: l1Lll, reason: collision with root package name */
    public boolean f27799l1Lll;

    /* JADX INFO: renamed from: lI1I1, reason: collision with root package name */
    public EdgeEffectCompat f27800lI1I1;

    /* JADX INFO: renamed from: lIIiIlL丨, reason: contains not printable characters */
    public boolean f8425lIIiIlL;

    /* JADX INFO: renamed from: lL, reason: collision with root package name */
    public boolean f27801lL;

    /* JADX INFO: renamed from: lLIL1, reason: collision with root package name */
    public List f27802lLIL1;

    /* JADX INFO: renamed from: li, reason: collision with root package name */
    public EdgeEffectCompat f27803li;

    /* JADX INFO: renamed from: l丨, reason: contains not printable characters */
    public int f8426l;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public PagerAdapter f8427lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public Scroller f8428li11;

    /* JADX INFO: renamed from: 丨1, reason: contains not printable characters */
    public int f84291;

    /* JADX INFO: renamed from: 丨1丨iIl, reason: contains not printable characters */
    public int f84301iIl;

    /* JADX INFO: renamed from: 丨ILI, reason: contains not printable characters */
    public int f8431ILI;

    /* JADX INFO: renamed from: 丨IillIi, reason: contains not printable characters */
    public boolean f8432IillIi;

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public int f8433i11i;

    /* JADX INFO: renamed from: 丨i1丨1丨LL, reason: contains not printable characters */
    public boolean f8434i11LL;

    /* JADX INFO: renamed from: 丨ili丨, reason: contains not printable characters */
    public ArrayList f8435ili;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public Interpolator f8436;

    /* JADX INFO: renamed from: IIi1II, reason: collision with root package name */
    public static final int[] f27781IIi1II = {R.attr.layout_gravity};

    /* JADX INFO: renamed from: 丨i, reason: contains not printable characters */
    public static final Comparator f8402i = new IL1Iii();

    /* JADX INFO: renamed from: L1li1, reason: collision with root package name */
    public static final Interpolator f27782L1li1 = new ILil();

    /* JADX INFO: renamed from: IL11L丨, reason: contains not printable characters */
    public static final Ll1 f8401IL11L = new Ll1();

    public class I1I implements Runnable {
        public I1I() {
        }

        @Override // java.lang.Runnable
        public void run() {
            OrientationViewPager.this.setScrollState(0);
            OrientationViewPager.this.m7428();
        }
    }

    public static class IL1Iii implements Comparator {
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public int compare(IL il2, IL il3) {
            return il2.f27807ILil - il3.f27807ILil;
        }
    }

    public static class ILL extends Scroller {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public int f27804IL1Iii;

        @Override // android.widget.Scroller
        public void startScroll(int i, int i2, int i3, int i4, int i5) {
            super.startScroll(i, i2, i3, i4, this.f27804IL1Iii);
        }

        public int IL1Iii() {
            return this.f27804IL1Iii;
        }

        public void ILil(int i) {
            this.f27804IL1Iii = i;
        }

        @Override // android.widget.Scroller
        public void startScroll(int i, int i2, int i3, int i4) {
            super.startScroll(i, i2, i3, i4, this.f27804IL1Iii);
        }

        public ILL(Context context, Interpolator interpolator) {
            super(context, interpolator);
            this.f27804IL1Iii = 500;
        }
    }

    public static class ILil implements Interpolator {
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return (f2 * f2 * f2 * f2 * f2) + 1.0f;
        }
    }

    /* JADX INFO: renamed from: com.mcs.viewpager.OrientationViewPager$I丨L, reason: invalid class name */
    public static class IL {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public boolean f27805I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public Object f27806IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public int f27807ILil;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public float f27808Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public float f8438IL;
    }

    /* JADX INFO: renamed from: com.mcs.viewpager.OrientationViewPager$I丨iL, reason: invalid class name */
    public interface IiL {
    }

    /* JADX INFO: renamed from: com.mcs.viewpager.OrientationViewPager$L丨1丨1丨I, reason: invalid class name */
    public interface L11I {
    }

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = ParcelableCompat.newCreator(new IL1Iii());

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public ClassLoader f8439L11;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public int f8440ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public Parcelable f8441;

        public static class IL1Iii implements ParcelableCompatCreatorCallbacks {
            @Override // androidx.core.os.ParcelableCompatCreatorCallbacks
            /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // androidx.core.os.ParcelableCompatCreatorCallbacks
            /* JADX INFO: renamed from: ILil, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel);
            classLoader = classLoader == null ? getClass().getClassLoader() : classLoader;
            this.f8440ill = parcel.readInt();
            this.f8441 = parcel.readParcelable(classLoader);
            this.f8439L11 = classLoader;
        }

        public String toString() {
            return "FragmentPager.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " position=" + this.f8440ill + "}";
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.f8440ill);
            parcel.writeParcelable(this.f8441, i);
        }
    }

    /* JADX INFO: renamed from: com.mcs.viewpager.OrientationViewPager$iI丨LLL1, reason: invalid class name */
    public class iILLL1 extends AccessibilityDelegateCompat {
        public iILLL1() {
        }

        public final boolean canScroll() {
            return OrientationViewPager.this.f8427lliiI1 != null && OrientationViewPager.this.f8427lliiI1.getCount() > 1;
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(view, accessibilityEvent);
            accessibilityEvent.setClassName(OrientationViewPager.class.getName());
            AccessibilityRecordCompat accessibilityRecordCompatObtain = AccessibilityRecordCompat.obtain();
            accessibilityRecordCompatObtain.setScrollable(canScroll());
            if (accessibilityEvent.getEventType() == 4096 && OrientationViewPager.this.f8427lliiI1 != null) {
                accessibilityRecordCompatObtain.setItemCount(OrientationViewPager.this.f8427lliiI1.getCount());
                accessibilityRecordCompatObtain.setFromIndex(OrientationViewPager.this.f27791LLL);
                accessibilityRecordCompatObtain.setToIndex(OrientationViewPager.this.f27791LLL);
            }
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
            accessibilityNodeInfoCompat.setClassName(OrientationViewPager.class.getName());
            accessibilityNodeInfoCompat.setScrollable(canScroll());
            if (OrientationViewPager.this.canScrollHorizontally(1)) {
                accessibilityNodeInfoCompat.addAction(4096);
            }
            if (OrientationViewPager.this.canScrollHorizontally(-1)) {
                accessibilityNodeInfoCompat.addAction(8192);
            }
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public boolean performAccessibilityAction(View view, int i, Bundle bundle) {
            if (super.performAccessibilityAction(view, i, bundle)) {
                return true;
            }
            if (i != 4096) {
                if (i != 8192 || !OrientationViewPager.this.canScrollHorizontally(-1)) {
                    return false;
                }
                OrientationViewPager orientationViewPager = OrientationViewPager.this;
                orientationViewPager.setCurrentItem(orientationViewPager.f27791LLL - 1);
                return true;
            }
            if (!OrientationViewPager.this.canScrollHorizontally(1)) {
                return false;
            }
            OrientationViewPager orientationViewPager2 = OrientationViewPager.this;
            orientationViewPager2.setCurrentItem(orientationViewPager2.f27791LLL + 1);
            return true;
        }
    }

    /* JADX INFO: renamed from: com.mcs.viewpager.OrientationViewPager$丨il, reason: invalid class name and case insensitive filesystem */
    public class C2536il extends DataSetObserver {
        public C2536il() {
        }

        public /* synthetic */ C2536il(OrientationViewPager orientationViewPager, IL1Iii iL1Iii) {
            this();
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            OrientationViewPager.this.m7425il();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            OrientationViewPager.this.m7425il();
        }
    }

    public OrientationViewPager(Context context) {
        this(context, null);
    }

    public void I11L() {
        setWillNotDraw(false);
        setDescendantFocusability(262144);
        setFocusable(true);
        Context context = getContext();
        this.f8428li11 = new Scroller(context, f27782L1li1);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        float f = context.getResources().getDisplayMetrics().density;
        this.f27792LiL1 = ViewConfigurationCompat.getScaledPagingTouchSlop(viewConfiguration);
        this.f27785ILI1Ll = (int) (400.0f * f);
        this.f8426l = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f27800lI1I1 = new EdgeEffectCompat(context);
        this.f27803li = new EdgeEffectCompat(context);
        this.f84301iIl = (int) (25.0f * f);
        this.f27788LII = (int) (2.0f * f);
        this.f8414iIl1il = (int) (f * 16.0f);
        ViewCompat.setAccessibilityDelegate(this, new iILLL1());
        if (ViewCompat.getImportantForAccessibility(this) == 0) {
            ViewCompat.setImportantForAccessibility(this, 1);
        }
    }

    /* JADX INFO: renamed from: I丨Ii, reason: contains not printable characters */
    public void m7407IIi(int i, boolean z) {
        this.f27784I1IILIIL = false;
        m7411LIll(i, z, false);
    }

    /* JADX INFO: renamed from: LI丨丨l丨l, reason: contains not printable characters */
    public void m7411LIll(int i, boolean z, boolean z2) {
        m7417ill(i, z, z2, 0);
    }

    public final void LlLI1() {
        this.f8425lIIiIlL = false;
        this.f8434i11LL = false;
        VelocityTracker velocityTracker = this.f8424iILiiLl;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f8424iILiiLl = null;
        }
    }

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public final void m7413L1l() {
        int i = 0;
        while (i < getChildCount()) {
            if (!((lLi1LL) getChildAt(i).getLayoutParams()).f27811IL1Iii) {
                removeViewAt(i);
                i--;
            }
            i++;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addTouchables(ArrayList arrayList) {
        IL ilIIlLiL;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0 && (ilIIlLiL = iIlLiL(childAt)) != null && ilIIlLiL.f27807ILil == this.f27791LLL) {
                childAt.addTouchables(arrayList);
            }
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return generateDefaultLayoutParams();
    }

    public IL iIlLiL(View view) {
        for (int i = 0; i < this.f8407L11.size(); i++) {
            IL il2 = (IL) this.f8407L11.get(i);
            if (this.f8427lliiI1.isViewFromObject(view, il2.f27806IL1Iii)) {
                return il2;
            }
        }
        return null;
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        lLi1LL lli1ll;
        lLi1LL lli1ll2;
        int i3;
        setMeasuredDimension(View.getDefaultSize(0, i), View.getDefaultSize(0, i2));
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        this.f27787LI11 = Math.min((m7427l() ? measuredWidth : measuredHeight) / 10, this.f8414iIl1il);
        int paddingLeft = (measuredWidth - getPaddingLeft()) - getPaddingRight();
        int paddingTop = (measuredHeight - getPaddingTop()) - getPaddingBottom();
        int childCount = getChildCount();
        int i4 = 0;
        while (true) {
            boolean z = true;
            int i5 = 1073741824;
            if (i4 >= childCount) {
                break;
            }
            View childAt = getChildAt(i4);
            if (childAt.getVisibility() != 8 && (lli1ll2 = (lLi1LL) childAt.getLayoutParams()) != null && lli1ll2.f27811IL1Iii) {
                int i6 = lli1ll2.f27812ILil;
                int i7 = i6 & 7;
                int i8 = i6 & 112;
                boolean z2 = i8 == 48 || i8 == 80;
                if (i7 != 3 && i7 != 5) {
                    z = false;
                }
                int i9 = Integer.MIN_VALUE;
                if (z2) {
                    i3 = Integer.MIN_VALUE;
                    i9 = 1073741824;
                } else {
                    i3 = z ? 1073741824 : Integer.MIN_VALUE;
                }
                int i10 = ((ViewGroup.LayoutParams) lli1ll2).width;
                if (i10 != -2) {
                    if (i10 == -1) {
                        i10 = paddingLeft;
                    }
                    i9 = 1073741824;
                } else {
                    i10 = paddingLeft;
                }
                int i11 = ((ViewGroup.LayoutParams) lli1ll2).height;
                if (i11 == -2) {
                    i11 = paddingTop;
                    i5 = i3;
                } else if (i11 == -1) {
                    i11 = paddingTop;
                }
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i10, i9), View.MeasureSpec.makeMeasureSpec(i11, i5));
                if (z2) {
                    paddingTop -= childAt.getMeasuredHeight();
                } else if (z) {
                    paddingLeft -= childAt.getMeasuredWidth();
                }
            }
            i4++;
        }
        this.f8433i11i = View.MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824);
        this.f27786L1iI1 = View.MeasureSpec.makeMeasureSpec(paddingTop, 1073741824);
        this.f27801lL = true;
        m7428();
        this.f27801lL = false;
        int childCount2 = getChildCount();
        for (int i12 = 0; i12 < childCount2; i12++) {
            View childAt2 = getChildAt(i12);
            if (childAt2.getVisibility() != 8 && ((lli1ll = (lLi1LL) childAt2.getLayoutParams()) == null || !lli1ll.f27811IL1Iii)) {
                if (m7427l()) {
                    childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (paddingLeft * lli1ll.f27810I1I), 1073741824), this.f27786L1iI1);
                } else {
                    childAt2.measure(this.f8433i11i, View.MeasureSpec.makeMeasureSpec((int) (paddingTop * lli1ll.f27810I1I), 1073741824));
                }
            }
        }
    }

    public void setChildrenDrawingOrderEnabledCompat(boolean z) {
        if (this.f8412iI1L1Ll == null) {
            try {
                this.f8412iI1L1Ll = ViewGroup.class.getDeclaredMethod("setChildrenDrawingOrderEnabled", Boolean.TYPE);
            } catch (NoSuchMethodException unused) {
            }
        }
        try {
            this.f8412iI1L1Ll.invoke(this, Boolean.valueOf(z));
        } catch (Exception unused2) {
        }
    }

    public void setCurrentItem(int i) {
        this.f27784I1IILIIL = false;
        m7411LIll(i, !this.f8432IillIi, false);
    }

    public void setOffscreenPageLimit(int i) {
        if (i < 1) {
            i = 1;
        }
        if (i != this.f27798ill1LI1l) {
            this.f27798ill1LI1l = i;
            m7428();
        }
    }

    public void setOnAdapterChangeListener(IiL iiL) {
    }

    public void setOnPageChangeListener(L11I l11i) {
    }

    public void setPageMarginDrawable(Drawable drawable) {
        this.f8408LIl = drawable;
        if (drawable != null) {
            refreshDrawableState();
        }
        setWillNotDraw(drawable == null);
        invalidate();
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public IL m7426lL(int i) {
        for (int i2 = 0; i2 < this.f8407L11.size(); i2++) {
            IL il2 = (IL) this.f8407L11.get(i2);
            if (il2.f27807ILil == i) {
                return il2;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: com.mcs.viewpager.OrientationViewPager$Ll丨1, reason: invalid class name */
    public static class Ll1 implements Comparator {
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public int compare(View view, View view2) {
            lLi1LL lli1ll = (lLi1LL) view.getLayoutParams();
            lLi1LL lli1ll2 = (lLi1LL) view2.getLayoutParams();
            boolean z = lli1ll.f27811IL1Iii;
            if (z != lli1ll2.f27811IL1Iii) {
                if (z) {
                    return 1;
                }
                return -1;
            }
            return lli1ll.f27813Ilil - lli1ll2.f27813Ilil;
        }
    }

    /* JADX INFO: renamed from: com.mcs.viewpager.OrientationViewPager$l丨Li1LL, reason: invalid class name */
    public static class lLi1LL extends ViewGroup.LayoutParams {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public float f27810I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public boolean f27811IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public int f27812ILil;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public int f27813Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public boolean f8442IL;

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public int f8443lLi1LL;

        public lLi1LL() {
            super(-1, -1);
            this.f27810I1I = 0.0f;
        }

        public lLi1LL(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f27810I1I = 0.0f;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, OrientationViewPager.f27781IIi1II);
            this.f27812ILil = typedArrayObtainStyledAttributes.getInteger(0, 48);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public OrientationViewPager(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setScrollState(int i) {
        if (this.f8421iliiL == i) {
            return;
        }
        this.f8421iliiL = i;
        m7406ILl(i);
    }

    private void setScrollingCacheEnabled(boolean z) {
        if (this.f27799l1Lll != z) {
            this.f27799l1Lll = z;
        }
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public final void m7406ILl(int i) {
        List list = this.f27802lLIL1;
        if (list != null) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                androidx.privacysandbox.ads.adservices.topics.IL1Iii.IL1Iii(this.f27802lLIL1.get(i2));
            }
        }
    }

    public IL Ilil(int i, int i2) {
        IL il2 = new IL();
        il2.f27807ILil = i;
        il2.f27806IL1Iii = this.f8427lliiI1.instantiateItem((ViewGroup) this, i);
        il2.f8438IL = this.f8427lliiI1.IL1Iii(i);
        if (i2 < 0 || i2 >= this.f8407L11.size()) {
            this.f8407L11.add(il2);
            return il2;
        }
        this.f8407L11.add(i2, il2);
        return il2;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public boolean m7408IiL(View view, boolean z, int i, int i2, int i3) {
        int i4;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                int i5 = i2 + scrollX;
                if (i5 >= childAt.getLeft() && i5 < childAt.getRight() && (i4 = i3 + scrollY) >= childAt.getTop() && i4 < childAt.getBottom() && m7408IiL(childAt, true, i, i5 - childAt.getLeft(), i4 - childAt.getTop())) {
                    return true;
                }
            }
        }
        return z && (m7427l() ? ViewCompat.canScrollHorizontally(view, -i) : ViewCompat.canScrollVertically(view, -i));
    }

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final void m7409L11() {
        if (this.f8417iLiLI != 0) {
            ArrayList arrayList = this.f8435ili;
            if (arrayList == null) {
                this.f8435ili = new ArrayList();
            } else {
                arrayList.clear();
            }
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                this.f8435ili.add(getChildAt(i));
            }
            Collections.sort(this.f8435ili, f8401IL11L);
        }
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public final boolean m7410L111(int i) {
        if (this.f8407L11.size() == 0) {
            this.f27797iIlL1 = false;
            m74301(0, 0.0f, 0);
            if (this.f27797iIlL1) {
                return false;
            }
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        }
        IL ilI11li1 = I11li1();
        int clientWidth = m7427l() ? getClientWidth() : getClientHeight();
        int i2 = this.f8420ili11;
        int i3 = clientWidth + i2;
        float f = clientWidth;
        int i4 = ilI11li1.f27807ILil;
        float f2 = ((i / f) - ilI11li1.f27808Ilil) / (ilI11li1.f8438IL + (i2 / f));
        this.f27797iIlL1 = false;
        m74301(i4, f2, (int) (i3 * f2));
        if (this.f27797iIlL1) {
            return true;
        }
        throw new IllegalStateException("onPageScrolled did not call superclass implementation");
    }

    public boolean LL1IL() {
        PagerAdapter pagerAdapter = this.f8427lliiI1;
        if (pagerAdapter == null || this.f27791LLL >= pagerAdapter.getCount() - 1) {
            return false;
        }
        m7407IIi(this.f27791LLL + 1, true);
        return true;
    }

    public float Lil(float f) {
        return (float) Math.sin((float) (((double) (f - 0.5f)) * 0.4712389167638204d));
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final void m7412Ll1(int i, float f, int i2) {
        List list = this.f27802lLIL1;
        if (list != null) {
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                androidx.privacysandbox.ads.adservices.topics.IL1Iii.IL1Iii(this.f27802lLIL1.get(i3));
            }
        }
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final void m7414L11I(boolean z) {
        boolean z2 = this.f8421iliiL == 2;
        if (z2) {
            setScrollingCacheEnabled(false);
            this.f8428li11.abortAnimation();
            int scrollX = getScrollX();
            int scrollY = getScrollY();
            int currX = this.f8428li11.getCurrX();
            int currY = this.f8428li11.getCurrY();
            if (scrollX != currX || scrollY != currY) {
                scrollTo(currX, currY);
            }
        }
        this.f27784I1IILIIL = false;
        for (int i = 0; i < this.f8407L11.size(); i++) {
            IL il2 = (IL) this.f8407L11.get(i);
            if (il2.f27805I1I) {
                il2.f27805I1I = false;
                z2 = true;
            }
        }
        if (z2) {
            if (z) {
                ViewCompat.postOnAnimation(this, this.f8409Li1IL1);
            } else {
                this.f8409Li1IL1.run();
            }
        }
    }

    public void addOnPageChangeListener(L11I l11i) {
        if (this.f27802lLIL1 == null) {
            this.f27802lLIL1 = new ArrayList();
        }
        this.f27802lLIL1.add(l11i);
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i) {
        if (this.f8427lliiI1 == null) {
            return false;
        }
        int clientWidth = getClientWidth();
        int scrollX = getScrollX();
        return i < 0 ? scrollX > ((int) (((float) clientWidth) * this.f8416iILilI)) : i > 0 && scrollX < ((int) (((float) clientWidth) * this.f27783I1));
    }

    @Override // android.view.View
    public boolean canScrollVertically(int i) {
        if (this.f8427lliiI1 == null) {
            return false;
        }
        int clientHeight = getClientHeight();
        int scrollY = getScrollY();
        return i < 0 ? scrollY > ((int) (((float) clientHeight) * this.f8416iILilI)) : i > 0 && scrollY < ((int) (((float) clientHeight) * this.f27783I1));
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof lLi1LL) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.f8428li11.isFinished() || !this.f8428li11.computeScrollOffset()) {
            m7414L11I(true);
            return;
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int currX = this.f8428li11.getCurrX();
        int currY = this.f8428li11.getCurrY();
        if (scrollX != currX || scrollY != currY) {
            scrollTo(currX, currY);
            if (!m7410L111(m7427l() ? currX : currY)) {
                this.f8428li11.abortAnimation();
                if (m7427l()) {
                    scrollTo(0, currY);
                } else {
                    scrollTo(currX, 0);
                }
            }
        }
        ViewCompat.postInvalidateOnAnimation(this);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new lLi1LL();
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new lLi1LL(getContext(), attributeSet);
    }

    public PagerAdapter getAdapter() {
        return this.f8427lliiI1;
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i, int i2) {
        if (this.f8417iLiLI == 2) {
            i2 = (i - 1) - i2;
        }
        return ((lLi1LL) ((View) this.f8435ili.get(i2)).getLayoutParams()).f8443lLi1LL;
    }

    public int getCurrentItem() {
        return this.f27791LLL;
    }

    public int getOffscreenPageLimit() {
        return this.f27798ill1LI1l;
    }

    public int getOrientation() {
        return this.f27794i1;
    }

    public int getPageMargin() {
        return this.f8420ili11;
    }

    public int getScrollDuraion() {
        Scroller scroller = this.f8428li11;
        if (scroller instanceof ILL) {
            return ((ILL) scroller).IL1Iii();
        }
        return -1;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final void m7416iILLL1(IL il2, int i, IL il3) {
        int i2;
        int i3;
        IL il4;
        IL il5;
        int count = this.f8427lliiI1.getCount();
        int clientWidth = m7427l() ? getClientWidth() : getClientHeight();
        float f = clientWidth > 0 ? this.f8420ili11 / clientWidth : 0.0f;
        if (il3 != null) {
            int i4 = il3.f27807ILil;
            int i5 = il2.f27807ILil;
            if (i4 < i5) {
                float fIL1Iii = il3.f27808Ilil + il3.f8438IL + f;
                int i6 = i4 + 1;
                int i7 = 0;
                while (i6 <= il2.f27807ILil && i7 < this.f8407L11.size()) {
                    Object obj = this.f8407L11.get(i7);
                    while (true) {
                        il5 = (IL) obj;
                        if (i6 <= il5.f27807ILil || i7 >= this.f8407L11.size() - 1) {
                            break;
                        }
                        i7++;
                        obj = this.f8407L11.get(i7);
                    }
                    while (i6 < il5.f27807ILil) {
                        fIL1Iii += this.f8427lliiI1.IL1Iii(i6) + f;
                        i6++;
                    }
                    il5.f27808Ilil = fIL1Iii;
                    fIL1Iii += il5.f8438IL + f;
                    i6++;
                }
            } else if (i4 > i5) {
                int size = this.f8407L11.size() - 1;
                float fIL1Iii2 = il3.f27808Ilil;
                while (true) {
                    i4--;
                    if (i4 < il2.f27807ILil || size < 0) {
                        break;
                    }
                    Object obj2 = this.f8407L11.get(size);
                    while (true) {
                        il4 = (IL) obj2;
                        if (i4 >= il4.f27807ILil || size <= 0) {
                            break;
                        }
                        size--;
                        obj2 = this.f8407L11.get(size);
                    }
                    while (i4 > il4.f27807ILil) {
                        fIL1Iii2 -= this.f8427lliiI1.IL1Iii(i4) + f;
                        i4--;
                    }
                    fIL1Iii2 -= il4.f8438IL + f;
                    il4.f27808Ilil = fIL1Iii2;
                }
            }
        }
        int size2 = this.f8407L11.size();
        float fIL1Iii3 = il2.f27808Ilil;
        int i8 = il2.f27807ILil;
        int i9 = i8 - 1;
        this.f8416iILilI = i8 == 0 ? fIL1Iii3 : -3.4028235E38f;
        int i10 = count - 1;
        this.f27783I1 = i8 == i10 ? (il2.f8438IL + fIL1Iii3) - 1.0f : Float.MAX_VALUE;
        int i11 = i - 1;
        while (i11 >= 0) {
            IL il6 = (IL) this.f8407L11.get(i11);
            while (true) {
                i3 = il6.f27807ILil;
                if (i9 <= i3) {
                    break;
                }
                fIL1Iii3 -= this.f8427lliiI1.IL1Iii(i9) + f;
                i9--;
            }
            fIL1Iii3 -= il6.f8438IL + f;
            il6.f27808Ilil = fIL1Iii3;
            if (i3 == 0) {
                this.f8416iILilI = fIL1Iii3;
            }
            i11--;
            i9--;
        }
        float fIL1Iii4 = il2.f27808Ilil + il2.f8438IL + f;
        int i12 = il2.f27807ILil + 1;
        int i13 = i + 1;
        while (i13 < size2) {
            IL il7 = (IL) this.f8407L11.get(i13);
            while (true) {
                i2 = il7.f27807ILil;
                if (i12 >= i2) {
                    break;
                }
                fIL1Iii4 += this.f8427lliiI1.IL1Iii(i12) + f;
                i12++;
            }
            if (i2 == i10) {
                this.f27783I1 = (il7.f8438IL + fIL1Iii4) - 1.0f;
            }
            il7.f27808Ilil = fIL1Iii4;
            fIL1Iii4 += il7.f8438IL + f;
            i13++;
            i12++;
        }
        this.f8419iil1 = false;
    }

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public void m7417ill(int i, boolean z, boolean z2, int i2) {
        PagerAdapter pagerAdapter = this.f8427lliiI1;
        if (pagerAdapter == null || pagerAdapter.getCount() <= 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        if (!z2 && this.f27791LLL == i && this.f8407L11.size() != 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        if (i < 0) {
            i = 0;
        } else if (i >= this.f8427lliiI1.getCount()) {
            i = this.f8427lliiI1.getCount() - 1;
        }
        int i3 = this.f27798ill1LI1l;
        int i4 = this.f27791LLL;
        if (i > i4 + i3 || i < i4 - i3) {
            for (int i5 = 0; i5 < this.f8407L11.size(); i5++) {
                ((IL) this.f8407L11.get(i5)).f27805I1I = true;
            }
        }
        boolean z3 = this.f27791LLL != i;
        if (!this.f8432IillIi) {
            llI(i);
            m7424iILLl(i, z, i2, z3);
        } else {
            this.f27791LLL = i;
            if (z3) {
                m7419lIiI(i);
            }
            requestLayout();
        }
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final void m7419lIiI(int i) {
        List list = this.f27802lLIL1;
        if (list != null) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                androidx.privacysandbox.ads.adservices.topics.IL1Iii.IL1Iii(this.f27802lLIL1.get(i2));
            }
        }
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public boolean m7420lIII() {
        int i = this.f27791LLL;
        if (i <= 0) {
            return false;
        }
        m7407IIi(i - 1, true);
        return true;
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public final Rect m7421lIlii(Rect rect, View view) {
        if (rect == null) {
            rect = new Rect();
        }
        if (view == null) {
            rect.set(0, 0, 0, 0);
            return rect;
        }
        rect.left = view.getLeft();
        rect.right = view.getRight();
        rect.top = view.getTop();
        rect.bottom = view.getBottom();
        ViewParent parent = view.getParent();
        while ((parent instanceof ViewGroup) && parent != this) {
            ViewGroup viewGroup = (ViewGroup) parent;
            rect.left += viewGroup.getLeft();
            rect.right += viewGroup.getRight();
            rect.top += viewGroup.getTop();
            rect.bottom += viewGroup.getBottom();
            parent = viewGroup.getParent();
        }
        return rect;
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x0101 A[PHI: r8 r11 r13
  0x0101: PHI (r8v6 int) = (r8v5 int), (r8v4 int), (r8v9 int) binds: [B:82:0x0127, B:79:0x0111, B:70:0x00f6] A[DONT_GENERATE, DONT_INLINE]
  0x0101: PHI (r11v7 int) = (r11v1 int), (r11v6 int), (r11v10 int) binds: [B:82:0x0127, B:79:0x0111, B:70:0x00f6] A[DONT_GENERATE, DONT_INLINE]
  0x0101: PHI (r13v9 float) = (r13v7 float), (r13v8 float), (r13v6 float) binds: [B:82:0x0127, B:79:0x0111, B:70:0x00f6] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void llI(int r18) {
        /*
            Method dump skipped, instruction units count: 688
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mcs.viewpager.OrientationViewPager.llI(int):void");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        removeCallbacks(this.f8409Li1IL1);
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int i;
        float f;
        int i2;
        int i3;
        int i4;
        float f2;
        int i5;
        int i6;
        super.onDraw(canvas);
        if (this.f8420ili11 <= 0 || this.f8408LIl == null || this.f8407L11.size() <= 0 || this.f8427lliiI1 == null) {
            return;
        }
        int i7 = 0;
        if (m7427l()) {
            int scrollX = getScrollX();
            float width = getWidth();
            float f3 = this.f8420ili11 / width;
            IL il2 = (IL) this.f8407L11.get(0);
            float f4 = il2.f27808Ilil;
            int size = this.f8407L11.size();
            int i8 = il2.f27807ILil;
            int i9 = ((IL) this.f8407L11.get(size - 1)).f27807ILil;
            while (i8 < i9) {
                while (true) {
                    i4 = il2.f27807ILil;
                    if (i8 <= i4 || i7 >= size) {
                        break;
                    }
                    i7++;
                    il2 = (IL) this.f8407L11.get(i7);
                }
                if (i8 == i4) {
                    float f5 = il2.f27808Ilil;
                    float f6 = il2.f8438IL;
                    f2 = (f5 + f6) * width;
                    f4 = f5 + f6 + f3;
                } else {
                    float fIL1Iii = this.f8427lliiI1.IL1Iii(i8);
                    f2 = (f4 + fIL1Iii) * width;
                    f4 += fIL1Iii + f3;
                }
                int i10 = this.f8420ili11;
                if (i10 + f2 > scrollX) {
                    i5 = scrollX;
                    i6 = i7;
                    this.f8408LIl.setBounds((int) f2, this.f8411LlLiLL, (int) (i10 + f2 + 0.5f), this.f8418iiIIi11);
                    this.f8408LIl.draw(canvas);
                } else {
                    i5 = scrollX;
                    i6 = i7;
                }
                if (f2 > i5 + r5) {
                    return;
                }
                i8++;
                scrollX = i5;
                i7 = i6;
            }
            return;
        }
        int scrollY = getScrollY();
        int height = getHeight();
        float f7 = height;
        float f8 = this.f8420ili11 / f7;
        IL il3 = (IL) this.f8407L11.get(0);
        float f9 = il3.f27808Ilil;
        int size2 = this.f8407L11.size();
        int i11 = il3.f27807ILil;
        int i12 = ((IL) this.f8407L11.get(size2 - 1)).f27807ILil;
        while (i11 < i12) {
            while (true) {
                i = il3.f27807ILil;
                if (i11 <= i || i7 >= size2) {
                    break;
                }
                i7++;
                il3 = (IL) this.f8407L11.get(i7);
            }
            if (i11 == i) {
                float f10 = il3.f27808Ilil;
                float f11 = il3.f8438IL;
                f = (f10 + f11) * f7;
                f9 = f10 + f11 + f8;
            } else {
                float fIL1Iii2 = this.f8427lliiI1.IL1Iii(i11);
                f = (f9 + fIL1Iii2) * f7;
                f9 += fIL1Iii2 + f8;
            }
            int i13 = this.f8420ili11;
            if (i13 + f > scrollY) {
                i2 = scrollY;
                i3 = height;
                this.f8408LIl.setBounds(this.f27795iI, (int) f, this.f8406I, (int) (i13 + f + 0.5f));
                this.f8408LIl.draw(canvas);
            } else {
                i2 = scrollY;
                i3 = height;
            }
            if (f > i2 + i3) {
                return;
            }
            i11++;
            scrollY = i2;
            height = i3;
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction() & 255;
        if (action == 3 || action == 1) {
            this.f8425lIIiIlL = false;
            this.f8434i11LL = false;
            this.f84291 = -1;
            VelocityTracker velocityTracker = this.f8424iILiiLl;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f8424iILiiLl = null;
            }
            return false;
        }
        if (action != 0) {
            if (this.f8425lIIiIlL) {
                return true;
            }
            if (this.f8434i11LL) {
                return false;
            }
        }
        if (action == 0) {
            float x = motionEvent.getX();
            this.f8423i1I1I1l = x;
            this.f27793Liil1L1l = x;
            float y = motionEvent.getY();
            this.f8415iI1LI = y;
            this.f27790LL = y;
            this.f84291 = MotionEventCompat.getPointerId(motionEvent, 0);
            this.f8434i11LL = false;
            this.f8428li11.computeScrollOffset();
            int iAbs = m7427l() ? Math.abs(this.f8428li11.getFinalX() - this.f8428li11.getCurrX()) : Math.abs(this.f8428li11.getFinalY() - this.f8428li11.getCurrY());
            if (this.f8421iliiL != 2 || iAbs <= this.f27788LII) {
                m7414L11I(false);
                this.f8425lIIiIlL = false;
            } else {
                this.f8428li11.abortAnimation();
                this.f27784I1IILIIL = false;
                m7428();
                this.f8425lIIiIlL = true;
                setScrollState(1);
            }
        } else if (action == 2) {
            int i = this.f84291;
            if (i != -1) {
                int iFindPointerIndex = MotionEventCompat.findPointerIndex(motionEvent, i);
                float x2 = MotionEventCompat.getX(motionEvent, iFindPointerIndex);
                float f = x2 - this.f27793Liil1L1l;
                float fAbs = Math.abs(f);
                float y2 = MotionEventCompat.getY(motionEvent, iFindPointerIndex);
                float f2 = y2 - this.f27790LL;
                float fAbs2 = Math.abs(y2 - this.f8415iI1LI);
                if (m7427l()) {
                    if (f != 0.0f && !llliI(this.f27793Liil1L1l, f) && m7408IiL(this, false, (int) f, (int) x2, (int) y2)) {
                        this.f27793Liil1L1l = x2;
                        this.f27790LL = y2;
                        this.f8434i11LL = true;
                        return false;
                    }
                    int i2 = this.f27792LiL1;
                    if (fAbs > i2 && fAbs * 0.5f > fAbs2) {
                        this.f8425lIIiIlL = true;
                        setScrollState(1);
                        float f3 = this.f8423i1I1I1l;
                        float f4 = this.f27792LiL1;
                        this.f27793Liil1L1l = f > 0.0f ? f3 + f4 : f3 - f4;
                        this.f27790LL = y2;
                        setScrollingCacheEnabled(true);
                    } else if (fAbs2 > i2) {
                        this.f8434i11LL = true;
                    }
                    if (this.f8425lIIiIlL && m7429LLlI1(x2)) {
                        ViewCompat.postInvalidateOnAnimation(this);
                    }
                } else {
                    if (f2 != 0.0f && !llliI(this.f27790LL, f2) && m7408IiL(this, false, (int) f, (int) x2, (int) y2)) {
                        this.f27793Liil1L1l = x2;
                        this.f27790LL = y2;
                        this.f8434i11LL = true;
                        return false;
                    }
                    int i3 = this.f27792LiL1;
                    if (fAbs2 > i3 && fAbs2 * 0.5f > fAbs) {
                        this.f8425lIIiIlL = true;
                        setScrollState(1);
                        float f5 = this.f8415iI1LI;
                        float f6 = this.f27792LiL1;
                        this.f27790LL = f2 > 0.0f ? f5 + f6 : f5 - f6;
                        this.f27793Liil1L1l = x2;
                        setScrollingCacheEnabled(true);
                    } else if (fAbs > i3) {
                        this.f8434i11LL = true;
                    }
                    if (this.f8425lIIiIlL && m7429LLlI1(y2)) {
                        ViewCompat.postInvalidateOnAnimation(this);
                    }
                }
            }
        } else if (action == 6) {
            m7415LlLLL(motionEvent);
        }
        if (this.f8424iILiiLl == null) {
            this.f8424iILiiLl = VelocityTracker.obtain();
        }
        this.f8424iILiiLl.addMovement(motionEvent);
        return this.f8425lIIiIlL;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0153  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onLayout(boolean r19, int r20, int r21, int r22, int r23) {
        /*
            Method dump skipped, instruction units count: 377
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mcs.viewpager.OrientationViewPager.onLayout(boolean, int, int, int, int):void");
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        PagerAdapter pagerAdapter = this.f8427lliiI1;
        if (pagerAdapter != null) {
            pagerAdapter.restoreState(savedState.f8441, savedState.f8439L11);
            m7411LIll(savedState.f8440ill, false, true);
        } else {
            this.f8413iI1iI = savedState.f8440ill;
            this.f8403I1L11L = savedState.f8441;
            this.f8405ILLIi = savedState.f8439L11;
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        PagerAdapter pagerAdapter;
        int yVelocity;
        float scrollY;
        float y;
        float f;
        boolean zOnRelease;
        boolean zOnRelease2;
        if (this.f27789LIlLi) {
            return true;
        }
        boolean zM7429LLlI1 = false;
        if ((motionEvent.getAction() == 0 && motionEvent.getEdgeFlags() != 0) || (pagerAdapter = this.f8427lliiI1) == null || pagerAdapter.getCount() == 0) {
            return false;
        }
        if (this.f8424iILiiLl == null) {
            this.f8424iILiiLl = VelocityTracker.obtain();
        }
        this.f8424iILiiLl.addMovement(motionEvent);
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            this.f8428li11.abortAnimation();
            this.f27784I1IILIIL = false;
            m7428();
            this.f8425lIIiIlL = true;
            setScrollState(1);
            float x = motionEvent.getX();
            this.f8423i1I1I1l = x;
            this.f27793Liil1L1l = x;
            float y2 = motionEvent.getY();
            this.f8415iI1LI = y2;
            this.f27790LL = y2;
            this.f84291 = MotionEventCompat.getPointerId(motionEvent, 0);
        } else if (action != 1) {
            if (action == 2) {
                if (!this.f8425lIIiIlL) {
                    int iFindPointerIndex = MotionEventCompat.findPointerIndex(motionEvent, this.f84291);
                    float x2 = MotionEventCompat.getX(motionEvent, iFindPointerIndex);
                    float fAbs = Math.abs(x2 - this.f27793Liil1L1l);
                    float y3 = MotionEventCompat.getY(motionEvent, iFindPointerIndex);
                    float fAbs2 = Math.abs(y3 - this.f27790LL);
                    if (m7427l()) {
                        int i = this.f27792LiL1;
                        if (fAbs > i && fAbs > fAbs2) {
                            this.f8425lIIiIlL = true;
                            float f2 = this.f8423i1I1I1l;
                            this.f27793Liil1L1l = x2 - f2 > 0.0f ? f2 + i : f2 - i;
                            this.f27790LL = y3;
                            setScrollState(1);
                            setScrollingCacheEnabled(true);
                        }
                    } else {
                        int i2 = this.f27792LiL1;
                        if (fAbs2 > i2 && fAbs2 > fAbs) {
                            this.f8425lIIiIlL = true;
                            float f3 = this.f8415iI1LI;
                            this.f27790LL = y3 - f3 > 0.0f ? f3 + i2 : f3 - i2;
                            this.f27793Liil1L1l = x2;
                            setScrollState(1);
                            setScrollingCacheEnabled(true);
                        }
                    }
                }
                if (this.f8425lIIiIlL) {
                    int iFindPointerIndex2 = MotionEventCompat.findPointerIndex(motionEvent, this.f84291);
                    zM7429LLlI1 = m7429LLlI1(m7427l() ? MotionEventCompat.getX(motionEvent, iFindPointerIndex2) : MotionEventCompat.getY(motionEvent, iFindPointerIndex2));
                }
            } else if (action != 3) {
                if (action == 5) {
                    int actionIndex = MotionEventCompat.getActionIndex(motionEvent);
                    float x3 = MotionEventCompat.getX(motionEvent, actionIndex);
                    float y4 = MotionEventCompat.getY(motionEvent, actionIndex);
                    this.f27793Liil1L1l = x3;
                    this.f27790LL = y4;
                    this.f84291 = MotionEventCompat.getPointerId(motionEvent, actionIndex);
                } else if (action == 6) {
                    m7415LlLLL(motionEvent);
                    this.f27793Liil1L1l = MotionEventCompat.getX(motionEvent, MotionEventCompat.findPointerIndex(motionEvent, this.f84291));
                    this.f27790LL = MotionEventCompat.getY(motionEvent, MotionEventCompat.findPointerIndex(motionEvent, this.f84291));
                }
            } else if (this.f8425lIIiIlL) {
                m7424iILLl(this.f27791LLL, true, 0, false);
                this.f84291 = -1;
                LlLI1();
                zOnRelease = this.f27800lI1I1.onRelease();
                zOnRelease2 = this.f27803li.onRelease();
                zM7429LLlI1 = zOnRelease | zOnRelease2;
            }
        } else if (this.f8425lIIiIlL) {
            VelocityTracker velocityTracker = this.f8424iILiiLl;
            velocityTracker.computeCurrentVelocity(1000, this.f8426l);
            this.f27784I1IILIIL = true;
            IL ilI11li1 = I11li1();
            int i3 = ilI11li1.f27807ILil;
            if (m7427l()) {
                yVelocity = (int) VelocityTrackerCompat.getXVelocity(velocityTracker, this.f84291);
                scrollY = ((getScrollX() / getClientWidth()) - ilI11li1.f27808Ilil) / ilI11li1.f8438IL;
                y = MotionEventCompat.getX(motionEvent, MotionEventCompat.findPointerIndex(motionEvent, this.f84291));
                f = this.f8423i1I1I1l;
            } else {
                yVelocity = (int) VelocityTrackerCompat.getYVelocity(velocityTracker, this.f84291);
                scrollY = ((getScrollY() / getClientHeight()) - ilI11li1.f27808Ilil) / ilI11li1.f8438IL;
                y = MotionEventCompat.getY(motionEvent, MotionEventCompat.findPointerIndex(motionEvent, this.f84291));
                f = this.f8415iI1LI;
            }
            m7417ill(ILL(i3, scrollY, yVelocity, (int) (y - f)), true, true, yVelocity);
            this.f84291 = -1;
            LlLI1();
            zOnRelease = this.f27800lI1I1.onRelease();
            zOnRelease2 = this.f27803li.onRelease();
            zM7429LLlI1 = zOnRelease | zOnRelease2;
        }
        if (zM7429LLlI1) {
            ViewCompat.postInvalidateOnAnimation(this);
        }
        return true;
    }

    public void removeOnPageChangeListener(L11I l11i) {
        List list = this.f27802lLIL1;
        if (list != null) {
            list.remove(l11i);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        if (this.f27801lL) {
            removeViewInLayout(view);
        } else {
            super.removeView(view);
        }
    }

    public void setAdapter(PagerAdapter pagerAdapter) {
        PagerAdapter pagerAdapter2 = this.f8427lliiI1;
        if (pagerAdapter2 != null) {
            pagerAdapter2.unregisterDataSetObserver(this.f27796iIilII1);
            this.f8427lliiI1.startUpdate((ViewGroup) this);
            for (int i = 0; i < this.f8407L11.size(); i++) {
                IL il2 = (IL) this.f8407L11.get(i);
                this.f8427lliiI1.destroyItem((ViewGroup) this, il2.f27807ILil, il2.f27806IL1Iii);
            }
            this.f8427lliiI1.finishUpdate((ViewGroup) this);
            this.f8407L11.clear();
            m7413L1l();
            this.f27791LLL = 0;
            scrollTo(0, 0);
        }
        this.f8427lliiI1 = pagerAdapter;
        this.f8422ill = 0;
        if (pagerAdapter != null) {
            IL1Iii iL1Iii = null;
            if (this.f27796iIilII1 == null) {
                this.f27796iIilII1 = new C2536il(this, iL1Iii);
            }
            this.f8427lliiI1.registerDataSetObserver(this.f27796iIilII1);
            this.f27784I1IILIIL = false;
            boolean z = this.f8432IillIi;
            this.f8432IillIi = true;
            this.f8422ill = this.f8427lliiI1.getCount();
            if (this.f8413iI1iI < 0) {
                if (z) {
                    requestLayout();
                    return;
                } else {
                    m7428();
                    return;
                }
            }
            this.f8427lliiI1.restoreState(this.f8403I1L11L, this.f8405ILLIi);
            m7411LIll(this.f8413iI1iI, false, true);
            this.f8413iI1iI = -1;
            this.f8403I1L11L = null;
            this.f8405ILLIi = null;
        }
    }

    public void setOrientation(int i) {
        if (i == 0) {
            this.f27794i1 = 0;
            return;
        }
        if (i == 1) {
            this.f27794i1 = 1;
            return;
        }
        throw new IllegalArgumentException("argumen orientation==" + i + " is illegal, argument should be ORIENTATION_HORIZONTAL or ORIENTATION_VERTICAL");
    }

    public void setPageMargin(int i) {
        int i2 = this.f8420ili11;
        this.f8420ili11 = i;
        int width = m7427l() ? getWidth() : getHeight();
        m7418l1IIi1(width, width, width, width, i, i2);
        requestLayout();
    }

    public void setScrollDuration(int i) {
        if (i <= 0) {
            throw new IllegalArgumentException("argumen duration==" + i + " is illegal, argument should be bigger than 0");
        }
        Scroller scroller = this.f8428li11;
        if (scroller instanceof ILL) {
            ((ILL) scroller).ILil(i);
            return;
        }
        if (this.f8436 == null) {
            this.f8428li11 = new ILL(getContext(), f27782L1li1);
        } else {
            this.f8428li11 = new ILL(getContext(), this.f8436);
        }
        ((ILL) this.f8428li11).ILil(i);
    }

    public void setScrollInterpolator(Interpolator interpolator) {
        if (interpolator == null) {
            throw new NullPointerException("interpolator is null");
        }
        this.f8436 = interpolator;
        if (this.f8428li11 instanceof ILL) {
            this.f8428li11 = new ILL(getContext(), this.f8436);
        } else {
            this.f8428li11 = new Scroller(getContext(), this.f8436);
        }
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public void m7425il() {
        int count = this.f8427lliiI1.getCount();
        this.f8422ill = count;
        boolean z = this.f8407L11.size() < (this.f27798ill1LI1l * 2) + 1 && this.f8407L11.size() < count;
        int iMax = this.f27791LLL;
        int i = 0;
        boolean z2 = false;
        while (i < this.f8407L11.size()) {
            IL il2 = (IL) this.f8407L11.get(i);
            int itemPosition = this.f8427lliiI1.getItemPosition(il2.f27806IL1Iii);
            if (itemPosition != -1) {
                if (itemPosition == -2) {
                    this.f8407L11.remove(i);
                    i--;
                    if (!z2) {
                        this.f8427lliiI1.startUpdate((ViewGroup) this);
                        z2 = true;
                    }
                    this.f8427lliiI1.destroyItem((ViewGroup) this, il2.f27807ILil, il2.f27806IL1Iii);
                    int i2 = this.f27791LLL;
                    if (i2 == il2.f27807ILil) {
                        iMax = Math.max(0, Math.min(i2, count - 1));
                    }
                } else {
                    int i3 = il2.f27807ILil;
                    if (i3 != itemPosition) {
                        if (i3 == this.f27791LLL) {
                            iMax = itemPosition;
                        }
                        il2.f27807ILil = itemPosition;
                    }
                }
                z = true;
            }
            i++;
        }
        if (z2) {
            this.f8427lliiI1.finishUpdate((ViewGroup) this);
        }
        Collections.sort(this.f8407L11, f8402i);
        if (z) {
            int childCount = getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                lLi1LL lli1ll = (lLi1LL) getChildAt(i4).getLayoutParams();
                if (!lli1ll.f27811IL1Iii) {
                    lli1ll.f27810I1I = 0.0f;
                }
            }
            m7411LIll(iMax, false, true);
            requestLayout();
        }
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public boolean m7427l() {
        return this.f27794i1 == 0;
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public void m7428() {
        llI(this.f27791LLL);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00d3  */
    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m74301(int r12, float r13, int r14) {
        /*
            Method dump skipped, instruction units count: 224
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mcs.viewpager.OrientationViewPager.m74301(int, float, int):void");
    }

    public OrientationViewPager(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f8436 = null;
        this.f8407L11 = new ArrayList();
        this.f8410LlIl = new IL();
        this.f8404IIiI = new Rect();
        this.f8413iI1iI = -1;
        this.f8403I1L11L = null;
        this.f8405ILLIi = null;
        this.f27794i1 = 0;
        this.f8416iILilI = -3.4028235E38f;
        this.f27783I1 = Float.MAX_VALUE;
        this.f27798ill1LI1l = 1;
        this.f84291 = -1;
        this.f8432IillIi = true;
        this.f8419iil1 = false;
        this.f8409Li1IL1 = new I1I();
        this.f8421iliiL = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ViewPager, i, 0);
        this.f27794i1 = typedArrayObtainStyledAttributes.getInt(R$styleable.ViewPager_orientation, 0);
        typedArrayObtainStyledAttributes.recycle();
        I11L();
    }

    private int getClientHeight() {
        return (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
    }

    private int getClientWidth() {
        return (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
    }

    public final IL I11li1() {
        int scrollY;
        int clientHeight;
        float f;
        float f2;
        int i;
        if (m7427l()) {
            scrollY = getScrollX();
        } else {
            scrollY = getScrollY();
        }
        if (m7427l()) {
            clientHeight = getClientWidth();
        } else {
            clientHeight = getClientHeight();
        }
        float f3 = 0.0f;
        if (clientHeight > 0) {
            f = scrollY / clientHeight;
        } else {
            f = 0.0f;
        }
        if (clientHeight > 0) {
            f2 = this.f8420ili11 / clientHeight;
        } else {
            f2 = 0.0f;
        }
        int i2 = 0;
        boolean z = true;
        IL il2 = null;
        int i3 = -1;
        float f4 = 0.0f;
        while (i2 < this.f8407L11.size()) {
            IL il3 = (IL) this.f8407L11.get(i2);
            if (!z && il3.f27807ILil != (i = i3 + 1)) {
                il3 = this.f8410LlIl;
                il3.f27808Ilil = f3 + f4 + f2;
                il3.f27807ILil = i;
                il3.f8438IL = this.f8427lliiI1.IL1Iii(i);
                i2--;
            }
            IL il4 = il3;
            f3 = il4.f27808Ilil;
            float f5 = il4.f8438IL + f3 + f2;
            if (!z && f < f3) {
                break;
            }
            if (f >= f5 && i2 != this.f8407L11.size() - 1) {
                int i4 = il4.f27807ILil;
                float f6 = il4.f8438IL;
                i2++;
                i3 = i4;
                f4 = f6;
                il2 = il4;
                z = false;
            } else {
                return il4;
            }
        }
        return il2;
    }

    public final int ILL(int i, float f, int i2, int i3) {
        float f2;
        if (Math.abs(i3) > this.f84301iIl && Math.abs(i2) > this.f27785ILI1Ll) {
            if (i2 <= 0) {
                i++;
            }
        } else {
            if (i >= this.f27791LLL) {
                f2 = 0.4f;
            } else {
                f2 = 0.6f;
            }
            i = (int) (i + f + f2);
        }
        if (this.f8407L11.size() > 0) {
            return Math.max(((IL) this.f8407L11.get(0)).f27807ILil, Math.min(i, ((IL) this.f8407L11.get(r4.size() - 1)).f27807ILil));
        }
        return i;
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public final void m7415LlLLL(MotionEvent motionEvent) {
        int i;
        int actionIndex = MotionEventCompat.getActionIndex(motionEvent);
        if (MotionEventCompat.getPointerId(motionEvent, actionIndex) == this.f84291) {
            if (actionIndex == 0) {
                i = 1;
            } else {
                i = 0;
            }
            this.f27793Liil1L1l = MotionEventCompat.getX(motionEvent, i);
            this.f27790LL = MotionEventCompat.getY(motionEvent, i);
            this.f84291 = MotionEventCompat.getPointerId(motionEvent, i);
            VelocityTracker velocityTracker = this.f8424iILiiLl;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList arrayList, int i, int i2) {
        IL ilIIlLiL;
        int size = arrayList.size();
        int descendantFocusability = getDescendantFocusability();
        if (descendantFocusability != 393216) {
            for (int i3 = 0; i3 < getChildCount(); i3++) {
                View childAt = getChildAt(i3);
                if (childAt.getVisibility() == 0 && (ilIIlLiL = iIlLiL(childAt)) != null && ilIIlLiL.f27807ILil == this.f27791LLL) {
                    childAt.addFocusables(arrayList, i, i2);
                }
            }
        }
        if ((descendantFocusability != 262144 || size == arrayList.size()) && isFocusable()) {
            if ((i2 & 1) == 1 && isInTouchMode() && !isFocusableInTouchMode()) {
                return;
            }
            arrayList.add(this);
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (!checkLayoutParams(layoutParams)) {
            layoutParams = generateLayoutParams(layoutParams);
        }
        lLi1LL lli1ll = (lLi1LL) layoutParams;
        boolean z = lli1ll.f27811IL1Iii;
        lli1ll.f27811IL1Iii = z;
        if (this.f27801lL) {
            if (!z) {
                lli1ll.f8442IL = true;
                addViewInLayout(view, i, layoutParams);
                return;
            }
            throw new IllegalStateException("Cannot add pager decor view during layout");
        }
        super.addView(view, i, layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!super.dispatchKeyEvent(keyEvent) && !m7422llL1ii(keyEvent)) {
            return false;
        }
        return true;
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        IL ilIIlLiL;
        if (accessibilityEvent.getEventType() == 4096) {
            return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0 && (ilIIlLiL = iIlLiL(childAt)) != null && ilIIlLiL.f27807ILil == this.f27791LLL && childAt.dispatchPopulateAccessibilityEvent(accessibilityEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        int width;
        int paddingRight;
        int height;
        int paddingBottom;
        int width2;
        int paddingRight2;
        int height2;
        int paddingBottom2;
        PagerAdapter pagerAdapter;
        super.draw(canvas);
        int overScrollMode = ViewCompat.getOverScrollMode(this);
        boolean zDraw = false;
        if (overScrollMode != 0 && (overScrollMode != 1 || (pagerAdapter = this.f8427lliiI1) == null || pagerAdapter.getCount() <= 1)) {
            this.f27800lI1I1.finish();
            this.f27803li.finish();
        } else {
            if (!this.f27800lI1I1.isFinished()) {
                int iSave = canvas.save();
                if (m7427l()) {
                    width2 = getHeight() - getPaddingTop();
                    paddingRight2 = getPaddingBottom();
                } else {
                    width2 = getWidth() - getPaddingLeft();
                    paddingRight2 = getPaddingRight();
                }
                int i = width2 - paddingRight2;
                if (m7427l()) {
                    height2 = getWidth() - getPaddingLeft();
                    paddingBottom2 = getPaddingRight();
                } else {
                    height2 = getHeight() - getPaddingTop();
                    paddingBottom2 = getPaddingBottom();
                }
                int i2 = height2 - paddingBottom2;
                if (m7427l()) {
                    canvas.rotate(270.0f);
                    canvas.translate((-i) + getPaddingTop(), this.f8416iILilI * i2);
                }
                this.f27800lI1I1.setSize(i, i2);
                zDraw = this.f27800lI1I1.draw(canvas);
                canvas.restoreToCount(iSave);
            }
            if (!this.f27803li.isFinished()) {
                int iSave2 = canvas.save();
                if (m7427l()) {
                    width = getHeight() - getPaddingTop();
                    paddingRight = getPaddingBottom();
                } else {
                    width = getWidth() - getPaddingLeft();
                    paddingRight = getPaddingRight();
                }
                int i3 = width - paddingRight;
                if (m7427l()) {
                    height = getWidth() - getPaddingLeft();
                    paddingBottom = getPaddingRight();
                } else {
                    height = getHeight() - getPaddingTop();
                    paddingBottom = getPaddingBottom();
                }
                int i4 = height - paddingBottom;
                if (m7427l()) {
                    canvas.rotate(90.0f);
                    canvas.translate(-getPaddingTop(), (-(this.f27783I1 + 1.0f)) * i4);
                } else {
                    canvas.rotate(180.0f);
                    canvas.translate(-i3, (-(this.f27783I1 + 1.0f)) * i4);
                }
                this.f27803li.setSize(i3, i4);
                zDraw |= this.f27803li.draw(canvas);
                canvas.restoreToCount(iSave2);
            }
        }
        if (zDraw) {
            ViewCompat.postInvalidateOnAnimation(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f8408LIl;
        if (drawable != null && drawable.isStateful()) {
            drawable.setState(getDrawableState());
        }
    }

    public IL iIi1(View view) {
        while (true) {
            Object parent = view.getParent();
            if (parent != this) {
                if (parent != null && (parent instanceof View)) {
                    view = (View) parent;
                } else {
                    return null;
                }
            } else {
                return iIlLiL(view);
            }
        }
    }

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public final void m7418l1IIi1(int i, int i2, int i3, int i4, int i5, int i6) {
        int paddingTop;
        int paddingBottom;
        int i7;
        if (!m7427l()) {
            i = i3;
        }
        if (!m7427l()) {
            i2 = i4;
        }
        if (i2 > 0 && !this.f8407L11.isEmpty()) {
            if (m7427l()) {
                paddingTop = getPaddingLeft();
            } else {
                paddingTop = getPaddingTop();
            }
            if (m7427l()) {
                paddingBottom = getPaddingRight();
            } else {
                paddingBottom = getPaddingBottom();
            }
            int i8 = ((i - paddingTop) - paddingBottom) + i5;
            int i9 = ((i2 - paddingTop) - paddingBottom) + i6;
            int scrollX = getScrollX();
            int scrollY = getScrollY();
            if (m7427l()) {
                i7 = scrollX;
            } else {
                i7 = scrollY;
            }
            float f = i7 / i9;
            if (m7427l()) {
                scrollX = (int) (i8 * f);
            }
            int i10 = scrollX;
            if (!m7427l()) {
                scrollY = (int) (f * i8);
            }
            int i11 = scrollY;
            scrollTo(i10, i11);
            if (!this.f8428li11.isFinished()) {
                int duration = this.f8428li11.getDuration() - this.f8428li11.timePassed();
                IL ilM7426lL = m7426lL(this.f27791LLL);
                if (m7427l()) {
                    this.f8428li11.startScroll(i10, 0, (int) (ilM7426lL.f27808Ilil * i), 0, duration);
                } else {
                    this.f8428li11.startScroll(0, i11, (int) (ilM7426lL.f27808Ilil * i), 0, duration);
                }
            }
        }
    }

    public final boolean llliI(float f, float f2) {
        if (m7427l()) {
            if ((f >= this.f27787LI11 || f2 <= 0.0f) && (f <= getWidth() - this.f27787LI11 || f2 >= 0.0f)) {
                return false;
            }
            return true;
        }
        if ((f >= this.f27787LI11 || f2 <= 0.0f) && (f <= getHeight() - this.f27787LI11 || f2 >= 0.0f)) {
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public boolean m7422llL1ii(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 61) {
                switch (keyCode) {
                    case 19:
                        if (!m7427l()) {
                            return m7423lLi1LL(33);
                        }
                        return false;
                    case 20:
                        if (!m7427l()) {
                            return m7423lLi1LL(130);
                        }
                        return false;
                    case 21:
                        if (m7427l()) {
                            return m7423lLi1LL(17);
                        }
                        return false;
                    case 22:
                        if (m7427l()) {
                            return m7423lLi1LL(66);
                        }
                        return false;
                    default:
                        return false;
                }
            }
            if (KeyEventCompat.hasNoModifiers(keyEvent)) {
                return m7423lLi1LL(2);
            }
            if (KeyEventCompat.hasModifiers(keyEvent, 1)) {
                return m7423lLi1LL(1);
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x00ef  */
    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean m7423lLi1LL(int r7) {
        /*
            Method dump skipped, instruction units count: 260
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mcs.viewpager.OrientationViewPager.m7423lLi1LL(int):boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f8432IillIi = true;
    }

    @Override // android.view.ViewGroup
    public boolean onRequestFocusInDescendants(int i, Rect rect) {
        int i2;
        int i3;
        int i4;
        IL ilIIlLiL;
        int childCount = getChildCount();
        if ((i & 2) != 0) {
            i3 = childCount;
            i2 = 0;
            i4 = 1;
        } else {
            i2 = childCount - 1;
            i3 = -1;
            i4 = -1;
        }
        while (i2 != i3) {
            View childAt = getChildAt(i2);
            if (childAt.getVisibility() == 0 && (ilIIlLiL = iIlLiL(childAt)) != null && ilIIlLiL.f27807ILil == this.f27791LLL && childAt.requestFocus(i, rect)) {
                return true;
            }
            i2 += i4;
        }
        return false;
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f8440ill = this.f27791LLL;
        PagerAdapter pagerAdapter = this.f8427lliiI1;
        if (pagerAdapter != null) {
            savedState.f8441 = pagerAdapter.saveState();
        }
        return savedState;
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3) {
            int i5 = this.f8420ili11;
            m7418l1IIi1(i, i3, i2, i4, i5, i5);
        }
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        if (!super.verifyDrawable(drawable) && drawable != this.f8408LIl) {
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public final void m7424iILLl(int i, boolean z, int i2, boolean z2) {
        int clientWidth;
        int clientHeight;
        IL ilM7426lL = m7426lL(i);
        if (ilM7426lL != null) {
            if (m7427l()) {
                clientWidth = (int) (getClientWidth() * Math.max(this.f8416iILilI, Math.min(ilM7426lL.f27808Ilil, this.f27783I1)));
                clientHeight = 0;
            } else {
                clientHeight = (int) (getClientHeight() * Math.max(this.f8416iILilI, Math.min(ilM7426lL.f27808Ilil, this.f27783I1)));
                clientWidth = 0;
            }
        } else {
            clientWidth = 0;
            clientHeight = 0;
        }
        if (z) {
            m7431(clientWidth, clientHeight, i2);
            if (z2) {
                m7419lIiI(i);
                return;
            }
            return;
        }
        if (z2) {
            m7419lIiI(i);
        }
        m7414L11I(false);
        scrollTo(clientWidth, clientHeight);
        if (!m7427l()) {
            clientWidth = clientHeight;
        }
        m7410L111(clientWidth);
    }

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public final boolean m7429LLlI1(float f) {
        boolean z;
        boolean z2;
        boolean z3 = true;
        boolean zOnPull = false;
        if (m7427l()) {
            float f2 = this.f27793Liil1L1l - f;
            this.f27793Liil1L1l = f;
            float scrollX = getScrollX() + f2;
            float clientWidth = getClientWidth();
            float f3 = this.f8416iILilI * clientWidth;
            float f4 = this.f27783I1 * clientWidth;
            IL il2 = (IL) this.f8407L11.get(0);
            ArrayList arrayList = this.f8407L11;
            IL il3 = (IL) arrayList.get(arrayList.size() - 1);
            if (il2.f27807ILil != 0) {
                f3 = il2.f27808Ilil * clientWidth;
                z2 = false;
            } else {
                z2 = true;
            }
            if (il3.f27807ILil != this.f8427lliiI1.getCount() - 1) {
                f4 = il3.f27808Ilil * clientWidth;
                z3 = false;
            }
            if (scrollX < f3) {
                if (z2) {
                    zOnPull = this.f27800lI1I1.onPull(Math.abs(f3 - scrollX) / clientWidth);
                }
                scrollX = f3;
            } else if (scrollX > f4) {
                if (z3) {
                    zOnPull = this.f27803li.onPull(Math.abs(scrollX - f4) / clientWidth);
                }
                scrollX = f4;
            }
            int i = (int) scrollX;
            this.f27793Liil1L1l += scrollX - i;
            scrollTo(i, getScrollY());
            m7410L111(i);
            return zOnPull;
        }
        float f5 = this.f27790LL - f;
        this.f27790LL = f;
        float scrollY = getScrollY() + f5;
        float clientHeight = getClientHeight();
        float f6 = this.f8416iILilI * clientHeight;
        float f7 = this.f27783I1 * clientHeight;
        IL il4 = (IL) this.f8407L11.get(0);
        ArrayList arrayList2 = this.f8407L11;
        IL il5 = (IL) arrayList2.get(arrayList2.size() - 1);
        if (il4.f27807ILil != 0) {
            f6 = il4.f27808Ilil * clientHeight;
            z = false;
        } else {
            z = true;
        }
        if (il5.f27807ILil != this.f8427lliiI1.getCount() - 1) {
            f7 = il5.f27808Ilil * clientHeight;
            z3 = false;
        }
        if (scrollY < f6) {
            if (z) {
                zOnPull = this.f27800lI1I1.onPull(Math.abs(f6 - scrollY) / clientHeight);
            }
            scrollY = f6;
        } else if (scrollY > f7) {
            if (z3) {
                zOnPull = this.f27803li.onPull(Math.abs(scrollY - f7) / clientHeight);
            }
            scrollY = f7;
        }
        int i2 = (int) scrollY;
        this.f27793Liil1L1l += scrollY - i2;
        scrollTo(getScrollX(), i2);
        m7410L111(i2);
        return zOnPull;
    }

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public void m7431(int i, int i2, int i3) {
        int clientHeight;
        int iAbs;
        if (getChildCount() == 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int i4 = i - scrollX;
        int i5 = i2 - scrollY;
        if (i4 == 0 && i5 == 0) {
            m7414L11I(false);
            m7428();
            setScrollState(0);
            return;
        }
        setScrollingCacheEnabled(true);
        setScrollState(2);
        if (m7427l()) {
            clientHeight = getClientWidth();
        } else {
            clientHeight = getClientHeight();
        }
        int i6 = clientHeight / 2;
        float f = clientHeight;
        float f2 = i6;
        float fLil = f2 + (Lil(Math.min(1.0f, (Math.abs(i4) * 1.0f) / f)) * f2);
        int iAbs2 = Math.abs(i3);
        if (iAbs2 > 0) {
            iAbs = Math.round(Math.abs(fLil / iAbs2) * 1000.0f) * 4;
        } else {
            iAbs = (int) (((Math.abs(i4) / ((f * this.f8427lliiI1.IL1Iii(this.f27791LLL)) + this.f8420ili11)) + 1.0f) * 100.0f);
        }
        this.f8428li11.startScroll(scrollX, scrollY, i4, i5, Math.min(iAbs, 600));
        ViewCompat.postInvalidateOnAnimation(this);
    }

    public void setPageMarginDrawable(int i) {
        setPageMarginDrawable(getContext().getResources().getDrawable(i));
    }
}
