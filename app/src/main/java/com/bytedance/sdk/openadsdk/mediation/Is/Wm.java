package com.bytedance.sdk.openadsdk.mediation.Is;

import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class Wm {
    public static <T> boolean gb(List<T> list) {
        return list == null || list.size() == 0;
    }

    public static <T> boolean pFY(List<T> list) {
        return list == null || list.size() == 0 || list.get(0) == null;
    }
}
