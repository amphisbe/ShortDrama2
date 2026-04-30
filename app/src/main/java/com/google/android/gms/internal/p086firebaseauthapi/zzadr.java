package com.google.android.gms.internal.p086firebaseauthapi;

import java.lang.reflect.Type;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class zzadr {
    private zzadr() {
    }

    public static Object zza(String str, Type type) throws zzabg {
        if (type == String.class) {
            try {
                zzafj zzafjVar = (zzafj) new zzafj().zza(str);
                if (zzafjVar.zzb()) {
                    return zzafjVar.zza();
                }
                throw new zzabg("No error message: " + str);
            } catch (Exception e) {
                throw new zzabg("Json conversion failed! " + e.getMessage(), e);
            }
        }
        if (type == Void.class) {
            return null;
        }
        try {
            try {
                return ((zzadt) ((Class) type).getConstructor(null).newInstance(null)).zza(str);
            } catch (Exception e2) {
                throw new zzabg("Json conversion failed! " + e2.getMessage(), e2);
            }
        } catch (Exception e3) {
            throw new zzabg("Instantiation of JsonResponse failed! " + String.valueOf(type), e3);
        }
    }
}
