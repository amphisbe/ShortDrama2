package com.novelah.net.response;

import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class ShortVideoPlay {
    private int episodesNo;
    private String episodesQuality;
    private String fromChannel;
    public boolean isSelect;
    private String photo;
    public int playletCollect;
    private long playletId;
    private String playletIntro;
    private String playletName;
    public int playletStatus;
    private int playletSum;
    private List<PlayletTag> playletTagList;
    private List<PlayletUrl> playletUrlList;
    private String subtitlesUrl;
    private long thirdPlayletId;
    private Boolean isSaveWatch = Boolean.FALSE;
    public int measureHeight = 0;

    public int getEpisodesNo() {
        return this.episodesNo;
    }

    public String getEpisodesQuality() {
        return this.episodesQuality;
    }

    public String getFromChannel() {
        return this.fromChannel;
    }

    public String getPhoto() {
        return this.photo;
    }

    public long getPlayletId() {
        return this.playletId;
    }

    public String getPlayletIntro() {
        return this.playletIntro;
    }

    public String getPlayletName() {
        return this.playletName;
    }

    public int getPlayletSum() {
        return this.playletSum;
    }

    public List<PlayletTag> getPlayletTagList() {
        return this.playletTagList;
    }

    public List<PlayletUrl> getPlayletUrlList() {
        return this.playletUrlList;
    }

    public Boolean getSaveWatch() {
        return this.isSaveWatch;
    }

    public String getSubtitlesUrl() {
        return this.subtitlesUrl;
    }

    public long getThirdPlayletId() {
        return this.thirdPlayletId;
    }

    public void setEpisodesNo(int i) {
        this.episodesNo = i;
    }

    public void setEpisodesQuality(String str) {
        this.episodesQuality = str;
    }

    public void setFromChannel(String str) {
        this.fromChannel = str;
    }

    public void setPhoto(String str) {
        this.photo = str;
    }

    public void setPlayletId(long j) {
        this.playletId = j;
    }

    public void setPlayletIntro(String str) {
        this.playletIntro = str;
    }

    public void setPlayletName(String str) {
        this.playletName = str;
    }

    public void setPlayletSum(int i) {
        this.playletSum = i;
    }

    public void setPlayletTagList(List<PlayletTag> list) {
        this.playletTagList = list;
    }

    public void setPlayletUrlList(List<PlayletUrl> list) {
        this.playletUrlList = list;
    }

    public void setSaveWatch(Boolean bool) {
        this.isSaveWatch = bool;
    }

    public void setSubtitlesUrl(String str) {
        this.subtitlesUrl = str;
    }

    public void setThirdPlayletId(long j) {
        this.thirdPlayletId = j;
    }
}
