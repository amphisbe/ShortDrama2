package com.inmobi.media;

import androidx.media3.exoplayer.rtsp.RtspHeaders;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public abstract class J9 {
    public static final boolean a(C2440uc c2440uc) {
        String str;
        Intrinsics.checkNotNullParameter(c2440uc, "<this>");
        HashMap map = c2440uc.c;
        return (map == null || (str = (String) map.get(RtspHeaders.CONTENT_ENCODING)) == null || !StringsKt.contains$default((CharSequence) str, (CharSequence) com.smartdigimkt.o0.b.d, false, 2, (Object) null)) ? false : true;
    }

    public static final String a(String url, Map map) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (map == null) {
            return url;
        }
        T9.a(map);
        String strA = T9.a("&", map);
        StringBuilder sb = new StringBuilder(url);
        int length = strA.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean z2 = Intrinsics.compare((int) strA.charAt(!z ? i : length), 32) <= 0;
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
        if (strA.subSequence(i, length + 1).toString().length() > 0) {
            if (!StringsKt.contains$default((CharSequence) url, (CharSequence) "?", false, 2, (Object) null)) {
                sb.append("?");
            }
            if (!StringsKt.endsWith$default(url, "&", false, 2, (Object) null) && !StringsKt.endsWith$default(url, "?", false, 2, (Object) null)) {
                sb.append("&");
            }
            sb.append(strA);
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static final String a(byte[] bArr) {
        if (bArr != null && bArr.length != 0) {
            try {
                return new String(bArr, Charsets.UTF_8);
            } catch (UnsupportedEncodingException | Exception unused) {
            }
        }
        return "";
    }
}
