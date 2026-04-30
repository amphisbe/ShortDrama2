package org.greenrobot.eclipse.jdt.core;

import java.util.EventObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class ElementChangedEvent extends EventObject {
    public static final int POST_CHANGE = 1;
    public static final int POST_RECONCILE = 4;
    public static final int PRE_AUTO_BUILD = 2;
    private static final long serialVersionUID = -8947240431612844420L;
    private int type;

    public llliI getDelta() {
        return (llliI) ((EventObject) this).source;
    }

    public int getType() {
        return this.type;
    }

    public ElementChangedEvent(llliI lllii, int i) {
        super(lllii);
        this.type = i;
    }
}
