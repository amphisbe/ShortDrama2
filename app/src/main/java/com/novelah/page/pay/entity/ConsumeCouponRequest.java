package com.novelah.page.pay.entity;

import com.example.mvvm.utils.Lil;
import java.io.Serializable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class ConsumeCouponRequest implements Serializable {
    private String couponId;
    private String paymentPlatform;
    private String Method = "consumeCoupon";
    private String userId = Lil.m4426IL();

    public ConsumeCouponRequest(String str, String str2) {
        this.paymentPlatform = str;
        this.couponId = str2;
    }
}
