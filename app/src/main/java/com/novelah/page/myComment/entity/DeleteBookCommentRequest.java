package com.novelah.page.myComment.entity;

import com.example.mvvm.utils.Lil;
import java.io.Serializable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class DeleteBookCommentRequest implements Serializable {
    private String articleId;
    private String messageId;
    public String Method = "deleteMessage";
    private String userid = Lil.m4426IL();

    public DeleteBookCommentRequest(String str, String str2) {
        this.messageId = str;
        this.articleId = str2;
    }
}
