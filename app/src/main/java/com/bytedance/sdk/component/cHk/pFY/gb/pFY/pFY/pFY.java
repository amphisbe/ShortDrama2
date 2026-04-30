package com.bytedance.sdk.component.cHk.pFY.gb.pFY.pFY;

import android.content.Context;
import android.net.Uri;
import com.bytedance.sdk.component.cHk.pFY.gb.Ofk;
import com.bytedance.sdk.component.cHk.pFY.gb.ax.ax;
import com.bytedance.sdk.component.cHk.pFY.gb.cHk;
import com.bytedance.sdk.component.cHk.pFY.gb.gb.gb.Czi;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class pFY {
    public static cHk gb;

    public static cHk gb(Context context) {
        try {
            ax.gb("getResolver");
            if (gb == null) {
                gb = Ofk.Czi().YM().Ofk();
            }
        } catch (Exception unused) {
        }
        return gb;
    }

    private static String pFY() {
        return Czi.pFY + "/ad_log_event/";
    }

    public static void gb() {
        ax.gb("EventProviderImpl#start");
        if (Ofk.Czi().cHk() == null) {
            return;
        }
        try {
            if (gb(Ofk.Czi().cHk()) != null) {
                Uri.parse(pFY() + "adLogStart");
                ax.gb("EventProviderImpl#gettype");
            }
        } catch (Throwable unused) {
        }
    }

    public static void gb(com.bytedance.sdk.component.cHk.pFY.gb.gq.gb gbVar) {
        if (gbVar == null) {
            return;
        }
        try {
            ax.gb("dispatch event getResolver before");
            cHk chkGb = gb(Ofk.Czi().cHk());
            ax.gb("dispatch event getResolver end");
            if (chkGb != null) {
                Uri.parse(pFY() + "adLogDispatch?event=" + com.bytedance.sdk.component.cHk.pFY.gb.gb.gb.cHk.gb(gbVar.cHk()));
                ax.gb("dispatch event getType:");
                ax.gb("dispatch event getType end ");
            }
        } catch (Throwable th) {
            ax.gq("dispatch event Throwable:" + th.toString());
        }
    }
}
