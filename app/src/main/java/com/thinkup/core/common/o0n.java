package com.thinkup.core.common;

import android.text.TextUtils;
import com.thinkup.core.api.AdError;
import com.thinkup.core.common.on.nom;
import com.thinkup.core.common.oo.nm;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class o0n {
    private static volatile o0n m = null;
    public static final String o = "o0n";
    private Map<String, nom> n;
    private List<nom> o0;
    private final int om = 5;
    private final int on = 500;
    private List<String> oo = Collections.synchronizedList(new ArrayList(8));

    private synchronized void n() {
        try {
            try {
                if (this.n == null && this.o0 == null) {
                    nm.o oVarO = com.thinkup.core.common.oo.nm.o(com.thinkup.core.common.oo.oo.o(com.thinkup.core.common.n.o0n.m().on())).o();
                    this.n = oVarO.m;
                    this.o0 = oVarO.o;
                }
            } finally {
            }
            if (this.n == null) {
                this.n = new ConcurrentHashMap();
            }
            if (this.o0 == null) {
                this.o0 = Collections.synchronizedList(new ArrayList());
            }
        } catch (Throwable th) {
        }
    }

    private static boolean o(int i) {
        boolean z;
        switch (i) {
            case -1003:
            case -1002:
            case -1001:
            case -1000:
                z = true;
                break;
            default:
                z = false;
                break;
        }
        if (z || ((i < -99 || i >= 200) && i < 400)) {
            return z;
        }
        return true;
    }

    public final synchronized void m() {
        try {
            n();
            List<nom> listSynchronizedList = this.o0 != null ? Collections.synchronizedList(new ArrayList(this.o0)) : null;
            if (listSynchronizedList != null && listSynchronizedList.size() > 0) {
                for (nom nomVar : listSynchronizedList) {
                    nomVar.o();
                    o(nomVar, true);
                }
            }
        } catch (Throwable unused) {
        }
    }

    private o0n() {
    }

    public static o0n o() {
        if (m == null) {
            synchronized (o0n.class) {
                try {
                    if (m == null) {
                        m = new o0n();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return m;
    }

    private synchronized void o(int i, String str, String str2, long j) {
        nom nomVar = new nom();
        nomVar.m = i;
        nomVar.o0 = str;
        nomVar.n = str2;
        nomVar.om = j;
        nomVar.o();
        o(nomVar, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void m(nom nomVar) {
        try {
            if (TextUtils.isEmpty(nomVar.o) && this.n != null && this.o0 != null) {
                nomVar.oo = System.currentTimeMillis();
                String strO = com.thinkup.core.common.ooo.nm.o(nomVar.o0 + nomVar.oo);
                nomVar.o = strO;
                this.n.put(strO, nomVar);
                this.o0.add(nomVar);
            }
            nomVar.o();
            com.thinkup.core.common.oo.nm.o(com.thinkup.core.common.oo.oo.o(com.thinkup.core.common.n.o0n.m().on())).o(nomVar);
            List<nom> list = this.o0;
            if (list != null && list.size() > 500) {
                nom nomVar2 = this.o0.get(0);
                nomVar.o();
                this.oo.remove(nomVar.o);
                o(nomVar2);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private synchronized void o(final nom nomVar, final boolean z) {
        if (System.currentTimeMillis() > nomVar.om) {
            nomVar.o();
            this.oo.remove(nomVar.o);
            if (z) {
                o(nomVar);
            }
            return;
        }
        if (this.oo.contains(nomVar.o)) {
            nomVar.o();
            return;
        }
        this.oo.add(nomVar.o);
        if (z) {
            int i = nomVar.on + 1;
            nomVar.on = i;
            if (i >= 5) {
                nomVar.o();
                o(nomVar);
            } else {
                m(nomVar);
            }
        } else {
            int i2 = nomVar.on + 1;
            nomVar.on = i2;
            if (i2 >= 5) {
                nomVar.o();
                this.oo.remove(nomVar.o);
                return;
            }
        }
        nomVar.o();
        new com.thinkup.core.common.n0.oo0(nomVar).o(0, new com.thinkup.core.common.n0.o0o() { // from class: com.thinkup.core.common.o0n.1
            @Override // com.thinkup.core.common.n0.o0o
            public final void onLoadStart(int i3) {
            }

            @Override // com.thinkup.core.common.n0.o0o
            public final void onLoadCanceled(int i3) {
                synchronized (o0n.this) {
                    o0n.this.oo.remove(nomVar.o);
                }
            }

            @Override // com.thinkup.core.common.n0.o0o
            public final void onLoadError(int i3, String str, AdError adError) {
                String str2 = o0n.o;
                nomVar.o();
                synchronized (o0n.this) {
                    try {
                        o0n.this.oo.remove(nomVar.o);
                        if (!z) {
                            o0n.this.m(nomVar);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }

            @Override // com.thinkup.core.common.n0.o0o
            public final void onLoadFinish(int i3, Object obj) {
                String str = o0n.o;
                nomVar.o();
                synchronized (o0n.this) {
                    try {
                        o0n.this.oo.remove(nomVar.o);
                        if (z) {
                            o0n.this.o(nomVar);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void o(nom nomVar) {
        try {
            nomVar.o();
            Map<String, nom> map = this.n;
            if (map != null) {
                map.remove(nomVar.o);
            }
            List<nom> list = this.o0;
            if (list != null) {
                list.remove(nomVar);
            }
            com.thinkup.core.common.oo.nm.o(com.thinkup.core.common.oo.oo.o(com.thinkup.core.common.n.o0n.m().on())).m(nomVar);
        } catch (Throwable th) {
            throw th;
        }
    }
}
