package com.bytedance.sdk.component;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.GuardedBy;
import com.bytedance.sdk.component.pFY;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class ax {

    @GuardedBy("sLock")
    private static volatile Handler pFY;
    private static final Object gb = new Object();

    @GuardedBy("sLock")
    private static final LinkedList<Runnable> ax = new LinkedList<>();
    private static Object gq = new Object();

    public static class gb extends Handler {
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what == 1) {
                try {
                    ax.ax();
                } catch (OutOfMemoryError unused) {
                }
            }
        }

        public gb(Looper looper) {
            super(looper);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void ax() {
        LinkedList linkedList;
        synchronized (gq) {
            try {
                synchronized (gb) {
                    LinkedList<Runnable> linkedList2 = ax;
                    linkedList = (LinkedList) linkedList2.clone();
                    linkedList2.clear();
                    pFY().removeMessages(1);
                }
                if (linkedList.size() > 0) {
                    Iterator it = linkedList.iterator();
                    while (it.hasNext()) {
                        ((Runnable) it.next()).run();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void gb(Runnable runnable, boolean z) {
        try {
            Handler handlerPFY = pFY();
            synchronized (gb) {
                try {
                    ax.add(runnable);
                    if (z) {
                        handlerPFY.sendEmptyMessageDelayed(1, 100L);
                    } else {
                        handlerPFY.sendEmptyMessage(1);
                    }
                } finally {
                }
            }
        } catch (OutOfMemoryError unused) {
        }
    }

    private static Handler pFY() {
        Handler handler;
        if (pFY != null) {
            return pFY;
        }
        synchronized (gb) {
            try {
                if (pFY == null) {
                    pFY.gb gbVar = pFY.gb;
                    HandlerThread safeHandlerThread = gbVar != null ? gbVar.getSafeHandlerThread("queued-work-looper", -2) : null;
                    if (safeHandlerThread == null) {
                        safeHandlerThread = new HandlerThread("queued-work-looper", -2);
                        safeHandlerThread.start();
                    }
                    pFY = new gb(safeHandlerThread.getLooper());
                }
                handler = pFY;
            } catch (Throwable th) {
                throw th;
            }
        }
        return handler;
    }
}
