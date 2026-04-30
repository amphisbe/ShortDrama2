package com.bytedance.sdk.component.pFY.gb.gb.gb;

import android.text.TextUtils;
import com.bytedance.sdk.component.pFY.gb.Rct;
import com.bytedance.sdk.component.pFY.gb.kf;
import com.bytedance.sdk.component.pFY.gb.pn;
import com.safedk.android.internal.partials.PangleNetworkBridge;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class Ofk extends pn {
    public static int gb = -1;
    Rct ax;
    int gq;
    String jK;
    HttpURLConnection pFY;

    public Ofk(HttpURLConnection httpURLConnection, Rct rct) {
        this.gq = gb;
        this.pFY = httpURLConnection;
        this.ax = rct;
    }

    @Override // com.bytedance.sdk.component.pFY.gb.pn
    public long gb() {
        return 0L;
    }

    @Override // com.bytedance.sdk.component.pFY.gb.pn
    public long pFY() {
        return 0L;
    }

    @Override // com.bytedance.sdk.component.pFY.gb.pn
    public com.bytedance.sdk.component.pFY.gb.cHk Czi() {
        if (this.pFY == null) {
            return new com.bytedance.sdk.component.pFY.gb.cHk(new String[0]);
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, List<String>> entry : this.pFY.getHeaderFields().entrySet()) {
            for (String str : entry.getValue()) {
                if (!"Content-Range".equalsIgnoreCase(entry.getKey()) || ax() != 206) {
                    arrayList.add(entry.getKey());
                    arrayList.add(str);
                }
            }
        }
        return new com.bytedance.sdk.component.pFY.gb.cHk((String[]) arrayList.toArray(new String[arrayList.size()]));
    }

    @Override // com.bytedance.sdk.component.pFY.gb.pn
    public int ax() {
        try {
            return PangleNetworkBridge.httpUrlConnectionGetResponseCode(this.pFY);
        } catch (Exception unused) {
            return this.gq;
        }
    }

    @Override // com.bytedance.sdk.component.pFY.gb.pn
    public kf cHk() {
        id idVar;
        com.bytedance.sdk.component.ax.gb.gb gbVar;
        com.bytedance.sdk.component.ax.gb.gb gbVar2;
        Rct rct = this.ax;
        if (rct != null && (gbVar2 = rct.pFY) != null) {
            gbVar2.Is();
        }
        try {
            try {
                idVar = new id(this.pFY);
            } catch (Throwable th) {
                th.getMessage();
                idVar = null;
            }
        } catch (Exception unused) {
            HttpURLConnection httpURLConnection = this.pFY;
            idVar = new id(httpURLConnection, httpURLConnection.getErrorStream());
        }
        Rct rct2 = this.ax;
        if (rct2 != null && (gbVar = rct2.pFY) != null) {
            gbVar.Db();
        }
        return idVar;
    }

    public Rct id() {
        return this.ax;
    }

    @Override // com.bytedance.sdk.component.pFY.gb.pn
    public String jK() throws IOException {
        return !TextUtils.isEmpty(this.jK) ? this.jK : this.pFY.getResponseMessage();
    }

    public String toString() {
        return "";
    }

    @Override // com.bytedance.sdk.component.pFY.gb.pn
    public com.bytedance.sdk.component.pFY.gb.LQ Ofk() {
        if (id() != null && id().pFY != null) {
            return new com.bytedance.sdk.component.pFY.gb.LQ(id().pFY);
        }
        return null;
    }

    @Override // com.bytedance.sdk.component.pFY.gb.pn, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        try {
            cHk().close();
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.component.pFY.gb.pn
    public boolean gq() {
        if (ax() >= 200 && ax() < 300) {
            return true;
        }
        return false;
    }

    public Ofk(int i, String str, Rct rct) {
        this.jK = str;
        this.ax = rct;
        this.gq = i;
    }
}
