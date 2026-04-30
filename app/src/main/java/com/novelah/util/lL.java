package com.novelah.util;

import android.text.TextUtils;
import com.google.gson.IL;
import com.google.gson.IiL;
import com.google.gson.lLi1LL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.novelah.util.丨lL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class lL {
    public static List IL1Iii(String str, Class cls) {
        ArrayList arrayList = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        com.google.gson.I1I i1iILil = new IL().ILil();
        try {
            lLi1LL lli1llIL1Iii = new com.google.gson.ILL().IL1Iii(str).IL1Iii();
            if (lli1llIL1Iii == null) {
                return null;
            }
            ArrayList arrayList2 = new ArrayList();
            try {
                Iterator it = lli1llIL1Iii.iterator();
                while (it.hasNext()) {
                    try {
                        arrayList2.add(i1iILil.m6854L11I((IiL) it.next(), cls));
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
                return arrayList2;
            } catch (Exception e2) {
                e = e2;
                arrayList = arrayList2;
            }
        } catch (Exception e3) {
            e = e3;
        }
        e.printStackTrace();
        return arrayList;
    }

    public static Object ILil(String str, Class cls) {
        if (!TextUtils.isEmpty(str)) {
            try {
                return new IL().ILil().m6853Ll1(str, cls);
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        }
        return null;
    }
}
