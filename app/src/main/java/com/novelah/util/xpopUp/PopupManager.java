package com.novelah.util.xpopUp;

import android.view.ViewGroup;
import android.view.ViewParent;
import com.lxj.xpopup.core.BasePopupView;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.greenrobot.osgi.framework.ServicePermission;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0006J\u000e\u0010\r\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0006J\u0006\u0010\u000e\u001a\u00020\u000bR4\u0010\u0004\u001a&\u0012\f\u0012\n \u0007*\u0004\u0018\u00010\u00060\u0006 \u0007*\u0012\u0012\f\u0012\n \u0007*\u0004\u0018\u00010\u00060\u0006\u0018\u00010\b0\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\t¨\u0006\u000f"}, d2 = {"Lcom/novelah/util/xpopUp/PopupManager;", "", "<init>", "()V", "popupSet", "", "Lcom/lxj/xpopup/core/BasePopupView;", "kotlin.jvm.PlatformType", "", "Ljava/util/Set;", ServicePermission.REGISTER, "", "popup", "unregister", "dismissAll", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPopupManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PopupManager.kt\ncom/novelah/util/xpopUp/PopupManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,45:1\n1863#2,2:46\n*S KotlinDebug\n*F\n+ 1 PopupManager.kt\ncom/novelah/util/xpopUp/PopupManager\n*L\n31#1:46,2\n*E\n"})
public final class PopupManager {

    @NotNull
    public static final PopupManager INSTANCE = new PopupManager();
    private static final Set<BasePopupView> popupSet = Collections.newSetFromMap(new WeakHashMap());

    public final void dismissAll() {
        Set<BasePopupView> popupSet2 = popupSet;
        Intrinsics.checkNotNullExpressionValue(popupSet2, "popupSet");
        for (BasePopupView basePopupView : CollectionsKt.toList(popupSet2)) {
            try {
                if (basePopupView.isShow()) {
                    basePopupView.dismiss();
                }
                ViewParent parent = basePopupView.getParent();
                ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup != null) {
                    viewGroup.removeView(basePopupView);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        popupSet.clear();
    }

    public final void register(@NotNull BasePopupView popup) {
        Intrinsics.checkNotNullParameter(popup, "popup");
        popupSet.add(popup);
    }

    public final void unregister(@NotNull BasePopupView popup) {
        Intrinsics.checkNotNullParameter(popup, "popup");
        popupSet.remove(popup);
    }

    private PopupManager() {
    }
}
