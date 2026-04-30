package com.novelah.net.response;

import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class GetTaskCardContentResp implements Serializable {
    public List<String> lackCardNameList;
    public List<String> methodCollection;
    public List<Origin> originList;
    private String shareContent;
    public String shareContentSelf;
    public String shareUrl;
    public int signIn;
    public int type;

    public static class Origin implements Serializable {
        public String originCode;
        public String originId;
        public String originName;
    }

    public String getShareContent() {
        return this.shareContent;
    }

    public void setShareContent(String str) {
        this.shareContent = str;
    }
}
