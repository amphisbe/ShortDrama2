package com.novelah.busEvent;

import com.novelah.net.response.ChapterBean;
import com.novelah.net.response.Paragraph;
import java.io.Serializable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class AddOrReduceParagraphCorrectionNumByCommentBean implements Serializable {
    public boolean add;
    private ChapterBean mChapterBean;
    private Paragraph mParagraph;
    private int selectIndex;

    public int getSelectIndex() {
        return this.selectIndex;
    }

    public ChapterBean getmChapterBean() {
        return this.mChapterBean;
    }

    public Paragraph getmParagraph() {
        return this.mParagraph;
    }

    public void setSelectIndex(int i) {
        this.selectIndex = i;
    }

    public void setmChapterBean(ChapterBean chapterBean) {
        this.mChapterBean = chapterBean;
    }

    public void setmParagraph(Paragraph paragraph) {
        this.mParagraph = paragraph;
    }

    public AddOrReduceParagraphCorrectionNumByCommentBean(int i, Paragraph paragraph, ChapterBean chapterBean, boolean z) {
        this.selectIndex = i;
        this.mParagraph = paragraph;
        this.mChapterBean = chapterBean;
        this.add = z;
    }
}
