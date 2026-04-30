package com.novelah.page.read.entity;

import com.example.mvvm.baseNet.BaseRequest;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class BookReviewSwitchRequest extends BaseRequest {
    private long novelId;
    private int userSwitch;

    public BookReviewSwitchRequest(long j, int i) {
        super("bookReviewSwitch", "1.0");
        this.novelId = j;
        this.userSwitch = i;
    }
}
