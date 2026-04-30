package com.smartdigimkt.b8;

import com.smartdigimkt.sdk.api.AdError;
import com.smartdigimkt.sdk.api.SDMAdRequest;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class d extends a {
    public static final String t = "custom";

    @Override // com.smartdigimkt.b8.a
    public Object a(Map<String, List<String>> map, Object obj) {
        com.smartdigimkt.i7.d.a("app", (String) null, this.j, System.currentTimeMillis(), (SDMAdRequest) null);
        return obj;
    }

    @Override // com.smartdigimkt.b8.a
    public boolean h() {
        return true;
    }

    @Override // com.smartdigimkt.b8.a
    public void a(String str, AdError adError) {
        com.smartdigimkt.i7.d.a("app", adError.getCode(), adError.getMessage(), this.e.m(), "", "", "");
    }

    public d(com.smartdigimkt.c8.c cVar) {
        super(cVar);
    }
}
