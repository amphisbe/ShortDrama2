package com.bumptech.glide;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.bumptech.glide.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class lLi1LL {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Map f24935IL1Iii;

    /* JADX INFO: renamed from: com.bumptech.glide.l丨Li1LL$IL1Iii */
    public static final class IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final Map f24936IL1Iii = new HashMap();

        public lLi1LL ILil() {
            return new lLi1LL(this);
        }
    }

    public boolean IL1Iii(Class cls) {
        return this.f24935IL1Iii.containsKey(cls);
    }

    public lLi1LL(IL1Iii iL1Iii) {
        this.f24935IL1Iii = Collections.unmodifiableMap(new HashMap(iL1Iii.f24936IL1Iii));
    }
}
