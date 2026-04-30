package com.bytedance.sdk.component.Ofk;

import android.os.Looper;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.kf;
import com.safedk.android.utils.h;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class gq {
    private static AtomicInteger ax = new AtomicInteger(0);
    public static final String[] gb = {h.u, "com.bykv.vk", "com.ss", "tt_pangle"};
    public static final String[] pFY = {"tt_pangle", "bd_tracker"};
    private static int gq = 0;
    private static int jK = 0;

    public static class gb {
        public String ax;
        public int gb;
        public String gq;
        public String pFY;

        public void gb(int i) {
            this.gb = i;
        }

        public int gb() {
            return this.gb;
        }

        public String toString() {
            return "ThreadModel{times=" + this.gb + ", name='" + this.pFY + "', lastStackStack='" + this.ax + '\'' + AbstractJsonLexerKt.END_OBJ;
        }

        public gb(String str, int i, String str2, String str3) {
            this.ax = str;
            this.gb = i;
            this.gq = str2;
            this.pFY = str3;
        }
    }

    public static void gb() {
        try {
            pFY();
        } catch (Throwable unused) {
        }
    }

    private static boolean gb(String str, String[] strArr) {
        if (!TextUtils.isEmpty(str) && strArr != null) {
            for (String str2 : strArr) {
                if (str.contains(str2)) {
                    return true;
                }
            }
        }
        return false;
    }

    private static void pFY() {
        int i;
        int i2;
        ax axVarId = cHk.id();
        if (axVarId != null) {
            int i3 = 1;
            int iAddAndGet = ax.addAndGet(1);
            int i4 = cHk.ax;
            if (i4 >= 0 && iAddAndGet % i4 == 0 && Looper.getMainLooper() != Looper.myLooper()) {
                Map<Thread, StackTraceElement[]> allStackTraces = Thread.getAllStackTraces();
                HashMap map = new HashMap();
                if (allStackTraces != null) {
                    boolean zGb = kf.gb();
                    int size = allStackTraces.size();
                    if (size > jK) {
                        jK = size;
                    }
                    int i5 = 0;
                    for (Map.Entry<Thread, StackTraceElement[]> entry : allStackTraces.entrySet()) {
                        Thread key = entry.getKey();
                        StackTraceElement[] value = entry.getValue();
                        StringBuilder sb = new StringBuilder(IOUtils.LINE_SEPARATOR_UNIX);
                        if (zGb) {
                            sb.append("Thread Name is : " + key.getName());
                            sb.append(IOUtils.LINE_SEPARATOR_UNIX);
                        }
                        int length = value.length;
                        String str = null;
                        int i6 = 0;
                        while (i6 < length) {
                            String string = value[i6].toString();
                            if (zGb) {
                                sb.append(string + IOUtils.LINE_SEPARATOR_UNIX);
                            }
                            if (TextUtils.isEmpty(str)) {
                                if (!gb(string, gb)) {
                                    i2 = i3;
                                    if (gb(key.getName(), pFY)) {
                                    }
                                } else {
                                    i2 = i3;
                                }
                                i5++;
                                str = string;
                            } else {
                                i2 = i3;
                            }
                            i6++;
                            i3 = i2;
                        }
                        int i7 = i3;
                        if (zGb) {
                            if (!TextUtils.isEmpty(str)) {
                                String str2 = str + "&" + key.getName();
                                gb gbVar = (gb) map.get(str2);
                                if (gbVar != null) {
                                    gbVar.gb(gbVar.gb() + 1);
                                    i = i7;
                                } else {
                                    i = i7;
                                    gbVar = new gb(str2, i, sb.toString(), key.getName());
                                }
                                map.put(str2, gbVar);
                            } else {
                                i = i7;
                            }
                            TextUtils.isEmpty(sb.toString());
                        } else {
                            i = i7;
                        }
                        i3 = i;
                    }
                    if (i5 > gq) {
                        gq = i5;
                    }
                    if (zGb) {
                        Iterator it = map.entrySet().iterator();
                        while (it.hasNext()) {
                            ((gb) ((Map.Entry) it.next()).getValue()).toString();
                        }
                    }
                    axVarId.gb(new com.bytedance.sdk.component.Ofk.pFY.gb(i5, gq, size, jK));
                }
            }
        }
    }
}
