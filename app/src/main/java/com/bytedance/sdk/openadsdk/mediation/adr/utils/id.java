package com.bytedance.sdk.openadsdk.mediation.adr.utils;

import android.R;
import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class id {
    public static View gb(Activity activity) {
        View viewFindViewById = null;
        if (activity == null) {
            return null;
        }
        return (activity.isDestroyed() || activity.isFinishing() || (viewFindViewById = activity.findViewById(R.id.content)) != null || activity.getWindow() == null) ? viewFindViewById : activity.getWindow().getDecorView();
    }

    public static List<View> gb(View view) {
        if (view == null) {
            return null;
        }
        ArrayList<View> arrayList = new ArrayList();
        if (view instanceof ViewGroup) {
            List<View> listGb = gb((ViewGroup) view);
            if (listGb != null) {
                arrayList.addAll(listGb);
            }
        } else {
            arrayList.add(view);
        }
        ArrayList arrayList2 = new ArrayList();
        for (View view2 : arrayList) {
            if (view2 != null && !arrayList2.contains(view2)) {
                arrayList2.add(view2);
            }
        }
        return arrayList2;
    }

    public static List<View> gb(ViewGroup viewGroup) {
        if (viewGroup == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int childCount = viewGroup.getChildCount();
        if (childCount == 0) {
            arrayList.add(viewGroup);
            return arrayList;
        }
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            arrayList.add(childAt);
            if (childAt instanceof ViewGroup) {
                arrayList.addAll(gb((ViewGroup) childAt));
            }
        }
        return arrayList;
    }
}
