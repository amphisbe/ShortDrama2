package com.bytedance.sdk.openadsdk.core.Ofk.pFY;

import com.bytedance.sdk.component.Czi.pFY.gq;
import com.bytedance.sdk.openadsdk.mediation.jK.pFY.ax;
import com.bytedance.sdk.openadsdk.mediation.jK.pFY.jK;
import java.io.IOException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class pFY implements jK {
    private gq gb;

    @Override // com.bytedance.sdk.openadsdk.mediation.jK.pFY.pFY
    public void gb(String str) {
        gq gqVar = this.gb;
        if (gqVar == null) {
            return;
        }
        gqVar.pFY(str);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.jK.pFY.pFY
    public void pFY(String str) {
        gq gqVar = this.gb;
        if (gqVar == null) {
            return;
        }
        gqVar.gq(str);
    }

    public pFY(gq gqVar) {
        this.gb = gqVar;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.jK.pFY.pFY
    public void gb(String str, byte[] bArr) {
        gq gqVar = this.gb;
        if (gqVar == null) {
            return;
        }
        gqVar.gb(str, bArr);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.jK.pFY.pFY
    public void gb(String str, String str2) {
        gq gqVar = this.gb;
        if (gqVar == null) {
            return;
        }
        gqVar.pFY(str, str2);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.jK.pFY.pFY
    public ax gb() {
        com.bytedance.sdk.component.Czi.pFY pfyGb;
        gq gqVar = this.gb;
        if (gqVar == null || (pfyGb = gqVar.gb()) == null) {
            return null;
        }
        return new gb(pfyGb);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.jK.pFY.pFY
    public void gb(final com.bytedance.sdk.openadsdk.mediation.jK.pFY.gb gbVar) {
        gq gqVar = this.gb;
        if (gqVar == null || gbVar == null) {
            return;
        }
        gqVar.gb(new com.bytedance.sdk.component.Czi.gb.gb() { // from class: com.bytedance.sdk.openadsdk.core.Ofk.pFY.pFY.1
            @Override // com.bytedance.sdk.component.Czi.gb.gb
            public void gb(com.bytedance.sdk.component.Czi.pFY.ax axVar, com.bytedance.sdk.component.Czi.pFY pfy) {
                gbVar.gb(pFY.this, new gb(pfy));
            }

            @Override // com.bytedance.sdk.component.Czi.gb.gb
            public void gb(com.bytedance.sdk.component.Czi.pFY.ax axVar, IOException iOException) {
                gbVar.gb(pFY.this, iOException);
            }
        });
    }
}
