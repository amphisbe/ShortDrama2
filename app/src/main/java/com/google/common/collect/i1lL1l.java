package com.google.common.collect;

import java.util.Map;
import p016IiL.lIiI;

/* JADX INFO: renamed from: com.google.common.collect.i丨1lL1l, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class i1lL1l extends AbstractC2015iLl implements Map.Entry {
    public abstract Map.Entry IL1Iii();

    public boolean standardEquals(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            if (lIiI.IL1Iii(getKey(), entry.getKey()) && lIiI.IL1Iii(getValue(), entry.getValue())) {
                return true;
            }
        }
        return false;
    }

    public boolean equals(Object obj) {
        return IL1Iii().equals(obj);
    }

    @Override // java.util.Map.Entry
    public Object getKey() {
        return IL1Iii().getKey();
    }

    @Override // java.util.Map.Entry
    public Object getValue() {
        return IL1Iii().getValue();
    }

    @Override // java.util.Map.Entry
    public int hashCode() {
        return IL1Iii().hashCode();
    }

    public Object setValue(Object obj) {
        return IL1Iii().setValue(obj);
    }
}
