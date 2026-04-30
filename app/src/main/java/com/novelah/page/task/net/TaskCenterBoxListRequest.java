package com.novelah.page.task.net;

import com.example.mvvm.baseNet.BaseRequest;
import com.example.mvvm.utils.Lil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class TaskCenterBoxListRequest extends BaseRequest {
    private String token;

    public TaskCenterBoxListRequest() {
        super("taskCenterBoxList", "1.0");
        this.token = Lil.ILil();
    }
}
