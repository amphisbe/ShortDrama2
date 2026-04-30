package com.bytedance.sdk.openadsdk.CJb.gb;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.widget.FrameLayout;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.Ofk.Ofk;
import com.bytedance.sdk.openadsdk.CJb.gb.gb;
import com.bytedance.sdk.openadsdk.Rct.cHk;
import com.bytedance.sdk.openadsdk.core.ZMn;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.core.model.ixo;
import com.bytedance.sdk.openadsdk.utils.UF;
import com.bytedance.sdk.openadsdk.utils.iwK;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class gq {
    private static volatile gq pFY;
    private final Handler gb;
    private int ax = 0;
    private int gq = 2;
    private int jK = 3600000;
    private final ArrayList<pFY> cHk = new ArrayList<>();

    private gq() {
        UF.pFY(new Ofk("pag_pre_render_init") { // from class: com.bytedance.sdk.openadsdk.CJb.gb.gq.1
            @Override // java.lang.Runnable
            public void run() {
                gq.this.ax = com.bytedance.sdk.openadsdk.eo.gb.gb("plb_pre_render_enable", 0);
                gq.this.gq = com.bytedance.sdk.openadsdk.eo.gb.gb("plb_pre_render_max_count", 2);
                if (gq.this.gq <= 0 || gq.this.gq > 4) {
                    gq.this.gq = 2;
                }
                gq.this.jK = com.bytedance.sdk.openadsdk.eo.gb.gb("plb_pre_render_alive_time", 3600000);
                if (gq.this.jK <= 0 || gq.this.jK > 3600000) {
                    gq.this.jK = 3600000;
                }
            }
        });
        this.gb = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: com.bytedance.sdk.openadsdk.CJb.gb.gq.2
            @Override // android.os.Handler.Callback
            public boolean handleMessage(@NonNull Message message) {
                if (!(message.obj instanceof pFY)) {
                    return false;
                }
                gq.this.cHk.remove(message.obj);
                ((pFY) message.obj).gq();
                return true;
            }
        });
    }

    public static gq gb() {
        if (pFY == null) {
            synchronized (gq.class) {
                try {
                    if (pFY == null) {
                        pFY = new gq();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return pFY;
    }

    public boolean pFY() {
        return this.ax == 1;
    }

    @MainThread
    public void gb(@Nullable final bwT bwt) {
        if (pFY() && bwt != null && ixo.cHk(bwt)) {
            final String strFx = bwt.fx();
            if (TextUtils.isEmpty(strFx)) {
                return;
            }
            UF.gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.CJb.gb.gq.3
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (gq.this.cHk.size() >= gq.this.gq) {
                            gq.this.cHk.size();
                            pFY pfy = (pFY) gq.this.cHk.remove(0);
                            if (pfy != null) {
                                gq.this.gb.removeMessages(pfy.Ofk().hashCode());
                                pfy.gq();
                            }
                        }
                        bwt.Rct(true);
                        Context contextGb = ZMn.gb();
                        bwT bwt2 = bwt;
                        final pFY pfy2 = new pFY(contextGb, bwt2, bwt2.Rnz(), true, new FrameLayout(ZMn.gb()), strFx);
                        gq.this.cHk.add(pfy2);
                        pfy2.Czi();
                        Message messageObtain = Message.obtain();
                        messageObtain.what = strFx.hashCode();
                        messageObtain.obj = pfy2;
                        gq.this.gb.sendMessageDelayed(messageObtain, gq.this.jK);
                        pfy2.gb(new gb.InterfaceC0234gb() { // from class: com.bytedance.sdk.openadsdk.CJb.gb.gq.3.1
                            @Override // com.bytedance.sdk.openadsdk.CJb.gb.gb.InterfaceC0234gb
                            public void gb() {
                                gq.this.gb.removeMessages(strFx.hashCode());
                                gq.this.cHk.remove(pfy2);
                                pfy2.gq();
                            }
                        });
                        bwT bwt3 = bwt;
                        com.bytedance.sdk.openadsdk.gq.ax.gb(bwt3, iwK.ax(bwt3.MIe().getDurationSlotType()), "PL_start_pre_render", new com.bytedance.sdk.openadsdk.kf.ax.gb() { // from class: com.bytedance.sdk.openadsdk.CJb.gb.gq.3.2
                            @Override // com.bytedance.sdk.openadsdk.kf.ax.gb
                            public JSONObject gb() {
                                JSONObject jSONObject = new JSONObject();
                                try {
                                    jSONObject.put("is_pre_render", 1);
                                } catch (JSONException unused) {
                                }
                                return jSONObject;
                            }
                        });
                    } catch (Throwable th) {
                        th.getMessage();
                    }
                }
            });
        }
    }

    @MainThread
    public pFY gb(@NonNull bwT bwt, FrameLayout frameLayout, cHk chk) {
        pFY pfy;
        if (pFY() && bwt.MIe() != null && !TextUtils.isEmpty(bwt.MIe().getBidAdm()) && ixo.cHk(bwt) && frameLayout != null) {
            String strFx = bwt.fx();
            if (TextUtils.isEmpty(strFx)) {
                return null;
            }
            int i = 0;
            while (true) {
                if (i >= this.cHk.size()) {
                    i = -1;
                    pfy = null;
                    break;
                }
                pfy = this.cHk.get(i);
                if (strFx.equals(pfy.Ofk())) {
                    break;
                }
                i++;
            }
            if (pfy != null) {
                this.gb.removeMessages(strFx.hashCode());
                this.cHk.remove(i);
                this.cHk.size();
                bwt.Rct(true);
                pfy.gb(frameLayout, chk);
                com.bytedance.sdk.openadsdk.gq.ax.gb(bwt, iwK.ax(bwt.MIe().getDurationSlotType()), "PL_use_pre_render", new com.bytedance.sdk.openadsdk.kf.ax.gb() { // from class: com.bytedance.sdk.openadsdk.CJb.gb.gq.4
                    @Override // com.bytedance.sdk.openadsdk.kf.ax.gb
                    public JSONObject gb() {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("is_pre_render", 1);
                        } catch (JSONException unused) {
                        }
                        return jSONObject;
                    }
                });
                return pfy;
            }
        }
        return null;
    }
}
