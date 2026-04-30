package com.google.gson;

import com.google.gson.internal.LinkedTreeMap;
import java.util.Set;

/* JADX INFO: renamed from: com.google.gson.丨il, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class C2080il extends IiL {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final LinkedTreeMap f7752ill = new LinkedTreeMap(false);

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public void m6972IiL(String str, IiL iiL) {
        LinkedTreeMap linkedTreeMap = this.f7752ill;
        if (iiL == null) {
            iiL = L11I.f7634ill;
        }
        linkedTreeMap.put(str, iiL);
    }

    public Set entrySet() {
        return this.f7752ill.entrySet();
    }

    public boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof C2080il) && ((C2080il) obj).f7752ill.equals(this.f7752ill);
        }
        return true;
    }

    public int hashCode() {
        return this.f7752ill.hashCode();
    }
}
