package com.inmobi.media;

import android.database.sqlite.SQLiteException;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.inmobi.adquality.models.AdQualityResult;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.vb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class C2455vb implements InterfaceC2349p0 {
    public final AdQualityResult a;

    public C2455vb(AdQualityResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        this.a = result;
    }

    @Override // com.inmobi.media.InterfaceC2349p0
    public final Object a() {
        boolean z;
        try {
            ScheduledExecutorService scheduledExecutorService = C2189f0.a;
            ((C2205g0) Nc.a.getValue()).a(this.a);
            z = true;
        } catch (SQLiteException unused) {
            Intrinsics.checkNotNullParameter("QueueProcess", ViewHierarchyConstants.TAG_KEY);
            Intrinsics.checkNotNullParameter("failed to queue the result", "message");
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
