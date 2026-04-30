package com.bytedance.sdk.openadsdk.core.Rct.ax;

import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.core.ZMn;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.utils.iwK;
import com.vungle.ads.internal.Constants;
import java.net.URLEncoder;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class ax {
    private static SimpleDateFormat gb;
    private static boolean gq;

    @NonNull
    private final Map<pFY, String> ax;

    @NonNull
    private final List<String> pFY;

    private String pFY() {
        if (gb == null) {
            if (Build.VERSION.SDK_INT >= 24) {
                gb = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSX", Locale.getDefault());
            } else {
                gb = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS", Locale.getDefault());
                gq = true;
            }
        }
        String str = gb.format(new Date());
        if (!gq) {
            return str;
        }
        int iLw = iwK.lw();
        if (iLw < 0) {
            if (iLw <= -10) {
                return str + iLw;
            }
            return str + "-0" + (-iLw);
        }
        if (iLw < 10) {
            return str + "+0" + iLw;
        }
        return str + "+" + iLw;
    }

    @NonNull
    public List<String> gb() {
        ArrayList arrayList = new ArrayList();
        for (String strReplaceAll : this.pFY) {
            if (!TextUtils.isEmpty(strReplaceAll)) {
                for (pFY pfy : pFY.values()) {
                    String str = this.ax.get(pfy);
                    if (str == null) {
                        str = "";
                    }
                    strReplaceAll = pfy == pFY.__MRC_IMPRESSION_ID__ ? strReplaceAll.replaceAll(pfy.name(), str) : strReplaceAll.replaceAll("\\[" + pfy.name() + "\\]", str);
                }
                arrayList.add(strReplaceAll);
            }
        }
        return arrayList;
    }

    @NonNull
    private String ax() {
        return String.format(Locale.US, "%08d", Long.valueOf(Math.round(Math.random() * 1.0E8d)));
    }

    public ax(@NonNull List<String> list, bwT bwt) {
        int iAzh;
        this.pFY = list;
        HashMap map = new HashMap();
        this.ax = map;
        map.put(pFY.CACHEBUSTING, ax());
        map.put(pFY.TIMESTAMP, pFY());
        map.put(pFY.APPBUNDLE, ZMn.gb().getPackageName());
        pFY pfy = pFY.PLAYERSTATE;
        map.put(pfy, "");
        if (bwt != null && ((iAzh = bwt.azh()) == 3 || iAzh == 7 || iAzh == 8)) {
            map.put(pfy, Constants.TEMPLATE_TYPE_FULLSCREEN);
        }
        map.put(pFY.SERVERSIDE, "0");
    }

    @NonNull
    public ax gb(@Nullable com.bytedance.sdk.openadsdk.core.Rct.gb.gb gbVar) {
        if (gbVar != null) {
            this.ax.put(pFY.ERRORCODE, gbVar.gb());
        }
        return this;
    }

    @NonNull
    public ax gb(@Nullable long j) {
        if (j >= 0) {
            String strPFY = pFY(j);
            if (!TextUtils.isEmpty(strPFY)) {
                this.ax.put(pFY.CONTENTPLAYHEAD, strPFY);
            }
        }
        return this;
    }

    @NonNull
    public ax pFY(@Nullable String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                str = URLEncoder.encode(str, "UTF-8");
            } catch (Throwable unused) {
            }
            this.ax.put(pFY.ASSETURI, str);
        }
        return this;
    }

    public ax gb(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.ax.put(pFY.__MRC_IMPRESSION_ID__, str);
        }
        return this;
    }

    @NonNull
    private String pFY(long j) {
        Locale locale = Locale.getDefault();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        return String.format(locale, "%02d:%02d:%02d.%03d", Long.valueOf(timeUnit.toHours(j)), Long.valueOf(timeUnit.toMinutes(j) % TimeUnit.HOURS.toMinutes(1L)), Long.valueOf(timeUnit.toSeconds(j) % TimeUnit.MINUTES.toSeconds(1L)), Long.valueOf(j % 1000));
    }
}
