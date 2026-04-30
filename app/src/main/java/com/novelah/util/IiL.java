package com.novelah.util;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.novelah.util.I丨iL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class IiL {

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static IiL f28868ILil;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public Map f28869IL1Iii = new HashMap();

    public static IiL ILil() {
        if (f28868ILil == null) {
            synchronized (IiL.class) {
                try {
                    if (f28868ILil == null) {
                        f28868ILil = new IiL();
                    }
                } finally {
                }
            }
        }
        return f28868ILil;
    }

    public void I1I(String str, Object obj) {
        this.f28869IL1Iii.put(str, obj);
    }

    public Object IL1Iii(String str) {
        return this.f28869IL1Iii.remove(str);
    }
}
