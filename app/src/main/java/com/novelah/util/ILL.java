package com.novelah.util;

import com.novelah.net.response.ChapterBean;
import com.novelah.net.response.Paragraph;
import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class ILL {
    public static String IL1Iii(ChapterBean chapterBean) {
        StringBuilder sb = new StringBuilder();
        if (chapterBean != null && chapterBean.getParagraphList() != null && chapterBean.getParagraphList().size() > 0) {
            for (Paragraph paragraph : chapterBean.getParagraphList()) {
                if (paragraph != null && paragraph.getParagraphContent() != null) {
                    sb.append(paragraph.getParagraphContent());
                    sb.append(IOUtils.LINE_SEPARATOR_UNIX);
                }
            }
        }
        return sb.toString();
    }
}
