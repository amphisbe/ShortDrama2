package com.inmobi.media;

import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class R7 implements InterfaceC2503yb {
    public final /* synthetic */ T7 a;

    @Override // com.inmobi.media.InterfaceC2503yb
    public final boolean a() {
        return true;
    }

    @Override // com.inmobi.media.InterfaceC2503yb
    public final boolean d() {
        return true;
    }

    @Override // com.inmobi.media.InterfaceC2503yb
    public final long getViewTouchTimestamp() {
        return -1L;
    }

    public R7(T7 t7) {
        this.a = t7;
    }

    @Override // com.inmobi.media.InterfaceC2503yb
    public final void a(String triggerApi) {
        Intrinsics.checkNotNullParameter(triggerApi, "triggerApi");
        HashMap map = new HashMap();
        map.put("creativeId", this.a.getCreativeId());
        map.put("trigger", triggerApi);
        map.put("impressionId", this.a.getImpressionId());
        map.put("adType", "native");
        Pd pd = Pd.a;
        Pd.b("BlockAutoRedirection", map, Td.a);
    }
}
