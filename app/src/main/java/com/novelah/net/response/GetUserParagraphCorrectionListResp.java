package com.novelah.net.response;

import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class GetUserParagraphCorrectionListResp implements Serializable {
    public int allowCorrection;
    private List<Correction> correctionList;
    private int myVoteCorrectionId;
    private String nextContent;
    private String oldContent;
    private String prevContent;

    public List<Correction> getCorrectionList() {
        return this.correctionList;
    }

    public int getMyVoteCorrectionId() {
        return this.myVoteCorrectionId;
    }

    public String getNextContent() {
        return this.nextContent;
    }

    public String getOldContent() {
        return this.oldContent;
    }

    public String getPrevContent() {
        return this.prevContent;
    }

    public void setCorrectionList(List<Correction> list) {
        this.correctionList = list;
    }

    public void setMyVoteCorrectionId(int i) {
        this.myVoteCorrectionId = i;
    }

    public void setNextContent(String str) {
        this.nextContent = str;
    }

    public void setOldContent(String str) {
        this.oldContent = str;
    }

    public void setPrevContent(String str) {
        this.prevContent = str;
    }
}
