package com.novelah.page.read.entity;

import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class BatchUnlockOptionResponse implements Serializable {
    public List<Lock> batchUnlockList;
    public String chapterTitle;
    public int couponGet;
    public long diamondBalance;
    public long pointBalance;

    public static class Lock implements Serializable {
        public String batchUnlockId;
        public int checked;
        public String diamondDiscount;
        public int diamonds;
        public String discount;
        public String paymentPlatformProduct;
        public int unlockChapterNum;
    }
}
