package com.bytedance.sdk.openadsdk.core.Is.id;

import android.content.Context;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.View;
import androidx.media3.extractor.ts.TsExtractor;
import com.bytedance.adsdk.ugeno.core.Db;
import com.bytedance.adsdk.ugeno.core.Is;
import com.bytedance.adsdk.ugeno.core.Rct;
import com.bytedance.adsdk.ugeno.core.YM;
import com.bytedance.adsdk.ugeno.core.kf;
import com.bytedance.adsdk.ugeno.gq.cHk;
import com.bytedance.adsdk.ugeno.pFY.ax;
import com.bytedance.sdk.openadsdk.core.Is.Czi.gq;
import com.bytedance.sdk.openadsdk.utils.UF;
import com.vungle.ads.internal.protos.Sdk;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class gb implements YM, kf {
    private ax ax;
    private Context gb;
    private Rct pFY;

    @Override // com.bytedance.adsdk.ugeno.core.kf
    public void gb(Db db, kf.pFY pfy, kf.gb gbVar) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pFY(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, gq gqVar) {
        this.pFY = new Rct(this.gb);
        gb();
        this.pFY.gb((kf) this);
        this.pFY.gb((YM) this);
        if (jSONObject == null || jSONObject2 == null) {
            if (gqVar != null) {
                gqVar.gb(Sdk.SDKError.Reason.OMSDK_JS_WRITE_FAILED_VALUE, "template or data is null");
                return;
            }
            return;
        }
        try {
            ax<View> axVarGb = this.pFY.gb(jSONObject, jSONObject2, jSONObject3);
            this.ax = axVarGb;
            if (axVarGb != null) {
                gqVar.gb(axVarGb);
            } else if (gqVar != null) {
                gqVar.gb(3000, "ugen render fail");
            }
        } catch (NoClassDefFoundError unused) {
            if (gqVar != null) {
                gqVar.gb(138, "ugen render yoga error");
            }
        } catch (UnsatisfiedLinkError unused2) {
            if (gqVar != null) {
                gqVar.gb(TsExtractor.TS_STREAM_TYPE_DTS_UHD, "ugen render yoga error");
            }
        } catch (Throwable unused3) {
            if (gqVar != null) {
                gqVar.gb(138, "ugen render error");
            }
        }
    }

    @Override // com.bytedance.adsdk.ugeno.core.YM
    public void gb(ax axVar, MotionEvent motionEvent) {
    }

    public gb(Context context) {
        this.gb = context;
    }

    @Override // com.bytedance.adsdk.ugeno.core.kf
    public void gb(ax axVar, String str, cHk.gb gbVar) {
    }

    public void gb(final JSONObject jSONObject, final JSONObject jSONObject2, final JSONObject jSONObject3, final gq gqVar) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            pFY(jSONObject, jSONObject2, jSONObject3, gqVar);
        } else {
            UF.gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.Is.id.gb.1
                @Override // java.lang.Runnable
                public void run() {
                    gb.this.pFY(jSONObject, jSONObject2, jSONObject3, gqVar);
                }
            });
        }
    }

    private void gb() {
        Is is = new Is();
        is.gb(this.gb);
        this.pFY.gb("page", is);
    }
}
