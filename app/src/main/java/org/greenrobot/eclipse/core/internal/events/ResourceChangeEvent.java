package org.greenrobot.eclipse.core.internal.events;

import iI1Lll.ILL;
import iI1Lll.L11I;
import iI1Lll.lLi1LL;
import java.util.EventObject;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class ResourceChangeEvent extends EventObject {
    private static final lLi1LL[] NO_MARKER_DELTAS = new lLi1LL[0];
    private static final long serialVersionUID = 1;
    ILL delta;
    L11I resource;
    private int trigger;
    int type;

    public ResourceChangeEvent(Object obj, int i, L11I l11i) {
        super(obj);
        this.trigger = 0;
        this.type = i;
    }

    public ILL getDelta() {
        return null;
    }

    public L11I getResource() {
        return null;
    }

    public void setDelta(ILL ill) {
    }

    public lLi1LL[] findMarkerDeltas(String str, boolean z) {
        return NO_MARKER_DELTAS;
    }

    public int getBuildKind() {
        return this.trigger;
    }

    public int getType() {
        return this.type;
    }

    public String toDebugString() {
        StringBuilder sb = new StringBuilder();
        sb.append("\nType: ");
        int i = this.type;
        if (i == 1) {
            sb.append("POST_CHANGE");
        } else if (i == 2) {
            sb.append("PRE_CLOSE");
        } else if (i == 4) {
            sb.append("PRE_DELETE");
        } else if (i == 8) {
            sb.append("PRE_BUILD");
        } else if (i == 16) {
            sb.append("POST_BUILD");
        } else if (i != 32) {
            sb.append("?");
        } else {
            sb.append("PRE_REFRESH");
        }
        sb.append("\nBuild kind: ");
        int i2 = this.trigger;
        if (i2 == 6) {
            sb.append("FULL_BUILD");
        } else if (i2 == 15) {
            sb.append("CLEAN_BUILD");
        } else if (i2 == 9 || i2 == 10) {
            sb.append("INCREMENTAL_BUILD");
        } else {
            sb.append(i2);
        }
        sb.append("\nResource: " + ((Object) AbstractJsonLexerKt.NULL));
        sb.append("\nDelta: null");
        return sb.toString();
    }

    public ResourceChangeEvent(Object obj, int i, int i2, ILL ill) {
        super(obj);
        this.trigger = i2;
        this.type = i;
    }
}
