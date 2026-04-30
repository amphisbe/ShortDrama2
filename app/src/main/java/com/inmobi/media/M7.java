package com.inmobi.media;

import android.content.Context;
import android.content.Intent;
import android.util.SparseArray;
import com.facebook.share.internal.ShareConstants;
import com.inmobi.ads.rendering.InMobiAdActivity;
import com.inmobi.commons.core.configs.AdConfig;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class M7 extends G1 {
    public final /* synthetic */ T7 d;
    public final /* synthetic */ T7 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M7(T7 t7, T7 t72) {
        super(t7);
        this.d = t7;
        this.e = t72;
    }

    @Override // com.inmobi.media.G1
    public final void a() {
        JSONObject jSONObjectE;
        T7 t7 = this.d;
        if (t7.C == null) {
            InterfaceC2513z5 interfaceC2513z5 = t7.j;
            if (interfaceC2513z5 != null) {
                String TAG = t7.m;
                Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                ((A5) interfaceC2513z5).c(TAG, "prepareFullscreenContainer");
            }
            C2357p8 c2357p8 = t7.b;
            JSONArray jSONArray = c2357p8.f;
            if (jSONArray != null && !B2.a(jSONArray) && (jSONObjectE = c2357p8.e()) != null) {
                byte b = t7.a;
                C2357p8 dataModel = new C2357p8(b, jSONObjectE, c2357p8, b == 0, t7.s, t7.j);
                dataModel.q = c2357p8.q;
                Context context = (Context) t7.x.get();
                if (dataModel.f() && context != null) {
                    String adImpressionId = t7.getImpressionId();
                    Set set = t7.d;
                    AdConfig adConfig = t7.s;
                    long j = t7.e;
                    boolean z = t7.f;
                    String creativeId = t7.getCreativeId();
                    S6 s6 = t7.i;
                    InterfaceC2513z5 interfaceC2513z52 = t7.j;
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(dataModel, "dataModel");
                    Intrinsics.checkNotNullParameter(adImpressionId, "adImpressionId");
                    Intrinsics.checkNotNullParameter(adConfig, "adConfig");
                    Intrinsics.checkNotNullParameter(creativeId, "creativeId");
                    T7 c2114a9 = dataModel.c().contains(ShareConstants.VIDEO_URL) ? new C2114a9(context, (byte) 0, dataModel, adImpressionId, set, adConfig, j, z, creativeId, null, s6, interfaceC2513z52) : new T7(context, (byte) 0, dataModel, adImpressionId, set, adConfig, j, z, creativeId, null, s6, interfaceC2513z52);
                    t7.C = c2114a9;
                    c2114a9.v = t7;
                    P0 p0 = t7.w;
                    if (p0 != null) {
                        c2114a9.w = p0;
                    }
                }
            }
        }
        T7 container = this.d.C;
        if (container != null) {
            SparseArray sparseArray = InMobiAdActivity.k;
            Intrinsics.checkNotNullParameter(container, "container");
            int iHashCode = container.hashCode();
            InMobiAdActivity.k.put(iHashCode, container);
            Intent intent = new Intent((Context) this.d.x.get(), (Class<?>) InMobiAdActivity.class);
            intent.putExtra("com.inmobi.ads.rendering.InMobiAdActivity.EXTRA_AD_CONTAINER_INDEX", iHashCode);
            intent.putExtra("com.inmobi.ads.rendering.InMobiAdActivity.EXTRA_AD_ACTIVITY_TYPE", 102);
            intent.putExtra("com.inmobi.ads.rendering.InMobiAdActivity.EXTRA_AD_ACTIVITY_IS_FULL_SCREEN", true);
            intent.putExtra("com.inmobi.ads.rendering.InMobiAdActivity.EXTRA_AD_CONTAINER_TYPE", 201);
            Context context2 = (Context) this.d.x.get();
            T7 t72 = this.d;
            if (t72.D) {
                t72.G = intent;
            } else if (context2 != null) {
                Uc.a.a(context2, intent);
            }
        }
    }

    @Override // com.inmobi.media.G1
    public final void c() {
        super.c();
        P0 p0 = this.e.w;
        if (p0 != null) {
            p0.c();
        }
    }
}
