package com.novelah.service;

import android.text.TextUtils;
import com.example.mvvm.utils.Lil;
import com.example.mvvm.utils.MainConstant;
import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.RemoteMessage;
import com.novelah.net.JavaToKotlinNet;
import com.novelah.net.request.UpdateUserGooglePushTokenReq;
import com.ruite.ad.utils.SPUtils;
import lili.lLi1LL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class MessagingService extends FirebaseMessagingService {
    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void onDeletedMessages() {
        super.onDeletedMessages();
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void onMessageReceived(RemoteMessage remoteMessage) {
        super.onMessageReceived(remoteMessage);
        if (remoteMessage != null) {
            try {
                new lLi1LL().m13193lL(this, (String) remoteMessage.getData().get("title"), (String) remoteMessage.getData().get("body"));
            } catch (Exception unused) {
            }
        }
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void onNewToken(String str) {
        super.onNewToken(str);
        SPUtils.putString(MainConstant.GOOGLE_MESSAGE_TOKEN, str);
        if (!TextUtils.isEmpty(Lil.m4426IL())) {
            JavaToKotlinNet.INSTANCE.updateUserGooglePushToken(new UpdateUserGooglePushTokenReq(str));
        }
    }
}
