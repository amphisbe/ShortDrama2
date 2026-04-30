package com.inmobi.commons.core.configs;

import androidx.media3.exoplayer.rtsp.SessionDescription;
import com.inmobi.commons.core.configs.SignalsConfig;
import com.inmobi.media.C2169dd;
import com.inmobi.media.C2186ed;
import com.inmobi.media.C2202fd;
import com.inmobi.media.C2218gd;
import com.inmobi.media.C2234hd;
import com.inmobi.media.C2371q6;
import com.inmobi.media.C2372q7;
import com.inmobi.media.Dc;
import com.inmobi.media.Ec;
import com.inmobi.media.U6;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class f {
    public static C2371q6 a() {
        return new C2371q6().a(new Ec("carrierNames", SignalsConfig.NovatiqConfig.class), (Dc) new U6(new C2169dd(), String.class)).a(new Ec(SessionDescription.ATTR_CONTROL, SignalsConfig.SessionConfig.class), (Dc) new U6(new C2186ed(), Integer.TYPE)).a(new Ec("generalKeys", SignalsConfig.PublisherConfig.class), (Dc) new C2372q7(new C2202fd(), String.class)).a(new Ec("adSpecificKeys", SignalsConfig.PublisherConfig.class), (Dc) new C2372q7(new C2218gd(), String.class)).a(new Ec("versionList", SignalsConfig.Purchases.class), (Dc) new U6(new C2234hd(), String.class));
    }
}
