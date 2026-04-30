package com.bytedance.sdk.openadsdk.core.Is.pFY.ax;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.adsdk.ugeno.gq;
import com.bytedance.adsdk.ugeno.pFY.ax;
import com.bytedance.adsdk.ugeno.yoga.pFY.ax;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.h;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class gb extends FrameLayout {
    private final C0259gb ax;
    private final RecyclerView gb;
    private gq gq;
    private final List<ax> pFY;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.Is.pFY.ax.gb$gb, reason: collision with other inner class name */
    public class C0259gb extends RecyclerView.Adapter<pFY> {
        private C0259gb() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NonNull
        /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
        public pFY onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
            com.bytedance.adsdk.ugeno.yoga.pFY.ax axVar = new com.bytedance.adsdk.ugeno.yoga.pFY.ax(viewGroup.getContext());
            ax axVar2 = (ax) gb.this.pFY.get(i);
            axVar.setLayoutParams(new ViewGroup.LayoutParams(axVar2.UF(), axVar2.Xia()));
            return new pFY(axVar);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemViewType(int i) {
            return i;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return gb.this.pFY.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(@NonNull pFY pfy, int i) {
            pfy.gb((ax) gb.this.pFY.get(i));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(h.u, this, me);
        return super.dispatchTouchEvent(me);
    }

    public void setOrientation(int i) {
        if (i == 1) {
            this.gb.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        } else {
            this.gb.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        }
    }

    public static class pFY extends RecyclerView.ViewHolder {
        private final ViewGroup gb;

        public pFY(@NonNull View view) {
            super(view);
            this.gb = (ViewGroup) view;
        }

        public void gb(ax axVar) {
            View viewIs = axVar.Is();
            ViewParent parent = viewIs.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(viewIs);
            }
            this.gb.removeAllViews();
            this.gb.addView(viewIs, new ax.gb(axVar.UF(), axVar.Xia()));
        }
    }

    public void gb(com.bytedance.adsdk.ugeno.pFY.ax<View> axVar) {
        if (axVar == null) {
            return;
        }
        this.pFY.add(axVar);
        C0259gb c0259gb = this.ax;
        if (c0259gb != null) {
            c0259gb.notifyDataSetChanged();
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        gq gqVar = this.gq;
        if (gqVar != null) {
            gqVar.cHk();
        }
        super.onLayout(z, i, i2, i3, i4);
        gq gqVar2 = this.gq;
        if (gqVar2 != null) {
            gqVar2.gb(i, i2, i3, i4);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        gq gqVar = this.gq;
        if (gqVar != null) {
            int[] iArrGb = gqVar.gb(i, i2);
            super.onMeasure(iArrGb[0], iArrGb[1]);
        } else {
            super.onMeasure(i, i2);
        }
        gq gqVar2 = this.gq;
        if (gqVar2 != null) {
            gqVar2.jK();
        }
    }

    public gb(@NonNull Context context) {
        super(context);
        this.pFY = new CopyOnWriteArrayList();
        C0259gb c0259gb = new C0259gb();
        this.ax = c0259gb;
        RecyclerView recyclerView = new RecyclerView(context);
        this.gb = recyclerView;
        addView(recyclerView);
        recyclerView.setAdapter(c0259gb);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        gq gqVar = this.gq;
        if (gqVar != null) {
            gqVar.Czi();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        gq gqVar = this.gq;
        if (gqVar != null) {
            gqVar.Ofk();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        gq gqVar = this.gq;
        if (gqVar != null) {
            gqVar.pFY(i, i2, i3, i4);
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
    }

    public void gb(gq gqVar) {
        this.gq = gqVar;
    }

    public void gb(com.bytedance.sdk.openadsdk.core.Is.pFY.ax.pFY pfy) {
        ViewGroup.LayoutParams layoutParams = this.gb.getLayoutParams();
        layoutParams.width = pfy.UF();
        layoutParams.height = pfy.Xia();
        this.gb.setLayoutParams(layoutParams);
    }
}
