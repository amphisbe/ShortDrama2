package com.inmobi.media;

import android.net.Uri;
import java.io.File;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.z0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class C2508z0 implements InterfaceC2429u1 {
    public final /* synthetic */ B0 a;

    @Override // com.inmobi.media.InterfaceC2429u1
    public final void a(C2268k assetBatch, byte b) {
        Intrinsics.checkNotNullParameter(assetBatch, "assetBatch");
        B0 b0 = this.a;
        InterfaceC2513z5 interfaceC2513z5 = b0.f;
        if (interfaceC2513z5 != null) {
            String str = b0.d;
            Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p(...)");
            ((A5) interfaceC2513z5).b(str, "onAssetsFetchFailure of batch " + assetBatch);
        }
    }

    public C2508z0(B0 b0) {
        this.a = b0;
    }

    @Override // com.inmobi.media.InterfaceC2429u1
    public final void a(C2268k assetBatch) {
        String str;
        Intrinsics.checkNotNullParameter(assetBatch, "assetBatch");
        B0 b0 = this.a;
        InterfaceC2513z5 interfaceC2513z5 = b0.f;
        if (interfaceC2513z5 != null) {
            String str2 = b0.d;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            ((A5) interfaceC2513z5).a(str2, "onAssetsFetchSuccess of batch " + assetBatch);
        }
        Set set = assetBatch.h;
        for (C2252j c2252j : assetBatch.g) {
            if (!c2252j.i) {
                this.a.getClass();
                Iterator it = set.iterator();
                while (true) {
                    str = "";
                    if (!it.hasNext()) {
                        break;
                    }
                    C2487xb c2487xb = (C2487xb) it.next();
                    if (Intrinsics.areEqual(c2487xb.b, c2252j.b)) {
                        byte b = c2487xb.a;
                        if (b == 2) {
                            str = "image";
                        } else if (b == 1) {
                            str = "gif";
                        } else if (b == 0) {
                            str = "video";
                        }
                    }
                }
                Pair pair = TuplesKt.to("latency", Long.valueOf(c2252j.k));
                long length = 0;
                try {
                    String path = Uri.parse(c2252j.c).getPath();
                    if (path != null) {
                        File file = new File(path);
                        if (file.exists()) {
                            length = file.length();
                        }
                    }
                } catch (Exception unused) {
                    Intrinsics.checkNotNullExpressionValue("F4", "TAG");
                }
                Map<String, Object> mapMutableMapOf = MapsKt.mutableMapOf(pair, TuplesKt.to("size", Float.valueOf((length * 1.0f) / 1024)), TuplesKt.to("assetType", str), TuplesKt.to("networkType", L3.q()));
                String strB = this.a.c.b();
                if (strB != null) {
                    mapMutableMapOf.put("adType", strB);
                }
                this.a.b.b("AssetDownloaded", mapMutableMapOf);
            }
        }
        B0 b02 = this.a;
        InterfaceC2513z5 interfaceC2513z52 = b02.f;
        if (interfaceC2513z52 != null) {
            String str3 = b02.d;
            StringBuilder sbA = H6.a(str3, "access$getTAG$p(...)", "Notifying ad unit with placement ID (");
            sbA.append(this.a.c);
            sbA.append(')');
            ((A5) interfaceC2513z52).a(str3, sbA.toString());
        }
    }
}
