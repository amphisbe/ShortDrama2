package org.greenrobot.osgi.framework;

import java.util.EventObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class ServiceEvent extends EventObject {
    public static final int MODIFIED = 2;
    public static final int MODIFIED_ENDMATCH = 8;
    public static final int REGISTERED = 1;
    public static final int UNREGISTERING = 4;
    static final long serialVersionUID = 8792901483909409299L;
    private final Ll1 reference;
    private final int type;

    public Ll1 getServiceReference() {
        return null;
    }

    public int getType() {
        return this.type;
    }

    public ServiceEvent(int i, Ll1 ll1) {
        super(ll1);
        this.type = i;
    }
}
