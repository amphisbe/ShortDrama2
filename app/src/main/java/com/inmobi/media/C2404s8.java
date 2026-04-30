package com.inmobi.media;

import android.os.Build;
import com.inmobi.media.C2404s8;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.inmobi.media.s8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class C2404s8 extends C2164d8 {
    public final String x;
    public final Lazy y;

    public /* synthetic */ C2404s8(String str, String str2, C2181e8 c2181e8, String str3, String str4, JSONObject jSONObject) {
        this(str, str2, c2181e8, str3, new ArrayList(), str4, jSONObject);
    }

    public static final I4 a(C2404s8 c2404s8, String str) {
        c2404s8.getClass();
        return Build.VERSION.SDK_INT < 28 ? new J4(str) : new X0(str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2404s8(String assetId, String assetName, C2181e8 assetStyle, final String url, List trackers, final String interactionMode, final JSONObject jSONObject) {
        super(assetId, assetName, "GIF", assetStyle, trackers);
        Intrinsics.checkNotNullParameter(assetId, "assetId");
        Intrinsics.checkNotNullParameter(assetName, "assetName");
        Intrinsics.checkNotNullParameter(assetStyle, "assetStyle");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(trackers, "trackers");
        Intrinsics.checkNotNullParameter(interactionMode, "interactionMode");
        this.x = C2404s8.class.getSimpleName();
        this.y = LazyKt.lazy(new C2388r8(this, url));
        Uc.a(new Runnable() { // from class: i丨l.iLLI丨I
            @Override // java.lang.Runnable
            public final void run() {
                C2404s8.a(url, this, jSONObject, interactionMode);
            }
        });
    }

    public static final void a(String url, C2404s8 this$0, JSONObject jSONObject, String interactionMode) {
        Intrinsics.checkNotNullParameter(url, "$url");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(interactionMode, "$interactionMode");
        C2252j c2252jB = Nc.a().b(url);
        this$0.e = c2252jB != null ? c2252jB.c : null;
        if (jSONObject != null) {
            Intrinsics.checkNotNullParameter(interactionMode, "<set-?>");
            this$0.g = interactionMode;
        }
    }
}
