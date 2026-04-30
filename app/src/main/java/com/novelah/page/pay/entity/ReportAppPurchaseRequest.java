package com.novelah.page.pay.entity;

import com.example.mvvm.utils.Lil;
import com.novelah.page.home.HomeActivity;
import java.io.Serializable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class ReportAppPurchaseRequest implements Serializable {
    public String amount;
    public String cardClassId;
    public String novelChapterId;
    public String novelId;
    public String priductId;
    public String purchaseToken;
    public String remark;
    public String source;
    public String transactionId;
    public String unit;
    public String Method = "checkInAppPurchaseFailure";
    public String userId = Lil.m4426IL();

    public ReportAppPurchaseRequest(String str, String str2, String str3, String str4, String str5) {
        this.priductId = str;
        this.purchaseToken = str2;
        this.transactionId = str3;
        this.unit = str4;
        this.amount = str5;
        HomeActivity.Companion companion = HomeActivity.INSTANCE;
        this.cardClassId = companion.getCardClassId();
        this.novelId = companion.getNovelId();
        this.novelChapterId = companion.getNovelChapterId();
        this.source = companion.getSource();
    }
}
