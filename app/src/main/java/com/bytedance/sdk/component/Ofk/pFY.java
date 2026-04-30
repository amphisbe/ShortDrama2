package com.bytedance.sdk.component.Ofk;

import android.os.SystemClock;
import com.bytedance.sdk.component.utils.kf;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
class pFY implements Comparable, Runnable {
    private long ax;
    private Ofk gb;
    private Thread gq = null;
    private gb pFY;

    private void gb(String str, String str2, long j) {
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        if (obj instanceof pFY) {
            return this.gb.compareTo(((pFY) obj).gb());
        }
        return 0;
    }

    public boolean equals(Object obj) {
        Ofk ofk;
        return (obj instanceof pFY) && (ofk = this.gb) != null && ofk.equals(((pFY) obj).gb());
    }

    public Ofk gb() {
        return this.gb;
    }

    public int hashCode() {
        return this.gb.hashCode();
    }

    public pFY(Ofk ofk, gb gbVar) {
        this.ax = 0L;
        this.gb = ofk;
        this.pFY = gbVar;
        this.ax = SystemClock.uptimeMillis();
    }

    @Override // java.lang.Runnable
    public void run() {
        String name;
        String strGb;
        String strGb2;
        String strGb3;
        String strGb4;
        long jUptimeMillis = SystemClock.uptimeMillis();
        this.gq = Thread.currentThread();
        Ofk ofk = this.gb;
        if (ofk != null) {
            ofk.run();
        }
        long jUptimeMillis2 = SystemClock.uptimeMillis() - jUptimeMillis;
        if (this.pFY != null) {
            gq.gb();
        }
        if (kf.gb()) {
            gb gbVar = this.pFY;
            if (gbVar != null) {
                gbVar.gb();
            }
            Ofk ofk2 = this.gb;
            if (ofk2 != null) {
                ofk2.getName();
            }
            String strGb5 = this.pFY.gb();
            strGb5.getClass();
            name = AbstractJsonLexerKt.NULL;
            switch (strGb5) {
                case "ad":
                case "init":
                    if (jUptimeMillis2 > 2000) {
                        gb gbVar2 = this.pFY;
                        if (gbVar2 != null) {
                            strGb = gbVar2.gb();
                        } else {
                            strGb = AbstractJsonLexerKt.NULL;
                        }
                        Ofk ofk3 = this.gb;
                        if (ofk3 != null) {
                            name = ofk3.getName();
                        }
                        gb(strGb, name, jUptimeMillis2);
                        break;
                    }
                    break;
                case "io":
                    if (jUptimeMillis2 > 5000) {
                        gb gbVar3 = this.pFY;
                        if (gbVar3 != null) {
                            strGb2 = gbVar3.gb();
                        } else {
                            strGb2 = AbstractJsonLexerKt.NULL;
                        }
                        Ofk ofk4 = this.gb;
                        if (ofk4 != null) {
                            name = ofk4.getName();
                        }
                        gb(strGb2, name, jUptimeMillis2);
                        break;
                    }
                    break;
                case "log":
                    if (jUptimeMillis2 > 3000) {
                        gb gbVar4 = this.pFY;
                        if (gbVar4 != null) {
                            strGb3 = gbVar4.gb();
                        } else {
                            strGb3 = AbstractJsonLexerKt.NULL;
                        }
                        Ofk ofk5 = this.gb;
                        if (ofk5 != null) {
                            name = ofk5.getName();
                        }
                        gb(strGb3, name, jUptimeMillis2);
                        break;
                    }
                    break;
                case "computation":
                    if (jUptimeMillis2 > 1000) {
                        gb gbVar5 = this.pFY;
                        if (gbVar5 != null) {
                            strGb4 = gbVar5.gb();
                        } else {
                            strGb4 = AbstractJsonLexerKt.NULL;
                        }
                        Ofk ofk6 = this.gb;
                        if (ofk6 != null) {
                            name = ofk6.getName();
                        }
                        gb(strGb4, name, jUptimeMillis2);
                        break;
                    }
                    break;
            }
        }
    }
}
