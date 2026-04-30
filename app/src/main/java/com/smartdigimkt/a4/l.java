package com.smartdigimkt.a4;

import android.media.DeniedByServerException;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaDrm;
import android.media.MediaDrmException;
import android.media.NotProvisionedException;
import android.media.UnsupportedSchemeException;
import android.os.Handler;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.smartdigimkt.a4.j;
import com.smartdigimkt.p4.f0;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class l implements j<k> {
    private static final String i = "cenc";
    private final UUID g;
    private final MediaDrm h;

    public class a implements MediaDrm.OnEventListener {
        final /* synthetic */ j.f a;

        public a(j.f fVar) {
            this.a = fVar;
        }

        @Override // android.media.MediaDrm.OnEventListener
        public void onEvent(@NonNull MediaDrm mediaDrm, @Nullable byte[] bArr, int i, int i2, byte[] bArr2) {
            this.a.a(l.this, bArr, i, i2, bArr2);
        }
    }

    public class b implements MediaDrm.OnKeyStatusChangeListener {
        final /* synthetic */ j.g a;

        public b(j.g gVar) {
            this.a = gVar;
        }

        @Override // android.media.MediaDrm.OnKeyStatusChangeListener
        public void onKeyStatusChange(@NonNull MediaDrm mediaDrm, @NonNull byte[] bArr, @NonNull List<MediaDrm.KeyStatus> list, boolean z) {
            ArrayList arrayList = new ArrayList();
            for (MediaDrm.KeyStatus keyStatus : list) {
                arrayList.add(new j.b(keyStatus.getStatusCode(), keyStatus.getKeyId()));
            }
            this.a.a(l.this, bArr, arrayList, z);
        }
    }

    public static l a(UUID uuid) throws o {
        try {
            return new l(uuid);
        } catch (Exception e) {
            throw new o(2, e);
        }
    }

    @Override // com.smartdigimkt.a4.j
    public byte[] b() throws MediaDrmException {
        return this.h.openSession();
    }

    private static boolean c() {
        return "ASUS_Z00AD".equals(f0.d);
    }

    @Override // com.smartdigimkt.a4.j
    public void b(byte[] bArr) {
        this.h.closeSession(bArr);
    }

    @Override // com.smartdigimkt.a4.j
    public void d(byte[] bArr) throws DeniedByServerException {
        this.h.provideProvisionResponse(bArr);
    }

    @Override // com.smartdigimkt.a4.j
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public k c(byte[] bArr) throws MediaCryptoException {
        return new k(new MediaCrypto(this.g, bArr), f0.a < 21 && com.smartdigimkt.w3.b.k1.equals(this.g) && "L3".equals(b("securityLevel")));
    }

    @Override // com.smartdigimkt.a4.j
    public void release() {
        this.h.release();
    }

    private l(UUID uuid) throws UnsupportedSchemeException {
        com.smartdigimkt.p4.a.a(uuid);
        UUID uuid2 = com.smartdigimkt.w3.b.f29318i1;
        com.smartdigimkt.p4.a.a(!uuid2.equals(uuid), "Use C.CLEARKEY_UUID instead");
        if (f0.a < 27 && com.smartdigimkt.w3.b.j1.equals(uuid)) {
            uuid = uuid2;
        }
        this.g = uuid;
        MediaDrm mediaDrm = new MediaDrm(uuid);
        this.h = mediaDrm;
        if (com.smartdigimkt.w3.b.k1.equals(uuid) && c()) {
            mediaDrm.setPropertyString("securityLevel", "L3");
        }
    }

    @Override // com.smartdigimkt.a4.j
    public void a(j.f<? super k> fVar) {
        this.h.setOnEventListener(fVar == null ? null : new a(fVar));
    }

    @Override // com.smartdigimkt.a4.j
    public byte[] b(byte[] bArr, byte[] bArr2) throws DeniedByServerException, NotProvisionedException {
        if (com.smartdigimkt.w3.b.j1.equals(this.g)) {
            bArr2 = com.smartdigimkt.a4.a.b(bArr2);
        }
        return this.h.provideKeyResponse(bArr, bArr2);
    }

    @Override // com.smartdigimkt.a4.j
    public void a(j.g<? super k> gVar) {
        if (f0.a >= 23) {
            this.h.setOnKeyStatusChangeListener(gVar == null ? null : new b(gVar), (Handler) null);
            return;
        }
        throw new UnsupportedOperationException();
    }

    @Override // com.smartdigimkt.a4.j
    public String b(String str) {
        return this.h.getPropertyString(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003e  */
    @Override // com.smartdigimkt.a4.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.smartdigimkt.a4.j.d a(byte[] r9, byte[] r10, java.lang.String r11, int r12, java.util.HashMap<java.lang.String, java.lang.String> r13) throws android.media.NotProvisionedException {
        /*
            r8 = this;
            int r0 = com.smartdigimkt.p4.f0.a
            r1 = 21
            if (r0 >= r1) goto L10
            java.util.UUID r1 = com.smartdigimkt.w3.b.k1
            java.util.UUID r2 = r8.g
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L3e
        L10:
            java.util.UUID r1 = com.smartdigimkt.w3.b.f29319l1
            java.util.UUID r2 = r8.g
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L49
            java.lang.String r1 = com.smartdigimkt.p4.f0.c
            java.lang.String r2 = "Amazon"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L49
            java.lang.String r1 = com.smartdigimkt.p4.f0.d
            java.lang.String r2 = "AFTB"
            boolean r2 = r2.equals(r1)
            if (r2 != 0) goto L3e
            java.lang.String r2 = "AFTS"
            boolean r2 = r2.equals(r1)
            if (r2 != 0) goto L3e
            java.lang.String r2 = "AFTM"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L49
        L3e:
            java.util.UUID r1 = r8.g
            byte[] r1 = com.smartdigimkt.c4.h.a(r10, r1)
            if (r1 != 0) goto L47
            goto L49
        L47:
            r4 = r1
            goto L4a
        L49:
            r4 = r10
        L4a:
            r10 = 26
            if (r0 >= r10) goto L6a
            java.util.UUID r10 = com.smartdigimkt.w3.b.j1
            java.util.UUID r0 = r8.g
            boolean r10 = r10.equals(r0)
            if (r10 == 0) goto L6a
            java.lang.String r10 = "video/mp4"
            boolean r10 = r10.equals(r11)
            if (r10 != 0) goto L68
            java.lang.String r10 = "audio/mp4"
            boolean r10 = r10.equals(r11)
            if (r10 == 0) goto L6a
        L68:
            java.lang.String r11 = "cenc"
        L6a:
            r5 = r11
            android.media.MediaDrm r2 = r8.h
            r3 = r9
            r6 = r12
            r7 = r13
            android.media.MediaDrm$KeyRequest r9 = r2.getKeyRequest(r3, r4, r5, r6, r7)
            byte[] r10 = r9.getData()
            java.util.UUID r11 = com.smartdigimkt.w3.b.j1
            java.util.UUID r12 = r8.g
            boolean r11 = r11.equals(r12)
            if (r11 == 0) goto L86
            byte[] r10 = com.smartdigimkt.a4.a.a(r10)
        L86:
            com.smartdigimkt.a4.j$a r11 = new com.smartdigimkt.a4.j$a
            java.lang.String r9 = r9.getDefaultUrl()
            r11.<init>(r10, r9)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.a4.l.a(byte[], byte[], java.lang.String, int, java.util.HashMap):com.smartdigimkt.a4.j$d");
    }

    @Override // com.smartdigimkt.a4.j
    public j.h a() {
        MediaDrm.ProvisionRequest provisionRequest = this.h.getProvisionRequest();
        return new j.c(provisionRequest.getData(), provisionRequest.getDefaultUrl());
    }

    @Override // com.smartdigimkt.a4.j
    public Map<String, String> a(byte[] bArr) {
        return this.h.queryKeyStatus(bArr);
    }

    @Override // com.smartdigimkt.a4.j
    public void a(byte[] bArr, byte[] bArr2) {
        this.h.restoreKeys(bArr, bArr2);
    }

    @Override // com.smartdigimkt.a4.j
    public byte[] a(String str) {
        return this.h.getPropertyByteArray(str);
    }

    @Override // com.smartdigimkt.a4.j
    public void a(String str, String str2) {
        this.h.setPropertyString(str, str2);
    }

    @Override // com.smartdigimkt.a4.j
    public void a(String str, byte[] bArr) {
        this.h.setPropertyByteArray(str, bArr);
    }
}
