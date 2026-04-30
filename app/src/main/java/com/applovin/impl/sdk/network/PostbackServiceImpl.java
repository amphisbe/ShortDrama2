package com.applovin.impl.sdk.network;

import com.applovin.impl.b6;
import com.applovin.impl.g5;
import com.applovin.impl.o5;
import com.applovin.impl.sdk.EventServiceImpl;
import com.applovin.impl.sdk.k;
import com.applovin.sdk.AppLovinPostbackListener;
import com.applovin.sdk.AppLovinPostbackService;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class PostbackServiceImpl implements AppLovinPostbackService {
    private final k a;

    public void dispatchPostbackRequest(e eVar, AppLovinPostbackListener appLovinPostbackListener) {
        dispatchPostbackRequest(eVar, b6.b.OTHER, appLovinPostbackListener);
    }

    @Override // com.applovin.sdk.AppLovinPostbackService
    public void dispatchPostbackAsync(String str, AppLovinPostbackListener appLovinPostbackListener) {
        dispatchPostbackRequest(e.b(this.a).b(str).a(false).a(), appLovinPostbackListener);
    }

    public void dispatchPostbackRequest(e eVar, b6.b bVar, AppLovinPostbackListener appLovinPostbackListener) {
        o5 o5Var = new o5(eVar, bVar, this.a, appLovinPostbackListener);
        o5Var.a(a(eVar));
        this.a.r0().a((g5) o5Var, bVar);
    }

    public String toString() {
        return "PostbackService{}";
    }

    public PostbackServiceImpl(k kVar) {
        this.a = kVar;
    }

    private boolean a(e eVar) {
        Map mapI = eVar.i();
        if (mapI == null) {
            return false;
        }
        Object obj = mapI.get("event");
        if ("postinstall".equals(obj)) {
            obj = mapI.get("sub_event");
        }
        return EventServiceImpl.ALLOW_PRE_INIT_EVENT_TYPES.contains(obj);
    }
}
