package com.bytedance.sdk.openadsdk.component.reward.gb;

import android.webkit.DownloadListener;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.core.model.ixo;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class Ofk {
    public static int ax = 2;
    public static int gb = 0;
    public static int pFY = 1;

    @Nullable
    private id cHk;
    private final boolean gq;

    @Nullable
    private LQ jK;

    public boolean Czi() {
        id idVar = this.cHk;
        if (idVar != null) {
            return idVar.kf();
        }
        return false;
    }

    public void Ofk() {
        id idVar = this.cHk;
        if (idVar != null) {
            idVar.pFY();
        }
    }

    public boolean ax() {
        id idVar = this.cHk;
        if (idVar != null) {
            return idVar.YM();
        }
        return true;
    }

    public void cHk() {
        id idVar = this.cHk;
        if (idVar != null) {
            idVar.Czi();
        }
    }

    public boolean gb() {
        id idVar = this.cHk;
        return idVar != null && idVar.ZMn();
    }

    public com.bytedance.sdk.openadsdk.CJb.Ofk gq() {
        id idVar = this.cHk;
        if (idVar != null) {
            return idVar.fw();
        }
        return null;
    }

    public void jK() {
        id idVar = this.cHk;
        if (idVar != null) {
            idVar.cHk();
        }
    }

    public float pFY() {
        if (this.cHk != null) {
            return r0.LQ();
        }
        return 0.0f;
    }

    public void Db() {
        if (this.gq) {
            LQ lq = this.jK;
            if (lq != null) {
                lq.gq();
                return;
            }
            return;
        }
        id idVar = this.cHk;
        if (idVar != null) {
            idVar.Is();
        }
    }

    public com.bytedance.sdk.openadsdk.Rct.jK Is() {
        id idVar = this.cHk;
        if (idVar != null) {
            return idVar.pn();
        }
        return null;
    }

    public void LQ() {
        id idVar = this.cHk;
        if (idVar != null) {
            idVar.jK();
        }
    }

    public void Rct() {
        id idVar = this.cHk;
        if (idVar != null) {
            idVar.gq();
        }
    }

    public void YM() {
        if (this.gq) {
            LQ lq = this.jK;
            if (lq != null) {
                lq.jK();
                return;
            }
            return;
        }
        id idVar = this.cHk;
        if (idVar != null) {
            idVar.Rct();
        }
    }

    public void ZMn() {
        LQ lq = this.jK;
        if (lq != null) {
            lq.Is();
        }
    }

    public void fw() {
        LQ lq = this.jK;
        if (lq != null) {
            lq.ax();
        }
    }

    public void gb(int i) {
        id idVar = this.cHk;
        if (idVar != null) {
            idVar.gb(i);
        }
    }

    public long id() {
        if (this.cHk != null) {
            return r0.id();
        }
        return 0L;
    }

    public void kf() {
        if (this.gq) {
            LQ lq = this.jK;
            if (lq != null) {
                lq.gb();
                return;
            }
            return;
        }
        id idVar = this.cHk;
        if (idVar != null) {
            idVar.gb();
        }
    }

    public void pn() {
        if (this.gq) {
            LQ lq = this.jK;
            if (lq != null) {
                lq.Ofk();
                return;
            }
            return;
        }
        id idVar = this.cHk;
        if (idVar != null) {
            idVar.Db();
        }
    }

    public Ofk(gb gbVar, bwT bwt) {
        LQ lq;
        boolean zKsd = bwt.ksd();
        this.gq = zKsd;
        if (zKsd) {
            if (ixo.cHk(bwt)) {
                lq = new Czi(gbVar);
            } else {
                lq = new LQ(gbVar);
            }
            this.jK = lq;
            return;
        }
        this.cHk = new id(gbVar);
    }

    public void Czi(int i) {
        LQ lq;
        if (this.gq && i != ax && (lq = this.jK) != null) {
            lq.cHk();
            return;
        }
        id idVar = this.cHk;
        if (idVar == null || i == pFY) {
            return;
        }
        idVar.ax();
    }

    public boolean Ofk(int i) {
        if (this.gq && i == pFY) {
            LQ lq = this.jK;
            if (lq != null) {
                return lq.LQ();
            }
            return false;
        }
        id idVar = this.cHk;
        if (idVar != null) {
            return idVar.Ofk();
        }
        return false;
    }

    public void ax(int i) {
        id idVar = this.cHk;
        if (idVar != null) {
            idVar.pFY(i);
        }
    }

    public void cHk(int i) {
        if (this.gq) {
            LQ lq = this.jK;
            if (lq != null) {
                lq.gb(i);
                return;
            }
            return;
        }
        id idVar = this.cHk;
        if (idVar != null) {
            idVar.jK(i);
        }
    }

    public void gq(boolean z) {
        id idVar = this.cHk;
        if (idVar != null) {
            idVar.gq(z);
        }
    }

    public void jK(boolean z) {
        id idVar = this.cHk;
        if (idVar != null) {
            idVar.jK(z);
        }
    }

    public int pFY(int i) {
        id idVar = this.cHk;
        if (idVar != null) {
            return idVar.ax(i);
        }
        return 0;
    }

    public void gb(boolean z) {
        id idVar = this.cHk;
        if (idVar != null) {
            idVar.pFY(z);
        }
    }

    public void ax(boolean z) {
        id idVar = this.cHk;
        if (idVar != null) {
            idVar.gb(z);
        }
    }

    public boolean gq(int i) {
        if (this.gq) {
            LQ lq = this.jK;
            if (lq != null) {
                return lq.id();
            }
        } else {
            id idVar = this.cHk;
            if (idVar != null && idVar.id() - this.cHk.LQ() >= i) {
                return true;
            }
        }
        return false;
    }

    public void jK(int i) {
        if (this.gq) {
            LQ lq = this.jK;
            if (lq != null) {
                lq.gb(i);
                return;
            }
            return;
        }
        id idVar = this.cHk;
        if (idVar != null) {
            idVar.gb(i);
        }
    }

    public void pFY(boolean z) {
        id idVar = this.cHk;
        if (idVar != null) {
            idVar.cHk(z);
        }
    }

    public void gb(JSONObject jSONObject) {
        id idVar = this.cHk;
        if (idVar != null) {
            idVar.gb(jSONObject);
        }
    }

    public void ax(String str) {
        id idVar = this.cHk;
        if (idVar != null) {
            idVar.gb(str);
        }
    }

    public void pFY(String str) {
        id idVar = this.cHk;
        if (idVar != null) {
            idVar.pFY(str);
        }
    }

    public void cHk(boolean z) {
        LQ lq = this.jK;
        if (lq != null) {
            lq.ax(z);
        }
    }

    public void gb(int i, bwT bwt, boolean z) {
        id idVar = this.cHk;
        if (idVar != null) {
            idVar.gb(i, bwt, z);
        }
    }

    public void gb(DownloadListener downloadListener) {
        id idVar = this.cHk;
        if (idVar != null) {
            idVar.gb(downloadListener);
        }
    }

    public void gb(String str) {
        id idVar = this.cHk;
        if (idVar != null) {
            idVar.ax(str);
        }
    }

    public void gb(int i, String str, String str2) {
        id idVar = this.cHk;
        if (idVar != null) {
            idVar.gb(i, str, str2);
        }
    }

    public void gb(boolean z, String str, int i) {
        id idVar = this.cHk;
        if (idVar != null) {
            idVar.gb(z, str, i);
        }
    }

    public void gb(com.bytedance.sdk.openadsdk.core.pFY.jK jKVar) {
        if (this.gq) {
            LQ lq = this.jK;
            if (lq != null) {
                lq.gb(jKVar);
                return;
            }
            return;
        }
        id idVar = this.cHk;
        if (idVar != null) {
            idVar.gb(jKVar);
        }
    }

    public void gb(com.bytedance.sdk.openadsdk.Rct.cHk chk, boolean z) {
        if (this.gq) {
            LQ lq = this.jK;
            if (lq != null) {
                lq.pFY(z);
                return;
            }
            return;
        }
        id idVar = this.cHk;
        if (idVar != null) {
            idVar.gb(chk, z);
        }
    }
}
