package com.bykv.vk.openvk.gb.gb.pFY.gb;

import android.content.Context;
import android.media.MediaDataSource;
import android.text.TextUtils;
import com.bykv.vk.openvk.gb.gb.gb.ax.ax;
import com.bykv.vk.openvk.gb.gb.pFY.gb.gb.pFY;
import java.io.IOException;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class gb extends MediaDataSource implements AutoCloseable {
    public static final ConcurrentHashMap<String, gb> gb = new ConcurrentHashMap<>();
    private long ax = -2147483648L;
    private final Context gq;
    private final ax jK;
    private final com.bykv.vk.openvk.gb.gb.pFY.gb.gb.ax pFY;

    public ax gb() {
        return this.jK;
    }

    public static gb gb(Context context, ax axVar) {
        gb gbVar = new gb(context, axVar);
        gb.put(axVar.ZMn(), gbVar);
        return gbVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.jK.YM();
        com.bykv.vk.openvk.gb.gb.pFY.gb.gb.ax axVar = this.pFY;
        if (axVar != null) {
            axVar.pFY();
        }
        gb.remove(this.jK.ZMn());
    }

    @Override // android.media.MediaDataSource
    public long getSize() throws IOException {
        if (this.ax == -2147483648L) {
            if (this.gq == null || TextUtils.isEmpty(this.jK.YM())) {
                return -1L;
            }
            this.ax = this.pFY.ax();
        }
        return this.ax;
    }

    @Override // android.media.MediaDataSource
    public int readAt(long j, byte[] bArr, int i, int i2) throws IOException {
        int iGb = this.pFY.gb(j, bArr, i, i2);
        int length = bArr.length;
        Objects.toString(Thread.currentThread());
        return iGb;
    }

    public gb(Context context, ax axVar) {
        this.gq = context;
        this.jK = axVar;
        this.pFY = new pFY(context, axVar);
    }
}
