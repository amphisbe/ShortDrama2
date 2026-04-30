package com.smartdigimkt.m8;

import com.smartdigimkt.l8.f;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class a {
    public static boolean a(List<f> list) {
        if (list != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                f fVar = list.get(i);
                if (fVar != null && fVar.n1()) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean b(f fVar) {
        if (fVar.t0() == 66) {
            return true;
        }
        return false;
    }

    public static boolean c(f fVar) {
        if (fVar.t0() == 15 && !fVar.m1()) {
            return true;
        }
        return false;
    }

    public static long a(f fVar) {
        if (fVar == null) {
            return 0L;
        }
        return fVar.X0();
    }
}
