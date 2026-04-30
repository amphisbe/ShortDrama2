package com.bytedance.sdk.openadsdk.cHk;

import com.bytedance.sdk.openadsdk.core.ax;
import com.bytedance.sdk.openadsdk.core.pn;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class gb {
    private static volatile gb gb;
    private int[] Czi;
    private boolean Db;
    private boolean Is;
    private boolean LQ;
    private int[] Ofk;
    private int[] Rct;
    private boolean YM;
    private boolean ZMn;
    private boolean ax;
    private int[] cHk;
    private boolean gq;
    private int[] id;
    private int[] jK;
    private int kf;
    private boolean pFY;
    private boolean pn;

    public boolean Czi() {
        return this.ax;
    }

    public int[] Db() {
        return this.id;
    }

    public int[] Is() {
        return this.Czi;
    }

    public int[] LQ() {
        return this.cHk;
    }

    public boolean Ofk() {
        return this.gq;
    }

    public int[] Rct() {
        return this.Ofk;
    }

    public int[] YM() {
        return this.Rct;
    }

    public boolean ZMn() {
        return this.Db;
    }

    public boolean fw() {
        return this.ZMn;
    }

    public int[] id() {
        return this.jK;
    }

    public boolean kf() {
        return this.Is;
    }

    public boolean pn() {
        return this.LQ;
    }

    private gb() {
        pFY();
    }

    public boolean cHk() {
        return this.pFY;
    }

    public int gq() {
        return this.kf;
    }

    public boolean jK() {
        return this.YM;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int[] ax(String[] strArr) {
        int length = strArr.length;
        int[] iArr = new int[length];
        int i = 0;
        for (String str : strArr) {
            try {
                int i2 = Integer.parseInt(str);
                iArr[i] = i2;
                if (i2 > 0) {
                    i++;
                }
            } catch (NumberFormatException unused) {
            }
        }
        if (i == length) {
            return iArr;
        }
        int[] iArr2 = new int[i];
        System.arraycopy(iArr, 0, iArr2, 0, i);
        return iArr2;
    }

    public void pFY() {
        pn.pFY().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.cHk.gb.1
            @Override // java.lang.Runnable
            public void run() {
                gb.this.pn = com.bytedance.sdk.openadsdk.eo.gb.gb("feature_switch", false);
                if (gb.this.pn) {
                    try {
                        gb.this.ZMn = com.bytedance.sdk.openadsdk.eo.gb.gb("exclude_banner_native", false);
                        gb.this.kf = com.bytedance.sdk.openadsdk.eo.gb.gb("feature_timer_interval", 10000);
                        gb.this.YM = com.bytedance.sdk.openadsdk.eo.gb.gb("enable_feature_cids", true);
                        String[] strArrSplit = com.bytedance.sdk.openadsdk.eo.gb.gb("pag_ad_show_cnt", "1,3,5&session").split("&");
                        String[] strArrSplit2 = com.bytedance.sdk.openadsdk.eo.gb.gb("pag_ad_click_cnt", "1,3,5&session").split("&");
                        String[] strArrSplit3 = com.bytedance.sdk.openadsdk.eo.gb.gb("pag_video_play_cnt", "1,3,5&session").split("&");
                        String[] strArrSplit4 = com.bytedance.sdk.openadsdk.eo.gb.gb("pag_dislike_cnt", "1,3,5session").split(",");
                        gb gbVar = gb.this;
                        gbVar.pFY = gbVar.gb(strArrSplit);
                        gb gbVar2 = gb.this;
                        gbVar2.ax = gbVar2.gb(strArrSplit2);
                        gb gbVar3 = gb.this;
                        gbVar3.gq = gbVar3.gb(strArrSplit3);
                        gb gbVar4 = gb.this;
                        gbVar4.jK = gbVar4.pFY(strArrSplit);
                        gb gbVar5 = gb.this;
                        gbVar5.cHk = gbVar5.pFY(strArrSplit2);
                        gb gbVar6 = gb.this;
                        gbVar6.Czi = gbVar6.pFY(strArrSplit3);
                        gb gbVar7 = gb.this;
                        gbVar7.Rct = gbVar7.ax(strArrSplit4);
                        String[] strArrSplit5 = com.bytedance.sdk.openadsdk.eo.gb.gb("pag_landingPage_stay_time", "1,3,5&session").split("&");
                        String[] strArrSplit6 = com.bytedance.sdk.openadsdk.eo.gb.gb("pag_video_stay_time", "1,3,5&session").split("&");
                        gb gbVar8 = gb.this;
                        gbVar8.LQ = gbVar8.gb(strArrSplit5);
                        gb gbVar9 = gb.this;
                        gbVar9.Is = gbVar9.gb(strArrSplit6);
                        gb gbVar10 = gb.this;
                        gbVar10.Ofk = gbVar10.pFY(strArrSplit5);
                        gb gbVar11 = gb.this;
                        gbVar11.id = gbVar11.pFY(strArrSplit6);
                        gb.this.Db = com.bytedance.sdk.openadsdk.eo.gb.gb("pag_video_30p_session", true);
                    } catch (Throwable unused) {
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int[] pFY(String[] strArr) {
        if (strArr.length > 0) {
            return ax(strArr[0].split(","));
        }
        return new int[0];
    }

    public static gb gb() {
        if (gb == null) {
            synchronized (ax.class) {
                try {
                    if (gb == null) {
                        gb = new gb();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return gb;
    }

    public boolean ax() {
        return this.pn;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean gb(String[] strArr) {
        if (strArr.length == 2) {
            return "session".equals(strArr[1]);
        }
        if (strArr.length == 1) {
            return "session".equals(strArr[0]);
        }
        return false;
    }
}
