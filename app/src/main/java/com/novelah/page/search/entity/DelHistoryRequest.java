package com.novelah.page.search.entity;

import java.io.Serializable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class DelHistoryRequest implements Serializable {
    public String Method = "delHistory";
    private String userId;

    public DelHistoryRequest(String str) {
        this.userId = str;
    }
}
