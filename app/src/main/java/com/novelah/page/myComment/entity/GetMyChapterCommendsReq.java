package com.novelah.page.myComment.entity;

import com.example.mvvm.utils.Lil;
import java.io.Serializable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class GetMyChapterCommendsReq implements Serializable {
    public int pageIndex;
    public int pageSize;
    public String Method = "getChapterComments";
    public String Infversion = "1.0";
    public String userId = Lil.m4426IL();

    public GetMyChapterCommendsReq(int i, int i2) {
        this.pageIndex = i;
        this.pageSize = i2;
    }
}
