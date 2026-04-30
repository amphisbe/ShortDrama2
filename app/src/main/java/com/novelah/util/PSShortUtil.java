package com.novelah.util;

import android.content.Context;
import com.applovin.mediation.MaxAd;
import com.novelah.busEvent.PayEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0010\u0010\n\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\fJ\u0010\u0010\r\u001a\u00020\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/novelah/util/PSShortUtil;", "", "<init>", "()V", "Inited", "", "initPsShortSdk", "", AdminPermission.CONTEXT, "Landroid/content/Context;", "reportRevenueInfoByRewardAD", "ad", "Lcom/applovin/mediation/MaxAd;", "reportRevenueInfoBySubscribe", "payEvent", "Lcom/novelah/busEvent/PayEvent;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PSShortUtil {

    @NotNull
    public static final PSShortUtil INSTANCE = new PSShortUtil();
    private static boolean Inited;

    public final void initPsShortSdk(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void reportRevenueInfoByRewardAD(@Nullable MaxAd ad) {
    }

    public final void reportRevenueInfoBySubscribe(@Nullable PayEvent payEvent) {
    }

    private PSShortUtil() {
    }
}
