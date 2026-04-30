package com.smartdigimkt.k8;

import com.smartdigimkt.b8.m;
import com.smartdigimkt.c8.l;
import com.smartdigimkt.sdk.api.AdError;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class e {
    private static final String c = "e";
    private final Object b = new Object();
    private final Map<String, m> a = new ConcurrentHashMap();

    public static class a implements com.smartdigimkt.w7.c {
        private final String a;
        private final com.smartdigimkt.w7.c b;
        private final Map<String, m> c;

        @Override // com.smartdigimkt.w7.c
        public void a(int i, Object obj) {
            com.smartdigimkt.w7.c cVar = this.b;
            if (cVar != null) {
                cVar.a(i, obj);
            }
            Map<String, m> map = this.c;
            if (map != null) {
                map.remove(this.a);
            }
        }

        @Override // com.smartdigimkt.w7.c
        public void b(int i) {
            com.smartdigimkt.w7.c cVar = this.b;
            if (cVar != null) {
                cVar.b(i);
            }
        }

        public a(String str, com.smartdigimkt.w7.c cVar, Map<String, m> map) {
            this.a = str;
            this.b = cVar;
            this.c = map;
        }

        @Override // com.smartdigimkt.w7.c
        public void a(int i, String str, AdError adError) {
            com.smartdigimkt.w7.c cVar = this.b;
            if (cVar != null) {
                cVar.a(i, str, adError);
            }
            Map<String, m> map = this.c;
            if (map != null) {
                map.remove(this.a);
            }
        }

        @Override // com.smartdigimkt.w7.c
        public void a(int i) {
            com.smartdigimkt.w7.c cVar = this.b;
            if (cVar != null) {
                cVar.a(i);
            }
            Map<String, m> map = this.c;
            if (map != null) {
                map.remove(this.a);
            }
        }
    }

    public void a(l lVar, com.smartdigimkt.w7.c cVar) {
        if (lVar == null) {
            if (cVar != null) {
                cVar.a(0, "loaderParams is null.", com.smartdigimkt.v7.b.a("30001", "loaderParams is null."));
                return;
            }
            return;
        }
        String strN = lVar.n();
        synchronized (this.b) {
            try {
                m mVar = this.a.get(lVar.n());
                if (mVar != null) {
                    mVar.a(cVar);
                    return;
                }
                m mVar2 = new m(lVar);
                this.a.put(strN, mVar2);
                mVar2.a(new a(strN, cVar, this.a));
                mVar2.f(0);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
