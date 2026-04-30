package com.novelah.page.task.net;

import com.google.gson.I1I;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class QueryUserMyNewTaskWapResponse implements Serializable {
    public String beginTimeLocal;
    public String endTimeLocal;
    public List<NewTaskItem> itemList;
    public String processNum;
    public String totalGold;

    public class NewTaskItem implements Serializable {
        public String completenum;
        public String gold;
        public boolean isOpen;
        public String jumpType;
        public String plannum;
        public int remainSecond;
        public String tag;
        public int taskState;
        public String taskid;
        public String taskinro;
        public String tasktitle;
        public String testTaskId;
        public String type;
        public String userid;

        public NewTaskItem() {
        }
    }

    public static QueryUserMyNewTaskWapResponse getclazz(String str) {
        if (str == null) {
            return null;
        }
        try {
            return (QueryUserMyNewTaskWapResponse) new I1I().m6853Ll1(str, QueryUserMyNewTaskWapResponse.class);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
