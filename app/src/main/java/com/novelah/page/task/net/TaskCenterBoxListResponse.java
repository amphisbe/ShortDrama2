package com.novelah.page.task.net;

import com.google.gson.I1I;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class TaskCenterBoxListResponse implements Serializable {
    public List<TaskGiftBox> boxList;

    public class TaskGiftBox implements Serializable {
        public String chatType;
        public String chatTypeName;
        public String content;
        public String gold;
        public String id;
        public boolean isOpen;
        public String localBeginTime;
        public String localEndTime;
        public String monetaryUnit;
        public int orderNo;
        public int receiveType;
        public String rewardAmount;
        public String rewardBoxType;
        public String rewardContent;
        public String rewardGold;
        public String rewardGoldStr;
        public String rewardId;
        public String rewardType;
        public String sendRewardType;
        public String taskId;
        public String taskIssueId;

        public TaskGiftBox() {
        }
    }

    public static TaskCenterBoxListResponse getclazz(String str) {
        if (str == null) {
            return null;
        }
        try {
            return (TaskCenterBoxListResponse) new I1I().m6853Ll1(str, TaskCenterBoxListResponse.class);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
