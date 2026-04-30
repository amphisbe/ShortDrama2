package p089iI1L1Ll;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.api.PAGRequest;
import com.google.android.gms.ads.mediation.MediationAdConfiguration;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public abstract class I1I {
    public static void IL1Iii(PAGRequest pAGRequest, String str, MediationAdConfiguration mediationAdConfiguration) {
        if (!TextUtils.isEmpty(str)) {
            String watermark = mediationAdConfiguration.getWatermark();
            if (TextUtils.isEmpty(watermark)) {
                return;
            }
            Map<String, Object> extraInfo = pAGRequest.getExtraInfo();
            if (extraInfo == null) {
                extraInfo = new HashMap<>();
            }
            extraInfo.put("admob_watermark", watermark);
            pAGRequest.setExtraInfo(extraInfo);
        }
    }
}
