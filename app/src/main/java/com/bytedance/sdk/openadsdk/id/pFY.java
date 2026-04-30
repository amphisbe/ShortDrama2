package com.bytedance.sdk.openadsdk.id;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.jK.Is;
import com.bytedance.sdk.component.jK.YM;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.utils.iwK;
import com.facebook.internal.AnalyticsEvents;
import com.facebook.internal.NativeProtocol;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class pFY<T> implements YM<T> {
    private final YM<T> ax;
    private final long gb = SystemClock.elapsedRealtime();
    private final bwT gq;
    private final String pFY;

    @Override // com.bytedance.sdk.component.jK.YM
    public void gb(Is<T> is) {
        YM<T> ym = this.ax;
        if (ym != null) {
            ym.gb(is);
        }
        if (this.gq != null) {
            final long jElapsedRealtime = SystemClock.elapsedRealtime() - this.gb;
            final int iCzi = is.Czi() / 1024;
            final int i = is.cHk() ? 1 : 0;
            com.bytedance.sdk.openadsdk.kf.ax.gb("load_image_success", false, new com.bytedance.sdk.openadsdk.kf.pFY() { // from class: com.bytedance.sdk.openadsdk.id.pFY.2
                @Override // com.bytedance.sdk.openadsdk.kf.pFY
                @Nullable
                public com.bytedance.sdk.openadsdk.kf.gb.ax getLogStats() throws Exception {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("duration", jElapsedRealtime);
                    jSONObject.put("url", pFY.this.pFY);
                    jSONObject.put("preload_size", iCzi);
                    jSONObject.put("local_cache", i);
                    jSONObject.put("image_mode", pFY.this.gq.ZU());
                    jSONObject.put("use_new_img", gq.pFY() ? 1 : 0);
                    return com.bytedance.sdk.openadsdk.kf.gb.gq.pFY().gb("load_image_success").gb(pFY.this.gq.qX()).pFY(jSONObject.toString());
                }
            });
            if (gq.pFY()) {
                com.bytedance.sdk.openadsdk.ZMn.ax.pFY(new com.bytedance.sdk.openadsdk.ZMn.gq() { // from class: com.bytedance.sdk.openadsdk.id.pFY.3
                    @Override // com.bytedance.sdk.openadsdk.ZMn.gq
                    public com.bytedance.sdk.openadsdk.ZMn.pFY.gb generatorModel() {
                        com.bytedance.sdk.openadsdk.ZMn.pFY.gb gbVar = new com.bytedance.sdk.openadsdk.ZMn.pFY.gb();
                        gbVar.pFY("load_img");
                        if (pFY.this.gq != null) {
                            gbVar.ax(pFY.this.gq.oD("-1"));
                            gbVar.gq(iwK.ax(pFY.this.gq.qX()));
                        }
                        gbVar.gb(BuildConfig.VERSION_NAME);
                        return gbVar;
                    }
                });
            }
        }
    }

    public pFY(final bwT bwt, String str, YM<T> ym) {
        this.ax = ym;
        this.gq = bwt;
        this.pFY = str;
        if (gq.pFY()) {
            com.bytedance.sdk.openadsdk.ZMn.ax.gb(new com.bytedance.sdk.openadsdk.ZMn.gq() { // from class: com.bytedance.sdk.openadsdk.id.pFY.1
                @Override // com.bytedance.sdk.openadsdk.ZMn.gq
                public com.bytedance.sdk.openadsdk.ZMn.pFY.gb generatorModel() {
                    com.bytedance.sdk.openadsdk.ZMn.pFY.gb gbVar = new com.bytedance.sdk.openadsdk.ZMn.pFY.gb();
                    gbVar.pFY("load_img");
                    bwT bwt2 = bwt;
                    if (bwt2 != null) {
                        gbVar.ax(bwt2.oD("-1"));
                        gbVar.gq(iwK.ax(bwt.qX()));
                    }
                    gbVar.gb(BuildConfig.VERSION_NAME);
                    return gbVar;
                }
            });
        }
    }

    @Override // com.bytedance.sdk.component.jK.YM
    public void gb(final int i, final String str, @Nullable final Throwable th) {
        YM<T> ym = this.ax;
        if (ym != null) {
            ym.gb(i, str, th);
        }
        bwT bwt = this.gq;
        if (bwt != null) {
            if (!TextUtils.isEmpty(iwK.gb(bwt))) {
                final long jElapsedRealtime = SystemClock.elapsedRealtime() - this.gb;
                com.bytedance.sdk.openadsdk.kf.ax.gb("load_image_error", false, new com.bytedance.sdk.openadsdk.kf.pFY() { // from class: com.bytedance.sdk.openadsdk.id.pFY.4
                    @Override // com.bytedance.sdk.openadsdk.kf.pFY
                    @Nullable
                    public com.bytedance.sdk.openadsdk.kf.gb.ax getLogStats() throws Exception {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("duration", jElapsedRealtime);
                        jSONObject.put("url", pFY.this.pFY);
                        jSONObject.put(NativeProtocol.BRIDGE_ARG_ERROR_CODE, i);
                        Throwable th2 = th;
                        if (th2 instanceof NullPointerException) {
                            ApmHelper.reportCustomError("image load fail", "image_load", th2);
                        }
                        jSONObject.put(AnalyticsEvents.PARAMETER_SHARE_ERROR_MESSAGE, str);
                        jSONObject.put("image_mode", pFY.this.gq.ZU());
                        jSONObject.put("use_new_img", gq.pFY() ? 1 : 0);
                        return com.bytedance.sdk.openadsdk.kf.gb.gq.pFY().gb("load_image_error").gb(pFY.this.gq.qX()).pFY(jSONObject.toString());
                    }
                });
            }
            if (gq.pFY()) {
                com.bytedance.sdk.openadsdk.ZMn.ax.ax(new com.bytedance.sdk.openadsdk.ZMn.gq() { // from class: com.bytedance.sdk.openadsdk.id.pFY.5
                    @Override // com.bytedance.sdk.openadsdk.ZMn.gq
                    public com.bytedance.sdk.openadsdk.ZMn.pFY.gb generatorModel() {
                        com.bytedance.sdk.openadsdk.ZMn.pFY.gb gbVar = new com.bytedance.sdk.openadsdk.ZMn.pFY.gb();
                        gbVar.pFY("load_img");
                        if (pFY.this.gq != null) {
                            gbVar.ax(pFY.this.gq.oD("-1"));
                            gbVar.gq(iwK.ax(pFY.this.gq.qX()));
                        }
                        gbVar.gb(BuildConfig.VERSION_NAME);
                        return gbVar;
                    }
                });
            }
        }
    }
}
