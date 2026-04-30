package com.inmobi.media;

import com.inmobi.commons.core.configs.Config;
import com.inmobi.commons.core.configs.SignalsConfig;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.g3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class C2208g3 implements N2 {
    @Override // com.inmobi.media.N2
    public final void a(Config config) {
        Intrinsics.checkNotNullParameter(config, "config");
        synchronized (this) {
            try {
                C2224h3 c2224h3 = C2224h3.a;
                Intrinsics.checkNotNullExpressionValue("h3", "<get-TAG>(...)");
                SignalsConfig signalsConfig = (SignalsConfig) config;
                C2224h3.d = signalsConfig;
                C2224h3.f = AbstractC2257j4.a(signalsConfig != null ? signalsConfig.getKA() : null);
                c2224h3.b();
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
