package com.bytedance.sdk.openadsdk.gq.gb;

import android.content.Context;
import android.os.HandlerThread;
import com.bytedance.sdk.component.utils.fw;
import com.bytedance.sdk.openadsdk.core.ZMn;
import com.bytedance.sdk.openadsdk.multipro.aidl.BinderPoolService;
import com.bytedance.sdk.openadsdk.utils.UF;
import com.bytedance.sdk.openadsdk.utils.iwK;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class Is implements com.bytedance.sdk.component.cHk.gb.jK {
    private final String gb = "[7562]";

    @Override // com.bytedance.sdk.component.cHk.gb.jK
    public boolean Czi() {
        return false;
    }

    @Override // com.bytedance.sdk.component.cHk.gb.jK
    public com.bytedance.sdk.component.cHk.gb.cHk Is() {
        com.bytedance.sdk.component.cHk.gb.cHk chkGb;
        synchronized (this) {
            chkGb = com.bytedance.sdk.openadsdk.multipro.gb.gb.gb(ZMn.gb());
        }
        return chkGb;
    }

    @Override // com.bytedance.sdk.component.cHk.gb.jK
    public boolean Ofk() {
        return true;
    }

    @Override // com.bytedance.sdk.component.cHk.gb.jK
    public com.bytedance.sdk.component.cHk.gb.Czi Rct() {
        return null;
    }

    @Override // com.bytedance.sdk.component.cHk.gb.jK
    public boolean ax() {
        return true;
    }

    @Override // com.bytedance.sdk.component.cHk.gb.jK
    public int cHk() {
        return 1;
    }

    @Override // com.bytedance.sdk.component.cHk.gb.jK
    public com.bytedance.sdk.component.cHk.gb.gq.gb gb(JSONObject jSONObject) {
        return null;
    }

    @Override // com.bytedance.sdk.component.cHk.gb.jK
    public boolean pFY() {
        return false;
    }

    @Override // com.bytedance.sdk.component.cHk.gb.jK
    public void Db() {
        gb.gb(gb.cHk);
    }

    @Override // com.bytedance.sdk.component.cHk.gb.jK
    public com.bytedance.sdk.component.cHk.gb.jK.ax LQ() {
        return new Czi();
    }

    @Override // com.bytedance.sdk.component.cHk.gb.jK
    public boolean YM() {
        return com.bytedance.sdk.openadsdk.eo.gb.gb("batch_log_config", "enable", 0) == 1;
    }

    @Override // com.bytedance.sdk.component.cHk.gb.jK
    public boolean ZMn() {
        return com.bytedance.sdk.openadsdk.eo.gb.gb("batch_log_config", "log_list_reuse", 0) == 1;
    }

    @Override // com.bytedance.sdk.component.cHk.gb.jK
    public int ax(String str) {
        pn pnVarYF = com.bytedance.sdk.openadsdk.core.settings.Db.Bt().yF();
        if (pnVarYF == null) {
            return 3;
        }
        return pnVarYF.gb(str);
    }

    @Override // com.bytedance.sdk.component.cHk.gb.jK
    public int fw() {
        return com.bytedance.sdk.openadsdk.eo.gb.gb("batch_log_config", "once_max", 10);
    }

    @Override // com.bytedance.sdk.component.cHk.gb.jK
    public boolean gb() {
        return false;
    }

    @Override // com.bytedance.sdk.component.cHk.gb.jK
    public long kf() {
        long jGb = com.bytedance.sdk.openadsdk.eo.gb.gb("log_queue_timeout", 40000);
        if (jGb < 30000 || jGb > 120000) {
            return 40000L;
        }
        return jGb;
    }

    @Override // com.bytedance.sdk.component.cHk.gb.jK
    public String pFY(String str) {
        return com.bytedance.sdk.component.gq.gb.gb(str, com.bytedance.sdk.openadsdk.core.gb.gb());
    }

    @Override // com.bytedance.sdk.component.cHk.gb.jK
    public boolean pn() {
        return BinderPoolService.gb;
    }

    @Override // com.bytedance.sdk.component.cHk.gb.jK
    public boolean gb(Context context) {
        return fw.gb(context);
    }

    @Override // com.bytedance.sdk.component.cHk.gb.jK
    public Executor gq() {
        return UF.gq();
    }

    @Override // com.bytedance.sdk.component.cHk.gb.jK
    public String id() {
        return iwK.gq();
    }

    @Override // com.bytedance.sdk.component.cHk.gb.jK
    public Executor jK() {
        return UF.Ofk();
    }

    @Override // com.bytedance.sdk.component.cHk.gb.jK
    public String gb(String str) {
        return com.bytedance.sdk.component.gq.gb.pFY(str, com.bytedance.sdk.openadsdk.core.gb.gb());
    }

    @Override // com.bytedance.sdk.component.cHk.gb.jK
    public void gb(boolean z, int i, long j, com.bytedance.sdk.component.cHk.gb.cHk.gq gqVar) {
        Runnable runnableGb;
        if (gqVar == null) {
            return;
        }
        gb.gb(gb.ax, z, i, j);
        if (z) {
            com.bytedance.sdk.openadsdk.kf.ax.gb("track_link_result", false, (com.bytedance.sdk.openadsdk.kf.pFY) new Db(true, new com.bytedance.sdk.openadsdk.gq.gb.gb.pFY(gqVar)));
            return;
        }
        pn pnVarYF = com.bytedance.sdk.openadsdk.core.settings.Db.Bt().yF();
        if (pnVarYF == null || gqVar.gq() >= pnVarYF.gb(gqVar.cHk())) {
            com.bytedance.sdk.openadsdk.kf.ax.gb("track_link_result", false, (com.bytedance.sdk.openadsdk.kf.pFY) new Db(false, new com.bytedance.sdk.openadsdk.gq.gb.gb.pFY(gqVar)));
        } else {
            if (!pnVarYF.gb() || (runnableGb = gqVar.gb(com.bytedance.sdk.openadsdk.core.Rct.gb(ZMn.gb()), null)) == null) {
                return;
            }
            UF.gb().schedule(runnableGb, pnVarYF.pFY(gqVar.cHk()), TimeUnit.SECONDS);
        }
    }

    @Override // com.bytedance.sdk.component.cHk.gb.jK
    public void gb(boolean z) {
        gb.gb(gb.cHk, z);
    }

    @Override // com.bytedance.sdk.component.cHk.gb.jK
    public HandlerThread gb(String str, int i) {
        return com.bytedance.sdk.component.utils.Ofk.gb(str, i);
    }
}
