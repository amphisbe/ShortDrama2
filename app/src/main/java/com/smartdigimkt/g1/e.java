package com.smartdigimkt.g1;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class e implements com.smartdigimkt.w1.a {
    private static final String b = "RewardUnitCacheManager";
    private ConcurrentHashMap<String, com.smartdigimkt.f3.d> a;

    public static final class b {
        private static final e a = new e();

        private b() {
        }
    }

    public static e a() {
        return b.a;
    }

    private e() {
        this.a = new ConcurrentHashMap<>();
    }

    public void a(String str, String str2, com.smartdigimkt.f3.d dVar) {
        try {
            String str3 = str + "_" + str2;
            if (dVar != null && this.a.containsKey(str3)) {
                this.a.remove(str3);
            }
            this.a.put(str3, dVar);
        } catch (Exception e) {
            e.getMessage();
        }
    }

    public com.smartdigimkt.f3.d a(String str, String str2) {
        try {
            try {
                return this.a.remove(str + "_" + str2);
            } catch (Exception e) {
                e.getMessage();
                return null;
            }
        } catch (Throwable unused) {
            return null;
        }
    }
}
