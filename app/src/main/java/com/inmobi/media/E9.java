package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public abstract class E9 {
    public static String a(String valueTypeString) {
        Intrinsics.checkNotNullParameter(valueTypeString, "valueTypeString");
        int length = valueTypeString.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean z2 = Intrinsics.compare((int) valueTypeString.charAt(!z ? i : length), 32) <= 0;
            if (z) {
                if (!z2) {
                    break;
                }
                length--;
            } else if (z2) {
                i++;
            } else {
                z = true;
            }
        }
        String strA = I7.a(length, 1, valueTypeString, i);
        int iHashCode = strA.hashCode();
        return iHashCode != -1900324833 ? iHashCode != -835221992 ? iHashCode != 116079 ? (iHashCode == 3213227 && strA.equals("html")) ? "HTML" : "UNKNOWN" : !strA.equals("url") ? "UNKNOWN" : "URL" : !strA.equals("reference_iframe") ? "UNKNOWN" : "REF_IFRAME" : !strA.equals("reference_html") ? "UNKNOWN" : "REF_HTML";
    }
}
