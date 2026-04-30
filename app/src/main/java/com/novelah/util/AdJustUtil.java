package com.novelah.util;

import android.content.Context;
import android.net.Uri;
import com.example.mvvm.utils.MainConstant;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u000e\u001a\u00020\u000fJ&\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00072\u0016\b\u0002\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0013J\u000e\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u0007J\u0006\u0010\u0016\u001a\u00020\u000fJ\u0006\u0010\u0017\u001a\u00020\u000fJ\u0016\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/novelah/util/AdJustUtil;", "", "<init>", "()V", "Inited", "", "USER_LOGIN", "", "HOME_FOLLOW", "HOME_READING", "HOME_READING_SUMMARY", "HOME_SHARE", "ME_CLICK_VIP", "CHAPTER_UNLOCK_VIP", "initAdjust", "", "postEvent", "eventCode", "param", "", "addSessionCallbackParameter", MainConstant.GGC, "onResume", "onPause", "appWillOpenUrl", "data", "Landroid/net/Uri;", AdminPermission.CONTEXT, "Landroid/content/Context;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AdJustUtil {

    @NotNull
    public static final String CHAPTER_UNLOCK_VIP = "o80zvu";

    @NotNull
    public static final String HOME_FOLLOW = "kkwvgg";

    @NotNull
    public static final String HOME_READING = "usjxzi";

    @NotNull
    public static final String HOME_READING_SUMMARY = "jtezto";

    @NotNull
    public static final String HOME_SHARE = "s169g7";

    @NotNull
    public static final AdJustUtil INSTANCE = new AdJustUtil();
    private static boolean Inited = false;

    @NotNull
    public static final String ME_CLICK_VIP = "styip9";

    @NotNull
    public static final String USER_LOGIN = "gggzp7";

    public final void addSessionCallbackParameter(@NotNull String ggc) {
        Intrinsics.checkNotNullParameter(ggc, "ggc");
    }

    public final void appWillOpenUrl(@NotNull Uri data, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void initAdjust() {
    }

    public final void onPause() {
    }

    public final void onResume() {
    }

    public final void postEvent(@NotNull String eventCode, @Nullable Map<String, String> param) {
        Intrinsics.checkNotNullParameter(eventCode, "eventCode");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void postEvent$default(AdJustUtil adJustUtil, String str, Map map, int i, Object obj) {
        if ((i & 2) != 0) {
            map = null;
        }
        adJustUtil.postEvent(str, map);
    }

    private AdJustUtil() {
    }
}
