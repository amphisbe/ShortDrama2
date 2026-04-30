package com.bytedance.sdk.component.cHk.gb.pFY.pFY;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.component.cHk.gb.Ofk;
import com.bytedance.sdk.component.cHk.gb.cHk;
import com.bytedance.sdk.component.cHk.gb.gb.gb.Czi;
import com.bytedance.sdk.component.cHk.gb.gq;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class pFY {
    public static cHk gb;

    public int gb(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }

    private static String gq() {
        return Czi.pFY + "/ad_log_event/";
    }

    public String ax() {
        return "ad_log_event";
    }

    public int gb(Uri uri, String str, String[] strArr) {
        return 0;
    }

    public static void pFY() {
        if (Ofk.Czi().cHk() != null) {
            try {
                cHk chkGb = gb(Ofk.Czi().cHk());
                if (chkGb != null) {
                    chkGb.gb(Uri.parse(gq() + "adLogStop"));
                }
            } catch (Throwable unused) {
            }
        }
    }

    public Cursor gb(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return null;
    }

    public Uri gb(Uri uri, ContentValues contentValues) {
        return null;
    }

    public static cHk gb(Context context) {
        try {
            if (gb == null) {
                gb = Ofk.Czi().YM().Is();
            }
        } catch (Exception unused) {
        }
        return gb;
    }

    public static void gb() {
        if (Ofk.Czi().cHk() == null) {
            return;
        }
        try {
            cHk chkGb = gb(Ofk.Czi().cHk());
            if (chkGb != null) {
                chkGb.gb(Uri.parse(gq() + "adLogStart"));
            }
        } catch (Throwable unused) {
        }
    }

    public static void gb(com.bytedance.sdk.component.cHk.gb.gq.gb gbVar) {
        if (gbVar == null) {
            return;
        }
        try {
            cHk chkGb = gb(Ofk.Czi().cHk());
            if (chkGb != null) {
                chkGb.gb(Uri.parse(gq() + "adLogDispatch?event=" + com.bytedance.sdk.component.cHk.gb.gb.gb.cHk.gb(gbVar.cHk())));
            }
        } catch (Throwable th) {
            th.toString();
        }
    }

    public static void gb(String str, List<String> list, boolean z, int i, String str2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        try {
            StringBuilder sb = new StringBuilder();
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                sb.append(com.bytedance.sdk.component.cHk.gb.gb.gb.cHk.gb(it.next()));
                sb.append(",");
            }
            String str3 = "?did=" + String.valueOf(str) + "&track=" + String.valueOf(com.bytedance.sdk.component.cHk.gb.gb.gb.cHk.gb(sb.toString())) + "&replace=" + String.valueOf(z) + "&urlType=" + String.valueOf(i) + "&adId=" + str2;
            cHk chkGb = gb(Ofk.Czi().cHk());
            if (chkGb != null) {
                chkGb.gb(Uri.parse(gq() + "trackAdUrl" + str3));
            }
        } catch (Throwable unused) {
        }
    }

    public static void gb(String str, boolean z) {
        if (Ofk.Czi().YM().cHk() == 0 && TextUtils.isEmpty(str)) {
            return;
        }
        try {
            cHk chkGb = gb(Ofk.Czi().cHk());
            if (chkGb != null) {
                chkGb.gb(Uri.parse(gq() + "trackAdFailed?did=" + String.valueOf(str) + "&triggerOnInit=" + z));
            }
        } catch (Throwable unused) {
        }
    }

    public String gb(Uri uri) {
        int i;
        com.bytedance.sdk.component.cHk.gb.gq.gb gbVarAx;
        String str = uri.getPath().split("/")[2];
        str.getClass();
        i = 0;
        switch (str) {
            case "trackAdFailed":
                com.bytedance.sdk.component.cHk.gb.cHk.gb.gb().gb(uri.getQueryParameter("did"), uri.getBooleanQueryParameter("triggerOnInit", false));
                break;
            case "adLogStart":
                Ofk.Czi().id();
                break;
            case "adLogStop":
                Ofk.Czi().Is();
                break;
            case "adLogDispatch":
                String queryParameter = uri.getQueryParameter("event");
                if (!TextUtils.isEmpty(queryParameter) && (gbVarAx = com.bytedance.sdk.component.cHk.gb.gq.gb.gb.ax(com.bytedance.sdk.component.cHk.gb.gb.gb.cHk.pFY(queryParameter))) != null) {
                    gq.gb.gb(gbVarAx);
                    break;
                }
                break;
            case "trackAdUrl":
                try {
                    String queryParameter2 = uri.getQueryParameter("did");
                    boolean zBooleanValue = Boolean.valueOf(uri.getQueryParameter("replace")).booleanValue();
                    String queryParameter3 = uri.getQueryParameter("track");
                    String queryParameter4 = uri.getQueryParameter("urlType");
                    String queryParameter5 = uri.getQueryParameter("adId");
                    String[] strArrSplit = com.bytedance.sdk.component.cHk.gb.gb.gb.cHk.pFY(queryParameter3).split(",");
                    if (strArrSplit.length > 0) {
                        ArrayList arrayList = new ArrayList();
                        for (String str2 : strArrSplit) {
                            String strPFY = com.bytedance.sdk.component.cHk.gb.gb.gb.cHk.pFY(str2);
                            if (!TextUtils.isEmpty(strPFY)) {
                                arrayList.add(strPFY);
                            }
                        }
                        try {
                            if (!TextUtils.isEmpty(queryParameter4)) {
                                i = Integer.parseInt(queryParameter4);
                            }
                            break;
                        } catch (Exception unused) {
                        }
                        com.bytedance.sdk.component.cHk.gb.cHk.gb.gb().gb(queryParameter2, arrayList, zBooleanValue, null, i, queryParameter5);
                    }
                    break;
                } catch (Throwable unused2) {
                    return null;
                }
                break;
        }
        return null;
    }
}
