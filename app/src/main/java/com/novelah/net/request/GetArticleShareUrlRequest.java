package com.novelah.net.request;

import com.example.mvvm.baseNet.BaseRequest;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class GetArticleShareUrlRequest extends BaseRequest {
    private String appversion;
    private String articleid;
    private String devicecode;
    private String sharecontenttype;
    private String shareorigin;
    private String source;
    private String state;
    private String userid;

    public GetArticleShareUrlRequest(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        super("GetArticleShareUrl", "1.0");
        this.userid = str;
        this.articleid = str2;
        this.devicecode = "1";
        this.source = str3;
        this.appversion = str4;
        this.state = str5;
        this.sharecontenttype = str6;
        this.shareorigin = str7;
    }

    public String toString() {
        return "GetArticleShareUrlRequest{userid='" + this.userid + "', articleid='" + this.articleid + "', devicecode='" + this.devicecode + "', source='" + this.source + "', appversion='" + this.appversion + "', state='" + this.state + "', sharecontenttype='" + this.sharecontenttype + "', shareorigin='" + this.shareorigin + "'} " + super.toString();
    }
}
