package com.luck.picture.lib.widget;

import LliLiLl.ILL;
import LliLiLl.InterfaceC1302il;
import LliLiLl.Ll1;
import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class RecyclerPreloadView extends RecyclerView {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public int f8013IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public int f8014L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public Ll1 f27655LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public int f8015LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public ILL f8016iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public boolean f8017ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public InterfaceC1302il f8018lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public boolean f8019;

    public RecyclerPreloadView(@NonNull Context context) {
        super(context);
        this.f8017ill = false;
        this.f8019 = false;
        this.f8013IIiI = 1;
    }

    public void setReachBottomRow(int i) {
        if (i < 1) {
            i = 1;
        }
        this.f8013IIiI = i;
    }

    private void setLayoutManagerPosition(RecyclerView.LayoutManager layoutManager) {
        if (layoutManager instanceof GridLayoutManager) {
            GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
            this.f8014L11 = gridLayoutManager.findFirstVisibleItemPosition();
            this.f8015LlIl = gridLayoutManager.findLastVisibleItemPosition();
        } else if (layoutManager instanceof LinearLayoutManager) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
            this.f8014L11 = linearLayoutManager.findFirstVisibleItemPosition();
            this.f8015LlIl = linearLayoutManager.findLastVisibleItemPosition();
        }
    }

    public boolean IL1Iii() {
        return this.f8019;
    }

    public int getFirstVisiblePosition() {
        return this.f8014L11;
    }

    public int getLastVisiblePosition() {
        return this.f8015LlIl;
    }

    public void setEnabledLoadMore(boolean z) {
        this.f8019 = z;
    }

    public void setLastVisiblePosition(int i) {
        this.f8015LlIl = i;
    }

    public void setOnRecyclerViewPreloadListener(InterfaceC1302il interfaceC1302il) {
        this.f8018lliiI1 = interfaceC1302il;
    }

    public void setOnRecyclerViewScrollListener(ILL ill) {
        this.f8016iI1iI = ill;
    }

    public void setOnRecyclerViewScrollStateListener(Ll1 ll1) {
        this.f27655LLL = ll1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void onScrollStateChanged(int i) {
        Ll1 ll1;
        super.onScrollStateChanged(i);
        if (i == 0 || i == 1) {
            setLayoutManagerPosition(getLayoutManager());
        }
        ILL ill = this.f8016iI1iI;
        if (ill != null) {
            ill.onScrollStateChanged(i);
        }
        if (i == 0 && (ll1 = this.f27655LLL) != null) {
            ll1.IL1Iii();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004c  */
    @Override // androidx.recyclerview.widget.RecyclerView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onScrolled(int r5, int r6) {
        /*
            r4 = this;
            super.onScrolled(r5, r6)
            androidx.recyclerview.widget.RecyclerView$LayoutManager r0 = r4.getLayoutManager()
            if (r0 == 0) goto L76
            r4.setLayoutManagerPosition(r0)
            LliLiLl.丨il r1 = r4.f8018lliiI1
            if (r1 == 0) goto L57
            boolean r1 = r4.f8019
            if (r1 == 0) goto L57
            androidx.recyclerview.widget.RecyclerView$Adapter r1 = r4.getAdapter()
            if (r1 == 0) goto L4f
            boolean r2 = r0 instanceof androidx.recyclerview.widget.GridLayoutManager
            r3 = 0
            if (r2 == 0) goto L4c
            androidx.recyclerview.widget.GridLayoutManager r0 = (androidx.recyclerview.widget.GridLayoutManager) r0
            int r1 = r1.getItemCount()
            int r2 = r0.getSpanCount()
            int r1 = r1 / r2
            int r2 = r0.findLastVisibleItemPosition()
            int r0 = r0.getSpanCount()
            int r2 = r2 / r0
            int r0 = r4.f8013IIiI
            int r1 = r1 - r0
            if (r2 < r1) goto L4c
            boolean r0 = r4.f8017ill
            if (r0 != 0) goto L47
            LliLiLl.丨il r0 = r4.f8018lliiI1
            r0.IL1Iii()
            if (r6 <= 0) goto L57
            r0 = 1
            r4.f8017ill = r0
            goto L57
        L47:
            if (r6 != 0) goto L57
            r4.f8017ill = r3
            goto L57
        L4c:
            r4.f8017ill = r3
            goto L57
        L4f:
            java.lang.RuntimeException r5 = new java.lang.RuntimeException
            java.lang.String r6 = "Adapter is null,Please check it!"
            r5.<init>(r6)
            throw r5
        L57:
            LliLiLl.ILL r0 = r4.f8016iI1iI
            if (r0 == 0) goto L5e
            r0.IL1Iii(r5, r6)
        L5e:
            LliLiLl.Ll丨1 r5 = r4.f27655LLL
            if (r5 == 0) goto L75
            int r5 = java.lang.Math.abs(r6)
            r6 = 150(0x96, float:2.1E-43)
            if (r5 >= r6) goto L70
            LliLiLl.Ll丨1 r5 = r4.f27655LLL
            r5.IL1Iii()
            return
        L70:
            LliLiLl.Ll丨1 r5 = r4.f27655LLL
            r5.ILil()
        L75:
            return
        L76:
            java.lang.RuntimeException r5 = new java.lang.RuntimeException
            java.lang.String r6 = "LayoutManager is null,Please check it!"
            r5.<init>(r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.luck.picture.lib.widget.RecyclerPreloadView.onScrolled(int, int):void");
    }

    public RecyclerPreloadView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f8017ill = false;
        this.f8019 = false;
        this.f8013IIiI = 1;
    }

    public RecyclerPreloadView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f8017ill = false;
        this.f8019 = false;
        this.f8013IIiI = 1;
    }
}
