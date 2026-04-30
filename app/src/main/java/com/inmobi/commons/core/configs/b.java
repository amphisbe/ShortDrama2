package com.inmobi.commons.core.configs;

import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.media.C2371q6;
import com.inmobi.media.C2372q7;
import com.inmobi.media.C2411t;
import com.inmobi.media.C2427u;
import com.inmobi.media.C2443v;
import com.inmobi.media.Dc;
import com.inmobi.media.Ec;
import com.inmobi.media.U6;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class b {
    public static C2371q6 a() {
        return new C2371q6().a(new Ec(com.smartdigimkt.q0.b.O, AdConfig.class), (Dc) new C2372q7(new a(), AdConfig.CacheConfig.class)).a(new Ec("allowedContentType", AdConfig.VastVideoConfig.class), (Dc) new U6(new C2411t(), String.class)).a(new Ec("gestures", AdConfig.RenderingConfig.class), (Dc) new U6(new C2427u(), Integer.TYPE)).a(new Ec("skipFields", AdConfig.ContextualDataConfig.class), (Dc) new U6(new C2443v(), String.class));
    }
}
