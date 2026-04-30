package com.bytedance.sdk.component.jK.ax.gb.gb;

import com.bytedance.sdk.component.jK.ax.gb.gb.gb;
import com.bytedance.sdk.component.utils.LQ;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class pFY implements com.bytedance.sdk.component.jK.ax {
    private long gb;
    private gb pFY;

    @Override // com.bytedance.sdk.component.jK.gb
    /* JADX INFO: renamed from: ax, reason: merged with bridge method [inline-methods] */
    public boolean pFY(String str) {
        try {
            try {
                gb.ax axVarGb = this.pFY.gb(str);
                boolean z = axVarGb != null;
                LQ.gb(axVarGb);
                return z;
            } catch (IOException e) {
                e.getMessage();
                LQ.gb(null);
                return false;
            }
        } catch (Throwable th) {
            LQ.gb(null);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.io.Closeable, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    @Override // com.bytedance.sdk.component.jK.gb
    /* JADX INFO: renamed from: pFY, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public byte[] gb(String str) throws Throwable {
        Closeable closeable;
        ?? r7;
        ByteArrayOutputStream byteArrayOutputStream;
        gb gbVar = this.pFY;
        ?? r1 = 0;
        if (gbVar != null) {
            try {
                if (str != 0) {
                    try {
                        gb.ax axVarGb = gbVar.gb((String) str);
                        if (axVarGb == null) {
                            LQ.gb(null);
                            LQ.gb(null);
                            return null;
                        }
                        str = axVarGb.gb(0);
                        if (str != 0) {
                            try {
                                byteArrayOutputStream = new ByteArrayOutputStream();
                                try {
                                    byte[] bArr = new byte[1024];
                                    while (true) {
                                        int i = str.read(bArr);
                                        if (i == -1) {
                                            break;
                                        }
                                        byteArrayOutputStream.write(bArr, 0, i);
                                    }
                                } catch (IOException e) {
                                    e = e;
                                    r7 = str;
                                }
                            } catch (IOException e2) {
                                e = e2;
                                byteArrayOutputStream = null;
                                r7 = str;
                            } catch (Throwable th) {
                                th = th;
                                closeable = null;
                                r1 = str;
                                LQ.gb(r1);
                                LQ.gb(closeable);
                                throw th;
                            }
                        } else {
                            byteArrayOutputStream = null;
                        }
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        LQ.gb(str);
                        LQ.gb(byteArrayOutputStream);
                        return byteArray;
                    } catch (IOException e3) {
                        e = e3;
                        r7 = 0;
                        byteArrayOutputStream = null;
                    } catch (Throwable th2) {
                        th = th2;
                        closeable = null;
                        LQ.gb(r1);
                        LQ.gb(closeable);
                        throw th;
                    }
                    e.toString();
                    LQ.gb(r7);
                    LQ.gb(byteArrayOutputStream);
                    return null;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
        return null;
    }

    public pFY(File file, long j, ExecutorService executorService) {
        this.gb = j;
        try {
            this.pFY = gb.gb(file, 20210302, 1, j, executorService);
        } catch (IOException e) {
            e.toString();
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.sdk.component.jK.ax
    public InputStream gb(String str) throws Throwable {
        gb gbVar = this.pFY;
        if (gbVar == null) {
            return null;
        }
        try {
            gb.ax axVarGb = gbVar.gb(str);
            if (axVarGb != null) {
                return axVarGb.gb(0);
            }
        } catch (IOException e) {
            e.getMessage();
        }
        return null;
    }

    @Override // com.bytedance.sdk.component.jK.gb
    public boolean gb(String str, byte[] bArr) throws Throwable {
        OutputStream outputStream;
        gb gbVar = this.pFY;
        if (gbVar == null || bArr == null || str == null) {
            return false;
        }
        OutputStream outputStreamGb = null;
        outputStreamGb = null;
        gb.C0224gb c0224gb = null;
        try {
            try {
                gb.C0224gb c0224gbPFY = gbVar.pFY(str);
                if (c0224gbPFY == null) {
                    LQ.gb(null);
                    return false;
                }
                try {
                    outputStreamGb = c0224gbPFY.gb(0);
                    if (outputStreamGb == gb.ax) {
                        LQ.gb(outputStreamGb);
                        return false;
                    }
                    outputStreamGb.write(bArr);
                    c0224gbPFY.gb();
                    this.pFY.gb();
                    LQ.gb(outputStreamGb);
                    return true;
                } catch (IOException e) {
                    e = e;
                    OutputStream outputStream2 = outputStreamGb;
                    c0224gb = c0224gbPFY;
                    outputStream = outputStream2;
                    try {
                        e.toString();
                        if (c0224gb != null) {
                            try {
                                c0224gb.pFY();
                            } catch (IOException unused) {
                            }
                        }
                        LQ.gb(outputStream);
                        return false;
                    } catch (Throwable th) {
                        outputStreamGb = outputStream;
                        th = th;
                    }
                }
            } catch (IOException e2) {
                e = e2;
                outputStream = null;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        LQ.gb(outputStreamGb);
        throw th;
    }
}
