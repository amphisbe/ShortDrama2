package com.bytedance.sdk.component.cHk.gb.pFY.pFY;

import android.content.ContentResolver;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.component.cHk.gb.Ofk;
import com.bytedance.sdk.component.cHk.gb.gb.gb.Czi;
import com.bytedance.sdk.component.cHk.gb.gb.gb.cHk;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class gb {
    public static void gb() {
        if (Ofk.Czi().cHk() == null) {
            return;
        }
        try {
            ContentResolver contentResolverAx = ax();
            if (contentResolverAx != null) {
                contentResolverAx.getType(Uri.parse(gq() + "adLogStart"));
            }
        } catch (Throwable unused) {
        }
    }

    private static String gq() {
        return Czi.pFY + "/ad_log_event/";
    }

    private static ContentResolver ax() {
        try {
            if (Ofk.Czi().cHk() != null) {
                return Ofk.Czi().cHk().getContentResolver();
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void pFY() {
        if (Ofk.Czi().cHk() != null) {
            try {
                ContentResolver contentResolverAx = ax();
                if (contentResolverAx != null) {
                    contentResolverAx.getType(Uri.parse(gq() + "adLogStop"));
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static void gb(com.bytedance.sdk.component.cHk.gb.gq.gb gbVar) {
        if (gbVar == null) {
            return;
        }
        try {
            ContentResolver contentResolverAx = ax();
            if (contentResolverAx != null) {
                contentResolverAx.getType(Uri.parse(gq() + "adLogDispatch?event=" + cHk.gb(gbVar.cHk())));
            }
        } catch (Throwable th) {
            th.toString();
        }
    }

    public static void gb(String str, List<String> list, boolean z) {
        if (TextUtils.isEmpty(str) || list == null || list.isEmpty()) {
            return;
        }
        try {
            StringBuilder sb = new StringBuilder();
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                sb.append(cHk.gb(it.next()));
                sb.append(",");
            }
            String str2 = "?did=" + String.valueOf(str) + "&track=" + String.valueOf(cHk.gb(sb.toString())) + "&replace=" + String.valueOf(z);
            ContentResolver contentResolverAx = ax();
            if (contentResolverAx != null) {
                contentResolverAx.getType(Uri.parse(gq() + "trackAdUrl" + str2));
            }
        } catch (Throwable unused) {
        }
    }

    public static void gb(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            ContentResolver contentResolverAx = ax();
            if (contentResolverAx != null) {
                contentResolverAx.getType(Uri.parse(gq() + "trackAdFailed?did=" + String.valueOf(str)));
            }
        } catch (Throwable unused) {
        }
    }
}
