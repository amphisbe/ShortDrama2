package com.novelah.page.task.net;

import com.example.mvvm.baseNet.BaseRequest;
import com.example.mvvm.utils.Lil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class QueryUserMyNewTaskWapRequest extends BaseRequest {
    private String targetMethod;
    private String token;

    public QueryUserMyNewTaskWapRequest() {
        super("appToTaskCenter", "1.0");
        this.token = Lil.ILil();
        this.targetMethod = "QueryUserMyNewTaskWap";
    }
}
