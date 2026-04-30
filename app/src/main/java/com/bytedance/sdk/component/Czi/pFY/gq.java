package com.bytedance.sdk.component.Czi.pFY;

import android.text.TextUtils;
import androidx.media3.exoplayer.rtsp.RtspHeaders;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.bytedance.sdk.component.pFY.gb.Db;
import com.bytedance.sdk.component.pFY.gb.Is;
import com.bytedance.sdk.component.pFY.gb.Rct;
import com.bytedance.sdk.component.pFY.gb.cHk;
import com.bytedance.sdk.component.pFY.gb.id;
import com.bytedance.sdk.component.pFY.gb.kf;
import com.bytedance.sdk.component.pFY.gb.pn;
import com.smartdigimkt.b0.a;
import com.smartdigimkt.o0.b;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.zip.GZIPOutputStream;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class gq extends ax {
    Db gb;

    private byte[] jK(String str) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        GZIPOutputStream gZIPOutputStream = null;
        if (str == null || str.length() == 0) {
            return null;
        }
        byte[] byteArray = new byte[0];
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream2 = new GZIPOutputStream(byteArrayOutputStream);
                try {
                    gZIPOutputStream2.write(str.getBytes(a.R1));
                    try {
                        gZIPOutputStream2.close();
                    } catch (IOException unused) {
                    }
                } catch (IOException unused2) {
                    gZIPOutputStream = gZIPOutputStream2;
                    if (gZIPOutputStream != null) {
                        try {
                            gZIPOutputStream.close();
                        } catch (IOException unused3) {
                        }
                    }
                    if (byteArrayOutputStream != null) {
                    }
                    return byteArray;
                } catch (Throwable th) {
                    th = th;
                    gZIPOutputStream = gZIPOutputStream2;
                    if (gZIPOutputStream != null) {
                        try {
                            gZIPOutputStream.close();
                        } catch (IOException unused4) {
                        }
                    }
                    if (byteArrayOutputStream == null) {
                        throw th;
                    }
                    byteArrayOutputStream.toByteArray();
                    try {
                        byteArrayOutputStream.close();
                        throw th;
                    } catch (IOException unused5) {
                        throw th;
                    }
                }
            } catch (IOException unused6) {
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException unused7) {
            byteArrayOutputStream = null;
        } catch (Throwable th3) {
            th = th3;
            byteArrayOutputStream = null;
        }
        byteArray = byteArrayOutputStream.toByteArray();
        try {
            byteArrayOutputStream.close();
        } catch (IOException unused8) {
        }
        return byteArray;
    }

    public gq(Is is) {
        super(is);
        this.gb = null;
    }

    public void gq(String str) {
        if (TextUtils.isEmpty(str)) {
            str = JsonUtils.EMPTY_JSON;
        }
        this.gb = Db.gb(id.gb("application/json; charset=utf-8"), str);
    }

    public void gb(JSONObject jSONObject) {
        String string;
        if (jSONObject != null) {
            string = jSONObject.toString();
        } else {
            string = JsonUtils.EMPTY_JSON;
        }
        this.gb = Db.gb(id.gb("application/json; charset=utf-8"), string);
    }

    public void gb(String str, byte[] bArr) {
        this.gb = Db.gb(id.gb(str), bArr);
    }

    public void gb(final com.bytedance.sdk.component.Czi.gb.gb gbVar) {
        try {
            Rct.gb gbVar2 = new Rct.gb();
            if (TextUtils.isEmpty(this.Ofk)) {
                gbVar.gb(this, new IOException("Url is Empty"));
                return;
            }
            if (!TextUtils.isEmpty(this.jK)) {
                gbVar2.gb(this.jK);
            }
            int i = this.cHk;
            if (i > 0) {
                gbVar2.gb(i);
            }
            gbVar2.pFY(this.Ofk);
            if (this.gb == null) {
                if (gbVar != null) {
                    gbVar.gb(this, new IOException("RequestBody is null, content type is not support!!"));
                }
            } else {
                gb(gbVar2);
                gbVar2.gb((Object) ax());
                this.ax.gb(gbVar2.gb(this.gb).pFY()).gb(new com.bytedance.sdk.component.pFY.gb.ax() { // from class: com.bytedance.sdk.component.Czi.pFY.gq.1
                    @Override // com.bytedance.sdk.component.pFY.gb.ax
                    public void gb(com.bytedance.sdk.component.pFY.gb.pFY pfy, IOException iOException) {
                        com.bytedance.sdk.component.Czi.gb.gb gbVar3 = gbVar;
                        if (gbVar3 != null) {
                            gbVar3.gb(gq.this, iOException);
                        }
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r0v5, types: [com.bytedance.sdk.component.pFY.gb.cHk] */
                    /* JADX WARN: Type inference failed for: r13v6, types: [com.bytedance.sdk.component.Czi.gb.gb] */
                    /* JADX WARN: Type inference failed for: r1v0 */
                    /* JADX WARN: Type inference failed for: r1v1 */
                    /* JADX WARN: Type inference failed for: r1v8 */
                    /* JADX WARN: Type inference failed for: r2v0 */
                    /* JADX WARN: Type inference failed for: r2v1, types: [com.bytedance.sdk.component.Czi.pFY] */
                    /* JADX WARN: Type inference failed for: r2v11 */
                    /* JADX WARN: Type inference failed for: r2v12, types: [int] */
                    /* JADX WARN: Type inference failed for: r2v14 */
                    /* JADX WARN: Type inference failed for: r2v15 */
                    /* JADX WARN: Type inference failed for: r2v16 */
                    /* JADX WARN: Type inference failed for: r2v17 */
                    /* JADX WARN: Type inference failed for: r2v18 */
                    /* JADX WARN: Type inference failed for: r2v5 */
                    /* JADX WARN: Type inference failed for: r2v9, types: [com.bytedance.sdk.component.Czi.pFY] */
                    /* JADX WARN: Type inference fix 'apply assigned field type' failed
                    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
                    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                     */
                    @Override // com.bytedance.sdk.component.pFY.gb.ax
                    public void gb(com.bytedance.sdk.component.pFY.gb.pFY pfy, pn pnVar) throws IOException {
                        Throwable th;
                        ?? r2;
                        ?? pfy2;
                        com.bytedance.sdk.component.Czi.gb.gb gbVar3 = gbVar;
                        if (gbVar3 != null) {
                            if (pnVar == null) {
                                gbVar3.gb(gq.this, new IOException("No response"));
                                return;
                            }
                            ?? r1 = 0;
                            IOException iOException = null;
                            try {
                                HashMap map = new HashMap();
                                ?? Czi = pnVar.Czi();
                                if (Czi != 0) {
                                    pfy2 = 0;
                                    while (pfy2 < Czi.gb()) {
                                        String strGb = Czi.gb(pfy2);
                                        String strPFY = Czi.pFY(pfy2);
                                        map.put(strGb, strPFY);
                                        if (strGb != null && strGb.equalsIgnoreCase("content-type")) {
                                            map.put("content-type", strPFY == null ? "" : strPFY.toLowerCase());
                                        }
                                        pfy2++;
                                    }
                                }
                                kf kfVarCHk = pnVar.cHk();
                                try {
                                    if (com.bytedance.sdk.component.Czi.ax.gb.gb(map)) {
                                        byte[] bArrGq = kfVarCHk.gq();
                                        com.bytedance.sdk.component.Czi.pFY pfy3 = new com.bytedance.sdk.component.Czi.pFY(pnVar.gq(), pnVar.ax(), pnVar.jK(), map, null, pnVar.pFY(), pnVar.gb());
                                        pfy3.gb(bArrGq);
                                        pfy2 = pfy3;
                                    } else if (gq.this.id) {
                                        byte[] bArrGq2 = kfVarCHk.gq();
                                        gq gqVar = gq.this;
                                        com.bytedance.sdk.component.Czi.pFY pfy4 = new com.bytedance.sdk.component.Czi.pFY(pnVar.gq(), pnVar.ax(), pnVar.jK(), map, new String(bArrGq2, gqVar.gb(gqVar.gb(kfVarCHk))), pnVar.pFY(), pnVar.gb());
                                        pfy4.gb(bArrGq2);
                                        pfy2 = pfy4;
                                    } else if (kfVarCHk != null) {
                                        pfy2 = new com.bytedance.sdk.component.Czi.pFY(pnVar.gq(), pnVar.ax(), pnVar.jK(), map, kfVarCHk.pFY(), pnVar.pFY(), pnVar.gb());
                                    } else {
                                        throw new IOException(pnVar.jK());
                                    }
                                    gq.this.gb((com.bytedance.sdk.component.Czi.pFY) pfy2, pnVar);
                                    r2 = pfy2;
                                } catch (Throwable th2) {
                                    th = th2;
                                    r1 = pfy2;
                                    r2 = r1;
                                    iOException = new IOException(th);
                                }
                            } catch (Throwable th3) {
                                th = th3;
                            }
                            if (r2 != 0) {
                                gbVar.gb(gq.this, r2);
                                return;
                            }
                            com.bytedance.sdk.component.Czi.gb.gb gbVar4 = gbVar;
                            if (gbVar4 instanceof com.bytedance.sdk.component.Czi.gb.pFY) {
                                com.bytedance.sdk.component.Czi.gb.pFY pfy5 = (com.bytedance.sdk.component.Czi.gb.pFY) gbVar4;
                                gq gqVar2 = gq.this;
                                if (iOException == null) {
                                    iOException = new IOException("Unexpected exception");
                                }
                                pfy5.gb(gqVar2, iOException, new com.bytedance.sdk.component.Czi.pFY(pnVar.gq(), pnVar.ax(), pnVar.jK(), null, null, pnVar.pFY(), pnVar.gb()));
                                return;
                            }
                            gq gqVar3 = gq.this;
                            if (iOException == null) {
                                iOException = new IOException("Unexpected exception");
                            }
                            gbVar4.gb(gqVar3, iOException);
                        }
                    }
                });
            }
        } catch (Throwable th) {
            gbVar.gb(this, new IOException(th.getMessage()));
        }
    }

    public com.bytedance.sdk.component.Czi.pFY gb() {
        com.bytedance.sdk.component.Czi.pFY pfy;
        try {
            Rct.gb gbVar = new Rct.gb();
            if (TextUtils.isEmpty(this.Ofk)) {
                return new com.bytedance.sdk.component.Czi.pFY(false, 5000, "URL_NULL_MSG", null, "URL_NULL_BODY", 1L, 1L);
            }
            gbVar.pFY(this.Ofk);
            if (this.gb == null) {
                return new com.bytedance.sdk.component.Czi.pFY(false, 5000, "BODY_NULL_MSG", null, "BODY_NULL_BODY", 1L, 1L);
            }
            gb(gbVar);
            gbVar.gb((Object) ax());
            pn pnVarPFY = this.ax.gb(gbVar.gb(this.gb).pFY()).pFY();
            if (pnVarPFY == null) {
                return null;
            }
            HashMap map = new HashMap();
            cHk chkCzi = pnVarPFY.Czi();
            if (chkCzi != null) {
                for (int i = 0; i < chkCzi.gb(); i++) {
                    String strGb = chkCzi.gb(i);
                    String strPFY = chkCzi.pFY(i);
                    map.put(strGb, strPFY);
                    if (strGb != null && strGb.equalsIgnoreCase("content-type")) {
                        map.put("content-type", strPFY == null ? "" : strPFY.toLowerCase());
                    }
                }
            }
            kf kfVarCHk = pnVarPFY.cHk();
            if (com.bytedance.sdk.component.Czi.ax.gb.gb(map)) {
                byte[] bArrGq = kfVarCHk.gq();
                pfy = new com.bytedance.sdk.component.Czi.pFY(pnVarPFY.gq(), pnVarPFY.ax(), pnVarPFY.jK(), map, null, pnVarPFY.pFY(), pnVarPFY.gb());
                pfy.gb(bArrGq);
            } else if (this.id) {
                byte[] bArrGq2 = kfVarCHk.gq();
                pfy = new com.bytedance.sdk.component.Czi.pFY(pnVarPFY.gq(), pnVarPFY.ax(), pnVarPFY.jK(), map, new String(bArrGq2, gb(gb(kfVarCHk))), pnVarPFY.pFY(), pnVarPFY.gb());
                pfy.gb(bArrGq2);
            } else if (kfVarCHk != null) {
                pfy = new com.bytedance.sdk.component.Czi.pFY(pnVarPFY.gq(), pnVarPFY.ax(), pnVarPFY.jK(), map, kfVarCHk.pFY(), pnVarPFY.pFY(), pnVarPFY.gb());
            } else {
                throw new IOException(pnVarPFY.jK());
            }
            gb(pfy, pnVarPFY);
            return pfy;
        } catch (Throwable th) {
            return new com.bytedance.sdk.component.Czi.pFY(false, 5001, th.getMessage(), null, "BODY_NULL_BODY", 1L, 1L);
        }
    }

    public void gb(String str, boolean z) {
        if (z) {
            gb("application/json; charset=utf-8", jK(str));
            pFY(RtspHeaders.CONTENT_ENCODING, b.d);
        } else {
            gq(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Charset gb(id idVar) {
        try {
            return idVar != null ? idVar.gb(com.bytedance.sdk.component.pFY.gb.pFY.id.gb) : com.bytedance.sdk.component.pFY.gb.pFY.id.gb;
        } catch (Exception unused) {
            return com.bytedance.sdk.component.pFY.gb.pFY.id.gb;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public id gb(kf kfVar) {
        try {
            return kfVar.jK();
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(com.bytedance.sdk.component.Czi.pFY pfy, pn pnVar) {
        if (pfy == null || pnVar == null) {
            return;
        }
        pfy.gb(pnVar.Ofk());
    }
}
