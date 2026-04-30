package org.greenrobot.osgi.framework;

import java.util.EventObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class FrameworkEvent extends EventObject {
    public static final int ERROR = 2;
    public static final int INFO = 32;
    public static final int PACKAGES_REFRESHED = 4;
    public static final int STARTED = 1;
    public static final int STARTLEVEL_CHANGED = 8;
    public static final int STOPPED = 64;
    public static final int STOPPED_BOOTCLASSPATH_MODIFIED = 256;
    public static final int STOPPED_SYSTEM_REFRESHED = 1024;
    public static final int STOPPED_UPDATE = 128;
    public static final int WAIT_TIMEDOUT = 512;
    public static final int WARNING = 16;
    static final long serialVersionUID = 207051004521261705L;
    private final I1I bundle;
    private final Throwable throwable;
    private final int type;

    public FrameworkEvent(int i, Object obj) {
        super(obj);
        this.type = i;
        this.throwable = null;
    }

    public I1I getBundle() {
        return null;
    }

    public Throwable getThrowable() {
        return this.throwable;
    }

    public int getType() {
        return this.type;
    }

    public FrameworkEvent(int i, I1I i1i, Throwable th) {
        super(i1i);
        this.type = i;
        this.throwable = th;
    }
}
