package com.tapjoy.internal;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class h0 extends j {
    public static final Map f = Collections.unmodifiableMap(new HashMap());
    public final i b;
    public final i c;
    public final i d;
    public final i e;

    public final void a(HashMap map) {
        Map map2;
        Map map3;
        if (map != null) {
            map2 = (Map) map.get("final");
            map3 = (Map) map.get("default");
        } else {
            map2 = null;
            map3 = null;
        }
        this.b.a = map2;
        this.e.a = map3;
        setChanged();
    }

    public h0() {
        this.a.add(new i());
        i iVar = new i();
        this.a.add(iVar);
        this.b = iVar;
        i iVar2 = new i();
        this.a.add(iVar2);
        this.c = iVar2;
        iVar2.a = new ConcurrentHashMap();
        i iVar3 = new i();
        this.a.add(iVar3);
        this.d = iVar3;
        i iVar4 = new i();
        this.a.add(iVar4);
        this.e = iVar4;
        i iVar5 = new i();
        this.a.add(iVar5);
        HashMap map = new HashMap();
        map.put("placement_request_content_retry_timeout", -1);
        map.put("placement_request_content_retry_backoff", Arrays.asList(0L, 500L, 10000L, Double.valueOf(2.0d)));
        iVar5.a = map;
    }
}
