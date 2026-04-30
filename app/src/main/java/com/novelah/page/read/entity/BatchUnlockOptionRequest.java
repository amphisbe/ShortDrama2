package com.novelah.page.read.entity;

import com.example.mvvm.utils.Lil;
import java.io.Serializable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class BatchUnlockOptionRequest implements Serializable {
    private String chapterId;
    private String novelId;
    private String Method = "batchUnlockOption";
    private String userId = Lil.m4426IL();

    public BatchUnlockOptionRequest(String str, String str2) {
        this.novelId = str;
        this.chapterId = str2;
    }
}
