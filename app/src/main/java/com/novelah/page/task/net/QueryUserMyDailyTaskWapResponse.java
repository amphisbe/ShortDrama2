package com.novelah.page.task.net;

import com.google.gson.I1I;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class QueryUserMyDailyTaskWapResponse implements Serializable {
    public List<DailyTaskItem> list;

    public class DailyTaskItem implements Serializable {
        public boolean canClick;
        public String completenum;
        public long countdowntime;
        public String gold;
        public boolean isOpen;
        public int isShowDialog;
        public String jumto;
        public int periodId;
        public String plannum;
        public int status;
        public String tag;
        public String taskid;
        public String taskinro;
        public String tasktitle;
        public String type;
        public String url;
        public String userid;

        public DailyTaskItem() {
        }
    }

    public static QueryUserMyDailyTaskWapResponse getclazz(String str) {
        if (str == null) {
            return null;
        }
        try {
            return (QueryUserMyDailyTaskWapResponse) new I1I().m6853Ll1(str, QueryUserMyDailyTaskWapResponse.class);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
