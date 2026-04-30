package com.bytedance.sdk.openadsdk.api.init;

import android.content.Context;
import com.bytedance.sdk.openadsdk.api.PAGMInitSuccessModel;
import com.bytedance.sdk.openadsdk.api.PAGMPreloadRequestInfo;
import com.bytedance.sdk.openadsdk.api.model.PAGErrorModel;
import com.bytedance.sdk.openadsdk.mediation.gb;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class PAGMSdk {

    public interface PAGMInitCallback {
        void fail(PAGErrorModel pAGErrorModel);

        void success(PAGMInitSuccessModel pAGMInitSuccessModel);
    }

    public static void init(Context context, PAGMConfig pAGMConfig, PAGMInitCallback pAGMInitCallback) {
        gb.gb(context, pAGMConfig, pAGMInitCallback);
    }

    public static boolean isWorkable(Context context) {
        return gb.gb(context);
    }

    public static void preload(Context context, List<PAGMPreloadRequestInfo> list, int i, int i2) {
        gb.gb(context, list, i, i2);
    }
}
