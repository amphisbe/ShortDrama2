package com.bytedance.sdk.component.Czi.pFY;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.component.pFY.gb.Czi;
import com.bytedance.sdk.component.pFY.gb.Is;
import com.bytedance.sdk.component.pFY.gb.Rct;
import com.bytedance.sdk.component.pFY.gb.cHk;
import com.bytedance.sdk.component.pFY.gb.gb;
import com.bytedance.sdk.component.pFY.gb.kf;
import com.bytedance.sdk.component.pFY.gb.pn;
import java.io.IOException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class pFY extends ax {
    public static final com.bytedance.sdk.component.pFY.gb.gb gb = new gb.C0229gb().gb().pFY();
    public static final com.bytedance.sdk.component.pFY.gb.gb pFY = new gb.C0229gb().pFY();
    private boolean Is;
    private com.bytedance.sdk.component.pFY.gb.gb LQ;
    private Map<String, String> Rct;

    public void gb(boolean z) {
        this.Is = z;
    }

    public void gb(final com.bytedance.sdk.component.Czi.gb.gb gbVar) {
        try {
            Rct.gb gbVar2 = new Rct.gb();
            if (this.Is) {
                gbVar2.pFY(this.Ofk);
            } else {
                Czi.gb gbVar3 = new Czi.gb();
                Uri uri = Uri.parse(this.Ofk);
                gbVar3.gb(uri.getScheme());
                gbVar3.pFY(uri.getHost());
                String encodedPath = uri.getEncodedPath();
                if (!TextUtils.isEmpty(encodedPath)) {
                    if (encodedPath.startsWith("/")) {
                        encodedPath = encodedPath.substring(1);
                    }
                    gbVar3.ax(encodedPath);
                }
                Set<String> queryParameterNames = uri.getQueryParameterNames();
                if (queryParameterNames != null && queryParameterNames.size() > 0) {
                    for (String str : queryParameterNames) {
                        this.Rct.put(str, uri.getQueryParameter(str));
                    }
                }
                for (Map.Entry<String, String> entry : this.Rct.entrySet()) {
                    String key = entry.getKey();
                    String value = entry.getValue();
                    if (!TextUtils.isEmpty(key)) {
                        String strEncode = URLEncoder.encode(key, "UTF-8");
                        if (value == null) {
                            value = "";
                        }
                        gbVar3.gb(strEncode, URLEncoder.encode(value, "UTF-8"));
                    }
                }
                gbVar2.gb(gbVar3.pFY());
            }
            gb(gbVar2);
            gbVar2.gb(this.LQ);
            gbVar2.gb((Object) ax());
            if (!TextUtils.isEmpty(this.jK)) {
                gbVar2.gb(this.jK);
            }
            int i = this.cHk;
            if (i > 0) {
                gbVar2.gb(i);
            }
            this.ax.gb(gbVar2.gb().pFY()).gb(new com.bytedance.sdk.component.pFY.gb.ax() { // from class: com.bytedance.sdk.component.Czi.pFY.pFY.1
                @Override // com.bytedance.sdk.component.pFY.gb.ax
                public void gb(com.bytedance.sdk.component.pFY.gb.pFY pfy, IOException iOException) {
                    com.bytedance.sdk.component.Czi.gb.gb gbVar4 = gbVar;
                    if (gbVar4 != null) {
                        gbVar4.gb(pFY.this, iOException);
                    }
                }

                @Override // com.bytedance.sdk.component.pFY.gb.ax
                public void gb(com.bytedance.sdk.component.pFY.gb.pFY pfy, pn pnVar) throws IOException {
                    String strPFY;
                    if (gbVar != null) {
                        HashMap map = new HashMap();
                        if (pnVar != null) {
                            cHk chkCzi = pnVar.Czi();
                            if (chkCzi != null) {
                                for (int i2 = 0; i2 < chkCzi.gb(); i2++) {
                                    map.put(chkCzi.gb(i2), chkCzi.pFY(i2));
                                }
                            }
                            kf kfVarCHk = pnVar.cHk();
                            if (kfVarCHk == null) {
                                strPFY = "";
                            } else {
                                strPFY = kfVarCHk.pFY();
                            }
                            gbVar.gb(pFY.this, new com.bytedance.sdk.component.Czi.pFY(pnVar.gq(), pnVar.ax(), pnVar.jK(), map, strPFY, pnVar.pFY(), pnVar.gb()));
                        }
                    }
                }
            });
        } catch (Throwable th) {
            if (gbVar != null) {
                gbVar.gb(this, new IOException(th.getMessage()));
            }
        }
    }

    public pFY(Is is) {
        super(is);
        this.LQ = gb;
        this.Is = false;
        this.Rct = new HashMap();
    }

    public com.bytedance.sdk.component.Czi.pFY gb() {
        try {
            Rct.gb gbVar = new Rct.gb();
            if (this.Is) {
                gbVar.pFY(this.Ofk);
            } else {
                Czi.gb gbVar2 = new Czi.gb();
                Uri uri = Uri.parse(this.Ofk);
                gbVar2.gb(uri.getScheme());
                gbVar2.pFY(uri.getHost());
                String encodedPath = uri.getEncodedPath();
                if (!TextUtils.isEmpty(encodedPath)) {
                    if (encodedPath.startsWith("/")) {
                        encodedPath = encodedPath.substring(1);
                    }
                    gbVar2.ax(encodedPath);
                }
                Set<String> queryParameterNames = uri.getQueryParameterNames();
                if (queryParameterNames != null && queryParameterNames.size() > 0) {
                    for (String str : queryParameterNames) {
                        this.Rct.put(str, uri.getQueryParameter(str));
                    }
                }
                for (Map.Entry<String, String> entry : this.Rct.entrySet()) {
                    String key = entry.getKey();
                    String value = entry.getValue();
                    if (!TextUtils.isEmpty(key)) {
                        String strEncode = URLEncoder.encode(key, "UTF-8");
                        if (value == null) {
                            value = "";
                        }
                        gbVar2.gb(strEncode, URLEncoder.encode(value, "UTF-8"));
                    }
                }
                gbVar.gb(gbVar2.pFY());
            }
            gb(gbVar);
            gbVar.gb(this.LQ);
            gbVar.gb((Object) ax());
            pn pnVarPFY = this.ax.gb(gbVar.gb().pFY()).pFY();
            if (pnVarPFY == null) {
                return null;
            }
            HashMap map = new HashMap();
            cHk chkCzi = pnVarPFY.Czi();
            if (chkCzi != null) {
                for (int i = 0; i < chkCzi.gb(); i++) {
                    map.put(chkCzi.gb(i), chkCzi.pFY(i));
                }
            }
            kf kfVarCHk = pnVarPFY.cHk();
            return new com.bytedance.sdk.component.Czi.pFY(pnVarPFY.gq(), pnVarPFY.ax(), pnVarPFY.jK(), map, kfVarCHk != null ? kfVarCHk.pFY() : "", pnVarPFY.pFY(), pnVarPFY.gb());
        } catch (Throwable unused) {
            return null;
        }
    }
}
