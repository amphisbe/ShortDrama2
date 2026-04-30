package com.novelah.page.task.net;

import com.google.gson.I1I;
import java.io.Serializable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class GetIncentiveGoldResp implements Serializable {
    public String incentiveGolds;

    public static GetIncentiveGoldResp getclazz(String str) {
        if (str == null) {
            return null;
        }
        try {
            return (GetIncentiveGoldResp) new I1I().m6853Ll1(str, GetIncentiveGoldResp.class);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
