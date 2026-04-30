package com.novelah.page.task.net;

import com.example.mvvm.baseNet.BaseRequest;
import com.example.mvvm.utils.Lil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class GetAppPopupListRequest extends BaseRequest {
    private String targetMethod;
    private String token;

    public GetAppPopupListRequest() {
        super("appToUserCenter", "1.0");
        this.token = Lil.ILil();
        this.targetMethod = "getAppPopupList";
    }
}
