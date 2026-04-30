package com.novelah.page.myComment.entity;

import com.example.mvvm.utils.Lil;
import java.io.Serializable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class UpdateCommendZanRequest implements Serializable {
    private String commendId;
    private String option;
    public String Method = "updateCommendZan";
    public String Infversion = "1.0";
    private String userid = Lil.m4426IL();

    public String getOption() {
        return this.option;
    }

    public UpdateCommendZanRequest(String str, String str2) {
        this.commendId = str;
        this.option = str2;
    }
}
