package com.bytedance.sdk.openadsdk.core.pFY;

import android.graphics.Point;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.core.ZMn;
import com.bytedance.sdk.openadsdk.core.settings.id;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.h;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public abstract class ax implements View.OnClickListener, View.OnTouchListener {
    private static float ax = 0.0f;
    private static float gb = 0.0f;
    private static float gq = 0.0f;
    private static long jK = 0;
    private static float pFY = 0.0f;
    protected static int pst = 8;
    protected View MW;
    protected float eo = -1.0f;
    protected float ED = -1.0f;
    protected float bwT = -1.0f;
    protected float Wm = -1.0f;
    protected long lw = -1;
    protected long lK = -1;
    protected int rpe = -1;
    protected int ixo = -1024;
    protected int OR = -1;
    protected boolean oD = true;
    public SparseArray<gb> nU = new SparseArray<>();
    private int cHk = 0;
    private int Czi = 0;

    private boolean gb(View view, Point point) {
        int i;
        int i2;
        int i3;
        int i4;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i5 = 0; i5 < viewGroup.getChildCount(); i5++) {
                View childAt = viewGroup.getChildAt(i5);
                if (pFY.ax(childAt)) {
                    int[] iArr = new int[2];
                    childAt.getLocationOnScreen(iArr);
                    return view.isShown() && (i = point.x) >= (i2 = iArr[0]) && i <= i2 + childAt.getWidth() && (i3 = point.y) >= (i4 = iArr[1]) && i3 <= i4 + childAt.getHeight();
                }
                if (gb(childAt, point)) {
                    return true;
                }
            }
        }
        return false;
    }

    public abstract void gb(View view, float f, float f2, float f3, float f4, SparseArray<gb> sparseArray, boolean z);

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/core/pFY/ax;->onClick(Landroid/view/View;)V");
        CreativeInfoManager.onViewClicked(h.u, view);
        safedk_ax_onClick_9be801d95b610614351d6d963f37ecad(view);
    }

    public boolean onTouch(View view, MotionEvent motionEvent) {
        Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/core/pFY/ax;->onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        CreativeInfoManager.onViewTouched(h.u, view, motionEvent);
        return safedk_ax_onTouch_ce90f4f54c35ad24cb261f0a9089c910(view, motionEvent);
    }

    public static class gb {
        public double ax;
        public int gb;
        public long gq;
        public double pFY;

        public gb(int i, double d, double d2, long j) {
            this.gb = i;
            this.pFY = d;
            this.ax = d2;
            this.gq = j;
        }
    }

    public boolean Czi() {
        return this.oD;
    }

    static {
        if (ZMn.gb() != null) {
            pst = ZMn.pFY();
        }
        gb = 0.0f;
        pFY = 0.0f;
        ax = 0.0f;
        gq = 0.0f;
        jK = 0L;
    }

    public void safedk_ax_onClick_9be801d95b610614351d6d963f37ecad(View p0) {
        if (!id.gb()) {
            return;
        }
        gb(p0, this.eo, this.ED, this.bwT, this.Wm, this.nU, this.oD);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0072  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean safedk_ax_onTouch_ce90f4f54c35ad24cb261f0a9089c910(android.view.View r14, android.view.MotionEvent r15) {
        /*
            Method dump skipped, instruction units count: 345
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.pFY.ax.safedk_ax_onTouch_ce90f4f54c35ad24cb261f0a9089c910(android.view.View, android.view.MotionEvent):boolean");
    }
}
