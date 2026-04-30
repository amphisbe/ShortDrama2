package com.novelah.net.response;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class MessageListResponse {
    private String content;
    private String createtime;
    private String createtimeformat;
    private String extra;
    private String from;
    private String isread;
    private String jumpto;
    private String jumpurl;
    private String messageid;
    private String photo;
    private String times;
    private String title;
    private String type;

    public String getContent() {
        return this.content;
    }

    public String getCreatetime() {
        return this.createtime;
    }

    public String getCreatetimeformat() {
        return this.createtimeformat;
    }

    public String getExtra() {
        return this.extra;
    }

    public String getFrom() {
        return this.from;
    }

    public String getIsread() {
        return this.isread;
    }

    public String getJumpto() {
        return this.jumpto;
    }

    public String getJumpurl() {
        return this.jumpurl;
    }

    public String getMessageid() {
        return this.messageid;
    }

    public String getPhoto() {
        return this.photo;
    }

    public String getTimes() {
        return this.times;
    }

    public String getTitle() {
        return this.title;
    }

    public String getType() {
        return this.type;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public void setCreatetime(String str) {
        this.createtime = str;
    }

    public void setCreatetimeformat(String str) {
        this.createtimeformat = str;
    }

    public void setExtra(String str) {
        this.extra = str;
    }

    public void setFrom(String str) {
        this.from = str;
    }

    public void setIsread(String str) {
        this.isread = str;
    }

    public void setJumpto(String str) {
        this.jumpto = str;
    }

    public void setJumpurl(String str) {
        this.jumpurl = str;
    }

    public void setMessageid(String str) {
        this.messageid = str;
    }

    public void setPhoto(String str) {
        this.photo = str;
    }

    public void setTimes(String str) {
        this.times = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setType(String str) {
        this.type = str;
    }

    public String toString() {
        return "MessageListResponse [messageid=" + this.messageid + ", title=" + this.title + ", times=" + this.times + ", content=" + this.content + ", createtime=" + this.createtime + ", from=" + this.from + ", isread=" + this.isread + ", photo=" + this.photo + ", type=" + this.type + ", createtimeformat=" + this.createtimeformat + "]";
    }
}
