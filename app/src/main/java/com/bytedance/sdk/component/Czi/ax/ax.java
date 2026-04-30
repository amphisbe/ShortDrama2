package com.bytedance.sdk.component.Czi.ax;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class ax {
    private gb gb;
    private pFY pFY;

    /* JADX INFO: renamed from: com.bytedance.sdk.component.Czi.ax.ax$ax, reason: collision with other inner class name */
    public static class C0206ax {
        private static final ax gb = new ax();
    }

    public enum gb {
        DEBUG,
        INFO,
        ERROR,
        OFF
    }

    public interface pFY {
    }

    private ax() {
        this.gb = gb.OFF;
        this.pFY = new com.bytedance.sdk.component.Czi.ax.pFY();
    }

    public static void gb(gb gbVar) {
        synchronized (ax.class) {
            C0206ax.gb.gb = gbVar;
        }
    }
}
