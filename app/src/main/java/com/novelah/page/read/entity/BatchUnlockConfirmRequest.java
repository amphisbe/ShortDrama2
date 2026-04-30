package com.novelah.page.read.entity;

import com.example.mvvm.utils.Lil;
import java.io.Serializable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class BatchUnlockConfirmRequest implements Serializable {
    private String batchUnlockId;
    private String chapterId;
    private String novelId;
    private String Method = "batchUnlockConfirm";
    private String userId = Lil.m4426IL();

    public BatchUnlockConfirmRequest(String str, String str2, String str3) {
        this.batchUnlockId = str;
        this.novelId = str2;
        this.chapterId = str3;
    }
}
