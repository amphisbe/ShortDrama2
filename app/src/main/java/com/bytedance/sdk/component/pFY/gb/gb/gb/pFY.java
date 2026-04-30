package com.bytedance.sdk.component.pFY.gb.gb.gb;

import android.text.TextUtils;
import androidx.browser.trusted.sharing.ShareTarget;
import com.bytedance.sdk.component.pFY.gb.Db;
import com.bytedance.sdk.component.pFY.gb.Is;
import com.bytedance.sdk.component.pFY.gb.Ofk;
import com.bytedance.sdk.component.pFY.gb.Rct;
import com.bytedance.sdk.component.pFY.gb.pn;
import com.example.mvvm.utils.MainConstant;
import com.safedk.android.internal.partials.PangleNetworkBridge;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.reflect.Field;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class pFY implements com.bytedance.sdk.component.pFY.gb.pFY {
    private static List<Object> gq;
    private AtomicBoolean ax = new AtomicBoolean(false);
    Rct gb;
    com.bytedance.sdk.component.pFY.gb.gq pFY;

    @Override // com.bytedance.sdk.component.pFY.gb.pFY
    public Rct gb() {
        return this.gb;
    }

    @Override // com.bytedance.sdk.component.pFY.gb.pFY
    public pn pFY() throws IOException {
        List<com.bytedance.sdk.component.pFY.gb.Ofk> list;
        com.bytedance.sdk.component.ax.gb.gb gbVar;
        Rct rct = this.gb;
        if (rct != null && (gbVar = rct.pFY) != null) {
            if (gbVar.pn() == 0) {
                this.gb.pFY.kf();
            }
            this.gb.pFY.gb();
        }
        this.pFY.ax().remove(this);
        this.pFY.gq().add(this);
        com.bytedance.sdk.component.pFY.gb.gq gqVar = this.pFY;
        if ((gqVar instanceof cHk) && (gqVar.ax().size() + this.pFY.gq().size() > this.pFY.gb() || this.ax.get())) {
            this.pFY.gq().remove(this);
            return new Ofk(Ofk.gb, "Maximum number of requests exceeded", this.gb);
        }
        try {
            Is is = this.gb.gb;
            if (is == null || (list = is.gb) == null || list.size() <= 0) {
                return gb(this.gb);
            }
            ArrayList arrayList = new ArrayList(this.gb.gb.gb);
            arrayList.add(new com.bytedance.sdk.component.pFY.gb.Ofk() { // from class: com.bytedance.sdk.component.pFY.gb.gb.gb.pFY.1
                @Override // com.bytedance.sdk.component.pFY.gb.Ofk
                public pn gb(Ofk.gb gbVar2) throws IOException {
                    return pFY.this.gb(gbVar2.gb());
                }
            });
            return ((com.bytedance.sdk.component.pFY.gb.Ofk) arrayList.get(0)).gb(new ax(arrayList, this.gb));
        } catch (Throwable th) {
            throw new IOException(th.getMessage());
        }
    }

    static {
        try {
            gq = new ArrayList();
            Class<?> cls = Class.forName("com.android.okhttp.Protocol");
            Enum enumValueOf = Enum.valueOf(cls, "HTTP_1_1");
            if (enumValueOf != null) {
                gq.add(enumValueOf);
            }
            Enum enumValueOf2 = Enum.valueOf(cls, "HTTP_2");
            if (enumValueOf2 != null) {
                gq.add(enumValueOf2);
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    private boolean gb(Db db) {
        Rct rct;
        byte[] bArr;
        return db != null && (rct = this.gb) != null && "POST".equalsIgnoreCase(rct.ax()) && db.cHk == Db.gb.BYTE_ARRAY_TYPE && (bArr = db.jK) != null && bArr.length > 0;
    }

    private boolean jK() {
        if (this.gb.gq() == null) {
            return false;
        }
        return this.gb.gq().containsKey("Content-Type");
    }

    @Override // com.bytedance.sdk.component.pFY.gb.pFY
    public void ax() {
        this.ax.set(true);
    }

    /* JADX INFO: renamed from: gq, reason: merged with bridge method [inline-methods] */
    public com.bytedance.sdk.component.pFY.gb.pFY clone() {
        return new pFY(this.gb, this.pFY);
    }

    public pFY(Rct rct, com.bytedance.sdk.component.pFY.gb.gq gqVar) {
        this.gb = rct;
        this.pFY = gqVar;
    }

    public pn gb(Rct rct) throws IOException {
        return gb(rct, com.bytedance.sdk.component.Czi.gb.jK());
    }

    public pn gb(Rct rct, boolean z) throws IOException {
        HttpURLConnection httpURLConnection;
        IOException e;
        String strGb;
        int iHttpUrlConnectionGetResponseCode = Ofk.gb;
        HttpURLConnection httpURLConnection2 = null;
        try {
            try {
                httpURLConnection = (HttpURLConnection) new URL(rct.pFY().gb().toString()).openConnection();
                if (z) {
                    try {
                        if (!MainConstant.FILE_NAME_SETTING.equals(rct.cHk()) && !"gecko".equals(rct.cHk()) && !"load_ug_t".equals(rct.cHk())) {
                            gb(httpURLConnection);
                        }
                    } catch (IOException e2) {
                        e = e2;
                        if (iHttpUrlConnectionGetResponseCode == -1 && z) {
                            pn pnVarGb = gb(rct, false);
                            this.pFY.gq().remove(this);
                            return pnVarGb;
                        }
                        strGb = gb(httpURLConnection, e);
                        this.pFY.gq().remove(this);
                    } catch (Exception e3) {
                        e = e3;
                        httpURLConnection2 = httpURLConnection;
                        strGb = gb(httpURLConnection2, e);
                        this.pFY.gq().remove(this);
                    }
                }
                if (rct.gq() != null && rct.gq().size() > 0) {
                    for (Map.Entry<String, List<String>> entry : rct.gq().entrySet()) {
                        String key = entry.getKey();
                        for (String str : entry.getValue()) {
                            if ("_disable_retry".equals(key) && "1".equals(str)) {
                                pFY(httpURLConnection);
                            } else {
                                httpURLConnection.addRequestProperty(key, str);
                            }
                        }
                    }
                }
                Is is = rct.gb;
                if (is != null) {
                    TimeUnit timeUnit = is.ax;
                    if (timeUnit != null) {
                        httpURLConnection.setConnectTimeout((int) timeUnit.toMillis(is.pFY));
                    }
                    Is is2 = rct.gb;
                    if (is2.ax != null) {
                        httpURLConnection.setReadTimeout((int) is2.jK.toMillis(is2.gq));
                    }
                }
                if (rct.Ofk() == null) {
                    httpURLConnection.setRequestMethod(ShareTarget.METHOD_GET);
                } else {
                    if (!jK() && rct.Ofk().ax != null) {
                        httpURLConnection.addRequestProperty("Content-Type", rct.Ofk().ax.gb());
                    }
                    httpURLConnection.setRequestMethod(rct.ax());
                    if ("POST".equalsIgnoreCase(rct.ax())) {
                        OutputStream outputStreamUrlConnectionGetOutputStream = PangleNetworkBridge.urlConnectionGetOutputStream(httpURLConnection);
                        if (gb(rct.Ofk())) {
                            outputStreamUrlConnectionGetOutputStream.write(rct.Ofk().jK);
                        } else if (pFY(rct.Ofk())) {
                            outputStreamUrlConnectionGetOutputStream.write(rct.Ofk().gq.getBytes());
                        }
                        outputStreamUrlConnectionGetOutputStream.flush();
                        outputStreamUrlConnectionGetOutputStream.close();
                    }
                }
                com.bytedance.sdk.component.ax.gb.gb gbVar = rct.pFY;
                if (gbVar != null) {
                    gbVar.pFY();
                }
                httpURLConnection.connect();
                com.bytedance.sdk.component.ax.gb.gb gbVar2 = rct.pFY;
                if (gbVar2 != null) {
                    gbVar2.ax();
                }
                iHttpUrlConnectionGetResponseCode = PangleNetworkBridge.httpUrlConnectionGetResponseCode(httpURLConnection);
                com.bytedance.sdk.component.ax.gb.gb gbVar3 = rct.pFY;
                if (gbVar3 != null) {
                    gbVar3.jK();
                }
            } catch (IOException e4) {
                httpURLConnection = null;
                e = e4;
            } catch (Exception e5) {
                e = e5;
            }
            if (this.ax.get()) {
                PangleNetworkBridge.httpUrlConnectionDisconnect(httpURLConnection);
                this.pFY.gq().remove(this);
                strGb = "internal error";
                return new Ofk(iHttpUrlConnectionGetResponseCode, strGb, rct);
            }
            Ofk ofk = new Ofk(httpURLConnection, rct);
            this.pFY.gq().remove(this);
            return ofk;
        } catch (Throwable th) {
            this.pFY.gq().remove(this);
            throw th;
        }
    }

    private boolean pFY(Db db) {
        Rct rct;
        return (db == null || (rct = this.gb) == null || !"POST".equalsIgnoreCase(rct.ax()) || db.cHk != Db.gb.STRING_TYPE || TextUtils.isEmpty(db.gq)) ? false : true;
    }

    private static void pFY(HttpURLConnection httpURLConnection) {
        try {
            Field declaredField = httpURLConnection.getClass().getDeclaredField("delegate");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(httpURLConnection);
            Field declaredField2 = obj.getClass().getDeclaredField("client");
            declaredField2.setAccessible(true);
            Object obj2 = declaredField2.get(obj);
            obj2.getClass().getDeclaredMethod("setRetryOnConnectionFailure", Boolean.TYPE).invoke(obj2, Boolean.FALSE);
        } catch (Exception unused) {
        }
    }

    private static String gb(HttpURLConnection httpURLConnection, Exception exc) {
        try {
            return httpURLConnection.getErrorStream().toString();
        } catch (Throwable unused) {
            return exc.getMessage();
        }
    }

    private static void gb(HttpURLConnection httpURLConnection) {
        try {
            Field declaredField = httpURLConnection.getClass().getDeclaredField("delegate");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(httpURLConnection);
            Field declaredField2 = obj.getClass().getDeclaredField("client");
            declaredField2.setAccessible(true);
            Object obj2 = declaredField2.get(obj);
            if (gq.size() == 2) {
                obj2.getClass().getDeclaredMethod("setProtocols", List.class).invoke(obj2, gq);
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    @Override // com.bytedance.sdk.component.pFY.gb.pFY
    public void gb(final com.bytedance.sdk.component.pFY.gb.ax axVar) {
        com.bytedance.sdk.component.ax.gb.gb gbVar;
        Rct rct = this.gb;
        if (rct != null && (gbVar = rct.pFY) != null) {
            gbVar.kf();
        }
        this.pFY.pFY().submit(new com.bytedance.sdk.component.Ofk.ax.pFY(this.gb.Czi(), this.gb.cHk()) { // from class: com.bytedance.sdk.component.pFY.gb.gb.gb.pFY.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    pn pnVarPFY = pFY.this.pFY();
                    if (pnVarPFY == null) {
                        axVar.gb(pFY.this, new IOException("response is null"));
                    } else {
                        axVar.gb(pFY.this, pnVarPFY);
                    }
                } catch (IOException e) {
                    axVar.gb(pFY.this, e);
                }
            }
        });
    }
}
