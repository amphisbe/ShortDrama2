package com.novelah.util.firebaseutils;

import android.content.Context;
import com.novelah.net.JavaToKotlinNet;
import com.novelah.net.request.SaveChannelOriginalInfoRequest;
import com.novelah.util.firebaseutils.FBDeepLinkManager;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u0000 \n2\u00020\u0001:\u0001\nB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t¨\u0006\u000b"}, d2 = {"Lcom/novelah/util/firebaseutils/FBDeepLinkManager;", "", "<init>", "()V", "saveChannelRequest", "", "content", "Landroid/content/Context;", "installReferrer", "", "Companion", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FBDeepLinkManager {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final Lazy<FBDeepLinkManager> instance$delegate = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, new Function0() { // from class: ilI丨L丨I.丨il
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return FBDeepLinkManager.instance_delegate$lambda$0();
        }
    });

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\u0004\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/novelah/util/firebaseutils/FBDeepLinkManager$Companion;", "", "<init>", "()V", "instance", "Lcom/novelah/util/firebaseutils/FBDeepLinkManager;", "getInstance", "()Lcom/novelah/util/firebaseutils/FBDeepLinkManager;", "instance$delegate", "Lkotlin/Lazy;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @NotNull
        public final FBDeepLinkManager getInstance() {
            return (FBDeepLinkManager) FBDeepLinkManager.instance$delegate.getValue();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FBDeepLinkManager instance_delegate$lambda$0() {
        return new FBDeepLinkManager();
    }

    public final void saveChannelRequest(@NotNull Context content, @Nullable String installReferrer) {
        Intrinsics.checkNotNullParameter(content, "content");
        if (installReferrer == null) {
            return;
        }
        JavaToKotlinNet.INSTANCE.saveChannelOriginalInfo(new SaveChannelOriginalInfoRequest(installReferrer, "2", "", 0, 8, null), null);
    }

    private FBDeepLinkManager() {
    }
}
