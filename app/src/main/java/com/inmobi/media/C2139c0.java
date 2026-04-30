package com.inmobi.media;

import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.inmobi.adquality.models.AdQualityResult;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.inmobi.media.c0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class C2139c0 extends Lambda implements Function1 {
    public final /* synthetic */ C2156d0 a;
    public final /* synthetic */ AdQualityResult b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2139c0(C2156d0 c2156d0, AdQualityResult adQualityResult) {
        super(1);
        this.a = c2156d0;
        this.b = adQualityResult;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Jb jb;
        Jb jb2;
        I9 i9 = (I9) obj;
        if (EnumC2337o4.d.equals(i9)) {
            Intrinsics.checkNotNullParameter("AdQualityBeaconExecutor", ViewHierarchyConstants.TAG_KEY);
            Intrinsics.checkNotNullParameter("no network... skipping cleanup", "message");
        } else {
            Intrinsics.checkNotNullParameter("AdQualityBeaconExecutor", ViewHierarchyConstants.TAG_KEY);
            Intrinsics.checkNotNullParameter("beacon hit completed... cleaning up", "message");
            if (i9 == null) {
                WeakReference weakReference = (WeakReference) this.a.d.get(this.b.getBeaconUrl());
                if (weakReference != null && (jb2 = (Jb) weakReference.get()) != null) {
                    jb2.a.c("window.mraidview.broadcastEvent('AdReportSuccess')");
                }
            } else {
                WeakReference weakReference2 = (WeakReference) this.a.d.get(this.b.getBeaconUrl());
                if (weakReference2 != null && (jb = (Jb) weakReference2.get()) != null) {
                    jb.a.c("window.mraidview.broadcastEvent('AdReportFailed')");
                }
            }
            C2156d0 c2156d0 = this.a;
            AdQualityResult result = this.b;
            c2156d0.getClass();
            Intrinsics.checkNotNullParameter(result, "result");
            try {
                ScheduledExecutorService scheduledExecutorService = C2189f0.a;
                C2205g0 c2205g0 = (C2205g0) Nc.a.getValue();
                c2205g0.getClass();
                Intrinsics.checkNotNullParameter(result, "result");
                c2205g0.a("image_location=?", new String[]{result.getImageLocation()});
                if (result.getImageLocation().length() == 0) {
                    Intrinsics.checkNotNullParameter("AdQualityBeaconExecutor", ViewHierarchyConstants.TAG_KEY);
                    Intrinsics.checkNotNullParameter("no image to clear. clean up done.", "message");
                } else {
                    File file = new File(result.getImageLocation());
                    Intrinsics.checkNotNullParameter("AdQualityBeaconExecutor", ViewHierarchyConstants.TAG_KEY);
                    Intrinsics.checkNotNullParameter("deleting file", "message");
                    String message = "delete file result - " + file.delete();
                    Intrinsics.checkNotNullParameter("AdQualityBeaconExecutor", ViewHierarchyConstants.TAG_KEY);
                    Intrinsics.checkNotNullParameter(message, "message");
                }
            } catch (Exception unused) {
                Intrinsics.checkNotNullParameter("AdQualityBeaconExecutor", ViewHierarchyConstants.TAG_KEY);
                Intrinsics.checkNotNullParameter("exception while cleanup", "message");
            }
        }
        return Unit.INSTANCE;
    }
}
