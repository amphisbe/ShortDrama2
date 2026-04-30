package com.smartdigimkt.r3;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
class e {
    public static final String b = "e";
    private static volatile e c;
    private List<a> a = new CopyOnWriteArrayList();

    public interface a {
        void a(String str, int i);

        void a(String str, com.smartdigimkt.v3.h hVar);
    }

    public static e a() {
        if (c == null) {
            synchronized (e.class) {
                try {
                    if (c == null) {
                        c = new e();
                    }
                } finally {
                }
            }
        }
        return c;
    }

    public synchronized void b(a aVar) {
        try {
            int size = this.a.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    i = -1;
                    break;
                } else if (aVar != this.a.get(i)) {
                    i++;
                }
            }
            if (i != -1) {
                this.a.remove(i);
            }
        } finally {
        }
    }

    private e() {
    }

    public synchronized void a(a aVar) {
        this.a.add(aVar);
    }

    public void a(String str, int i) {
        List<a> list = this.a;
        if (list != null) {
            Iterator<a> it = list.iterator();
            while (it.hasNext()) {
                it.next().a(str, i);
            }
        }
    }

    public void a(String str, com.smartdigimkt.v3.h hVar) {
        List<a> list = this.a;
        if (list != null) {
            Iterator<a> it = list.iterator();
            while (it.hasNext()) {
                it.next().a(str, hVar);
            }
        }
    }
}
