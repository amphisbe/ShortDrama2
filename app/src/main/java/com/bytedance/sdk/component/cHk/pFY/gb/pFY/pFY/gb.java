package com.bytedance.sdk.component.cHk.pFY.gb.pFY.pFY;

import android.content.ContentResolver;
import android.net.Uri;
import com.bytedance.sdk.component.cHk.pFY.gb.Ofk;
import com.bytedance.sdk.component.cHk.pFY.gb.ax.ax;
import com.bytedance.sdk.component.cHk.pFY.gb.gb.gb.Czi;
import com.bytedance.sdk.component.cHk.pFY.gb.gb.gb.cHk;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class gb {
    public static void gb() {
        ax.gb("start()");
        if (Ofk.Czi().cHk() == null) {
            return;
        }
        try {
            ContentResolver contentResolverPFY = pFY();
            if (contentResolverPFY != null) {
                contentResolverPFY.getType(Uri.parse(ax() + "adLogStart"));
            }
        } catch (Throwable unused) {
        }
    }

    private static String ax() {
        return Czi.pFY + "/ad_log_event/";
    }

    private static ContentResolver pFY() {
        try {
            if (Ofk.Czi().cHk() != null) {
                return Ofk.Czi().cHk().getContentResolver();
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void gb(com.bytedance.sdk.component.cHk.pFY.gb.gq.gb gbVar) {
        if (gbVar == null) {
            return;
        }
        try {
            ContentResolver contentResolverPFY = pFY();
            if (contentResolverPFY != null) {
                contentResolverPFY.getType(Uri.parse(ax() + "adLogDispatch?event=" + cHk.gb(gbVar.cHk())));
                ax.gb("dispatch event getType end ");
            }
        } catch (Throwable th) {
            ax.gq("dispatch event Throwable:" + th.toString());
        }
    }
}
