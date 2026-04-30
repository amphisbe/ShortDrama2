package com.bytedance.sdk.openadsdk.mediation.gq.cHk;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.api.PAGMUserInfoForSegment;
import com.bytedance.sdk.openadsdk.mediation.Is.Wm;
import com.bytedance.sdk.openadsdk.mediation.gq.Ofk.kf;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class Ofk {
    public final Map<Integer, Boolean> gb = new HashMap();
    private final Map<Integer, AtomicInteger> pFY = new HashMap();
    private final AtomicInteger ax = new AtomicInteger();
    private final AtomicBoolean gq = new AtomicBoolean(false);
    private final AtomicInteger jK = new AtomicInteger();
    private final List<Integer> cHk = new ArrayList();
    private final AtomicInteger Czi = new AtomicInteger();
    private final List<String> Ofk = new CopyOnWriteArrayList();
    private final List<String> id = new CopyOnWriteArrayList();
    private final AtomicBoolean LQ = new AtomicBoolean(false);

    public void ax() {
        synchronized (this) {
            try {
                if (this.Czi.get() != 0) {
                    this.Czi.decrementAndGet();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public int cHk() {
        int i;
        synchronized (this) {
            i = this.ax.get();
        }
        return i;
    }

    public void gb(boolean z) {
        this.gq.set(z);
    }

    public int gq() {
        int i;
        synchronized (this) {
            i = this.jK.get();
        }
        return i;
    }

    public void jK() {
        this.jK.set(0);
        this.ax.set(0);
        this.gb.clear();
        this.pFY.clear();
        this.gq.set(false);
        this.Ofk.clear();
        this.cHk.clear();
        this.LQ.set(false);
    }

    public void pFY(int i) {
        this.Czi.set(i);
    }

    public boolean Ofk() {
        return this.LQ.get();
    }

    public boolean gb() {
        return this.gq.get();
    }

    public int pFY() {
        return this.Czi.get();
    }

    public boolean Czi() {
        if (cHk() == 0 && gq() == 0) {
            return true;
        }
        return false;
    }

    public void gb(int i) {
        this.jK.set(i);
    }

    public void pFY(boolean z) {
        this.LQ.set(z);
    }

    public void gb(String str) {
        synchronized (this) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    boolean zContains = this.Ofk.contains(str);
                    this.Ofk.add(str);
                    if (zContains) {
                        return;
                    }
                }
                if (this.jK.get() != 0) {
                    this.jK.decrementAndGet();
                } else {
                    com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq(PAGMUserInfoForSegment.TAG, "decrementTotalWaterfall--waterfall Number-one---- No longer need to be reduced, otherwise it will become -1");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean gq(int i) {
        return this.gb.get(Integer.valueOf(i)) != null && Boolean.TRUE.equals(this.gb.get(Integer.valueOf(i)));
    }

    public void pFY(List<Integer> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        synchronized (this) {
            try {
                AtomicInteger atomicInteger = new AtomicInteger();
                Iterator<Integer> it = list.iterator();
                while (it.hasNext()) {
                    Boolean bool = this.gb.get(it.next());
                    if (bool == null || !bool.booleanValue()) {
                        atomicInteger.incrementAndGet();
                    }
                }
                this.ax.set(atomicInteger.get());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public int ax(int i) {
        AtomicInteger atomicInteger = this.pFY.get(Integer.valueOf(i));
        if (atomicInteger != null) {
            return atomicInteger.get();
        }
        return -1;
    }

    public void jK(int i) {
        this.cHk.add(Integer.valueOf(i));
    }

    public void gb(int i, int i2) {
        this.pFY.put(Integer.valueOf(i), new AtomicInteger(i2));
    }

    public void gb(int i, String str) {
        if (!TextUtils.isEmpty(str)) {
            boolean zContains = this.id.contains(str);
            this.id.add(str);
            if (zContains) {
                return;
            }
        }
        AtomicInteger atomicInteger = this.pFY.get(Integer.valueOf(i));
        if (atomicInteger == null || atomicInteger.get() == 0) {
            return;
        }
        atomicInteger.decrementAndGet();
    }

    public void gb(List<Integer> list) {
        if (list != null) {
            this.ax.set(list.size());
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                this.gb.put(it.next(), Boolean.FALSE);
            }
        }
    }

    public void gb(int i, boolean z) {
        synchronized (this) {
            try {
                Boolean bool = this.gb.get(Integer.valueOf(i));
                if (bool != null && !bool.booleanValue()) {
                    this.gb.put(Integer.valueOf(i), Boolean.valueOf(z));
                    this.ax.decrementAndGet();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void gb(List<kf> list, List<kf> list2, List<kf> list3) {
        if (list == null || list.size() == 0) {
            return;
        }
        synchronized (this) {
            try {
                int size = list.size();
                if (list2 != null) {
                    size += list2.size();
                }
                if (list3 != null) {
                    size += list3.size();
                }
                for (kf kfVar : list) {
                    if (kfVar.ixo()) {
                        size--;
                    }
                    Iterator<String> it = this.Ofk.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            String next = it.next();
                            if (!TextUtils.isEmpty(next) && next.equals(kfVar.YM())) {
                                size--;
                                break;
                            }
                        }
                    }
                }
                if (!Wm.gb(list2)) {
                    for (kf kfVar2 : list2) {
                        Iterator<String> it2 = this.Ofk.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                String next2 = it2.next();
                                if (!TextUtils.isEmpty(next2) && kfVar2 != null && next2.equals(kfVar2.YM())) {
                                    size--;
                                    break;
                                }
                            }
                        }
                    }
                }
                if (!Wm.gb(list3)) {
                    for (kf kfVar3 : list3) {
                        Iterator<String> it3 = this.Ofk.iterator();
                        while (true) {
                            if (it3.hasNext()) {
                                String next3 = it3.next();
                                if (!TextUtils.isEmpty(next3) && kfVar3 != null && next3.equals(kfVar3.YM())) {
                                    size--;
                                    break;
                                }
                            }
                        }
                    }
                }
                if (size < 0) {
                    size = 0;
                }
                this.jK.set(size);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
