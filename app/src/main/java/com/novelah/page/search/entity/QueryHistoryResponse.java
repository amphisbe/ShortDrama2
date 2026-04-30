package com.novelah.page.search.entity;

import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class QueryHistoryResponse implements Serializable {
    public List<Content> contentList;

    public static class Content implements Serializable {
        public String content;
    }
}
