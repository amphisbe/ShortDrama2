package com.novelah.page.task.net;

import com.example.mvvm.baseNet.BaseRequest;
import com.example.mvvm.utils.Lil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class QueryXianShiTaskWapRequest extends BaseRequest {
    private String targetMethod;
    private String token;
    private transient String userid;

    public QueryXianShiTaskWapRequest() {
        super("appToTaskCenter", "1.0");
        this.userid = Lil.m4426IL();
        this.token = Lil.ILil();
        this.targetMethod = "QueryXianShiTaskWap";
    }
}
