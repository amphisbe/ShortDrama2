package com.bytedance.sdk.openadsdk.core.Is.gq;

import android.content.Context;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.adsdk.ugeno.core.Db;
import com.bytedance.adsdk.ugeno.core.Rct;
import com.bytedance.adsdk.ugeno.core.YM;
import com.bytedance.adsdk.ugeno.core.kf;
import com.bytedance.adsdk.ugeno.gq.cHk;
import com.bytedance.adsdk.ugeno.pFY.ax;
import com.bytedance.sdk.openadsdk.core.Is.Czi.gq;
import com.bytedance.sdk.openadsdk.utils.UF;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.h;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class gb implements YM, kf {
    private InterfaceC0255gb ax;
    private final Context gb;
    private YM gq;
    private ax<View> pFY;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.Is.gq.gb$gb, reason: collision with other inner class name */
    public interface InterfaceC0255gb {
        void gb(Db db);
    }

    @Override // com.bytedance.adsdk.ugeno.core.kf
    public void gb(ax axVar, String str, cHk.gb gbVar) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pFY(JSONObject jSONObject, JSONObject jSONObject2, gq gqVar) {
        try {
            Rct rct = new Rct(this.gb);
            ax<View> axVarGb = rct.gb(jSONObject);
            this.pFY = axVarGb;
            if (axVarGb == null) {
                if (gqVar != null) {
                    gqVar.gb(3000, "ugen render fail");
                    return;
                }
                return;
            }
            View viewIs = axVarGb.Is();
            if (viewIs != null) {
                viewIs.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.Is.gq.gb.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/core/Is/gq/gb$2;->onClick(Landroid/view/View;)V");
                        CreativeInfoManager.onViewClicked(h.u, view);
                        safedk_gb$2_onClick_427796dfe607dde05f5e1d67813d6cb0(view);
                    }

                    public void safedk_gb$2_onClick_427796dfe607dde05f5e1d67813d6cb0(View p0) {
                    }
                });
            }
            rct.gb((kf) this);
            rct.gb((YM) this);
            if (jSONObject2 != null) {
                try {
                    jSONObject2.put("language", com.bytedance.sdk.openadsdk.core.Rct.pFY());
                    jSONObject2.put("os", "Android");
                } catch (JSONException unused) {
                }
            }
            rct.pFY(jSONObject2);
            if (gqVar != null) {
                gqVar.gb(this.pFY);
            }
        } catch (Exception e) {
            if (gqVar != null) {
                gqVar.gb(3000, "ugen render fail exception is" + e.getMessage());
            }
        }
    }

    public gb(Context context) {
        this.gb = context;
    }

    public void gb(final JSONObject jSONObject, final JSONObject jSONObject2, final gq gqVar) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            pFY(jSONObject, jSONObject2, gqVar);
        } else {
            UF.gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.Is.gq.gb.1
                @Override // java.lang.Runnable
                public void run() {
                    gb.this.pFY(jSONObject, jSONObject2, gqVar);
                }
            });
        }
    }

    public void gb(InterfaceC0255gb interfaceC0255gb) {
        this.ax = interfaceC0255gb;
    }

    public void gb(YM ym) {
        this.gq = ym;
    }

    @Override // com.bytedance.adsdk.ugeno.core.kf
    public void gb(Db db, kf.pFY pfy, kf.gb gbVar) {
        InterfaceC0255gb interfaceC0255gb;
        if (db == null) {
            return;
        }
        if ((db.pFY() == 1 || db.pFY() == 4) && (interfaceC0255gb = this.ax) != null) {
            interfaceC0255gb.gb(db);
        }
        if (pfy == null || db.gq() == null) {
            return;
        }
        pfy.gb(db.gq());
    }

    @Override // com.bytedance.adsdk.ugeno.core.YM
    public void gb(ax axVar, MotionEvent motionEvent) {
        YM ym = this.gq;
        if (ym != null) {
            ym.gb(axVar, motionEvent);
        }
    }
}
