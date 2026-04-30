package com.novelah.net.response;

import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class GetNovelShareUrlResp {
    public List<Origin> originList;
    private String shareContent;
    public String shareContentSelf;
    public String shareUrl;

    public static class Origin {
        public String originCode;
        public String originId;
        public String originName;

        public Origin(String str, String str2, String str3) {
            this.originId = str;
            this.originCode = str2;
            this.originName = str3;
        }
    }

    public String getShareContent() {
        return this.shareContent;
    }

    public void setShareContent(String str) {
        this.shareContent = str;
    }
}
