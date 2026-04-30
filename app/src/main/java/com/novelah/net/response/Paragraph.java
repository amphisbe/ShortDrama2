package com.novelah.net.response;

import java.io.Serializable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class Paragraph implements Serializable {
    private int chapterId;
    private int correctionNum;
    public String lastComment = "";
    private String paragraphContent;
    private int paragraphId;
    private int paragraphNo;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof Paragraph) && this.paragraphId == ((Paragraph) obj).paragraphId;
    }

    public int getChapterId() {
        return this.chapterId;
    }

    public int getCorrectionNum() {
        return this.correctionNum;
    }

    public String getLastComment() {
        return this.lastComment;
    }

    public String getParagraphContent() {
        return this.paragraphContent;
    }

    public int getParagraphId() {
        return this.paragraphId;
    }

    public int getParagraphNo() {
        return this.paragraphNo;
    }

    public void setChapterId(int i) {
        this.chapterId = i;
    }

    public void setCorrectionNum(int i) {
        this.correctionNum = i;
    }

    public Paragraph setLastComment(String str) {
        this.lastComment = str;
        return this;
    }

    public void setParagraphContent(String str) {
        this.paragraphContent = str;
    }

    public void setParagraphId(int i) {
        this.paragraphId = i;
    }

    public void setParagraphNo(int i) {
        this.paragraphNo = i;
    }

    public Paragraph(int i) {
        this.paragraphId = i;
    }
}
