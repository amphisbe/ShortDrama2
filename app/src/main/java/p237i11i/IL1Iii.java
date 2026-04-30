package p237i11i;

import com.danikula.videocache.ProxyCacheException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public interface IL1Iii {
    void IL1Iii(byte[] bArr, int i) throws ProxyCacheException;

    int ILil(byte[] bArr, long j, int i) throws ProxyCacheException;

    long available() throws ProxyCacheException;

    void close() throws ProxyCacheException;

    void complete() throws ProxyCacheException;

    boolean isCompleted();
}
