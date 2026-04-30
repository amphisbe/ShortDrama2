package com.bytedance.sdk.openadsdk.mediation.adr.collect;

import android.text.TextUtils;
import androidx.annotation.Keep;
import androidx.media3.exoplayer.rtsp.RtspHeaders;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMConst;
import com.bytedance.sdk.openadsdk.mediation.adr.gb.gq.gb;
import com.bytedance.sdk.openadsdk.mediation.adr.gq.ax;
import com.bytedance.sdk.openadsdk.mediation.adr.utils.gb;
import com.bytedance.sdk.openadsdk.mediation.adr.utils.jK;
import com.safedk.android.internal.partials.PangleNetworkBridge;
import com.smartdigimkt.o0.b;
import java.io.IOException;
import java.io.InputStream;
import java.net.URLConnection;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
@Keep
public class LineCollector {
    private static final String TAG = "Line2";

    private static boolean enable() {
        return gb.gb(PAGMConst.ADN_NAME_LINE);
    }

    public static JSONObject initInstance(String str) throws JSONException {
        jK.ax();
        if (enable() && !TextUtils.isEmpty(str)) {
            ax.gb(PAGMConst.ADN_NAME_LINE, str);
        }
        return PangleNetworkBridge.jsonObjectInit(str);
    }

    public static InputStream urlConnection_InputStream(URLConnection uRLConnection) throws IOException {
        jK.ax();
        if (!enable()) {
            return PangleNetworkBridge.urlConnectionGetInputStream(uRLConnection);
        }
        Map<String, List<String>> headerFields = uRLConnection.getHeaderFields();
        boolean zContains = false;
        long j = -1;
        try {
            List<String> list = headerFields.get(RtspHeaders.CONTENT_LENGTH);
            if (list != null && !list.isEmpty()) {
                j = Long.parseLong(list.get(0));
            }
        } catch (Throwable unused) {
        }
        try {
            List<String> list2 = headerFields.get(RtspHeaders.CONTENT_ENCODING);
            if (list2 != null) {
                zContains = list2.contains(b.d);
            }
        } catch (Throwable unused2) {
        }
        return new com.bytedance.sdk.openadsdk.mediation.adr.utils.gb(PangleNetworkBridge.urlConnectionGetInputStream(uRLConnection)).gb(j).gb(zContains).gb(new gb.InterfaceC0334gb() { // from class: com.bytedance.sdk.openadsdk.mediation.adr.collect.LineCollector.1
            @Override // com.bytedance.sdk.openadsdk.mediation.adr.utils.gb.InterfaceC0334gb
            public void onString(String str) {
                if (!TextUtils.isEmpty(str)) {
                    ax.gb(PAGMConst.ADN_NAME_LINE, str);
                }
            }
        });
    }
}
