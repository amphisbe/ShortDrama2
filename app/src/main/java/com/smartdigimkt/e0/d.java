package com.smartdigimkt.e0;

import com.smartdigimkt.v0.t;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class d {
    private static final String c = "AnythinkDirManager";
    private static d d;
    private f a;
    private ArrayList<a> b = new ArrayList<>();

    public static synchronized void a(f fVar) {
        if (d == null) {
            d = new d(fVar);
        }
    }

    public static synchronized d b() {
        try {
            if (d == null && com.smartdigimkt.u.a.f().d() != null) {
                t.c(com.smartdigimkt.u.a.f().d());
            }
        } catch (Throwable th) {
            throw th;
        }
        return d;
    }

    public static final class a {
        public com.smartdigimkt.e0.a a;
        public File b;

        public a(com.smartdigimkt.e0.a aVar, File file) {
            this.a = aVar;
            this.b = file;
        }
    }

    private d(f fVar) {
        this.a = fVar;
    }

    public static File a(com.smartdigimkt.e0.a aVar) {
        try {
            if (b() == null || b().b == null || b().b.size() <= 0) {
                return null;
            }
            for (a aVar2 : b().b) {
                if (aVar2.a.equals(aVar)) {
                    return aVar2.b;
                }
            }
            return null;
        } catch (Throwable th) {
            th.getMessage();
            return null;
        }
    }

    public static String b(com.smartdigimkt.e0.a aVar) {
        File fileA = a(aVar);
        if (fileA != null) {
            return fileA.getAbsolutePath();
        }
        return null;
    }

    public boolean a() {
        return a(this.a.a());
    }

    private boolean a(e eVar) {
        String strB;
        e eVarC = eVar.c();
        if (eVarC == null) {
            strB = eVar.b();
        } else {
            File fileA = a(eVarC.d());
            if (fileA == null) {
                return false;
            }
            strB = fileA.getAbsolutePath() + File.separator + eVar.b();
        }
        File file = new File(strB);
        if (!file.exists() && !file.mkdirs()) {
            return false;
        }
        this.b.add(new a(eVar.d(), file));
        List<e> listA = eVar.a();
        if (listA == null) {
            return true;
        }
        Iterator<e> it = listA.iterator();
        while (it.hasNext()) {
            if (!a(it.next())) {
                return false;
            }
        }
        return true;
    }
}
