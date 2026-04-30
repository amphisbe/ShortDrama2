package com.bytedance.sdk.component.jK.gq.ax.gb.gb;

import com.bytedance.sdk.component.jK.ax;
import com.bytedance.sdk.component.utils.LQ;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class pFY implements ax {
    private int gb;
    private gb pFY;

    @Override // com.bytedance.sdk.component.jK.gb
    /* JADX INFO: renamed from: ax, reason: merged with bridge method [inline-methods] */
    public boolean pFY(String str) {
        try {
            InputStream inputStreamGb = this.pFY.gb(str);
            boolean z = inputStreamGb != null;
            LQ.gb(inputStreamGb);
            return z;
        } catch (Throwable th) {
            try {
                th.getMessage();
                return false;
            } finally {
                LQ.gb(null);
            }
        }
    }

    @Override // com.bytedance.sdk.component.jK.gb
    /* JADX INFO: renamed from: pFY, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public byte[] gb(String str) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        Throwable th;
        InputStream inputStreamGb;
        gb gbVar = this.pFY;
        if (gbVar != null && str != null) {
            try {
                inputStreamGb = gbVar.gb(str);
                if (inputStreamGb != null) {
                    try {
                        byteArrayOutputStream = new ByteArrayOutputStream();
                    } catch (IOException unused) {
                        byteArrayOutputStream = null;
                    } catch (Throwable th2) {
                        th = th2;
                        byteArrayOutputStream = null;
                        LQ.gb(inputStreamGb);
                        LQ.gb(byteArrayOutputStream);
                        throw th;
                    }
                    try {
                        byte[] bArr = new byte[1024];
                        while (true) {
                            int i = inputStreamGb.read(bArr);
                            if (i == -1) {
                                break;
                            }
                            byteArrayOutputStream.write(bArr, 0, i);
                        }
                    } catch (IOException unused2) {
                    } catch (Throwable th3) {
                        th = th3;
                        LQ.gb(inputStreamGb);
                        LQ.gb(byteArrayOutputStream);
                        throw th;
                    }
                } else {
                    byteArrayOutputStream = null;
                }
                if (byteArrayOutputStream != null) {
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    LQ.gb(inputStreamGb);
                    LQ.gb(byteArrayOutputStream);
                    return byteArray;
                }
            } catch (IOException unused3) {
                inputStreamGb = null;
                byteArrayOutputStream = null;
            } catch (Throwable th4) {
                byteArrayOutputStream = null;
                th = th4;
                inputStreamGb = null;
            }
            LQ.gb(inputStreamGb);
            LQ.gb(byteArrayOutputStream);
        }
        return null;
    }

    public pFY(File file, long j) {
        int i = (int) j;
        this.gb = i;
        this.pFY = gb.gb(i, file);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.sdk.component.jK.ax
    public InputStream gb(String str) {
        gb gbVar = this.pFY;
        if (gbVar == null) {
            return null;
        }
        return gbVar.gb(str);
    }

    @Override // com.bytedance.sdk.component.jK.gb
    public boolean gb(String str, byte[] bArr) {
        gb gbVar = this.pFY;
        if (gbVar == null || bArr == null || str == null) {
            return false;
        }
        return gbVar.gb(str, bArr);
    }
}
