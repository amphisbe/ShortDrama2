package com.mbridge.msdk.thrid.okhttp.internal.http;

import androidx.media3.exoplayer.rtsp.RtspHeaders;
import com.mbridge.msdk.thrid.okhttp.r;
import com.mbridge.msdk.thrid.okhttp.w;
import com.mbridge.msdk.thrid.okhttp.x;
import com.mbridge.msdk.thrid.okhttp.y;
import com.mbridge.msdk.thrid.okio.l;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class a implements r {
    private final com.mbridge.msdk.thrid.okhttp.k a;

    @Override // com.mbridge.msdk.thrid.okhttp.r
    public y a(r.a aVar) throws IOException {
        w wVarD = aVar.d();
        w.a aVarF = wVarD.f();
        x xVarA = wVarD.a();
        if (xVarA != null) {
            xVarA.b();
            long jA = xVarA.a();
            if (jA != -1) {
                aVarF.b(RtspHeaders.CONTENT_LENGTH, Long.toString(jA));
                aVarF.a("Transfer-Encoding");
            } else {
                aVarF.b("Transfer-Encoding", "chunked");
                aVarF.a(RtspHeaders.CONTENT_LENGTH);
            }
        }
        boolean z = false;
        if (wVarD.a("Host") == null) {
            aVarF.b("Host", com.mbridge.msdk.thrid.okhttp.internal.c.a(wVarD.g(), false));
        }
        if (wVarD.a(RtspHeaders.CONNECTION) == null) {
            aVarF.b(RtspHeaders.CONNECTION, com.smartdigimkt.o0.b.c);
        }
        if (wVarD.a("Accept-Encoding") == null && wVarD.a("Range") == null) {
            aVarF.b("Accept-Encoding", com.smartdigimkt.o0.b.d);
            z = true;
        }
        List<com.mbridge.msdk.thrid.okhttp.j> listA = this.a.a(wVarD.g());
        if (!listA.isEmpty()) {
            aVarF.b("Cookie", a(listA));
        }
        if (wVarD.a("User-Agent") == null) {
            aVarF.b("User-Agent", com.mbridge.msdk.thrid.okhttp.internal.d.a());
        }
        y yVarA = aVar.a(aVarF.a());
        e.a(this.a, wVarD.g(), yVarA.m());
        y.a aVarA = yVarA.o().a(wVarD);
        if (z && com.smartdigimkt.o0.b.d.equalsIgnoreCase(yVarA.b(RtspHeaders.CONTENT_ENCODING)) && e.b(yVarA)) {
            com.mbridge.msdk.thrid.okio.j jVar = new com.mbridge.msdk.thrid.okio.j(yVarA.d().k());
            aVarA.a(yVarA.m().a().b(RtspHeaders.CONTENT_ENCODING).b(RtspHeaders.CONTENT_LENGTH).a());
            aVarA.a(new h(yVarA.b("Content-Type"), -1L, l.a(jVar)));
        }
        return aVarA.a();
    }

    public a(com.mbridge.msdk.thrid.okhttp.k kVar) {
        this.a = kVar;
    }

    private String a(List<com.mbridge.msdk.thrid.okhttp.j> list) {
        StringBuilder sb = new StringBuilder();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                sb.append("; ");
            }
            com.mbridge.msdk.thrid.okhttp.j jVar = list.get(i);
            sb.append(jVar.a());
            sb.append('=');
            sb.append(jVar.b());
        }
        return sb.toString();
    }
}
