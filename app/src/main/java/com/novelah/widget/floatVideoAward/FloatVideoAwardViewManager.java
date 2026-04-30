package com.novelah.widget.floatVideoAward;

import android.content.Context;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.novelah.widget.videodragview.DragControlView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u0016\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0011\u001a\u00020\u000bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u0012"}, d2 = {"Lcom/novelah/widget/floatVideoAward/FloatVideoAwardViewManager;", "", "<init>", "()V", "dragVideoControlView", "Lcom/novelah/widget/videodragview/DragControlView;", "getDragVideoControlView$app_StoryMorphOnlineRelease", "()Lcom/novelah/widget/videodragview/DragControlView;", "setDragVideoControlView$app_StoryMorphOnlineRelease", "(Lcom/novelah/widget/videodragview/DragControlView;)V", "init", "", AdminPermission.CONTEXT, "Landroid/content/Context;", "show", "rootView", "Landroid/view/ViewGroup;", "hide", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FloatVideoAwardViewManager {

    @NotNull
    public static final FloatVideoAwardViewManager INSTANCE = new FloatVideoAwardViewManager();

    @Nullable
    private static DragControlView dragVideoControlView;

    @Nullable
    public final DragControlView getDragVideoControlView$app_StoryMorphOnlineRelease() {
        return dragVideoControlView;
    }

    public final void hide() {
        ViewParent parent;
        DragControlView dragControlView = dragVideoControlView;
        if (dragControlView != null) {
            dragControlView.setVisibility(8);
        }
        DragControlView dragControlView2 = dragVideoControlView;
        if (dragControlView2 == null || (parent = dragControlView2.getParent()) == null) {
            return;
        }
        ((ViewGroup) parent).removeView(dragVideoControlView);
    }

    public final void init(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (dragVideoControlView == null) {
            dragVideoControlView = new DragControlView(context);
        }
    }

    public final void setDragVideoControlView$app_StoryMorphOnlineRelease(@Nullable DragControlView dragControlView) {
        dragVideoControlView = dragControlView;
    }

    public final void show(@NotNull Context context, @NotNull ViewGroup rootView) {
        ViewParent parent;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        if (dragVideoControlView == null) {
            init(context);
        }
        DragControlView dragControlView = dragVideoControlView;
        if (dragControlView != null && (parent = dragControlView.getParent()) != null) {
            ((ViewGroup) parent).removeView(dragVideoControlView);
        }
        rootView.addView(dragVideoControlView);
        DragControlView dragControlView2 = dragVideoControlView;
        if (dragControlView2 != null) {
            dragControlView2.setVisibility(0);
        }
    }

    private FloatVideoAwardViewManager() {
    }
}
