package com.novelah.util;

import com.example.mvvm.mmkv.MMKVUtils;
import com.example.mvvm.utils.MainConstant;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class I11L {
    public static String IL1Iii() {
        String string = MMKVUtils.INSTANCE.getString(MainConstant.INVITE_CODE, "");
        return string == null ? "" : string;
    }
}
