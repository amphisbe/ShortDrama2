package com.bytedance.sdk.openadsdk.Czi;

import android.util.Pair;
import com.bykv.vk.openvk.preload.geckox.buffer.stream.BufferOutputStream;
import com.bykv.vk.openvk.preload.geckox.net.INetWork;
import com.bykv.vk.openvk.preload.geckox.net.Response;
import com.bykv.vk.openvk.preload.geckox.utils.CloseableUtils;
import com.bytedance.sdk.component.pFY.gb.Db;
import com.bytedance.sdk.component.pFY.gb.Is;
import com.bytedance.sdk.component.pFY.gb.Rct;
import com.bytedance.sdk.component.pFY.gb.ax;
import com.bytedance.sdk.component.pFY.gb.cHk;
import com.bytedance.sdk.component.pFY.gb.id;
import com.bytedance.sdk.component.pFY.gb.jK;
import com.bytedance.sdk.component.pFY.gb.pn;
import java.io.BufferedInputStream;
import java.io.Closeable;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class gb implements INetWork {
    protected Is gb;
    protected Is pFY;

    @Override // com.bykv.vk.openvk.preload.geckox.net.INetWork
    public Response doPost(String str, List<Pair<String, String>> list) throws Exception {
        jK.gb gbVar = new jK.gb();
        if (list != null) {
            for (Pair<String, String> pair : list) {
                gbVar.gb((String) pair.first, (String) pair.second);
            }
        }
        pn pnVarPFY = this.gb.gb(new Rct.gb().pFY(str).gb((Db) gbVar.gb()).gb("gecko").pFY()).pFY();
        return new Response(gb(pnVarPFY.Czi()), pnVarPFY.ax() == 200 ? pnVarPFY.cHk().pFY() : null, pnVarPFY.ax(), pnVarPFY.jK());
    }

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0044: MOVE (r7 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]) (LINE:69), block:B:12:0x0044 */
    @Override // com.bykv.vk.openvk.preload.geckox.net.INetWork
    public void downloadFile(String str, long j, BufferOutputStream bufferOutputStream) throws Exception {
        Exception e;
        Closeable closeable;
        Closeable closeable2 = null;
        int i = 0;
        try {
            try {
                try {
                    pn pnVarPFY = this.pFY.gb(new Rct.gb().gb().gb("gecko").pFY(str).pFY()).pFY();
                    int iAx = pnVarPFY.ax();
                    try {
                        BufferedInputStream bufferedInputStream = new BufferedInputStream(pnVarPFY.cHk().ax());
                        try {
                            byte[] bArr = new byte[2048];
                            while (true) {
                                int i2 = bufferedInputStream.read(bArr, 0, 2048);
                                if (i2 == -1) {
                                    CloseableUtils.close(bufferedInputStream);
                                    return;
                                }
                                bufferOutputStream.write(bArr, 0, i2);
                            }
                        } catch (Exception e2) {
                            e = e2;
                            i = iAx;
                            throw new RuntimeException("downloadFile failed, code: " + i + ", url:" + str + ", caused by:" + e.getMessage(), e);
                        }
                    } catch (Exception e3) {
                        e = e3;
                    }
                } catch (Throwable th) {
                    th = th;
                    CloseableUtils.close(closeable2);
                    throw th;
                }
            } catch (Exception e4) {
                e = e4;
            }
        } catch (Throwable th2) {
            th = th2;
            closeable2 = closeable;
            CloseableUtils.close(closeable2);
            throw th;
        }
    }

    private Map<String, String> gb(cHk chk) {
        if (chk == null) {
            return null;
        }
        HashMap map = new HashMap();
        for (int i = 0; i < chk.gb(); i++) {
            map.put(chk.gb(i), chk.pFY(i));
        }
        return map;
    }

    @Override // com.bykv.vk.openvk.preload.geckox.net.INetWork
    public Response doGet(String str) throws Exception {
        pn pnVarPFY = this.gb.gb(new Rct.gb().gb().pFY(str).gb("gecko").pFY()).pFY();
        return new Response(gb(pnVarPFY.Czi()), pnVarPFY.ax() == 200 ? pnVarPFY.cHk().pFY() : null, pnVarPFY.ax(), pnVarPFY.jK());
    }

    @Override // com.bykv.vk.openvk.preload.geckox.net.INetWork
    public void syncDoGet(final String str) {
        this.gb.gb(new Rct.gb().gb().pFY(str).gb("gecko").pFY()).gb(new ax() { // from class: com.bytedance.sdk.openadsdk.Czi.gb.1
            @Override // com.bytedance.sdk.component.pFY.gb.ax
            public void gb(com.bytedance.sdk.component.pFY.gb.pFY pfy, pn pnVar) throws IOException {
            }

            @Override // com.bytedance.sdk.component.pFY.gb.ax
            public void gb(com.bytedance.sdk.component.pFY.gb.pFY pfy, IOException iOException) {
            }
        });
    }

    public gb() {
        Is.gb gbVar = new Is.gb();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        this.gb = gbVar.gb(10L, timeUnit).pFY(10L, timeUnit).ax(10L, timeUnit).gb();
        this.pFY = new Is.gb().gb(10L, timeUnit).pFY(30L, timeUnit).ax(30L, timeUnit).gb();
    }

    @Override // com.bykv.vk.openvk.preload.geckox.net.INetWork
    public Response doPost(String str, String str2) throws Exception {
        pn pnVarPFY = this.gb.gb(new Rct.gb().pFY(str).gb(Db.gb(id.gb("application/json; charset=utf-8"), str2)).gb("gecko").pFY()).pFY();
        return new Response(gb(pnVarPFY.Czi()), pnVarPFY.ax() == 200 ? pnVarPFY.cHk().pFY() : null, pnVarPFY.ax(), pnVarPFY.jK());
    }
}
