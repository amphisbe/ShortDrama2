package com.novelah.page.search.entity;

import java.io.Serializable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class QueryHistoryRequest implements Serializable {
    public String Method = "queryHistory";
    private String userId;

    public QueryHistoryRequest(String str) {
        this.userId = str;
    }
}
