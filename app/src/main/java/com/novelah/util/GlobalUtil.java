package com.novelah.util;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\n\u001a\u00020\u000bJ\u0006\u0010\f\u001a\u00020\rJ\u0006\u0010\u000e\u001a\u00020\u000bJ\u0006\u0010\u000f\u001a\u00020\u000bR\u001a\u0010\u0004\u001a\u00020\u0005X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u0010"}, d2 = {"Lcom/novelah/util/GlobalUtil;", "", "<init>", "()V", "showingDialogs", "", "getShowingDialogs", "()I", "setShowingDialogs", "(I)V", "resetShowingDialog", "", "hasOpenDialog", "", "addShowingDialogCount", "removeShowingDialogCount", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GlobalUtil {

    @NotNull
    public static final GlobalUtil INSTANCE = new GlobalUtil();
    private static int showingDialogs;

    public final void resetShowingDialog() {
        setShowingDialogs(0);
    }

    public int getShowingDialogs() {
        return showingDialogs;
    }

    public void setShowingDialogs(int i) {
        showingDialogs = i;
    }

    private GlobalUtil() {
    }

    public final void addShowingDialogCount() {
        setShowingDialogs(getShowingDialogs() + 1);
    }

    public final boolean hasOpenDialog() {
        if (getShowingDialogs() > 0) {
            return true;
        }
        return false;
    }

    public final void removeShowingDialogCount() {
        setShowingDialogs(getShowingDialogs() - 1);
    }
}
