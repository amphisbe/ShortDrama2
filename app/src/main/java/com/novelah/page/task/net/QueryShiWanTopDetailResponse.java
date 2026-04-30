package com.novelah.page.task.net;

import com.google.gson.I1I;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class QueryShiWanTopDetailResponse implements Serializable {
    public String beginTimeLocal;
    public long countDownTime;
    public String endTimeLocal;
    public String linkUrl;
    public String monetaryUnit;
    public List<RewardItem> rewardItems;
    public long systemTime;
    public String taskId;
    public String taskRule;
    public List<ShiWanTaskItem> topItems;
    public String totalReward;
    public String tragetNum;

    public class RewardItem implements Serializable {
        public long gold;
        public long plannum;

        public RewardItem() {
        }
    }

    public class ShiWanTaskItem implements Serializable {
        public String nickName;
        public String photo;
        public String sex;
        public String totalGold;
        public String userId;

        public ShiWanTaskItem() {
        }
    }

    public static QueryShiWanTopDetailResponse getclazz(String str) {
        if (str == null) {
            return null;
        }
        try {
            return (QueryShiWanTopDetailResponse) new I1I().m6853Ll1(str, QueryShiWanTopDetailResponse.class);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
