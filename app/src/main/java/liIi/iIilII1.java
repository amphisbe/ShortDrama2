package liIi;

import android.content.SharedPreferences;
import android.text.TextUtils;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class iIilII1 {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final String f31252I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final SharedPreferences f31253IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final String f31254ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final Executor f31255Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final ArrayDeque f17087IL = new ArrayDeque();

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public boolean f17088lLi1LL = false;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static iIilII1 m13127IL(SharedPreferences sharedPreferences, String str, String str2, Executor executor) {
        iIilII1 iiilii1 = new iIilII1(sharedPreferences, str, str2, executor);
        iiilii1.Ilil();
        return iiilii1;
    }

    public final boolean I1I(boolean z) {
        if (z && !this.f17088lLi1LL) {
            m13132il();
        }
        return z;
    }

    public final void Ilil() {
        synchronized (this.f17087IL) {
            try {
                this.f17087IL.clear();
                String string = this.f31253IL1Iii.getString(this.f31254ILil, "");
                if (!TextUtils.isEmpty(string) && string.contains(this.f31252I1I)) {
                    String[] strArrSplit = string.split(this.f31252I1I, -1);
                    int length = strArrSplit.length;
                    for (String str : strArrSplit) {
                        if (!TextUtils.isEmpty(str)) {
                            this.f17087IL.add(str);
                        }
                    }
                }
            } finally {
            }
        }
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public String m13128IiL() {
        StringBuilder sb = new StringBuilder();
        Iterator it = this.f17087IL.iterator();
        while (it.hasNext()) {
            sb.append((String) it.next());
            sb.append(this.f31252I1I);
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final void m13129L11I() {
        synchronized (this.f17087IL) {
            this.f31253IL1Iii.edit().putString(this.f31254ILil, m13128IiL()).commit();
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public boolean m13130iILLL1(Object obj) {
        boolean zI1I;
        synchronized (this.f17087IL) {
            zI1I = I1I(this.f17087IL.remove(obj));
        }
        return zI1I;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public String m13131lLi1LL() {
        String str;
        synchronized (this.f17087IL) {
            str = (String) this.f17087IL.peek();
        }
        return str;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final void m13132il() {
        this.f31255Ilil.execute(new Runnable() { // from class: liIi.l丨丨i11
            @Override // java.lang.Runnable
            public final void run() {
                this.f17096ill.m13129L11I();
            }
        });
    }

    public iIilII1(SharedPreferences sharedPreferences, String str, String str2, Executor executor) {
        this.f31253IL1Iii = sharedPreferences;
        this.f31254ILil = str;
        this.f31252I1I = str2;
        this.f31255Ilil = executor;
    }

    public boolean ILil(String str) {
        boolean zI1I;
        if (!TextUtils.isEmpty(str) && !str.contains(this.f31252I1I)) {
            synchronized (this.f17087IL) {
                zI1I = I1I(this.f17087IL.add(str));
            }
            return zI1I;
        }
        return false;
    }
}
