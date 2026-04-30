package com.bytedance.sdk.openadsdk.YM;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class pFY {
    public static int ax = 1;
    public static int gb = -1;
    public static int gq = 2;
    public static int jK = 3;
    public static int pFY;
    private int cHk = gb;
    private long Czi = 0;
    private long Ofk = 0;
    private final List<ax> id = new ArrayList();
    private long LQ = 0;

    public void gb(long j) {
        this.cHk = pFY;
        this.Czi = j;
    }

    public void ax(long j) {
        int i;
        int i2 = this.cHk;
        if (i2 == gb || i2 == (i = gq) || i2 == jK) {
            return;
        }
        this.cHk = i;
        this.LQ = j;
    }

    public void gq(long j) {
        int i = this.cHk;
        if (i == gb || i != gq) {
            return;
        }
        this.cHk = ax;
        this.id.add(new ax(this.LQ, j));
        this.LQ = 0L;
    }

    public void pFY(long j) {
        int i;
        int i2 = this.cHk;
        if (i2 == gb || i2 == (i = jK)) {
            return;
        }
        this.cHk = i;
        this.Ofk = j;
    }

    public long gb(long j, long j2) {
        long j3;
        long j4;
        long jPFY;
        long j5 = this.Ofk;
        if (j5 != 0 && j > j5) {
            return 0L;
        }
        int i = 0;
        for (ax axVar : this.id) {
            if (axVar.pFY() > j) {
                if (j < axVar.gb()) {
                    j4 = i;
                    jPFY = axVar.pFY() - axVar.gb();
                } else {
                    j4 = i;
                    jPFY = axVar.pFY() - j;
                }
                i = (int) (j4 + jPFY);
            }
        }
        long j6 = this.Czi;
        if (j6 < j) {
            long j7 = this.LQ;
            if (j7 == 0) {
                j7 = this.Ofk;
                if (j7 == 0) {
                    j3 = j2 - j;
                }
            } else if (j7 <= j) {
                return 0L;
            }
            return (j7 - j) - ((long) i);
        }
        long j8 = this.LQ;
        if (j8 == 0) {
            j8 = this.Ofk;
            if (j8 == 0) {
                j3 = j2 - j6;
            }
        } else if (j8 <= j6) {
            return 0L;
        }
        return (j8 - j6) - ((long) i);
        return j3 - ((long) i);
    }

    public int gb() {
        return this.cHk;
    }
}
