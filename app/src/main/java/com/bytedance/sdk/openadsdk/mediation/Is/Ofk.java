package com.bytedance.sdk.openadsdk.mediation.Is;

import android.text.TextUtils;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class Ofk {
    private static boolean gb;
    private static boolean pFY;

    public static List<String> gb() {
        Field[] declaredFields = com.bytedance.sdk.openadsdk.mediation.gq.Ofk.jK.class.getDeclaredFields();
        if (declaredFields == null || declaredFields.length == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Field field : declaredFields) {
            if (!TextUtils.isEmpty(field.getName()) && !Modifier.isFinal(field.getModifiers())) {
                arrayList.add(field.getName());
            }
        }
        arrayList.remove("mTotalWaterFallCount");
        arrayList.remove("mWaterFallConfigList");
        arrayList.remove("mWaterFallConfMap");
        arrayList.remove("mTotalLoadLevelCount");
        arrayList.remove("mCurrentCommonAdMaxCpm");
        arrayList.remove("mLoadSortLevelList");
        arrayList.remove("hasServerBidding");
        arrayList.remove("hasClientOrMultiLevel");
        arrayList.remove("mRitInfoJson");
        return arrayList;
    }

    public static void pFY(List<String> list, String str) {
    }

    public static List<String> pFY() {
        Field[] declaredFields = com.bytedance.sdk.openadsdk.mediation.gq.Ofk.kf.class.getDeclaredFields();
        if (declaredFields == null || declaredFields.length == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Field field : declaredFields) {
            if (!TextUtils.isEmpty(field.getName()) && !Modifier.isFinal(field.getModifiers())) {
                arrayList.add(field.getName());
            }
        }
        arrayList.remove("mServerBiddingWinner");
        return arrayList;
    }

    public static void gb(List<String> list, String str) {
        if (list == null || TextUtils.isEmpty(str)) {
            return;
        }
        list.remove(str);
    }
}
