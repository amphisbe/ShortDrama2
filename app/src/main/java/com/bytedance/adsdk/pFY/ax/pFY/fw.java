package com.bytedance.adsdk.pFY.ax.pFY;

import android.graphics.Paint;
import com.bytedance.adsdk.pFY.gb.gb.CJb;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class fw implements ax {
    private final gb Czi;
    private final boolean LQ;
    private final pFY Ofk;
    private final List<com.bytedance.adsdk.pFY.ax.gb.pFY> ax;
    private final com.bytedance.adsdk.pFY.ax.gb.pFY cHk;
    private final String gb;
    private final com.bytedance.adsdk.pFY.ax.gb.gb gq;
    private final float id;
    private final com.bytedance.adsdk.pFY.ax.gb.gq jK;
    private final com.bytedance.adsdk.pFY.ax.gb.pFY pFY;

    public enum gb {
        BUTT,
        ROUND,
        UNKNOWN;

        public Paint.Cap gb() {
            int i = AnonymousClass1.gb[ordinal()];
            return i != 1 ? i != 2 ? Paint.Cap.SQUARE : Paint.Cap.ROUND : Paint.Cap.BUTT;
        }
    }

    public enum pFY {
        MITER,
        ROUND,
        BEVEL;

        public Paint.Join gb() {
            int i = AnonymousClass1.pFY[ordinal()];
            if (i == 1) {
                return Paint.Join.BEVEL;
            }
            if (i == 2) {
                return Paint.Join.MITER;
            }
            if (i != 3) {
                return null;
            }
            return Paint.Join.ROUND;
        }
    }

    @Override // com.bytedance.adsdk.pFY.ax.pFY.ax
    public com.bytedance.adsdk.pFY.gb.gb.ax gb(com.bytedance.adsdk.pFY.id idVar, com.bytedance.adsdk.pFY.Czi czi, com.bytedance.adsdk.pFY.ax.ax.gb gbVar) {
        return new CJb(idVar, gbVar, this);
    }

    /* JADX INFO: renamed from: com.bytedance.adsdk.pFY.ax.pFY.fw$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] gb;
        static final /* synthetic */ int[] pFY;

        static {
            int[] iArr = new int[pFY.values().length];
            pFY = iArr;
            try {
                iArr[pFY.BEVEL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                pFY[pFY.MITER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                pFY[pFY.ROUND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[gb.values().length];
            gb = iArr2;
            try {
                iArr2[gb.BUTT.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                gb[gb.ROUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                gb[gb.UNKNOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public gb Czi() {
        return this.Czi;
    }

    public boolean LQ() {
        return this.LQ;
    }

    public pFY Ofk() {
        return this.Ofk;
    }

    public com.bytedance.adsdk.pFY.ax.gb.gq ax() {
        return this.jK;
    }

    public com.bytedance.adsdk.pFY.ax.gb.pFY cHk() {
        return this.pFY;
    }

    public String gb() {
        return this.gb;
    }

    public com.bytedance.adsdk.pFY.ax.gb.pFY gq() {
        return this.cHk;
    }

    public float id() {
        return this.id;
    }

    public List<com.bytedance.adsdk.pFY.ax.gb.pFY> jK() {
        return this.ax;
    }

    public com.bytedance.adsdk.pFY.ax.gb.gb pFY() {
        return this.gq;
    }

    public fw(String str, com.bytedance.adsdk.pFY.ax.gb.pFY pfy, List<com.bytedance.adsdk.pFY.ax.gb.pFY> list, com.bytedance.adsdk.pFY.ax.gb.gb gbVar, com.bytedance.adsdk.pFY.ax.gb.gq gqVar, com.bytedance.adsdk.pFY.ax.gb.pFY pfy2, gb gbVar2, pFY pfy3, float f, boolean z) {
        this.gb = str;
        this.pFY = pfy;
        this.ax = list;
        this.gq = gbVar;
        this.jK = gqVar;
        this.cHk = pfy2;
        this.Czi = gbVar2;
        this.Ofk = pfy3;
        this.id = f;
        this.LQ = z;
    }
}
