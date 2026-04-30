package com.novelah.util;

import com.novelah.net.response.GetMyPageMenuItemBean;
import com.ruite.ad.utils.SPUtils;
import java.util.List;

/* JADX INFO: renamed from: com.novelah.util.丨丨, reason: contains not printable characters */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public abstract class AbstractC0675 {

    /* JADX INFO: renamed from: com.novelah.util.丨丨$IL1Iii */
    public class IL1Iii extends iiLIL.IL1Iii<List<GetMyPageMenuItemBean>> {
    }

    public static List IL1Iii() {
        try {
            return (List) new com.google.gson.I1I().m6856lIiI(SPUtils.getString("GetWapPageMenuRequest", ""), new IL1Iii().getType());
        } catch (Exception unused) {
            return null;
        }
    }

    public static GetMyPageMenuItemBean I1I(String str) {
        List<GetMyPageMenuItemBean> listIL1Iii = IL1Iii();
        if (listIL1Iii != null && listIL1Iii.size() > 0) {
            for (GetMyPageMenuItemBean getMyPageMenuItemBean : listIL1Iii) {
                if (getMyPageMenuItemBean.getMenucode().equals(str)) {
                    return getMyPageMenuItemBean;
                }
            }
            return null;
        }
        return null;
    }

    public static String ILil(String str) {
        GetMyPageMenuItemBean getMyPageMenuItemBeanI1I = I1I(str);
        if (getMyPageMenuItemBeanI1I == null) {
            return "";
        }
        return getMyPageMenuItemBeanI1I.getLinkurl();
    }
}
