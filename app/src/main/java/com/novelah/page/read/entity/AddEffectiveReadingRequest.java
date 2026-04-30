package com.novelah.page.read.entity;

import com.example.mvvm.baseNet.BaseRequest;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class AddEffectiveReadingRequest extends BaseRequest {
    public String chapterId;
    public String novelId;
    public int pageNumber;

    public AddEffectiveReadingRequest(String str, String str2, int i) {
        super("addEffectiveReading", "1.0");
        this.novelId = str;
        this.chapterId = str2;
        this.pageNumber = i;
    }
}
