package com.google.firebase.messaging;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import com.google.android.gms.cloudmessaging.CloudMessage;
import com.google.android.gms.cloudmessaging.Rpc;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.ExecutorService;
import liIi.ILLIi;
import liIi.L11I;
import liIi.llL1ii;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class FirebaseMessagingService extends EnhancedIntentService {
    public static final String ACTION_DIRECT_BOOT_REMOTE_INTENT = "com.google.firebase.messaging.RECEIVE_DIRECT_BOOT";

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public static final Queue f27197LLL = new ArrayDeque(10);

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public Rpc f7562lliiI1;

    @WorkerThread
    public void onDeletedMessages() {
    }

    @WorkerThread
    public void onMessageReceived(@NonNull RemoteMessage remoteMessage) {
    }

    @WorkerThread
    @Deprecated
    public void onMessageSent(@NonNull String str) {
    }

    @WorkerThread
    public void onNewToken(@NonNull String str) {
    }

    @WorkerThread
    @Deprecated
    public void onSendError(@NonNull String str, @NonNull Exception exc) {
    }

    public final Rpc ILL(Context context) {
        if (this.f7562lliiI1 == null) {
            this.f7562lliiI1 = new Rpc(context.getApplicationContext());
        }
        return this.f7562lliiI1;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final void m6785Ll1(Intent intent) {
        if (!m6784IiL(intent.getStringExtra("google.message_id"))) {
            m6787lIiI(intent);
        }
        ILL(this).messageHandled(new CloudMessage(intent));
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final void m6787lIiI(Intent intent) {
        String stringExtra = intent.getStringExtra("message_type");
        if (stringExtra == null) {
            stringExtra = "gcm";
        }
        switch (stringExtra) {
            case "deleted_messages":
                onDeletedMessages();
                break;
            case "gcm":
                ILil.m6818l(intent);
                m6786L11I(intent);
                break;
            case "send_error":
                onSendError(m6788il(intent), new SendException(intent.getStringExtra("error")));
                break;
            case "send_event":
                onMessageSent(intent.getStringExtra("google.message_id"));
                break;
        }
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final String m6788il(Intent intent) {
        String stringExtra = intent.getStringExtra("google.message_id");
        return stringExtra == null ? intent.getStringExtra("message_id") : stringExtra;
    }

    @Override // com.google.firebase.messaging.EnhancedIntentService
    public Intent Ilil(Intent intent) {
        return ILLIi.ILil().I1I();
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final boolean m6784IiL(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        Queue queue = f27197LLL;
        if (queue.contains(str)) {
            Log.isLoggable("FirebaseMessaging", 3);
            return true;
        }
        if (queue.size() >= 10) {
            queue.remove();
        }
        queue.add(str);
        return false;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final void m6786L11I(Intent intent) {
        Bundle extras = intent.getExtras();
        if (extras == null) {
            extras = new Bundle();
        }
        extras.remove("androidx.content.wakelockid");
        if (I1I.iIlLiL(extras)) {
            I1I i1i = new I1I(extras);
            ExecutorService executorServiceIlil = llL1ii.Ilil();
            try {
                if (new L11I(this, i1i, executorServiceIlil).IL1Iii()) {
                    return;
                }
                executorServiceIlil.shutdown();
                if (ILil.m6806L111(intent)) {
                    ILil.I11L(intent);
                }
            } finally {
                executorServiceIlil.shutdown();
            }
        }
        onMessageReceived(new RemoteMessage(extras));
    }

    @Override // com.google.firebase.messaging.EnhancedIntentService
    public void handleIntent(Intent intent) {
        String action = intent.getAction();
        if (!"com.google.android.c2dm.intent.RECEIVE".equals(action) && !ACTION_DIRECT_BOOT_REMOTE_INTENT.equals(action)) {
            if ("com.google.firebase.messaging.NEW_TOKEN".equals(action)) {
                onNewToken(intent.getStringExtra(BidResponsed.KEY_TOKEN));
                return;
            } else {
                intent.getAction();
                return;
            }
        }
        m6785Ll1(intent);
    }
}
