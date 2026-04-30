package com.bytedance.sdk.component.utils;

import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class Db {
    public static boolean gb(List<?> list) {
        return list == null || list.size() == 0;
    }

    public static boolean pFY(List<?> list) {
        if (!gb(list)) {
            return true;
        }
        return false;
    }
}
