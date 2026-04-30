package com.bytedance.sdk.openadsdk.component.reward.gb;

import android.R;
import android.app.Activity;
import android.os.Build;
import android.view.View;
import android.view.Window;
import com.bytedance.sdk.component.utils.CJb;
import com.bytedance.sdk.component.utils.rpe;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.utils.Lb;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class Rct {
    protected int gb;
    private final com.bytedance.sdk.openadsdk.component.reward.gb.gb pFY;

    public static abstract class gb implements View.OnLayoutChangeListener {
        private int gb;
        private int pFY;

        private gb() {
        }

        public abstract void gb(int i, int i2);

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            int i9 = i3 - i;
            int i10 = i4 - i2;
            if (i9 == this.gb && i10 == this.pFY) {
                return;
            }
            this.gb = i9;
            this.pFY = i10;
            gb(i9, i10);
        }
    }

    private void pFY() {
        com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar = this.pFY;
        gbVar.HMo = gbVar.pFY.wIH();
        com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar2 = this.pFY;
        gbVar2.xQf = gb(gbVar2.Lb, gbVar2.pFY);
    }

    private void ax() {
        com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar = this.pFY;
        if (gbVar.xQf != 2) {
            gb(gbVar.Lb, 1);
        } else if (gbVar.tR) {
            gb(gbVar.Lb, 8);
        } else {
            gb(gbVar.Lb, 0);
        }
    }

    private float gq() {
        return Lb.ax(this.pFY.Lb, Lb.Db(this.pFY.Lb));
    }

    private float jK() {
        return Lb.ax(this.pFY.Lb, Lb.Rct(this.pFY.Lb));
    }

    public void gb(rpe rpeVar) {
        if (rpeVar == null) {
            return;
        }
        rpeVar.postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.gb.Rct.1
            @Override // java.lang.Runnable
            public void run() {
                View viewFindViewById;
                try {
                    View decorView = Rct.this.pFY.Lb.getWindow().getDecorView();
                    if (decorView == null || (viewFindViewById = decorView.findViewById(R.id.statusBarBackground)) == null) {
                        return;
                    }
                    viewFindViewById.setVisibility(8);
                } catch (Exception unused) {
                }
            }
        }, 300L);
    }

    public Rct(com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar) {
        this.gb = 0;
        this.pFY = gbVar;
        pFY();
        try {
            this.gb = Lb.ax(gbVar.Lb, Lb.gb());
            if (!gbVar.Lb.getWindow().hasFeature(1)) {
                gbVar.Lb.requestWindowFeature(1);
            }
            gbVar.Lb.getWindow().addFlags(16777344);
            if (gbVar.xQf != 2 && Lb.ax(gbVar.Lb)) {
                return;
            }
            gbVar.Lb.getWindow().addFlags(1024);
        } catch (Throwable unused) {
        }
    }

    public static int gb(Activity activity, bwT bwt) {
        if (26 == Build.VERSION.SDK_INT) {
            return activity.getResources().getConfiguration().orientation == 1 ? 1 : 2;
        }
        return bwt.Rnz();
    }

    private float[] pFY(int i) {
        float fJK = jK();
        float fGq = gq();
        int i2 = this.pFY.xQf;
        if ((i2 == 1) != (fJK > fGq)) {
            float f = fJK + fGq;
            fGq = f - fGq;
            fJK = f - fGq;
        }
        if (i2 == 1) {
            fJK -= i;
        } else {
            fGq -= i;
        }
        return new float[]{fGq, fJK};
    }

    public static class pFY {
        private gb gb;

        public void gb(Activity activity) {
            Window window;
            if (this.gb == null || activity == null || (window = activity.getWindow()) == null) {
                return;
            }
            window.getDecorView().removeOnLayoutChangeListener(this.gb);
            this.gb = null;
        }

        public void gb(final Activity activity, final int i, final float f) {
            if (this.gb == null) {
                try {
                    final boolean z = com.bytedance.sdk.openadsdk.core.ZMn.gq().MW() == 1;
                    final boolean zAx = Lb.ax(activity);
                    if (zAx || z) {
                        try {
                            this.gb = new gb() { // from class: com.bytedance.sdk.openadsdk.component.reward.gb.Rct.pFY.1
                                boolean gb;

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super();
                                }

                                /* JADX WARN: Removed duplicated region for block: B:28:0x00a7 A[Catch: all -> 0x00c4, TryCatch #0 {all -> 0x00c4, blocks: (B:2:0x0000, B:4:0x0005, B:6:0x0013, B:8:0x0046, B:10:0x005e, B:12:0x0067, B:14:0x0075, B:15:0x0079, B:26:0x00a1, B:28:0x00a7, B:29:0x00ac, B:31:0x00b4, B:16:0x007c, B:18:0x0080, B:20:0x008e, B:22:0x0092, B:23:0x0098, B:25:0x009c, B:33:0x00ba, B:35:0x00be, B:7:0x002d), top: B:38:0x0000 }] */
                                /* JADX WARN: Removed duplicated region for block: B:31:0x00b4 A[Catch: all -> 0x00c4, TryCatch #0 {all -> 0x00c4, blocks: (B:2:0x0000, B:4:0x0005, B:6:0x0013, B:8:0x0046, B:10:0x005e, B:12:0x0067, B:14:0x0075, B:15:0x0079, B:26:0x00a1, B:28:0x00a7, B:29:0x00ac, B:31:0x00b4, B:16:0x007c, B:18:0x0080, B:20:0x008e, B:22:0x0092, B:23:0x0098, B:25:0x009c, B:33:0x00ba, B:35:0x00be, B:7:0x002d), top: B:38:0x0000 }] */
                                /* JADX WARN: Removed duplicated region for block: B:39:? A[RETURN, SYNTHETIC] */
                                @Override // com.bytedance.sdk.openadsdk.component.reward.gb.Rct.gb
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                                */
                                public void gb(int r7, int r8) {
                                    /*
                                        r6 = this;
                                        int r7 = r2     // Catch: java.lang.Throwable -> Lc4
                                        r8 = 2
                                        if (r7 != r8) goto L2d
                                        android.app.Activity r7 = r3     // Catch: java.lang.Throwable -> Lc4
                                        android.content.res.Resources r7 = r7.getResources()     // Catch: java.lang.Throwable -> Lc4
                                        android.content.res.Configuration r7 = r7.getConfiguration()     // Catch: java.lang.Throwable -> Lc4
                                        int r7 = r7.orientation     // Catch: java.lang.Throwable -> Lc4
                                        if (r7 != r8) goto L2d
                                        android.app.Activity r7 = r3     // Catch: java.lang.Throwable -> Lc4
                                        android.view.Window r7 = r7.getWindow()     // Catch: java.lang.Throwable -> Lc4
                                        android.view.View r7 = r7.getDecorView()     // Catch: java.lang.Throwable -> Lc4
                                        int r7 = r7.getWidth()     // Catch: java.lang.Throwable -> Lc4
                                        android.app.Activity r0 = r3     // Catch: java.lang.Throwable -> Lc4
                                        int r0 = com.bytedance.sdk.openadsdk.utils.Lb.Db(r0)     // Catch: java.lang.Throwable -> Lc4
                                        int r0 = r0 - r7
                                        int r7 = java.lang.Math.abs(r0)     // Catch: java.lang.Throwable -> Lc4
                                        goto L46
                                    L2d:
                                        android.app.Activity r7 = r3     // Catch: java.lang.Throwable -> Lc4
                                        android.view.Window r7 = r7.getWindow()     // Catch: java.lang.Throwable -> Lc4
                                        android.view.View r7 = r7.getDecorView()     // Catch: java.lang.Throwable -> Lc4
                                        int r7 = r7.getHeight()     // Catch: java.lang.Throwable -> Lc4
                                        android.app.Activity r0 = r3     // Catch: java.lang.Throwable -> Lc4
                                        int r0 = com.bytedance.sdk.openadsdk.utils.Lb.Rct(r0)     // Catch: java.lang.Throwable -> Lc4
                                        int r0 = r0 - r7
                                        int r7 = java.lang.Math.abs(r0)     // Catch: java.lang.Throwable -> Lc4
                                    L46:
                                        android.app.Activity r0 = r3     // Catch: java.lang.Throwable -> Lc4
                                        android.view.Window r0 = r0.getWindow()     // Catch: java.lang.Throwable -> Lc4
                                        android.view.View r0 = r0.getDecorView()     // Catch: java.lang.Throwable -> Lc4
                                        int r1 = r0.getPaddingLeft()     // Catch: java.lang.Throwable -> Lc4
                                        int r2 = r0.getPaddingRight()     // Catch: java.lang.Throwable -> Lc4
                                        int r3 = r0.getPaddingBottom()     // Catch: java.lang.Throwable -> Lc4
                                        if (r7 != 0) goto Lba
                                        int r7 = r0.getPaddingTop()     // Catch: java.lang.Throwable -> Lc4
                                        int r4 = r2     // Catch: java.lang.Throwable -> Lc4
                                        r5 = 1
                                        if (r4 != r5) goto L7c
                                        android.app.Activity r4 = r3     // Catch: java.lang.Throwable -> Lc4
                                        android.content.res.Resources r4 = r4.getResources()     // Catch: java.lang.Throwable -> Lc4
                                        android.content.res.Configuration r4 = r4.getConfiguration()     // Catch: java.lang.Throwable -> Lc4
                                        int r4 = r4.orientation     // Catch: java.lang.Throwable -> Lc4
                                        if (r4 != r5) goto L7c
                                        float r8 = com.bytedance.sdk.openadsdk.utils.Lb.gb()     // Catch: java.lang.Throwable -> Lc4
                                    L79:
                                        int r8 = (int) r8     // Catch: java.lang.Throwable -> Lc4
                                        int r7 = r7 + r8
                                        goto La1
                                    L7c:
                                        int r4 = r2     // Catch: java.lang.Throwable -> Lc4
                                        if (r4 != r8) goto La1
                                        android.app.Activity r4 = r3     // Catch: java.lang.Throwable -> Lc4
                                        android.content.res.Resources r4 = r4.getResources()     // Catch: java.lang.Throwable -> Lc4
                                        android.content.res.Configuration r4 = r4.getConfiguration()     // Catch: java.lang.Throwable -> Lc4
                                        int r4 = r4.orientation     // Catch: java.lang.Throwable -> Lc4
                                        if (r4 != r8) goto La1
                                        boolean r8 = r4     // Catch: java.lang.Throwable -> Lc4
                                        if (r8 == 0) goto L98
                                        float r8 = com.bytedance.sdk.openadsdk.utils.Lb.gb()     // Catch: java.lang.Throwable -> Lc4
                                        int r8 = (int) r8     // Catch: java.lang.Throwable -> Lc4
                                        int r1 = r1 + r8
                                    L98:
                                        boolean r8 = r5     // Catch: java.lang.Throwable -> Lc4
                                        if (r8 == 0) goto La1
                                        float r8 = com.bytedance.sdk.openadsdk.utils.Lb.gb()     // Catch: java.lang.Throwable -> Lc4
                                        goto L79
                                    La1:
                                        boolean r8 = r0.isAttachedToWindow()     // Catch: java.lang.Throwable -> Lc4
                                        if (r8 == 0) goto Lac
                                        r0.setPadding(r1, r7, r2, r3)     // Catch: java.lang.Throwable -> Lc4
                                        r6.gb = r5     // Catch: java.lang.Throwable -> Lc4
                                    Lac:
                                        float r7 = r6     // Catch: java.lang.Throwable -> Lc4
                                        r8 = 1120403456(0x42c80000, float:100.0)
                                        int r7 = (r7 > r8 ? 1 : (r7 == r8 ? 0 : -1))
                                        if (r7 != 0) goto Lc4
                                        r7 = -16777216(0xffffffffff000000, float:-1.7014118E38)
                                        r0.setBackgroundColor(r7)     // Catch: java.lang.Throwable -> Lc4
                                        return
                                    Lba:
                                        boolean r7 = r6.gb     // Catch: java.lang.Throwable -> Lc4
                                        if (r7 == 0) goto Lc4
                                        r7 = 0
                                        r0.setPadding(r1, r7, r2, r3)     // Catch: java.lang.Throwable -> Lc4
                                        r6.gb = r7     // Catch: java.lang.Throwable -> Lc4
                                    Lc4:
                                        return
                                    */
                                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.component.reward.gb.Rct.pFY.AnonymousClass1.gb(int, int):void");
                                }
                            };
                            activity.getWindow().getDecorView().addOnLayoutChangeListener(this.gb);
                        } catch (Exception unused) {
                        }
                    }
                } catch (Exception unused2) {
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void gb(boolean r11) {
        /*
            Method dump skipped, instruction units count: 219
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.component.reward.gb.Rct.gb(boolean):void");
    }

    public float[] gb(int i) {
        float[] fArrPFY = new float[2];
        Activity activity = this.pFY.Lb;
        View decorView = activity.getWindow().getDecorView();
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 35 && this.pFY.pFY.wIH() == 100.0f) {
            fArrPFY[0] = decorView.getWidth() - decorView.getPaddingLeft();
            fArrPFY[1] = decorView.getHeight() - decorView.getPaddingTop();
        } else {
            fArrPFY[0] = decorView.getWidth() - (decorView.getPaddingLeft() * 2);
            fArrPFY[1] = decorView.getHeight() - (decorView.getPaddingTop() * 2);
        }
        fArrPFY[0] = Lb.ax(activity, fArrPFY[0]);
        float fAx = Lb.ax(activity, fArrPFY[1]);
        fArrPFY[1] = fAx;
        if (fArrPFY[0] < 10.0f || fAx < 10.0f) {
            fArrPFY = pFY(this.gb);
        }
        if (i2 != 26 && i2 != 27 && activity.getResources() != null && activity.getResources().getConfiguration() != null) {
            if ((activity.getResources().getConfiguration().orientation == 2 ? 2 : 1) != i) {
                if (i == 2) {
                    float f = fArrPFY[0];
                    float f2 = fArrPFY[1];
                    if (f < f2) {
                        fArrPFY[1] = f;
                        fArrPFY[0] = f2;
                        return fArrPFY;
                    }
                } else {
                    float f3 = fArrPFY[0];
                    float f4 = fArrPFY[1];
                    if (f3 > f4) {
                        fArrPFY[1] = f3;
                        fArrPFY[0] = f4;
                    }
                }
            }
        }
        return fArrPFY;
    }

    public void gb() {
        Lb.gb(this.pFY.Lb);
        this.pFY.Lb.getWindow().getDecorView().setOnSystemUiVisibilityChangeListener(new View.OnSystemUiVisibilityChangeListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.gb.Rct.2
            @Override // android.view.View.OnSystemUiVisibilityChangeListener
            public void onSystemUiVisibilityChange(int i) {
                if (i == 0) {
                    try {
                        if (Rct.this.pFY.Lb.isFinishing()) {
                            return;
                        }
                        Rct.this.pFY.Lb.getWindow().getDecorView().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.gb.Rct.2.1
                            @Override // java.lang.Runnable
                            public void run() {
                                Lb.gb(Rct.this.pFY.Lb);
                            }
                        }, 2500L);
                    } catch (Exception e) {
                        CJb.ax("TTAD.RFSM", e.getMessage());
                    }
                }
            }
        });
    }

    private static void gb(Activity activity, int i) {
        if (activity.getRequestedOrientation() == i) {
            return;
        }
        activity.setRequestedOrientation(i);
    }
}
