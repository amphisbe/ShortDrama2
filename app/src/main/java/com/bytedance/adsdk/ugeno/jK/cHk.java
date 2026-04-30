package com.bytedance.adsdk.ugeno.jK;

import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import com.bytedance.adsdk.ugeno.jK.jK;
import com.bytedance.adsdk.ugeno.pFY.gb;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class cHk extends com.bytedance.adsdk.ugeno.pFY.gb<jK> {
    private int Irz;
    private int eE;
    private int hZZ;
    private int xw;
    private int xz;

    public static class gb extends gb.C0203gb {
        public int MW;
        public int OR;
        public float ixo;
        public int lK;
        public int nU;
        public int oD;
        public float pst;
        public float rpe;
        public int vA;

        private int jK(String str) {
            str.getClass();
            switch (str) {
                case "stretch":
                    return 4;
                case "baseline":
                    return 3;
                case "center":
                    return 2;
                case "flex_start":
                    return 0;
                case "flex_end":
                    return 1;
                default:
                    return -1;
            }
        }

        private float pFY(String str) {
            try {
                return Float.parseFloat(str);
            } catch (Exception unused) {
                return 0.0f;
            }
        }

        @Override // com.bytedance.adsdk.ugeno.pFY.gb.C0203gb
        public void gb(Context context, String str, String str2) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            super.gb(context, str, str2);
            str.getClass();
            switch (str) {
                case "flexBasisPercent":
                    this.pst = gq(str2);
                    break;
                case "order":
                    this.lK = gb(str2);
                    break;
                case "flexShrink":
                    this.ixo = ax(str2);
                    break;
                case "flexGrow":
                    this.rpe = pFY(str2);
                    break;
                case "alignSelf":
                    this.OR = jK(str2);
                    break;
            }
        }

        @Override // com.bytedance.adsdk.ugeno.pFY.gb.C0203gb
        /* JADX INFO: renamed from: pFY, reason: merged with bridge method [inline-methods] */
        public jK.gb gb() {
            jK.gb gbVar = new jK.gb((int) this.gb, (int) this.pFY);
            ((ViewGroup.MarginLayoutParams) gbVar).leftMargin = (int) this.cHk;
            ((ViewGroup.MarginLayoutParams) gbVar).rightMargin = (int) this.Czi;
            ((ViewGroup.MarginLayoutParams) gbVar).topMargin = (int) this.Ofk;
            ((ViewGroup.MarginLayoutParams) gbVar).bottomMargin = (int) this.id;
            gbVar.ax(this.lK);
            gbVar.gq(this.OR);
            gbVar.gb(this.rpe);
            gbVar.pFY(this.ixo);
            gbVar.ax(this.pst);
            return gbVar;
        }

        @Override // com.bytedance.adsdk.ugeno.pFY.gb.C0203gb
        public String toString() {
            return "LayoutParams{mWidth=" + this.gb + ", mHeight=" + this.pFY + ", mMargin=" + this.jK + ", mMarginLeft=" + this.cHk + ", mMarginRight=" + this.Czi + ", mMarginTop=" + this.Ofk + ", mMarginBottom=" + this.id + ", mParams=" + this.Wm + ", mOrder=" + this.lK + ", mFlexGrow=" + this.rpe + ", mFlexShrink=" + this.ixo + ", mAlignSelf=" + this.OR + ", mFlexBasisPercent=" + this.pst + ", mMinWidth=" + this.oD + ", mMinHeight=" + this.MW + ", mMaxWidth=" + this.nU + ", mMaxHeight=" + this.vA + "} " + super.toString();
        }

        public gb(com.bytedance.adsdk.ugeno.pFY.gb gbVar) {
            super(gbVar);
            this.lK = 1;
            this.rpe = 0.0f;
            this.ixo = 0.0f;
            this.OR = -1;
            this.pst = -1.0f;
            this.oD = -1;
            this.MW = -1;
            this.nU = ViewCompat.MEASURED_SIZE_MASK;
            this.vA = ViewCompat.MEASURED_SIZE_MASK;
        }

        private float ax(String str) {
            try {
                return Float.parseFloat(str);
            } catch (Exception unused) {
                return 0.0f;
            }
        }

        private float gq(String str) {
            try {
                return Float.parseFloat(str);
            } catch (Exception unused) {
                return -1.0f;
            }
        }

        private int gb(String str) {
            try {
                return Integer.parseInt(str);
            } catch (NumberFormatException unused) {
                return 1;
            }
        }
    }

    private int Db(String str) {
        str.getClass();
        switch (str) {
            case "center":
                return 2;
            case "space_around":
                return 4;
            case "space_between":
                return 3;
            case "flex_end":
                return 1;
            default:
                return 0;
        }
    }

    public int Is(String str) {
        str.getClass();
        switch (str) {
            case "column_reverse":
                return 3;
            case "column":
                return 2;
            case "row_reverse":
                return 1;
            default:
                return 0;
        }
    }

    @Override // com.bytedance.adsdk.ugeno.pFY.gb
    public gb.C0203gb LQ() {
        return new gb(this);
    }

    @Override // com.bytedance.adsdk.ugeno.pFY.ax
    /* JADX INFO: renamed from: ax, reason: merged with bridge method [inline-methods] */
    public jK gb() {
        jK jKVar = new jK(this.pFY);
        jKVar.gb(this);
        return jKVar;
    }

    @Override // com.bytedance.adsdk.ugeno.pFY.ax
    public void gb(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        super.gb(str, str2);
        str.getClass();
        switch (str) {
            case "alignItems":
                this.xz = pn(str2);
                break;
            case "flexDirection":
                this.Irz = Is(str2);
                break;
            case "alignContent":
                this.hZZ = kf(str2);
                break;
            case "flexWrap":
                this.xw = Rct(str2);
                break;
            case "justifyContent":
                this.eE = Db(str2);
                break;
        }
    }

    public cHk(Context context) {
        super(context);
    }

    private int Rct(String str) {
        str.getClass();
        if (!str.equals("wrap")) {
            return 0;
        }
        return 1;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:23:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int kf(java.lang.String r8) {
        /*
            r7 = this;
            int r0 = r8.hashCode()
            r1 = 5
            r2 = 0
            r3 = 2
            r4 = 3
            r5 = 4
            r6 = 1
            switch(r0) {
                case -1881872635: goto L40;
                case -1364013995: goto L36;
                case -932331738: goto L2c;
                case 1384876188: goto L22;
                case 1682480591: goto L18;
                case 1744442261: goto Le;
                default: goto Ld;
            }
        Ld:
            goto L4a
        Le:
            java.lang.String r0 = "flex_end"
            boolean r8 = r8.equals(r0)
            if (r8 == 0) goto L4a
            r8 = r6
            goto L4b
        L18:
            java.lang.String r0 = "space_between"
            boolean r8 = r8.equals(r0)
            if (r8 == 0) goto L4a
            r8 = r5
            goto L4b
        L22:
            java.lang.String r0 = "flex_start"
            boolean r8 = r8.equals(r0)
            if (r8 == 0) goto L4a
            r8 = r2
            goto L4b
        L2c:
            java.lang.String r0 = "space_around"
            boolean r8 = r8.equals(r0)
            if (r8 == 0) goto L4a
            r8 = r4
            goto L4b
        L36:
            java.lang.String r0 = "center"
            boolean r8 = r8.equals(r0)
            if (r8 == 0) goto L4a
            r8 = r3
            goto L4b
        L40:
            java.lang.String r0 = "stretch"
            boolean r8 = r8.equals(r0)
            if (r8 == 0) goto L4a
            r8 = r1
            goto L4b
        L4a:
            r8 = -1
        L4b:
            if (r8 == 0) goto L5a
            if (r8 == r6) goto L59
            if (r8 == r3) goto L58
            if (r8 == r4) goto L57
            if (r8 == r5) goto L56
            return r1
        L56:
            return r4
        L57:
            return r5
        L58:
            return r3
        L59:
            return r6
        L5a:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ugeno.jK.cHk.kf(java.lang.String):int");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int pn(java.lang.String r7) {
        /*
            r6 = this;
            int r0 = r7.hashCode()
            r1 = 4
            r2 = 0
            r3 = 3
            r4 = 2
            r5 = 1
            switch(r0) {
                case -1881872635: goto L35;
                case -1720785339: goto L2b;
                case -1364013995: goto L21;
                case 1384876188: goto L17;
                case 1744442261: goto Ld;
                default: goto Lc;
            }
        Lc:
            goto L3f
        Ld:
            java.lang.String r0 = "flex_end"
            boolean r7 = r7.equals(r0)
            if (r7 == 0) goto L3f
            r7 = r5
            goto L40
        L17:
            java.lang.String r0 = "flex_start"
            boolean r7 = r7.equals(r0)
            if (r7 == 0) goto L3f
            r7 = r2
            goto L40
        L21:
            java.lang.String r0 = "center"
            boolean r7 = r7.equals(r0)
            if (r7 == 0) goto L3f
            r7 = r4
            goto L40
        L2b:
            java.lang.String r0 = "baseline"
            boolean r7 = r7.equals(r0)
            if (r7 == 0) goto L3f
            r7 = r3
            goto L40
        L35:
            java.lang.String r0 = "stretch"
            boolean r7 = r7.equals(r0)
            if (r7 == 0) goto L3f
            r7 = r1
            goto L40
        L3f:
            r7 = -1
        L40:
            if (r7 == 0) goto L4c
            if (r7 == r5) goto L4b
            if (r7 == r4) goto L4a
            if (r7 == r3) goto L49
            return r1
        L49:
            return r3
        L4a:
            return r4
        L4b:
            return r5
        L4c:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ugeno.jK.cHk.pn(java.lang.String):int");
    }

    @Override // com.bytedance.adsdk.ugeno.pFY.gb, com.bytedance.adsdk.ugeno.pFY.ax
    public void pFY() {
        super.pFY();
        ((jK) this.jK).setFlexDirection(this.Irz);
        ((jK) this.jK).setFlexWrap(this.xw);
        ((jK) this.jK).setJustifyContent(this.eE);
        ((jK) this.jK).setAlignItems(this.xz);
        ((jK) this.jK).setAlignContent(this.hZZ);
    }
}
