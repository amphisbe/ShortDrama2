package com.blankj.utilcode.util;

import android.app.Service;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public abstract class MessengerUtils {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static ConcurrentHashMap f24817IL1Iii = new ConcurrentHashMap();

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static Map f24818ILil = new HashMap();

    public static class ServerService extends Service {

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public final Messenger f4419L11;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final ConcurrentHashMap f4420ill = new ConcurrentHashMap();

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final Handler f4421;

        public class IL1Iii extends Handler {
            public IL1Iii() {
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                int i = message.what;
                if (i == 0) {
                    ServerService.this.f4420ill.put(Integer.valueOf(message.arg1), message.replyTo);
                    return;
                }
                if (i == 1) {
                    ServerService.this.f4420ill.remove(Integer.valueOf(message.arg1));
                } else if (i != 2) {
                    super.handleMessage(message);
                } else {
                    ServerService.this.Ilil(message);
                    ServerService.this.m4125IL(message);
                }
            }
        }

        @Override // android.app.Service
        public int onStartCommand(Intent intent, int i, int i2) {
            Bundle extras;
            if (intent != null && (extras = intent.getExtras()) != null) {
                Message messageObtain = Message.obtain(this.f4421, 2);
                messageObtain.replyTo = this.f4419L11;
                messageObtain.setData(extras);
                Ilil(messageObtain);
                m4125IL(messageObtain);
            }
            return 2;
        }

        public final void Ilil(Message message) {
            for (Messenger messenger : this.f4420ill.values()) {
                if (messenger != null) {
                    try {
                        messenger.send(message);
                    } catch (RemoteException e) {
                        e.printStackTrace();
                    }
                }
            }
        }

        @Override // android.app.Service
        public IBinder onBind(Intent intent) {
            return this.f4419L11.getBinder();
        }

        public ServerService() {
            IL1Iii iL1Iii = new IL1Iii();
            this.f4421 = iL1Iii;
            this.f4419L11 = new Messenger(iL1Iii);
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final void m4125IL(Message message) {
            String string;
            Bundle data = message.getData();
            if (data != null && (string = data.getString("MESSENGER_UTILS")) != null) {
                androidx.privacysandbox.ads.adservices.topics.IL1Iii.IL1Iii(MessengerUtils.f24817IL1Iii.get(string));
            }
        }
    }
}
