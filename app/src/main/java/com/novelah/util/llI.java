package com.novelah.util;

import java.util.regex.Pattern;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class llI {
    public static boolean IL1Iii(String str) {
        return Pattern.compile("^(?![\\\\d]+$)(?![a-zA-Z]+$)(?![^\\\\da-zA-Z]+$).{6,30}$").matcher(str).matches();
    }
}
