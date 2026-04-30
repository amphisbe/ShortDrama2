package com.inmobi.media;

import android.graphics.Rect;
import android.view.View;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class P4 implements W4 {
    public long a;

    @Override // com.inmobi.media.ff
    public final boolean a(View view, View view2, int i, Object obj) {
        if (view2 != null && view2.getVisibility() == 0) {
            if ((view != null ? view.getParent() : null) != null && view2.isShown()) {
                GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec = view2 instanceof GestureDetectorOnGestureListenerC2185ec ? (GestureDetectorOnGestureListenerC2185ec) view2 : null;
                if (gestureDetectorOnGestureListenerC2185ec == null) {
                    return false;
                }
                if (gestureDetectorOnGestureListenerC2185ec.getPlacementType() != 1 && (gestureDetectorOnGestureListenerC2185ec.getHeight() <= 0 || gestureDetectorOnGestureListenerC2185ec.getWidth() <= 0)) {
                    return false;
                }
                Rect rect = new Rect();
                if (!gestureDetectorOnGestureListenerC2185ec.getGlobalVisibleRect(rect)) {
                    return false;
                }
                this.a = ((long) rect.height()) * ((long) rect.width());
                if (gestureDetectorOnGestureListenerC2185ec.getPlacementType() == 1) {
                    gestureDetectorOnGestureListenerC2185ec.setConfiguredArea(gestureDetectorOnGestureListenerC2185ec.getHeight() * gestureDetectorOnGestureListenerC2185ec.getWidth());
                }
                if (gestureDetectorOnGestureListenerC2185ec.getArea() > 0) {
                    if (((long) 100) * this.a >= gestureDetectorOnGestureListenerC2185ec.getConfiguredArea() * ((long) i)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0123 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0124 A[SYNTHETIC] */
    @Override // com.inmobi.media.ff
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean a(android.view.View r17, android.view.View r18, int r19) {
        /*
            Method dump skipped, instruction units count: 298
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.P4.a(android.view.View, android.view.View, int):boolean");
    }
}
