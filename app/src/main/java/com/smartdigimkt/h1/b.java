package com.smartdigimkt.h1;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.smartdigimkt.h1.a;
import com.smartdigimkt.x.d;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class b extends Handler {
    private final String a;
    private final a b;

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        int i = message.what;
        Object obj = message.obj;
        CopyOnWriteArrayList<d> copyOnWriteArrayListG = this.b.g();
        List<d> listF = this.b.f();
        com.smartdigimkt.g1.d dVarL = this.b.l();
        boolean zQ = this.b.q();
        String strJ = this.b.j();
        String strO = this.b.o();
        a.d dVarI = this.b.i();
        com.smartdigimkt.e3.a aVarN = this.b.n();
        boolean zP = this.b.p();
        this.b.r();
        com.smartdigimkt.f3.d dVarM = this.b.m();
        if (i == 8) {
            if (copyOnWriteArrayListG == null || copyOnWriteArrayListG.size() <= 0) {
                return;
            }
            boolean z = (listF == null || listF.size() <= 0) ? false : !TextUtils.isEmpty(listF.get(0).g0());
            int iS1 = copyOnWriteArrayListG.get(0).s1();
            if (dVarL != null && dVarL.a(copyOnWriteArrayListG, z, iS1)) {
                if (dVarI == null || !zQ) {
                    return;
                }
                dVarI.c(strJ, strO);
                return;
            }
            if (dVarI == null || !zQ) {
                return;
            }
            com.smartdigimkt.a3.a.a(strO);
            com.smartdigimkt.a3.a.b();
            dVarI.a("load timeout");
            return;
        }
        if (i == 9) {
            if (aVarN == null || !zQ) {
                return;
            }
            if (zP) {
                try {
                    this.b.a();
                } catch (Throwable th) {
                    if (com.smartdigimkt.b.b.a) {
                        th.printStackTrace();
                        return;
                    }
                    return;
                }
            }
            aVarN.onVideoLoadSuccess();
            return;
        }
        if (i != 1001002) {
            switch (i) {
                case 16:
                case 18:
                    if (aVarN != null && zQ) {
                        String string = obj instanceof String ? obj.toString() : "";
                        com.smartdigimkt.a3.a.a(strO);
                        com.smartdigimkt.a3.a.b();
                        if (zP) {
                            try {
                                this.b.a();
                            } catch (Throwable th2) {
                                if (com.smartdigimkt.b.b.a) {
                                    th2.printStackTrace();
                                    return;
                                }
                                return;
                            }
                        }
                        aVarN.onVideoLoadFail(string);
                        break;
                    }
                    break;
                case 17:
                    if (aVarN != null && zQ) {
                        if (zP) {
                            try {
                                this.b.a();
                            } catch (Throwable th3) {
                                if (com.smartdigimkt.b.b.a) {
                                    th3.printStackTrace();
                                    return;
                                }
                                return;
                            }
                        }
                        aVarN.onLoadSuccess();
                        break;
                    }
                    break;
            }
            return;
        }
        if (dVarM != null) {
            dVarM.w();
        }
        if (dVarL != null) {
            if (dVarL.isReady()) {
                if (dVarI != null) {
                    try {
                        CopyOnWriteArrayList<d> copyOnWriteArrayListI = dVarL.i();
                        if (copyOnWriteArrayListI != null) {
                            copyOnWriteArrayListI.size();
                        }
                    } catch (Throwable th4) {
                        th4.getMessage();
                    }
                    dVarI.d(strJ, strO);
                    return;
                }
                return;
            }
            if (!dVarL.g(false)) {
                if (dVarL.g(true)) {
                    if (!dVarL.isReady()) {
                        dVarL.h(true);
                        return;
                    }
                    if (dVarI != null) {
                        dVarL.f(true);
                        try {
                            CopyOnWriteArrayList<d> copyOnWriteArrayListI2 = dVarL.i();
                            if (copyOnWriteArrayListI2 != null) {
                                copyOnWriteArrayListI2.size();
                            }
                        } catch (Throwable th5) {
                            th5.getMessage();
                        }
                        dVarI.d(strJ, strO);
                        return;
                    }
                    return;
                }
                return;
            }
            if (dVarL.isReady()) {
                if (dVarI != null) {
                    dVarL.f(false);
                    try {
                        CopyOnWriteArrayList<d> copyOnWriteArrayListI3 = dVarL.i();
                        if (copyOnWriteArrayListI3 != null) {
                            copyOnWriteArrayListI3.size();
                        }
                    } catch (Throwable th6) {
                        th6.getMessage();
                    }
                    dVarI.d(strJ, strO);
                    return;
                }
                return;
            }
            dVarL.h(false);
            if (dVarL.g(true)) {
                if (!dVarL.isReady()) {
                    dVarL.h(true);
                    return;
                }
                if (dVarI != null) {
                    dVarL.f(true);
                    try {
                        CopyOnWriteArrayList<d> copyOnWriteArrayListI4 = dVarL.i();
                        if (copyOnWriteArrayListI4 != null) {
                            copyOnWriteArrayListI4.size();
                        }
                    } catch (Throwable th7) {
                        th7.getMessage();
                    }
                    dVarI.d(strJ, strO);
                }
            }
        }
    }

    public b(a aVar) {
        super(Looper.getMainLooper());
        this.a = b.class.getSimpleName();
        this.b = aVar;
    }
}
