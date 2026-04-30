package com.novelah.net.request;

import com.example.mvvm.utils.IL1Iii;
import com.example.mvvm.utils.Lil;
import com.novelah.App;
import java.io.Serializable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class SaveInterGrityErrorRequest implements Serializable {
    private String errorMsg;
    private String Method = "saveInterGrityError";
    private String Infversion = "2.0";
    private String deviceCode = IL1Iii.I1I(App.INSTANCE.getInstance());
    private String userid = Lil.m4426IL();

    public SaveInterGrityErrorRequest(String str) {
        this.errorMsg = str;
    }
}
