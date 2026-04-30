package com.bytedance.sdk.openadsdk.CJb.gb;

import android.content.Context;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.Rct.cHk;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.utils.Lb;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class pFY extends gb {
    private cHk ax;
    private String cHk;
    private final FrameLayout gq;
    private FrameLayout jK;
    private volatile boolean pFY;

    public void Czi() {
        super.gb(true, new cHk() { // from class: com.bytedance.sdk.openadsdk.CJb.gb.pFY.1
            @Override // com.bytedance.sdk.openadsdk.Rct.cHk
            public void gb() {
                if (pFY.this.ax != null) {
                    pFY.this.ax.gb();
                } else {
                    pFY.this.pFY = true;
                }
            }
        });
    }

    public String Ofk() {
        return this.cHk;
    }

    public pFY(Context context, bwT bwt, int i, boolean z, FrameLayout frameLayout, String str) {
        super(context, bwt, i, z, frameLayout);
        this.gq = frameLayout;
        this.cHk = str;
        pFY(false);
        int iAx = Lb.ax(context);
        int iJK = Lb.jK(context);
        if (i == 1) {
            if (iAx <= iJK) {
                this.gb.layout(0, 0, iAx, iJK);
                return;
            }
        } else if (i == 2) {
            if (iAx > iJK) {
                this.gb.layout(0, 0, iAx, iJK);
                return;
            }
        } else {
            return;
        }
        this.gb.layout(0, 0, iJK, iAx);
    }

    public void gb(FrameLayout frameLayout, cHk chk) {
        this.jK = frameLayout;
        frameLayout.addView(this.gq);
        this.ax = chk;
        if (this.pFY) {
            this.ax.gb();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.CJb.gb.gb
    public void gb() {
        this.jK.setVisibility(0);
        super.gb();
    }
}
