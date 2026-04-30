package com.bytedance.sdk.component.cHk.pFY.gb.pFY.ax;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.bytedance.sdk.component.cHk.pFY.gb.Ofk;
import com.bytedance.sdk.component.cHk.pFY.gb.gb.gq;
import com.bytedance.sdk.component.cHk.pFY.gb.jK;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class ax extends HandlerThread implements Handler.Callback {
    private static int BPf = 200;
    private static int ZMn = 10;
    private final int CJb;
    private volatile long Czi;
    private volatile Handler Db;
    private final int ED;
    private final long Is;
    private final long LQ;
    private volatile long Ofk;
    private final AtomicInteger Rct;
    private final AtomicInteger YM;
    private final Object ax;
    private volatile int cHk;
    private final int eo;
    private long fw;
    protected gq gb;
    private com.bytedance.sdk.component.cHk.pFY.gb.pFY.ax gq;
    private final AtomicInteger id;
    private final PriorityBlockingQueue<com.bytedance.sdk.component.cHk.pFY.gb.gq.gb> jK;
    private final AtomicInteger kf;
    private volatile boolean pFY;
    private final List<com.bytedance.sdk.component.cHk.pFY.gb.gq.gb> pn;

    private void ax() {
        com.bytedance.sdk.component.cHk.pFY.gb.ax.ax.gb("sendServerBusyOrRoutineErrorRetryMessage");
        gq();
        com.bytedance.sdk.component.cHk.pFY.gb.ax.pFY.gb(com.bytedance.sdk.component.cHk.pFY.gb.pFY.gq.gq.UF(), 1);
        ax(1);
    }

    private void gq() {
        if (!isAlive()) {
            com.bytedance.sdk.component.cHk.pFY.gb.ax.ax.gb("th dead");
            com.bytedance.sdk.component.cHk.pFY.gb.pFY.gq.gb.gq();
        } else {
            if (gb()) {
                return;
            }
            com.bytedance.sdk.component.cHk.pFY.gb.ax.ax.gb("monitor  mLogThread ");
            ax(6);
        }
    }

    private void jK() {
        while (gb()) {
            try {
                com.bytedance.sdk.component.cHk.pFY.gb.pFY.gb.gb gbVar = com.bytedance.sdk.component.cHk.pFY.gb.pFY.gq.gq;
                com.bytedance.sdk.component.cHk.pFY.gb.ax.pFY.gb(gbVar.Ofk(), 1);
                com.bytedance.sdk.component.cHk.pFY.gb.gq.gb gbVarPoll = this.jK.poll(this.fw, TimeUnit.MILLISECONDS);
                int size = this.jK.size();
                com.bytedance.sdk.component.cHk.pFY.gb.ax.ax.gb("poll size:".concat(String.valueOf(size)));
                if (gbVarPoll instanceof com.bytedance.sdk.component.cHk.pFY.gb.gq.pFY) {
                    gb(gbVarPoll, size);
                } else if (gbVarPoll == null) {
                    int iIncrementAndGet = this.id.incrementAndGet();
                    com.bytedance.sdk.component.cHk.pFY.gb.ax.pFY.gb(gbVar.jnv(), 1);
                    if (gq(iIncrementAndGet)) {
                        cHk();
                        return;
                    } else if (iIncrementAndGet < 4) {
                        com.bytedance.sdk.component.cHk.pFY.gb.ax.ax.gb("timeoutCount:".concat(String.valueOf(iIncrementAndGet)));
                        this.cHk = 1;
                        pFY((com.bytedance.sdk.component.cHk.pFY.gb.gq.gb) null);
                    }
                } else {
                    gb(gbVarPoll);
                    pFY(gbVarPoll);
                }
            } catch (Throwable th) {
                com.bytedance.sdk.component.cHk.pFY.gb.ax.ax.gq("run exception:" + th.getMessage());
                com.bytedance.sdk.component.cHk.pFY.gb.ax.pFY.gb(com.bytedance.sdk.component.cHk.pFY.gb.pFY.gq.gq.iwK(), 1);
            }
        }
    }

    public ax(PriorityBlockingQueue<com.bytedance.sdk.component.cHk.pFY.gb.gq.gb> priorityBlockingQueue) {
        super("csj_log");
        this.pFY = true;
        this.ax = new Object();
        this.Czi = 0L;
        this.Ofk = 0L;
        this.id = new AtomicInteger(0);
        this.LQ = 5000L;
        this.Is = 5000000000L;
        this.Rct = new AtomicInteger(0);
        this.pn = new ArrayList();
        this.kf = new AtomicInteger(0);
        this.YM = new AtomicInteger(0);
        this.fw = 60000L;
        this.CJb = 1;
        this.eo = 2;
        this.ED = 3;
        this.jK = priorityBlockingQueue;
        this.gb = new com.bytedance.sdk.component.cHk.pFY.gb.gb.pFY();
        if (com.bytedance.sdk.component.cHk.pFY.gb.pFY.pFY()) {
            return;
        }
        long jIs = Ofk.Czi().YM().Is();
        if (jIs > 0) {
            this.fw = jIs;
        }
    }

    private void Czi() {
        if (this.jK.size() >= 100) {
            for (int i = 0; i < 100; i++) {
                com.bytedance.sdk.component.cHk.pFY.gb.gq.gb gbVarPoll = this.jK.poll();
                if (gbVarPoll instanceof com.bytedance.sdk.component.cHk.pFY.gb.gq.pFY) {
                    com.bytedance.sdk.component.cHk.pFY.gb.ax.ax.gb("ignore tm");
                } else if (gbVarPoll != null) {
                    gb(gbVarPoll);
                } else {
                    com.bytedance.sdk.component.cHk.pFY.gb.ax.ax.gq("event == null");
                }
            }
        }
    }

    private void LQ() {
        long jNanoTime;
        com.bytedance.sdk.component.cHk.pFY.gb.pFY.gq gqVar;
        if (this.Db.hasMessages(11)) {
            id();
        } else {
            jK(1);
        }
        com.bytedance.sdk.component.cHk.pFY.gb.ax.ax.gb("afterUpload message:" + this.cHk);
        com.bytedance.sdk.component.cHk.pFY.gb.pFY.gb.gb gbVar = com.bytedance.sdk.component.cHk.pFY.gb.pFY.gq.gq;
        com.bytedance.sdk.component.cHk.pFY.gb.ax.pFY.gb(gbVar.pFY(), 1);
        if (this.cHk == 2) {
            com.bytedance.sdk.component.cHk.pFY.gb.ax.pFY.gb(gbVar.Czi(), 1);
            synchronized (this.ax) {
                try {
                    try {
                        long jNanoTime2 = System.nanoTime();
                        this.ax.wait(5000L);
                        jNanoTime = System.nanoTime() - jNanoTime2;
                        StringBuilder sb = new StringBuilder("afterUpload delta:");
                        sb.append(jNanoTime);
                        sb.append(" start:");
                        sb.append(jNanoTime2);
                        sb.append("condition:");
                        gqVar = com.bytedance.sdk.component.cHk.pFY.gb.pFY.gq.gb;
                        sb.append(gqVar.pFY || gqVar.ax);
                        com.bytedance.sdk.component.cHk.pFY.gb.ax.ax.gb(sb.toString());
                    } catch (InterruptedException e) {
                        com.bytedance.sdk.component.cHk.pFY.gb.ax.ax.gq("wait exception:" + e.getMessage());
                    }
                    if (jNanoTime < 5000000000L && 5000000000L - jNanoTime >= 50000000) {
                        if (!gqVar.pFY && !gqVar.ax) {
                            com.bytedance.sdk.component.cHk.pFY.gb.ax.ax.ax("afterUpload meet notifyRunOnce again");
                            com.bytedance.sdk.component.cHk.pFY.gb.ax.pFY.gb(gbVar.Xia(), 1);
                            ax(2);
                            return;
                        }
                        com.bytedance.sdk.component.cHk.pFY.gb.ax.pFY.gb(gbVar.Is(), 1);
                        com.bytedance.sdk.component.cHk.pFY.gb.ax.ax.gq("afterUpload wait serverBusy");
                        return;
                    }
                    com.bytedance.sdk.component.cHk.pFY.gb.ax.ax.gq("afterUpload wait timeout");
                    com.bytedance.sdk.component.cHk.pFY.gb.ax.pFY.gb(gbVar.LQ(), 1);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    private boolean Ofk() {
        if (com.bytedance.sdk.component.cHk.pFY.gb.pFY.gq.gb.pFY) {
            return this.cHk == 4 || this.cHk == 7 || this.cHk == 6 || this.cHk == 5 || this.cHk == 2;
        }
        return false;
    }

    private void cHk() {
        com.bytedance.sdk.component.cHk.pFY.gb.ax.pFY.gb(com.bytedance.sdk.component.cHk.pFY.gb.pFY.gq.gq.ED(), 1);
        gb(false);
        com.bytedance.sdk.component.cHk.pFY.gb.pFY.gq.gb.ax();
        com.bytedance.sdk.component.cHk.pFY.gb.ax.ax.ax("exit log thread");
    }

    private void id() {
        try {
            if (this.jK.size() != 0 || !this.Db.hasMessages(11) || !gb()) {
                com.bytedance.sdk.component.cHk.pFY.gb.ax.ax.gb("_opt", "on eventLoop block");
            } else {
                gb(false);
                com.bytedance.sdk.component.cHk.pFY.gb.ax.ax.gb("_opt", "on handler block");
            }
        } catch (Exception e) {
            com.bytedance.sdk.component.cHk.pFY.gb.ax.ax.gq(e.getMessage());
        }
    }

    public static void pFY(int i) {
        BPf = i;
        com.bytedance.sdk.component.cHk.pFY.gb.ax.ax.pFY("PADLT", "applog_interval=".concat(String.valueOf(i)));
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        int i = message.what;
        try {
        } catch (Throwable th) {
            com.bytedance.sdk.component.cHk.pFY.gb.ax.ax.gq("error:" + th.getMessage());
        }
        if (i == 1) {
            com.bytedance.sdk.component.cHk.pFY.gb.ax.ax.gb("HANDLER_MESSAGE_INIT");
            com.bytedance.sdk.component.cHk.pFY.gb.ax.pFY.gb(com.bytedance.sdk.component.cHk.pFY.gb.pFY.gq.gq.id(), 1);
            pFY();
            gb(true);
            jK();
        } else {
            if (i != 2 && i != 3) {
                if (i == 11) {
                    com.bytedance.sdk.component.cHk.pFY.gb.ax.ax.gb("_opt", "do upload");
                    ArrayList arrayList = new ArrayList(this.pn);
                    this.pn.clear();
                    gb((List<com.bytedance.sdk.component.cHk.pFY.gb.gq.gb>) arrayList, false, "timeout_dispatch");
                    LQ();
                }
                return true;
            }
            com.bytedance.sdk.component.cHk.pFY.gb.ax.ax.gb("-----------------server busy handleMessage---------------- ");
            ax();
        }
        return true;
    }

    @Override // android.os.HandlerThread
    public void onLooperPrepared() {
        super.onLooperPrepared();
        this.Db = new Handler(getLooper(), this);
        com.bytedance.sdk.component.cHk.pFY.gb.pFY.gq.gb.gb(this.Db);
        this.Db.sendEmptyMessage(1);
        com.bytedance.sdk.component.cHk.pFY.gb.ax.ax.gb("onLooperPrepared");
    }

    public static void gb(int i) {
        ZMn = i;
        com.bytedance.sdk.component.cHk.pFY.gb.ax.ax.pFY("PADLT", "config size=".concat(String.valueOf(i)));
    }

    private void pFY() {
        long jZMn = Ofk.Czi().ZMn();
        if (jZMn <= 0) {
            return;
        }
        this.gb.gb(Integer.MAX_VALUE, jZMn);
    }

    public void ax(int i) {
        try {
            boolean zGb = gb(i, com.bytedance.sdk.component.cHk.pFY.gb.pFY.gq.gb.pFY);
            com.bytedance.sdk.component.cHk.pFY.gb.ax.ax.ax("notify flush : " + zGb + " " + i);
            if (i != 6 && !zGb) {
                return;
            }
            com.bytedance.sdk.component.cHk.pFY.gb.gq.pFY pfy = new com.bytedance.sdk.component.cHk.pFY.gb.gq.pFY();
            pfy.gb(i);
            this.jK.add(pfy);
            jK(3);
        } catch (Throwable th) {
            com.bytedance.sdk.component.cHk.pFY.gb.ax.ax.gq(th.getMessage());
        }
    }

    private void pFY(com.bytedance.sdk.component.cHk.pFY.gb.gq.gb gbVar) {
        if (com.bytedance.sdk.component.cHk.pFY.gb.ax.gb.pFY() && Ofk.Czi().gb()) {
            com.bytedance.sdk.component.cHk.pFY.gb.ax.ax.ax("upload cancel meet delay");
            return;
        }
        int i = 0;
        if (Ofk()) {
            com.bytedance.sdk.component.cHk.pFY.gb.ax.ax.ax("upload cancel:" + com.bytedance.sdk.component.cHk.pFY.gb.ax.gb.gb(this.cHk));
            com.bytedance.sdk.component.cHk.pFY.gb.ax.pFY.gb(com.bytedance.sdk.component.cHk.pFY.gb.pFY.gq.gq.Rct(), 1);
            if (this.jK.size() != 0) {
                return;
            }
            if (!this.Db.hasMessages(2)) {
                com.bytedance.sdk.component.cHk.pFY.gb.pFY.gq.gb.pFY = false;
                this.Ofk = 0L;
                this.Czi = 0L;
                this.kf.set(0);
                this.YM.set(0);
            } else {
                gb(false);
                return;
            }
        }
        do {
            boolean zGb = gb(this.cHk, com.bytedance.sdk.component.cHk.pFY.gb.pFY.gq.gb.pFY);
            com.bytedance.sdk.component.cHk.pFY.gb.ax.gb.gb(zGb, this.cHk, gbVar);
            com.bytedance.sdk.component.cHk.pFY.gb.ax.pFY.gb(com.bytedance.sdk.component.cHk.pFY.gb.pFY.gq.gq.Db(), 1);
            if (zGb) {
                List<com.bytedance.sdk.component.cHk.pFY.gb.gq.gb> listGb = this.gb.gb(this.cHk, -1, null);
                if (listGb == null) {
                    com.bytedance.sdk.component.cHk.pFY.gb.ax.ax.pFY("_opt", " no event need upload");
                    id();
                } else {
                    com.bytedance.sdk.component.cHk.pFY.gb.ax.ax.pFY("_opt", "prepare upload size=" + listGb.size() + "  times=" + i);
                    gb(listGb);
                }
            } else {
                id();
            }
            i++;
            com.bytedance.sdk.component.cHk.pFY.gb.ax.ax.pFY("_opt", "loop times=" + i + " needupload:" + zGb);
            if (!zGb) {
                return;
            }
        } while (i <= 6);
    }

    public void gb(boolean z) {
        this.pFY = z;
    }

    private boolean gq(int i) {
        if (i < 4 || this.Rct.get() != 0) {
            return false;
        }
        com.bytedance.sdk.component.cHk.pFY.gb.pFY.gq gqVar = com.bytedance.sdk.component.cHk.pFY.gb.pFY.gq.gb;
        return (gqVar.pFY || gqVar.ax) ? false : true;
    }

    public boolean gb() {
        return this.pFY;
    }

    public boolean gb(int i, boolean z) {
        jK jKVarYM = Ofk.Czi().YM();
        if (jKVarYM != null && jKVarYM.gb(Ofk.Czi().cHk())) {
            return this.gb.gb(i, z);
        }
        com.bytedance.sdk.component.cHk.pFY.gb.ax.ax.gq("AdThread NET IS NOT AVAILABLE!!!");
        return false;
    }

    public void gb(com.bytedance.sdk.component.cHk.pFY.gb.gq.gb gbVar, boolean z) {
        if (gbVar == null) {
            return;
        }
        com.bytedance.sdk.component.cHk.pFY.gb.ax.ax.gb("ignore result : " + z + ":" + this.pFY + " adType: " + ((int) gbVar.gq()));
        if (z) {
            if (this.Db != null) {
                ArrayList arrayList = new ArrayList(1);
                arrayList.add(gbVar);
                gb((List<com.bytedance.sdk.component.cHk.pFY.gb.gq.gb>) arrayList, true, "ignore_result_dispatch");
                return;
            }
            com.bytedance.sdk.component.cHk.pFY.gb.ax.ax.gq("handler is null，ignore is true");
            return;
        }
        this.jK.add(gbVar);
        jK(2);
    }

    private void jK(int i) {
        if (!gb()) {
            if (this.Db == null) {
                return;
            }
            com.bytedance.sdk.component.cHk.pFY.gb.pFY.gb.gb gbVar = com.bytedance.sdk.component.cHk.pFY.gb.pFY.gq.gq;
            com.bytedance.sdk.component.cHk.pFY.gb.ax.pFY.gb(gbVar.ax(), 1);
            if (this.Db.hasMessages(1)) {
                return;
            }
            if (i == 1) {
                com.bytedance.sdk.component.cHk.pFY.gb.ax.pFY.gb(gbVar.cHk(), 1);
            } else if (i == 2) {
                com.bytedance.sdk.component.cHk.pFY.gb.ax.pFY.gb(gbVar.gq(), 1);
            } else if (i == 3) {
                com.bytedance.sdk.component.cHk.pFY.gb.ax.pFY.gb(gbVar.jK(), 1);
            }
            this.Db.sendEmptyMessage(1);
            return;
        }
        com.bytedance.sdk.component.cHk.pFY.gb.ax.pFY.gb(com.bytedance.sdk.component.cHk.pFY.gb.pFY.gq.gq.gb(), 1);
    }

    private void gb(com.bytedance.sdk.component.cHk.pFY.gb.gq.gb gbVar, int i) {
        this.id.set(0);
        com.bytedance.sdk.component.cHk.pFY.gb.ax.ax.gb("handleThreadMessage()");
        if (i == 0) {
            this.cHk = ((com.bytedance.sdk.component.cHk.pFY.gb.gq.pFY) gbVar).Is();
            if (this.cHk != 6) {
                com.bytedance.sdk.component.cHk.pFY.gb.ax.pFY.gb(com.bytedance.sdk.component.cHk.pFY.gb.pFY.gq.gq.HzY(), 1);
                pFY(gbVar);
                return;
            }
            return;
        }
        com.bytedance.sdk.component.cHk.pFY.gb.gq.pFY pfy = (com.bytedance.sdk.component.cHk.pFY.gb.gq.pFY) gbVar;
        if (pfy.Is() == 1) {
            this.cHk = 1;
            pFY(gbVar);
        } else if (pfy.Is() == 2) {
            com.bytedance.sdk.component.cHk.pFY.gb.ax.ax.gb("before size:".concat(String.valueOf(i)));
            Czi();
            com.bytedance.sdk.component.cHk.pFY.gb.ax.ax.gb("after size :".concat(String.valueOf(i)));
            this.cHk = 2;
            pFY(gbVar);
        }
    }

    private void pFY(List<com.bytedance.sdk.component.cHk.pFY.gb.gq.gb> list) {
        this.pn.addAll(list);
        com.bytedance.sdk.component.cHk.pFY.gb.ax.ax.pFY("PADLT", "a batch applog generation cur=" + this.pn.size());
        jK jKVarYM = Ofk.Czi().YM();
        if (jKVarYM != null && jKVarYM.id() != null) {
            ZMn = jKVarYM.id().pFY();
        }
        if (this.pn.size() >= ZMn) {
            if (this.Db.hasMessages(11)) {
                this.Db.removeMessages(11);
            }
            ArrayList arrayList = new ArrayList(this.pn);
            this.pn.clear();
            gb((List<com.bytedance.sdk.component.cHk.pFY.gb.gq.gb>) arrayList, false, "max_size_dispatch");
            LQ();
            com.bytedance.sdk.component.cHk.pFY.gb.ax.ax.pFY("PADLT", "batch applog report ( size ) " + ZMn);
            return;
        }
        if (this.jK.size() == 0) {
            gb(false);
            if (this.Db.hasMessages(11)) {
                this.Db.removeMessages(11);
            }
            if (this.Db.hasMessages(1)) {
                this.Db.removeMessages(1);
            }
            long jGb = BPf;
            if (jKVarYM != null && jKVarYM.id() != null) {
                jGb = jKVarYM.id().gb();
            }
            this.Db.sendEmptyMessageDelayed(11, jGb);
            com.bytedance.sdk.component.cHk.pFY.gb.ax.ax.pFY("PADLT", "batch applog report delay ( time )".concat(String.valueOf(jGb)));
            return;
        }
        com.bytedance.sdk.component.cHk.pFY.gb.ax.ax.gb("_opt", "continue save event until size >= 10 ：" + this.pFY + " " + this.pn.size());
    }

    private void gb(com.bytedance.sdk.component.cHk.pFY.gb.gq.gb gbVar) {
        this.id.set(0);
        com.bytedance.sdk.component.cHk.pFY.gb.pFY.gq gqVar = com.bytedance.sdk.component.cHk.pFY.gb.pFY.gq.gb;
        if (gqVar.pFY) {
            this.cHk = 5;
        } else if (gqVar.ax) {
            this.cHk = 7;
        } else {
            this.cHk = 4;
        }
        com.bytedance.sdk.component.cHk.pFY.gb.ax.pFY.gb(com.bytedance.sdk.component.cHk.pFY.gb.pFY.gq.gq.cP(), 1);
        this.gb.gb(gbVar, this.cHk);
        com.bytedance.sdk.component.cHk.pFY.gb.ax.gb.Czi(gbVar);
    }

    private void gb(List<com.bytedance.sdk.component.cHk.pFY.gb.gq.gb> list, String str) {
        gb(str);
        gb(list, false, str);
        LQ();
    }

    private void gb(List<com.bytedance.sdk.component.cHk.pFY.gb.gq.gb> list) {
        if (list.size() != 0) {
            com.bytedance.sdk.component.cHk.pFY.gb.ax.gb.gb(list, this.jK.size());
            if (list.size() <= 1 && !com.bytedance.sdk.component.cHk.pFY.gb.ax.gb.ax()) {
                com.bytedance.sdk.component.cHk.pFY.gb.gq.gb gbVar = list.get(0);
                if (gbVar != null) {
                    if (gbVar.jK() == 1) {
                        gb(list, "highPriority");
                        com.bytedance.sdk.component.cHk.pFY.gb.ax.ax.pFY("PADLT", "Single high priority （ applog ）");
                        return;
                    }
                    if (gbVar.gq() == 0 && gbVar.jK() == 2) {
                        if (gbVar.pFY() == 3) {
                            gb(list, "version_v3");
                            return;
                        } else {
                            pFY(list);
                            return;
                        }
                    }
                    if (gbVar.gq() == 1) {
                        com.bytedance.sdk.component.cHk.pFY.gb.ax.ax.pFY("PADLT", "Stats batch report （ stats ）");
                        gb(list, "stats");
                        return;
                    } else if (gbVar.gq() == 3) {
                        gb(list, "adType_v3");
                        return;
                    } else if (gbVar.gq() == 2) {
                        com.bytedance.sdk.component.cHk.pFY.gb.ax.ax.pFY("PADLT", "Single high priority （ stats ）");
                        gb(list, "other");
                        return;
                    } else {
                        com.bytedance.sdk.component.cHk.pFY.gb.ax.ax.gb("_opt", "adLogEvent adType error");
                        return;
                    }
                }
                com.bytedance.sdk.component.cHk.pFY.gb.ax.ax.gb("_opt", "adLogEvent is null");
                return;
            }
            com.bytedance.sdk.component.cHk.pFY.gb.ax.ax.pFY("PADLT", "Batch report（ local or stats )");
            gb(list, "batchRead");
            return;
        }
        id();
        com.bytedance.sdk.component.cHk.pFY.gb.ax.ax.gb("_opt", "list is empty");
    }

    private void pFY(List<com.bytedance.sdk.component.cHk.pFY.gb.gq.gb> list, final boolean z, final long j) {
        this.Rct.incrementAndGet();
        com.bytedance.sdk.component.cHk.pFY.gb.ax.pFY.gb(com.bytedance.sdk.component.cHk.pFY.gb.pFY.gq.gq.Cp(), 1);
        try {
            HashMap map = new HashMap();
            Iterator<com.bytedance.sdk.component.cHk.pFY.gb.gq.gb> it = list.iterator();
            while (it.hasNext()) {
                com.bytedance.sdk.component.cHk.pFY.gb.gq.gb next = it.next();
                int iLQ = next == null ? 0 : next.LQ();
                if (map.get(Integer.valueOf(iLQ)) == null) {
                    map.put(Integer.valueOf(iLQ), new ArrayList());
                }
                ((List) map.get(Integer.valueOf(iLQ))).add(next);
            }
            for (Integer num : map.keySet()) {
                if (num.intValue() != 0 && Ofk.Czi().ax() != null && Ofk.Czi().ax().get(num) != null) {
                    Ofk.Czi().ax().get(num).gb(list, new com.bytedance.sdk.component.cHk.pFY.gb.pFY.pFY() { // from class: com.bytedance.sdk.component.cHk.pFY.gb.pFY.ax.ax.3
                        @Override // com.bytedance.sdk.component.cHk.pFY.gb.pFY.pFY
                        public void gb(List<gb> list2) {
                            try {
                                ax.this.Rct.decrementAndGet();
                                if (list2 == null || list2.size() == 0) {
                                    return;
                                }
                                int size = list2.size();
                                for (int i = 0; i < size; i++) {
                                    gb gbVar = list2.get(i);
                                    if (gbVar != null) {
                                        ax.this.gb(z, gbVar.gb(), gbVar.pFY(), j);
                                    }
                                }
                            } catch (Exception unused) {
                            }
                        }
                    });
                } else {
                    this.gq.gb(list, new com.bytedance.sdk.component.cHk.pFY.gb.pFY.pFY() { // from class: com.bytedance.sdk.component.cHk.pFY.gb.pFY.ax.ax.2
                        @Override // com.bytedance.sdk.component.cHk.pFY.gb.pFY.pFY
                        public void gb(List<gb> list2) {
                            try {
                                ax.this.Rct.decrementAndGet();
                                if (list2 == null || list2.size() == 0) {
                                    return;
                                }
                                int size = list2.size();
                                for (int i = 0; i < size; i++) {
                                    gb gbVar = list2.get(i);
                                    if (gbVar != null) {
                                        ax.this.gb(z, gbVar.gb(), gbVar.pFY(), j);
                                    }
                                }
                            } catch (Exception unused) {
                            }
                        }
                    });
                }
            }
        } catch (Exception e) {
            com.bytedance.sdk.component.cHk.pFY.gb.ax.ax.gq("outer exception：" + e.getMessage());
            com.bytedance.sdk.component.cHk.pFY.gb.ax.pFY.gb(com.bytedance.sdk.component.cHk.pFY.gb.pFY.gq.gq.iwK(), 1);
            this.Rct.decrementAndGet();
        }
    }

    private void gb(String str) {
        if (this.Db.hasMessages(11)) {
            this.Db.removeMessages(11);
            com.bytedance.sdk.component.cHk.pFY.gb.ax.ax.gb("_opt", "handler remove delay opt message");
        }
        if (this.pn.size() != 0) {
            ArrayList arrayList = new ArrayList(this.pn);
            this.pn.clear();
            gb((List<com.bytedance.sdk.component.cHk.pFY.gb.gq.gb>) arrayList, false, "before_".concat(String.valueOf(str)));
            LQ();
            com.bytedance.sdk.component.cHk.pFY.gb.ax.ax.ax("PADLT", "applog batch reporting size = " + arrayList.size());
            return;
        }
        com.bytedance.sdk.component.cHk.pFY.gb.ax.ax.gb("_opt", " delayList is empty ：".concat(String.valueOf(str)));
    }

    private void gb(List<com.bytedance.sdk.component.cHk.pFY.gb.gq.gb> list, boolean z, String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        com.bytedance.sdk.component.cHk.pFY.gb.ax.gb.gb(list, this.cHk, str);
        com.bytedance.sdk.component.cHk.pFY.gb.pFY.ax axVarOfk = Ofk.Czi().Ofk();
        this.gq = axVarOfk;
        if (axVarOfk != null) {
            pFY(list, z, jCurrentTimeMillis);
        } else {
            gb(list, z, jCurrentTimeMillis);
        }
    }

    private void gb(final List<com.bytedance.sdk.component.cHk.pFY.gb.gq.gb> list, final boolean z, final long j) {
        jK jKVarYM = Ofk.Czi().YM();
        if (jKVarYM != null) {
            Executor executorJK = jKVarYM.jK();
            if (list.get(0).jK() == 1) {
                executorJK = jKVarYM.gq();
            }
            if (executorJK == null) {
                return;
            }
            this.Rct.incrementAndGet();
            executorJK.execute(new com.bytedance.sdk.component.cHk.pFY.gb.jK.ax("csj_log_upload") { // from class: com.bytedance.sdk.component.cHk.pFY.gb.pFY.ax.ax.1
                @Override // java.lang.Runnable
                public void run() {
                    ax axVar = ax.this;
                    axVar.gb((List<com.bytedance.sdk.component.cHk.pFY.gb.gq.gb>) list, z, j, axVar.cHk);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(List<com.bytedance.sdk.component.cHk.pFY.gb.gq.gb> list, boolean z, long j, int i) {
        ax axVar;
        Throwable th;
        pFY pfyGb;
        pFY pfy;
        try {
            com.bytedance.sdk.component.cHk.pFY.gb.gq.gb gbVar = list.get(0);
            com.bytedance.sdk.component.cHk.pFY.gb.ax.pFY.gb(com.bytedance.sdk.component.cHk.pFY.gb.pFY.gq.gq.Cp(), 1);
            try {
                if (gbVar.gq() == 0) {
                    pfyGb = Ofk.jK().gb(list);
                    gb(pfyGb, list);
                    if (pfyGb != null) {
                        com.bytedance.sdk.component.cHk.pFY.gb.ax.gb.gb(list, pfyGb.gq);
                    }
                } else {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        JSONArray jSONArray = new JSONArray();
                        Iterator<com.bytedance.sdk.component.cHk.pFY.gb.gq.gb> it = list.iterator();
                        while (it.hasNext()) {
                            jSONArray.put(it.next().Czi());
                        }
                        jSONObject.put("stats_list", jSONArray);
                    } catch (Exception e) {
                        com.bytedance.sdk.component.cHk.pFY.gb.ax.ax.gq("json exception:" + e.getMessage());
                    }
                    pfyGb = Ofk.jK().gb(jSONObject);
                }
                pfy = pfyGb;
                this.Rct.decrementAndGet();
                axVar = this;
            } catch (Throwable th2) {
                th = th2;
                axVar = this;
                com.bytedance.sdk.component.cHk.pFY.gb.ax.ax.gq("inner exception:" + th.getMessage());
                com.bytedance.sdk.component.cHk.pFY.gb.ax.pFY.gb(com.bytedance.sdk.component.cHk.pFY.gb.pFY.gq.gq.iwK(), 1);
                axVar.Rct.decrementAndGet();
            }
        } catch (Throwable th3) {
            th = th3;
            axVar = this;
        }
        try {
            axVar.gb(z, pfy, list, j);
        } catch (Throwable th4) {
            th = th4;
            th = th;
            com.bytedance.sdk.component.cHk.pFY.gb.ax.ax.gq("inner exception:" + th.getMessage());
            com.bytedance.sdk.component.cHk.pFY.gb.ax.pFY.gb(com.bytedance.sdk.component.cHk.pFY.gb.pFY.gq.gq.iwK(), 1);
            axVar.Rct.decrementAndGet();
        }
    }

    private void gb(pFY pfy, List<com.bytedance.sdk.component.cHk.pFY.gb.gq.gb> list) {
        if (pfy == null || !pfy.gb) {
            return;
        }
        List<Object> listGb = com.bytedance.sdk.component.cHk.pFY.gb.pFY.gb();
        if (list == null || listGb == null || listGb.size() == 0) {
            return;
        }
        for (com.bytedance.sdk.component.cHk.pFY.gb.gq.gb gbVar : list) {
            if (gbVar.jK() == 1) {
                com.bytedance.sdk.component.cHk.pFY.gb.ax.gb.gb(gbVar);
                com.bytedance.sdk.component.cHk.pFY.gb.ax.gb.jK(gbVar);
                Iterator<Object> it = listGb.iterator();
                while (it.hasNext()) {
                    it.next();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(boolean z, pFY pfy, List<com.bytedance.sdk.component.cHk.pFY.gb.gq.gb> list, long j) {
        if (z || pfy == null) {
            return;
        }
        int i = pfy.pFY;
        int i2 = -2;
        if (pfy.jK) {
            i = -1;
        } else if (i < 0) {
            i = -2;
        }
        if (i == 510 || i == 511) {
            i = -2;
        }
        if (pfy.gb || ((i < 500 || i >= 509) && i <= 513)) {
            i2 = i;
        }
        if (list != null) {
            com.bytedance.sdk.component.cHk.pFY.gb.ax.ax.gb("preprocessResult code is " + i2 + " sz:" + list.size() + "  count:" + this.Rct.get());
        }
        gb(i2, list, j);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x007e A[Catch: all -> 0x004a, TryCatch #0 {all -> 0x004a, blocks: (B:5:0x0005, B:8:0x000b, B:59:0x0107, B:61:0x010b, B:62:0x0115, B:18:0x0030, B:20:0x0043, B:21:0x0048, B:25:0x004d, B:27:0x005a, B:28:0x005f, B:30:0x0061, B:32:0x0074, B:33:0x0079, B:34:0x007e, B:36:0x0084, B:38:0x0088, B:40:0x0094, B:41:0x0099, B:43:0x00a1, B:44:0x00a6, B:45:0x00c8, B:47:0x00d6, B:48:0x00db, B:50:0x00dd, B:52:0x00ea, B:53:0x00ef, B:55:0x00f1, B:57:0x00ff, B:58:0x0104, B:65:0x0142), top: B:69:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c8 A[Catch: all -> 0x004a, TryCatch #0 {all -> 0x004a, blocks: (B:5:0x0005, B:8:0x000b, B:59:0x0107, B:61:0x010b, B:62:0x0115, B:18:0x0030, B:20:0x0043, B:21:0x0048, B:25:0x004d, B:27:0x005a, B:28:0x005f, B:30:0x0061, B:32:0x0074, B:33:0x0079, B:34:0x007e, B:36:0x0084, B:38:0x0088, B:40:0x0094, B:41:0x0099, B:43:0x00a1, B:44:0x00a6, B:45:0x00c8, B:47:0x00d6, B:48:0x00db, B:50:0x00dd, B:52:0x00ea, B:53:0x00ef, B:55:0x00f1, B:57:0x00ff, B:58:0x0104, B:65:0x0142), top: B:69:0x0005 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void gb(int r6, java.util.List<com.bytedance.sdk.component.cHk.pFY.gb.gq.gb> r7, long r8) {
        /*
            Method dump skipped, instruction units count: 326
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.cHk.pFY.gb.pFY.ax.ax.gb(int, java.util.List, long):void");
    }

    public void gb(int i, long j) {
        if (this.Db == null) {
            com.bytedance.sdk.component.cHk.pFY.gb.ax.ax.gq("mHandler == null");
            return;
        }
        Message messageObtain = Message.obtain();
        messageObtain.what = i;
        if (i == 2) {
            int iIncrementAndGet = this.kf.incrementAndGet();
            long j2 = ((long) (((iIncrementAndGet - 1) % 4) + 1)) * j;
            com.bytedance.sdk.component.cHk.pFY.gb.ax.ax.gb("sendMonitorMessage:" + i + "  busy:" + iIncrementAndGet + "  l:" + j2);
            this.Db.sendMessageDelayed(messageObtain, j2);
            return;
        }
        if (i == 3) {
            int iIncrementAndGet2 = this.YM.incrementAndGet();
            com.bytedance.sdk.component.cHk.pFY.gb.ax.ax.gb("sendMonitorMessage:" + i + "  error:" + iIncrementAndGet2);
            this.Db.sendMessageDelayed(messageObtain, ((long) (((iIncrementAndGet2 + (-1)) % 4) + 1)) * j);
            return;
        }
        com.bytedance.sdk.component.cHk.pFY.gb.ax.ax.gq("sendMonitorMessage error state");
    }
}
