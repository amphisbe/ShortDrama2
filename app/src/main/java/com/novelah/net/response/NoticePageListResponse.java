package com.novelah.net.response;

import com.google.gson.I1I;
import java.util.ArrayList;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class NoticePageListResponse {
    private String articleid = "";
    private String createtime;
    private String createtimeformat;
    private String enterurl;
    private String extra;
    private String isread;
    private String jumpto;
    private String photo;
    private String showurl;
    private String summary;
    private String title;

    public class IL1Iii extends iiLIL.IL1Iii<List<NoticePageListResponse>> {
    }

    public static NoticePageListResponse getclazz(String str) {
        if (str == null) {
            return null;
        }
        try {
            return (NoticePageListResponse) new I1I().m6853Ll1(str, NoticePageListResponse.class);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static List<NoticePageListResponse> getclazz2(String str) {
        if (str == null) {
            return null;
        }
        try {
            I1I i1i = new I1I();
            new ArrayList();
            return (List) i1i.m6856lIiI(str, new IL1Iii().getType());
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public String getArticleid() {
        return this.articleid;
    }

    public String getCreatetime() {
        return this.createtime;
    }

    public String getCreatetimeformat() {
        return this.createtimeformat;
    }

    public String getEnterurl() {
        return this.enterurl;
    }

    public String getExtra() {
        return this.extra;
    }

    public String getIsread() {
        return this.isread;
    }

    public String getJumpto() {
        return this.jumpto;
    }

    public String getPhoto() {
        return this.photo;
    }

    public String getShowurl() {
        return this.showurl;
    }

    public String getSummary() {
        return this.summary;
    }

    public String getTitle() {
        return this.title;
    }

    public void setArticleid(String str) {
        this.articleid = str;
    }

    public void setCreatetime(String str) {
        this.createtime = str;
    }

    public void setCreatetimeformat(String str) {
        this.createtimeformat = str;
    }

    public void setEnterurl(String str) {
        this.enterurl = str;
    }

    public void setExtra(String str) {
        this.extra = str;
    }

    public void setIsread(String str) {
        this.isread = str;
    }

    public void setJumpto(String str) {
        this.jumpto = str;
    }

    public void setPhoto(String str) {
        this.photo = str;
    }

    public void setShowurl(String str) {
        this.showurl = str;
    }

    public void setSummary(String str) {
        this.summary = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public String toString() {
        return "ArticlePageListResponse{articleid='" + this.articleid + "', title='" + this.title + "', summary='" + this.summary + "', showurl='" + this.showurl + "', photo='" + this.photo + "', enterurl='" + this.enterurl + "', isread='" + this.isread + "', jumpto='" + this.jumpto + "', createtime='" + this.createtime + "', createtimeformat='" + this.createtimeformat + '\'' + AbstractJsonLexerKt.END_OBJ;
    }
}
