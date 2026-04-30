package com.bytedance.adsdk.ugeno.id.pFY;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import com.bytedance.adsdk.ugeno.pFY.gb;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class pFY extends com.bytedance.adsdk.ugeno.pFY.gb<com.bytedance.adsdk.ugeno.id.pFY.gb> {
    private com.bytedance.adsdk.ugeno.id.pFY.gb Irz;

    public static class gb extends gb.C0203gb {
        protected int lK;

        private int pFY(String str) {
            str.getClass();
            switch (str) {
                case "bottom":
                    return 80;
                case "center":
                    return 17;
                case "center_vertical":
                    return 16;
                case "top":
                    return 48;
                case "left":
                    return 3;
                case "right":
                    return 5;
                case "center_horizontal":
                    return 1;
                default:
                    return -1;
            }
        }

        @Override // com.bytedance.adsdk.ugeno.pFY.gb.C0203gb
        public void gb(Context context, String str, String str2) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            super.gb(context, str, str2);
            if (TextUtils.equals(str, "layoutGravity")) {
                this.lK = gb(str2);
            }
        }

        @Override // com.bytedance.adsdk.ugeno.pFY.gb.C0203gb
        /* JADX INFO: renamed from: pFY, reason: merged with bridge method [inline-methods] */
        public FrameLayout.LayoutParams gb() {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) this.gb, (int) this.pFY);
            layoutParams.leftMargin = (int) this.cHk;
            layoutParams.rightMargin = (int) this.Czi;
            layoutParams.topMargin = (int) this.Ofk;
            layoutParams.bottomMargin = (int) this.id;
            layoutParams.gravity = this.lK;
            return layoutParams;
        }

        public gb(com.bytedance.adsdk.ugeno.pFY.gb gbVar) {
            super(gbVar);
            this.lK = -1;
        }

        private int gb(String str) {
            String[] strArrSplit;
            if (TextUtils.isEmpty(str) || (strArrSplit = str.split("\\|")) == null || strArrSplit.length <= 0) {
                return -1;
            }
            int iPFY = 0;
            for (String str2 : strArrSplit) {
                iPFY |= pFY(str2);
            }
            return iPFY;
        }
    }

    @Override // com.bytedance.adsdk.ugeno.pFY.gb
    public gb.C0203gb LQ() {
        return new gb(this);
    }

    @Override // com.bytedance.adsdk.ugeno.pFY.ax
    /* JADX INFO: renamed from: ax, reason: merged with bridge method [inline-methods] */
    public com.bytedance.adsdk.ugeno.id.pFY.gb gb() {
        com.bytedance.adsdk.ugeno.id.pFY.gb gbVar = new com.bytedance.adsdk.ugeno.id.pFY.gb(this.pFY);
        this.Irz = gbVar;
        gbVar.gb(this);
        return this.Irz;
    }

    @Override // com.bytedance.adsdk.ugeno.pFY.gb, com.bytedance.adsdk.ugeno.pFY.ax
    public void pFY() {
        this.Irz.setEventMap(this.bWe);
        super.pFY();
    }

    public pFY(Context context) {
        super(context);
    }
}
