package com.novelah.page.task.net;

import com.example.mvvm.baseNet.BaseRequest;
import com.example.mvvm.utils.Lil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class UserReceiveShiWanPaiHangBaoXiangRequest extends BaseRequest {
    private String taskIssueId;
    private transient String userid;

    public UserReceiveShiWanPaiHangBaoXiangRequest(String str) {
        super("userReceiveShiWanPaiHangBaoXiang", "1.0");
        this.userid = Lil.m4426IL();
        this.taskIssueId = str;
    }
}
