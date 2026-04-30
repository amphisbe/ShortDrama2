package com.bytedance.adsdk.ugeno.id.cHk;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Build;
import android.text.TextUtils;
import androidx.core.view.ViewCompat;
import com.bytedance.adsdk.ugeno.Czi.Ofk;
import com.bytedance.adsdk.ugeno.pFY.ax;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class pFY extends ax<gb> {
    private boolean AHb;
    private TextUtils.TruncateAt BbD;
    private int Bt;

    @Deprecated
    private float EHN;
    private float HSF;
    private float Id;
    protected int Irz;

    @Deprecated
    private TextUtils.TruncateAt Kq;
    private float Qyb;

    @Deprecated
    private float SMs;
    private int bzC;
    private int eE;
    protected String gb;
    private int hZZ;
    private float lbW;
    private int rQe;
    private float sS;
    private float xw;
    private int xz;
    private float zC;

    private int kf(String str) {
        str.getClass();
        switch (str) {
            case "center":
                return 17;
            case "center_vertical":
                return 16;
            case "left":
                return 3;
            case "right":
                return 5;
            case "center_horizontal":
                return 1;
            default:
                return 3;
        }
    }

    private TextUtils.TruncateAt Db(String str) {
        if (TextUtils.equals(str, "none")) {
            return null;
        }
        return TextUtils.TruncateAt.END;
    }

    private void gq() {
        ((gb) this.jK).setLineSpacing(0.0f, this.Id);
    }

    private void id() {
        float f = this.Id;
        if (f <= 3.0f) {
            ((gb) this.jK).setLineSpacing(0.0f, f);
            return;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            int iRound = Math.round(Ofk.gb(this.pFY, (f - (this.xw * 1.2f)) / 2.0f));
            int paddingTop = ((gb) this.jK).getPaddingTop() + iRound;
            int paddingBottom = ((gb) this.jK).getPaddingBottom() + iRound;
            T t = this.jK;
            ((gb) t).setPadding(((gb) t).getPaddingLeft(), paddingTop, ((gb) this.jK).getPaddingRight(), paddingBottom);
            ((gb) this.jK).setLineHeight(Math.round(Ofk.gb(this.pFY, this.Id)));
        }
    }

    public void Is(String str) {
        this.gb = str;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (TextUtils.equals(AbstractJsonLexerKt.NULL, str)) {
            this.gb = "";
        }
        ((gb) this.jK).setText(this.gb);
    }

    @Override // com.bytedance.adsdk.ugeno.pFY.ax
    /* JADX INFO: renamed from: ax, reason: merged with bridge method [inline-methods] */
    public gb gb() {
        gb gbVar = new gb(this.pFY);
        gbVar.gb(this);
        return gbVar;
    }

    public void gb(int i) {
        this.rQe = i;
        if (i == Integer.MAX_VALUE) {
            return;
        }
        ((gb) this.jK).setPaintFlags(i);
    }

    public pFY(Context context) {
        super(context);
        this.Irz = ViewCompat.MEASURED_STATE_MASK;
        this.xw = 12.0f;
        this.xz = Integer.MAX_VALUE;
        this.Bt = 8388611;
        this.BbD = TextUtils.TruncateAt.END;
        this.Id = -1.0f;
        this.HSF = 400.0f;
    }

    private TextUtils.TruncateAt Rct(String str) {
        str.getClass();
        switch (str) {
            case "center":
                this.Kq = TextUtils.TruncateAt.MIDDLE;
                break;
            case "end":
                this.Kq = TextUtils.TruncateAt.END;
                break;
            case "start":
                this.Kq = TextUtils.TruncateAt.START;
                break;
            default:
                this.Kq = null;
                break;
        }
        return this.Kq;
    }

    private int YM(String str) {
        str.getClass();
        switch (str) {
            case "underline":
                return 8;
            case "strikethrough":
                return 16;
            case "none":
            default:
                return Integer.MAX_VALUE;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int pn(java.lang.String r6) {
        /*
            r5 = this;
            int r0 = r6.hashCode()
            r1 = -1178781136(0xffffffffb9bd3a30, float:-3.6092242E-4)
            r2 = 2
            r3 = 0
            r4 = 1
            if (r0 == r1) goto L2b
            r1 = -1039745817(0xffffffffc206bce7, float:-33.684475)
            if (r0 == r1) goto L21
            r1 = 3029637(0x2e3a85, float:4.245426E-39)
            if (r0 == r1) goto L17
            goto L35
        L17:
            java.lang.String r0 = "bold"
            boolean r6 = r6.equals(r0)
            if (r6 == 0) goto L35
            r6 = r3
            goto L36
        L21:
            java.lang.String r0 = "normal"
            boolean r6 = r6.equals(r0)
            if (r6 == 0) goto L35
            r6 = r2
            goto L36
        L2b:
            java.lang.String r0 = "italic"
            boolean r6 = r6.equals(r0)
            if (r6 == 0) goto L35
            r6 = r4
            goto L36
        L35:
            r6 = -1
        L36:
            if (r6 == 0) goto L3c
            if (r6 == r4) goto L3b
            return r3
        L3b:
            return r2
        L3c:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ugeno.id.cHk.pFY.pn(java.lang.String):int");
    }

    @Override // com.bytedance.adsdk.ugeno.pFY.ax
    public void pFY() {
        super.pFY();
        if (TextUtils.equals(AbstractJsonLexerKt.NULL, this.gb)) {
            this.gb = "";
        }
        Is(this.gb);
        boolean z = true;
        ((gb) this.jK).setTextSize(1, this.xw);
        ((gb) this.jK).setTextColor(this.Irz);
        ((gb) this.jK).setLines(this.hZZ);
        ((gb) this.jK).setMaxLines(this.xz);
        ((gb) this.jK).setGravity(this.Bt);
        ((gb) this.jK).setIncludeFontPadding(false);
        gb(this.rQe);
        if (oD()) {
            gb(this.BbD);
        } else {
            gb(this.Kq);
        }
        if (this.Id > 0.0f) {
            if (oD()) {
                id();
            } else {
                gq();
            }
        }
        int i = Build.VERSION.SDK_INT;
        ((gb) this.jK).setBreakStrategy(0);
        if (oD()) {
            if (this.AHb) {
                if (this.Qyb <= 0.0f) {
                    this.Qyb = 1.0E-5f;
                }
                ((gb) this.jK).setShadowLayer(this.Qyb, this.zC, this.lbW, this.bzC);
            }
        } else {
            ((gb) this.jK).setShadowLayer(this.Qyb, this.SMs, this.EHN, this.bzC);
        }
        int i2 = this.eE;
        if (i2 == 1) {
            ((gb) this.jK).setTypeface(Typeface.DEFAULT, i2);
        } else if (i >= 28) {
            Typeface typeface = Typeface.DEFAULT;
            int i3 = (int) this.HSF;
            if (i2 != 2) {
                z = false;
            }
            ((gb) this.jK).setTypeface(Typeface.create(typeface, i3, z));
        } else if (this.HSF >= 500.0f) {
            ((gb) this.jK).setTypeface(Typeface.DEFAULT, 1);
        }
        if (Ofk.gb(this.pFY, this.xw) > 0.0f) {
            ((gb) this.jK).setLetterSpacing(this.sS / Ofk.gb(this.pFY, this.xw));
        }
    }

    public void gb(TextUtils.TruncateAt truncateAt) {
        if (truncateAt == null) {
            return;
        }
        ((gb) this.jK).setEllipsize(truncateAt);
    }

    @Override // com.bytedance.adsdk.ugeno.pFY.ax
    public void gb(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        super.gb(str, str2);
        str.getClass();
        switch (str) {
            case "shadowRadius":
            case "shadowBlur":
                this.Qyb = com.bytedance.adsdk.ugeno.Czi.ax.gb(str2, 0.0f);
                break;
            case "shadowColor":
                this.bzC = com.bytedance.adsdk.ugeno.Czi.gb.gb(str2);
                this.AHb = true;
                break;
            case "shadowOffsetX":
                this.zC = Ofk.gb(this.pFY, com.bytedance.adsdk.ugeno.Czi.ax.gb(str2, 0.0f));
                break;
            case "shadowOffsetY":
                this.lbW = Ofk.gb(this.pFY, com.bytedance.adsdk.ugeno.Czi.ax.gb(str2, 0.0f));
                break;
            case "textAlign":
                this.Bt = kf(str2);
                break;
            case "textColor":
                this.Irz = com.bytedance.adsdk.ugeno.Czi.gb.gb(str2);
                break;
            case "textStyle":
                this.eE = pn(str2);
                break;
            case "textSize":
                this.xw = com.bytedance.adsdk.ugeno.Czi.ax.gb(str2, 0.0f);
                break;
            case "textDecoration":
                this.rQe = YM(str2);
                break;
            case "shadowDx":
                this.SMs = com.bytedance.adsdk.ugeno.Czi.ax.gb(str2, 0.0f);
                break;
            case "shadowDy":
                this.EHN = com.bytedance.adsdk.ugeno.Czi.ax.gb(str2, 0.0f);
                break;
            case "fontWeight":
                float fGb = com.bytedance.adsdk.ugeno.Czi.ax.gb(str2, -1.0f);
                this.HSF = fGb;
                if (fGb < 1.0f || fGb > 1000.0f) {
                    this.HSF = 400.0f;
                    break;
                }
                break;
            case "lineHeight":
                this.Id = com.bytedance.adsdk.ugeno.Czi.ax.gb(str2, 1.0f);
                break;
            case "text":
                this.gb = str2;
                break;
            case "lines":
                this.hZZ = com.bytedance.adsdk.ugeno.Czi.ax.gb(str2, 0);
                break;
            case "ellipsis":
                this.BbD = Db(str2);
                break;
            case "maxLines":
                int iGb = com.bytedance.adsdk.ugeno.Czi.ax.gb(str2, Integer.MAX_VALUE);
                this.xz = iGb > 0 ? iGb : Integer.MAX_VALUE;
                break;
            case "ellipsize":
                this.Kq = Rct(str2);
                break;
            case "letterSpacing":
                this.sS = Ofk.gb(this.pFY, com.bytedance.adsdk.ugeno.Czi.ax.gb(str2, 0.0f));
                break;
        }
    }
}
