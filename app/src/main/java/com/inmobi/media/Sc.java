package com.inmobi.media;

import android.content.Context;
import android.graphics.Point;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.view.GravityCompat;
import androidx.viewpager.widget.ViewPager;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class Sc extends K8 implements ViewPager.OnPageChangeListener {
    public final String b;
    public final ViewPager c;
    public final Point d;
    public final Point e;
    public boolean f;
    public D8 g;

    @Override // com.inmobi.media.K8, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(com.safedk.android.utils.h.i, this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // com.inmobi.media.K8, android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Sc(Context context) {
        super(context, (byte) 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = Sc.class.getSimpleName();
        this.d = new Point();
        this.e = new Point();
        setClipChildren(false);
        setLayerType(1, null);
        ViewPager viewPager = new ViewPager(getContext());
        this.c = viewPager;
        viewPager.addOnPageChangeListener(this);
        addView(viewPager);
    }

    @Override // com.inmobi.media.K8
    public final void a(C2229h8 scrollableContainerAsset, L8 dataSource, int i, int i2, D8 d8) {
        FrameLayout.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(scrollableContainerAsset, "scrollableContainerAsset");
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        C2164d8 c2164d8 = scrollableContainerAsset.B > 0 ? (C2164d8) scrollableContainerAsset.A.get(0) : null;
        if (c2164d8 != null) {
            HashMap map = D9.c;
            ViewGroup.LayoutParams layoutParamsA = C2326n9.a(c2164d8, this);
            Intrinsics.checkNotNull(layoutParamsA, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            layoutParams = (FrameLayout.LayoutParams) layoutParamsA;
            layoutParams.setMarginStart(20);
            layoutParams.setMarginEnd(20);
            layoutParams.gravity = i2;
        } else {
            layoutParams = null;
        }
        ViewPager viewPager = this.c;
        if (viewPager != null) {
            viewPager.setLayoutParams(layoutParams);
            viewPager.setAdapter(dataSource instanceof C2373q8 ? (C2373q8) dataSource : null);
            viewPager.setOffscreenPageLimit(2);
            viewPager.setPageMargin(16);
            viewPager.setCurrentItem(i);
        }
        this.g = d8;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
        this.f = i != 0;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i, float f, int i2) {
        if (this.f) {
            invalidate();
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
        Intrinsics.checkNotNullExpressionValue(this.b, "TAG");
        ViewPager viewPager = this.c;
        ViewGroup.LayoutParams layoutParams = viewPager != null ? viewPager.getLayoutParams() : null;
        FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
        D8 d8 = this.g;
        if (d8 != null) {
            if (layoutParams2 != null) {
                d8.k = i;
                C2229h8 asset = d8.c.b(i);
                if (asset != null) {
                    C2468w8 c2468w8 = d8.d;
                    Intrinsics.checkNotNullParameter(asset, "asset");
                    C2484x8 c2484x8 = c2468w8.a;
                    if (!c2484x8.a) {
                        T7 t7 = c2484x8.b;
                        t7.getClass();
                        Intrinsics.checkNotNullParameter(asset, "asset");
                        if (!t7.n.contains(Integer.valueOf(i)) && !t7.t) {
                            t7.m();
                            if (!t7.t) {
                                t7.n.add(Integer.valueOf(i));
                                asset.y = System.currentTimeMillis();
                                if (t7.r) {
                                    HashMap mapA = t7.a(asset);
                                    InterfaceC2513z5 interfaceC2513z5 = t7.j;
                                    if (interfaceC2513z5 != null) {
                                        String TAG = t7.m;
                                        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                                        ((A5) interfaceC2513z5).a(TAG, "Page-view impression record request");
                                    }
                                    asset.a("page_view", mapA, (L7) null, t7.j);
                                } else {
                                    t7.o.add(asset);
                                }
                            }
                        }
                    }
                }
                int i2 = d8.k;
                layoutParams2.gravity = i2 == 0 ? 8388611 : i2 == d8.c.d() - 1 ? GravityCompat.END : 1;
            }
            ViewPager viewPager2 = this.c;
            if (viewPager2 != null) {
                viewPager2.requestLayout();
            }
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        Point point = this.d;
        point.x = i / 2;
        point.y = i2 / 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00aa  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean onTouchEvent(android.view.MotionEvent r9) {
        /*
            Method dump skipped, instruction units count: 253
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.Sc.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
