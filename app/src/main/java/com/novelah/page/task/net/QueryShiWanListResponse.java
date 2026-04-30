package com.novelah.page.task.net;

import com.google.gson.I1I;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class QueryShiWanListResponse implements Serializable {
    public List<ShiWanTaskItem> taskList;

    public class ShiWanTaskItem implements Serializable {
        public String extra;
        public String jumpTo;
        public String photo;
        public String taskId;
        public String taskTag;
        public String taskTitle;
        public String url;

        public ShiWanTaskItem() {
        }
    }

    public static QueryShiWanListResponse getclazz(String str) {
        if (str == null) {
            return null;
        }
        try {
            return (QueryShiWanListResponse) new I1I().m6853Ll1(str, QueryShiWanListResponse.class);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
