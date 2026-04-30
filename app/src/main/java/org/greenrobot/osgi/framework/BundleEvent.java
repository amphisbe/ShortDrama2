package org.greenrobot.osgi.framework;

import java.util.EventObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class BundleEvent extends EventObject {
    public static final int INSTALLED = 1;
    public static final int LAZY_ACTIVATION = 512;
    public static final int RESOLVED = 32;
    public static final int STARTED = 2;
    public static final int STARTING = 128;
    public static final int STOPPED = 4;
    public static final int STOPPING = 256;
    public static final int UNINSTALLED = 16;
    public static final int UNRESOLVED = 64;
    public static final int UPDATED = 8;
    static final long serialVersionUID = 4080640865971756012L;
    private final I1I bundle;
    private final I1I origin;
    private final int type;

    public BundleEvent(int i, I1I i1i, I1I i1i2) {
        super(i1i);
        if (i1i2 == null) {
            throw new IllegalArgumentException("null origin");
        }
        this.type = i;
    }

    public I1I getBundle() {
        return null;
    }

    public I1I getOrigin() {
        return null;
    }

    public int getType() {
        return this.type;
    }

    public BundleEvent(int i, I1I i1i) {
        super(i1i);
        this.type = i;
    }
}
