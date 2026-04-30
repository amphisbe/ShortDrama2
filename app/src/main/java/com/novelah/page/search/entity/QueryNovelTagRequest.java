package com.novelah.page.search.entity;

import java.io.Serializable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class QueryNovelTagRequest implements Serializable {
    public String Method = "queryDefaultNovel";
    private String userId;

    public QueryNovelTagRequest(String str) {
        this.userId = str;
    }
}
