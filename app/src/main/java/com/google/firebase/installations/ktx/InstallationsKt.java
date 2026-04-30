package com.google.firebase.installations.ktx;

import com.google.firebase.installations.IL1Iii;
import com.google.firebase.ktx.Firebase;
import com.google.firebase.lLi1LL;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\"\u0015\u0010\u0004\u001a\u00020\u0003*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/google/firebase/ktx/Firebase;", "Lcom/google/firebase/l丨Li1LL;", "app", "Lcom/google/firebase/installations/IL1Iii;", "installations", "(Lcom/google/firebase/ktx/Firebase;Lcom/google/firebase/l丨Li1LL;)Lcom/google/firebase/installations/IL1Iii;", "getInstallations", "(Lcom/google/firebase/ktx/Firebase;)Lcom/google/firebase/installations/IL1Iii;", "com.google.firebase-firebase-installations"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class InstallationsKt {
    @NotNull
    public static final IL1Iii getInstallations(@NotNull Firebase firebase) {
        Intrinsics.checkNotNullParameter(firebase, "<this>");
        IL1Iii iL1IiiLlLI1 = IL1Iii.LlLI1();
        Intrinsics.checkNotNullExpressionValue(iL1IiiLlLI1, "getInstance()");
        return iL1IiiLlLI1;
    }

    @NotNull
    public static final IL1Iii installations(@NotNull Firebase firebase, @NotNull lLi1LL app) {
        Intrinsics.checkNotNullParameter(firebase, "<this>");
        Intrinsics.checkNotNullParameter(app, "app");
        IL1Iii iL1IiiM6698llL1ii = IL1Iii.m6698llL1ii(app);
        Intrinsics.checkNotNullExpressionValue(iL1IiiM6698llL1ii, "getInstance(app)");
        return iL1IiiM6698llL1ii;
    }
}
