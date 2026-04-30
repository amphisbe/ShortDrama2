package com.novelah.page.search.entity;

import com.example.mvvm.utils.Lil;
import java.io.Serializable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class QuerySearchRequest implements Serializable {
    private String content;
    private int pageIndex;
    private int pageSize;
    public String Method = "querySearch";
    private String userId = Lil.m4426IL();

    public QuerySearchRequest(String str, int i, int i2) {
        this.content = str;
        this.pageIndex = i;
        this.pageSize = i2;
    }
}
