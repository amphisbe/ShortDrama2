package com.tapjoy.internal;

import com.tapjoy.TJCurrency;
import com.tapjoy.TJSetUserIDListener;
import com.tapjoy.TJUser;
import com.tapjoy.TapjoyConnectCore;
import com.tapjoy.TapjoyLog;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class s1 extends q1 {
    public TJCurrency b = null;
    public final ExecutorService c = Executors.newSingleThreadExecutor();

    /* JADX WARN: Removed duplicated region for block: B:23:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005d A[Catch: all -> 0x001a, TryCatch #1 {, blocks: (B:3:0x0001, B:5:0x0008, B:7:0x000f, B:14:0x0021, B:16:0x0029, B:17:0x0036, B:19:0x003e, B:22:0x0045, B:25:0x005d, B:27:0x0064, B:30:0x006f, B:32:0x0078, B:34:0x007f, B:37:0x008a, B:38:0x00a5, B:45:0x00b0, B:47:0x00b9, B:50:0x00c6, B:52:0x00cf), top: B:57:0x0001, inners: #2, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x006f A[Catch: all -> 0x001a, TRY_ENTER, TryCatch #1 {, blocks: (B:3:0x0001, B:5:0x0008, B:7:0x000f, B:14:0x0021, B:16:0x0029, B:17:0x0036, B:19:0x003e, B:22:0x0045, B:25:0x005d, B:27:0x0064, B:30:0x006f, B:32:0x0078, B:34:0x007f, B:37:0x008a, B:38:0x00a5, B:45:0x00b0, B:47:0x00b9, B:50:0x00c6, B:52:0x00cf), top: B:57:0x0001, inners: #2, #4 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized boolean a(android.content.Context r6, java.lang.String r7, java.util.Hashtable r8, com.tapjoy.TJConnectListener r9) {
        /*
            Method dump skipped, instruction units count: 222
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tapjoy.internal.s1.a(android.content.Context, java.lang.String, java.util.Hashtable, com.tapjoy.TJConnectListener):boolean");
    }

    public final void b(final String str, final TJSetUserIDListener tJSetUserIDListener) {
        if (a("setUserID")) {
            this.c.submit(new Runnable() { // from class: iL丨1.iI丨LLL1
                @Override // java.lang.Runnable
                public final void run() {
                    TJUser.INSTANCE.setUserIdRequest(str, tJSetUserIDListener);
                }
            });
        } else if (tJSetUserIDListener != null) {
            tJSetUserIDListener.onSetUserIDFailure("Tapjoy SDK is not connected");
            tJSetUserIDListener.onSetUserIDFailure(0, "Tapjoy SDK is not connected");
        }
    }

    public static boolean a(String str) {
        if (TapjoyConnectCore.getInstance().isConnected()) {
            return true;
        }
        TapjoyLog.w("Can not call " + str + " because Tapjoy SDK has not successfully connected.");
        return false;
    }
}
