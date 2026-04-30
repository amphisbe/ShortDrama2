package com.thinkup.core.common.n0;

import android.content.Context;
import android.text.TextUtils;
import androidx.browser.trusted.sharing.ShareTarget;
import com.smartdigimkt.b0.a;
import com.thinkup.core.api.AdError;
import com.thinkup.core.api.ErrorCode;
import com.thinkup.core.api.TUSDK;
import com.thinkup.core.common.n.mo;
import com.thinkup.core.common.n0.o.mo;
import com.thinkup.core.common.n0.o.om;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.ConnectException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.zip.GZIPOutputStream;
import javax.net.ssl.SSLException;
import org.apache.http.conn.ConnectTimeoutException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class o {
    public static final String m0 = "application/json";
    private static final String o = "http.loader";
    public static final int o0 = 699;
    public static final int om = 200;
    public static final String on = "Content-Type";
    public static final int oo = 700;
    private final com.thinkup.core.common.n0.n.mo m = com.thinkup.core.common.n.o0n.m().n0n();
    protected boolean mm;
    protected String mn;
    protected o0o mo;
    private com.thinkup.core.common.n0.m.o0 n;
    private com.thinkup.core.common.n0.o.m n0;
    private boolean nm;
    private com.thinkup.core.common.n0.o.o.o nn;
    private long no;

    /* JADX INFO: renamed from: com.thinkup.core.common.n0.o$1, reason: invalid class name */
    public class AnonymousClass1 extends com.thinkup.core.common.ooo.m.o0 {
        final /* synthetic */ int o;

        public AnonymousClass1(int i) {
            this.o = i;
        }

        @Override // com.thinkup.core.common.ooo.m.o0
        public final void o() {
            com.thinkup.core.common.n0.m.om omVarO;
            try {
                o oVar = o.this;
                if (oVar.mm) {
                    oVar.n(this.o);
                    return;
                }
                o.o(oVar);
                com.thinkup.core.common.n.o0n.m().mnn();
                o oVar2 = o.this;
                oVar2.mn = oVar2.m();
                int iOooo = com.thinkup.core.oo.o0.o().oooo();
                String strM = o.m(o.this);
                o.this.getClass();
                String str = o.this.mn;
                o0o o0oVar = o.this.mo;
                if (o0oVar != null) {
                    o0oVar.onLoadStart(this.o);
                }
                if (o.this.n == null) {
                    o oVar3 = o.this;
                    oVar3.n = oVar3.nn();
                }
                if (o.this.n != null && o.this.m != null && (omVarO = o.this.m.o(o.this.n)) != null && omVarO.oo()) {
                    int iOm = omVarO.om();
                    String strValueOf = String.valueOf(iOm);
                    if (iOm != 200) {
                        o.this.o(this.o, iOm, "", ErrorCode.getErrorCode(ErrorCode.statuError, strValueOf, ""), false);
                        return;
                    } else {
                        o.this.o(this.o, omVarO.on(), false);
                        return;
                    }
                }
                com.thinkup.core.common.n0.o.m ooVar = o.this.n0;
                if (ooVar == null) {
                    if (o.this.nn == null) {
                        o.this.nn = new com.thinkup.core.common.n0.o.o.o(o.this.getClass().getName(), o.this.mn);
                    }
                    om.o oVarO = new om.o().o(com.thinkup.core.common.ooo.m.m.o().n());
                    TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                    com.thinkup.core.common.n0.o.om omVarO2 = oVarO.o(timeUnit).n(timeUnit).m(timeUnit).o(o.this.nn.o(o.this.n)).o(iOooo).o();
                    ooVar = com.thinkup.core.oo.m.m(omVarO2.mm) ? new com.thinkup.core.common.n0.o.o.oo(omVarO2) : new com.thinkup.core.common.n0.o.o.m(omVarO2);
                    o.this.n0 = ooVar;
                }
                com.thinkup.core.common.n0.o.mm mmVarO = ooVar.o(new mo.o().o(o.this.mn).m(strM).n(o.m0(o.this)).o(o.this.o0()).o(o.on(o.this)).o());
                int i = mmVarO.m;
                if (i != 200 && i != 201 && i != 204 && !o.this.o(i)) {
                    o.m(o.this, mmVarO, this.o);
                    return;
                }
                o.o(o.this, mmVarO, this.o);
            } catch (Throwable th) {
                o.this.o(0, 0, th.getMessage(), ErrorCode.getErrorCode(ErrorCode.httpStatuException, "0", th.getMessage()));
            }
        }
    }

    public static /* synthetic */ String m0(o oVar) {
        Map<String, String> mapN = oVar.n();
        return (mapN == null || !mapN.containsKey("Content-Type")) ? "application/json" : mapN.get("Content-Type");
    }

    public static /* synthetic */ Map on(o oVar) {
        Map<String, String> mapN = oVar.n();
        if (mapN == null) {
            mapN = new HashMap<>();
        }
        if (com.thinkup.core.common.n.o0n.m().n("ua")) {
            mapN.put("User-Agent", com.thinkup.core.common.ooo.nn.o());
        }
        return mapN;
    }

    private void oo0() {
        this.mm = true;
        com.thinkup.core.common.n0.o.m mVar = this.n0;
        if (mVar != null) {
            mVar.o();
        }
    }

    public abstract String m();

    public void m(int i) {
    }

    public abstract Map<String, Object> m0();

    public abstract Map<String, String> n();

    public abstract void n0();

    @Deprecated
    public int nm() {
        return 0;
    }

    public com.thinkup.core.common.n0.m.o0 nn() {
        return null;
    }

    public boolean no() {
        return false;
    }

    public abstract int o();

    public abstract Object o(Object obj);

    public abstract void o(AdError adError);

    public boolean o(int i) {
        return false;
    }

    public abstract byte[] o0();

    public List<String> o0m() {
        return null;
    }

    public boolean o0n() {
        return false;
    }

    public boolean o0o() {
        return false;
    }

    public abstract Context om();

    public abstract String on();

    public abstract String oo();

    private void m(int i, Object obj) {
        com.thinkup.core.common.n0.m.o0 o0Var;
        if (this.m == null || (o0Var = this.n) == null) {
            return;
        }
        String strO = o0Var.o();
        String strM = this.n.m();
        com.thinkup.core.common.n0.m.om omVarO = com.thinkup.core.common.n0.m.om.o();
        if (obj != null && ("eu_traffic".equals(strM) || "get_area".equals(strM))) {
            omVarO.o(obj);
        }
        long j = this.no;
        if (j > 0) {
            omVarO.o(j);
        }
        omVarO.o(i);
        omVarO.o(strO);
        this.m.o(omVarO, this.n);
    }

    private void o0(int i) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(i);
        if (o0o()) {
            com.thinkup.core.common.ooo.m.m.o().o((com.thinkup.core.common.ooo.m.o0) anonymousClass1, 1);
        } else {
            com.thinkup.core.common.ooo.m.m.o().o((com.thinkup.core.common.ooo.m.o0) anonymousClass1, 10);
        }
    }

    private boolean omo() {
        com.thinkup.core.common.n0.o.o.o oVar = this.nn;
        com.thinkup.core.common.n0.m.o oVarO = oVar != null ? oVar.o() : null;
        return oVarO != null && oVarO.nn();
    }

    public String mn() {
        HashMap map = new HashMap();
        String strO = com.thinkup.core.common.ooo.mm.o(mo().toString());
        String strO2 = com.thinkup.core.common.ooo.mm.o(mm().toString());
        map.put("api_ver", o00());
        map.put("p", strO);
        map.put("p2", strO2);
        ArrayList<String> arrayList = new ArrayList(map.size());
        arrayList.addAll(map.keySet());
        Collections.sort(arrayList);
        StringBuilder sb = new StringBuilder();
        for (String str : arrayList) {
            if (sb.length() > 0) {
                sb.append("&");
            }
            sb.append(str);
            sb.append(com.safedk.android.analytics.brandsafety.m.ae);
            sb.append(map.get(str));
        }
        map.put("sign", com.thinkup.core.common.ooo.nm.n(on() + sb.toString()));
        if (m0() != null) {
            map.putAll(m0());
        }
        Set<String> setKeySet = map.keySet();
        JSONObject jSONObject = new JSONObject();
        try {
            for (String str2 : setKeySet) {
                jSONObject.put(str2, String.valueOf(map.get(str2)));
            }
            return jSONObject.toString();
        } catch (Exception unused) {
            return null;
        } catch (OutOfMemoryError unused2) {
            System.gc();
            return null;
        }
    }

    public final void n(int i) {
        o0o o0oVar = this.mo;
        if (o0oVar != null) {
            o0oVar.onLoadCanceled(i);
        }
    }

    public String o00() {
        return "1.0";
    }

    private void om0() {
        com.thinkup.core.common.n0.o.o.o oVar;
        if (omo() && (oVar = this.nn) != null) {
            com.thinkup.core.common.oo0.oo.o(oVar.o());
        }
    }

    private Map<String, String> oom() {
        Map<String, String> mapN = n();
        if (mapN == null) {
            mapN = new HashMap<>();
        }
        if (com.thinkup.core.common.n.o0n.m().n("ua")) {
            mapN.put("User-Agent", com.thinkup.core.common.ooo.nn.o());
        }
        return mapN;
    }

    private String oon() {
        Map<String, String> mapN = n();
        if (mapN != null && mapN.containsKey("Content-Type")) {
            return mapN.get("Content-Type");
        }
        return "application/json";
    }

    private String ooo() {
        int iO = o();
        if (iO != 1 && iO != 2) {
            iO = 2;
        }
        if (iO == 2) {
            return ShareTarget.METHOD_GET;
        }
        return "POST";
    }

    public JSONObject mm() {
        return oo.m(nm(), o0m());
    }

    public JSONObject mo() {
        return oo.o(nm(), o0m());
    }

    public static /* synthetic */ boolean o(o oVar) {
        oVar.nm = false;
        return false;
    }

    public void o(int i, o0o o0oVar) {
        this.mm = false;
        this.mo = o0oVar;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(i);
        if (o0o()) {
            com.thinkup.core.common.ooo.m.m.o().o((com.thinkup.core.common.ooo.m.o0) anonymousClass1, 1);
        } else {
            com.thinkup.core.common.ooo.m.m.o().o((com.thinkup.core.common.ooo.m.o0) anonymousClass1, 10);
        }
    }

    private void m(com.thinkup.core.common.n0.o.mm mmVar, int i) {
        String strM;
        JSONObject jSONObject;
        int i2 = mmVar.m;
        try {
            com.thinkup.core.common.n0.o.mn mnVar = mmVar.oo;
            String strTrim = "";
            if (mnVar == null) {
                strM = "";
            } else if (o0n()) {
                strM = mnVar.n();
            } else {
                strM = mnVar.m();
            }
            if (!o(i2) && (i2 == 201 || i2 == 204)) {
                o(i, o((Object) null));
                return;
            }
            if (no()) {
                if (!TextUtils.isEmpty(strM)) {
                    strTrim = strM.trim();
                    try {
                        jSONObject = new JSONObject(strTrim);
                    } catch (Throwable unused) {
                        jSONObject = new JSONObject();
                    }
                } else {
                    jSONObject = new JSONObject();
                }
                int iOptInt = jSONObject.optInt("code", 0);
                if (iOptInt == 0) {
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(mo.oo.oo);
                    if (jSONObjectOptJSONObject == null) {
                        jSONObjectOptJSONObject = new JSONObject();
                    }
                    o(i, o(jSONObjectOptJSONObject));
                    return;
                }
                o(i, -10000, strTrim, ErrorCode.getErrorCode(ErrorCode.statuError, String.valueOf(iOptInt), strTrim));
                return;
            }
            o(i, o((Object) (strM != null ? strM.trim() : null)));
        } catch (Throwable th) {
            o(i, i2, th.getMessage(), ErrorCode.getErrorCode(ErrorCode.httpStatuException, String.valueOf(i2), th.getMessage()));
        }
    }

    public void o(int i, int i2, String str, AdError adError) {
        o(i, i2, str, adError, true);
    }

    public final void o(int i, int i2, String str, AdError adError, boolean z) {
        o(i, i2, str, adError, z, false, false);
    }

    private void o(int i, int i2, String str, AdError adError, boolean z, boolean z2, boolean z3) {
        if (this.nm) {
            return;
        }
        this.nm = true;
        o0o o0oVar = this.mo;
        if (o0oVar != null) {
            o0oVar.onLoadError(i, str, adError);
        }
        if (z3) {
            o(i2, str);
        }
        m(i2);
        if (z) {
            m(i2, (Object) null);
        }
        if (z2) {
            n0();
        }
        o(adError);
        om0();
    }

    public void o(int i, Object obj) {
        o(i, obj, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o(int i, Object obj, boolean z) {
        if (this.nm) {
            return;
        }
        this.nm = true;
        o0o o0oVar = this.mo;
        if (o0oVar != null) {
            o0oVar.onLoadFinish(i, obj);
        }
        if (z) {
            m(200, obj);
            om0();
        }
    }

    public static byte[] o(String str) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            gZIPOutputStream.write(str.getBytes(a.R1));
            gZIPOutputStream.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return byteArrayOutputStream.toByteArray();
    }

    public static /* synthetic */ String m(o oVar) {
        int iO = oVar.o();
        if (iO != 1 && iO != 2) {
            iO = 2;
        }
        if (iO == 2) {
            return ShareTarget.METHOD_GET;
        }
        return "POST";
    }

    private void o(int i, String str) {
        int iNm = nm();
        if (TUSDK.isCnSDK() || (iNm & 8) != 8) {
            return;
        }
        com.thinkup.core.common.om.n.o().o(this.mn, i, str, new com.thinkup.core.common.om.o0() { // from class: com.thinkup.core.common.n0.o.2
            @Override // com.thinkup.core.common.om.o0
            public final void o(String str2) {
            }
        });
    }

    public static /* synthetic */ void m(o oVar, com.thinkup.core.common.n0.o.mm mmVar, int i) {
        String strConcat;
        int i2;
        boolean z;
        boolean z2;
        Throwable th = mmVar.o0;
        int i3 = mmVar.m;
        String str = "";
        String message = th != null ? th.getMessage() : "";
        if (th instanceof UnknownHostException) {
            strConcat = "UnknownHostException: ".concat(String.valueOf(message));
            i2 = -1000;
            z = true;
            z2 = false;
        } else {
            if (th instanceof ConnectException) {
                strConcat = "ConnectException: ".concat(String.valueOf(message));
                i2 = -1001;
                z = true;
            } else {
                if (th instanceof SSLException) {
                    strConcat = "SSLException: ".concat(String.valueOf(message));
                    i2 = -1006;
                } else if (th instanceof SocketException) {
                    strConcat = "SocketException: ".concat(String.valueOf(message));
                    i2 = -1007;
                } else if (th instanceof SocketTimeoutException) {
                    strConcat = "SocketTimeoutException: ".concat(String.valueOf(message));
                    i2 = -1002;
                } else if (th instanceof ConnectTimeoutException) {
                    strConcat = "ConnectTimeoutException: ".concat(String.valueOf(message));
                    i2 = -1003;
                } else {
                    if (th instanceof IOException) {
                        strConcat = "IOException: ".concat(String.valueOf(message));
                        i2 = -1008;
                    } else {
                        if (th == null) {
                            strConcat = mmVar.n;
                        } else if (!TextUtils.isEmpty(mmVar.n)) {
                            strConcat = "Msg: " + mmVar.n + "Exception: " + th + ", Message: " + message;
                        } else {
                            strConcat = "Exception: " + th + ", Message: " + message;
                        }
                        i2 = -9998;
                    }
                    z = false;
                }
                z2 = true;
                z = false;
            }
            z2 = z;
        }
        if (oVar.omo()) {
            strConcat = "cus-dns,".concat(String.valueOf(strConcat));
        }
        String str2 = strConcat;
        AdError errorCode = ErrorCode.getErrorCode(ErrorCode.httpStatuException, String.valueOf(i2), str2);
        Map<String, List<String>> map = mmVar.om;
        if (map != null && !map.isEmpty() && mmVar.m == 699) {
            try {
                List<String> list = map.get("Req-Next-Time");
                if (list != null && !list.isEmpty()) {
                    str = list.get(0);
                }
                if (!TextUtils.isEmpty(str)) {
                    oVar.no = Long.parseLong(str) * 1000;
                }
            } catch (Throwable unused) {
            }
        }
        oVar.o(i, i3, str2, errorCode, true, z, z2);
    }

    private void o(com.thinkup.core.common.n0.o.mm mmVar) {
        Map<String, List<String>> map = mmVar.om;
        if (map == null || map.isEmpty() || mmVar.m != 699) {
            return;
        }
        try {
            List<String> list = map.get("Req-Next-Time");
            String str = (list == null || list.isEmpty()) ? "" : list.get(0);
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.no = Long.parseLong(str) * 1000;
        } catch (Throwable unused) {
        }
    }

    private void o(com.thinkup.core.common.n0.o.mm mmVar, int i) {
        String strConcat;
        int i2;
        boolean z;
        boolean z2;
        Throwable th = mmVar.o0;
        int i3 = mmVar.m;
        String str = "";
        String message = th != null ? th.getMessage() : "";
        if (th instanceof UnknownHostException) {
            strConcat = "UnknownHostException: ".concat(String.valueOf(message));
            i2 = -1000;
            z = true;
            z2 = false;
        } else {
            if (th instanceof ConnectException) {
                strConcat = "ConnectException: ".concat(String.valueOf(message));
                i2 = -1001;
                z = true;
            } else {
                if (th instanceof SSLException) {
                    strConcat = "SSLException: ".concat(String.valueOf(message));
                    i2 = -1006;
                } else if (th instanceof SocketException) {
                    strConcat = "SocketException: ".concat(String.valueOf(message));
                    i2 = -1007;
                } else if (th instanceof SocketTimeoutException) {
                    strConcat = "SocketTimeoutException: ".concat(String.valueOf(message));
                    i2 = -1002;
                } else if (th instanceof ConnectTimeoutException) {
                    strConcat = "ConnectTimeoutException: ".concat(String.valueOf(message));
                    i2 = -1003;
                } else {
                    if (th instanceof IOException) {
                        strConcat = "IOException: ".concat(String.valueOf(message));
                        i2 = -1008;
                    } else {
                        if (th == null) {
                            strConcat = mmVar.n;
                        } else if (!TextUtils.isEmpty(mmVar.n)) {
                            strConcat = "Msg: " + mmVar.n + "Exception: " + th + ", Message: " + message;
                        } else {
                            strConcat = "Exception: " + th + ", Message: " + message;
                        }
                        i2 = -9998;
                    }
                    z = false;
                }
                z2 = true;
                z = false;
            }
            z2 = z;
        }
        if (omo()) {
            strConcat = "cus-dns,".concat(String.valueOf(strConcat));
        }
        String str2 = strConcat;
        AdError errorCode = ErrorCode.getErrorCode(ErrorCode.httpStatuException, String.valueOf(i2), str2);
        Map<String, List<String>> map = mmVar.om;
        if (map != null && !map.isEmpty() && mmVar.m == 699) {
            try {
                List<String> list = map.get("Req-Next-Time");
                if (list != null && !list.isEmpty()) {
                    str = list.get(0);
                }
                if (!TextUtils.isEmpty(str)) {
                    this.no = Long.parseLong(str) * 1000;
                }
            } catch (Throwable unused) {
            }
        }
        o(i, i3, str2, errorCode, true, z, z2);
    }

    public static /* synthetic */ void o(o oVar, com.thinkup.core.common.n0.o.mm mmVar, int i) {
        String strM;
        JSONObject jSONObject;
        int i2 = mmVar.m;
        try {
            com.thinkup.core.common.n0.o.mn mnVar = mmVar.oo;
            String strTrim = "";
            if (mnVar == null) {
                strM = "";
            } else if (oVar.o0n()) {
                strM = mnVar.n();
            } else {
                strM = mnVar.m();
            }
            if (!oVar.o(i2) && (i2 == 201 || i2 == 204)) {
                oVar.o(i, oVar.o((Object) null));
                return;
            }
            if (oVar.no()) {
                if (!TextUtils.isEmpty(strM)) {
                    strTrim = strM.trim();
                    try {
                        jSONObject = new JSONObject(strTrim);
                    } catch (Throwable unused) {
                        jSONObject = new JSONObject();
                    }
                } else {
                    jSONObject = new JSONObject();
                }
                int iOptInt = jSONObject.optInt("code", 0);
                if (iOptInt == 0) {
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(mo.oo.oo);
                    if (jSONObjectOptJSONObject == null) {
                        jSONObjectOptJSONObject = new JSONObject();
                    }
                    oVar.o(i, oVar.o(jSONObjectOptJSONObject));
                    return;
                }
                oVar.o(i, -10000, strTrim, ErrorCode.getErrorCode(ErrorCode.statuError, String.valueOf(iOptInt), strTrim));
                return;
            }
            oVar.o(i, oVar.o((Object) (strM != null ? strM.trim() : null)));
        } catch (Throwable th) {
            oVar.o(i, i2, th.getMessage(), ErrorCode.getErrorCode(ErrorCode.httpStatuException, String.valueOf(i2), th.getMessage()));
        }
    }
}
