package com.novelah.util.firebaseutils;

import android.content.Context;
import com.novelah.net.JavaToKotlinNet;
import com.novelah.net.request.FbFailRequest;
import com.novelah.util.firebaseutils.CheckFBFailManager;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u0000 \f2\u00020\u0001:\u0001\fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J,\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\t¨\u0006\r"}, d2 = {"Lcom/novelah/util/firebaseutils/CheckFBFailManager;", "", "<init>", "()V", "getCheckFBFail", "", "content", "Landroid/content/Context;", "Infversion", "", "vid", "reason", "Companion", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CheckFBFailManager {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final Lazy<CheckFBFailManager> instance$delegate = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, new Function0() { // from class: ilI丨L丨I.ILil
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CheckFBFailManager.instance_delegate$lambda$0();
        }
    });

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\u0004\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/novelah/util/firebaseutils/CheckFBFailManager$Companion;", "", "<init>", "()V", "instance", "Lcom/novelah/util/firebaseutils/CheckFBFailManager;", "getInstance", "()Lcom/novelah/util/firebaseutils/CheckFBFailManager;", "instance$delegate", "Lkotlin/Lazy;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @NotNull
        public final CheckFBFailManager getInstance() {
            return (CheckFBFailManager) CheckFBFailManager.instance$delegate.getValue();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CheckFBFailManager instance_delegate$lambda$0() {
        return new CheckFBFailManager();
    }

    public final void getCheckFBFail(@NotNull Context content, @Nullable String Infversion, @Nullable String vid, @Nullable String reason) {
        Intrinsics.checkNotNullParameter(content, "content");
        JavaToKotlinNet.INSTANCE.fbCheckFail(new FbFailRequest(vid, reason), null);
    }

    private CheckFBFailManager() {
    }
}
