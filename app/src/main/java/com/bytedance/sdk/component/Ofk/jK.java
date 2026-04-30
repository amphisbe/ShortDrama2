package com.bytedance.sdk.component.Ofk;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class jK {
    private static LQ gb = new LQ() { // from class: com.bytedance.sdk.component.Ofk.jK.1
        @Override // com.bytedance.sdk.component.Ofk.LQ
        public id createThreadFactory(int i, String str) {
            return new id(i, str);
        }
    };

    public static void gb(LQ lq) {
        gb = lq;
    }

    public static LQ gb() {
        return gb;
    }
}
