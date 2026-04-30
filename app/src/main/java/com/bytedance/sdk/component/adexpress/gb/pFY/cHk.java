package com.bytedance.sdk.component.adexpress.gb.pFY;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import android.util.LruCache;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class cHk {
    public static int gb = 20;
    private static volatile cHk pFY;
    private volatile ConcurrentHashMap<String, com.bytedance.sdk.component.adexpress.gb.ax.ax> jK;
    private final Object gq = new Object();
    private AtomicBoolean cHk = new AtomicBoolean(false);
    private LruCache<String, com.bytedance.sdk.component.adexpress.gb.ax.pFY> Czi = new LruCache<String, com.bytedance.sdk.component.adexpress.gb.ax.pFY>(gb) { // from class: com.bytedance.sdk.component.adexpress.gb.pFY.cHk.1
        @Override // android.util.LruCache
        /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
        public int sizeOf(String str, com.bytedance.sdk.component.adexpress.gb.ax.pFY pfy) {
            return 1;
        }
    };
    private Set<String> ax = Collections.synchronizedSet(new HashSet());

    public static void gb(int i) {
        gb = i;
    }

    public void ax(String str) {
        com.bytedance.sdk.component.adexpress.gb.ax.ax axVar;
        try {
            if (this.jK != null && !this.jK.isEmpty() && (axVar = this.jK.get(str)) != null) {
                if (!TextUtils.isEmpty(axVar.gb()) && com.bytedance.sdk.component.adexpress.gb.gb.gb.gb().cHk() != null) {
                    com.bytedance.sdk.component.adexpress.gb.gb.gb.gb().cHk();
                }
                this.jK.remove(str);
            }
        } catch (Throwable unused) {
        }
    }

    public Set<String> pFY(String str) {
        if (!TextUtils.isEmpty(str) && com.bytedance.sdk.component.adexpress.gb.gb.gb.gb().pFY() != null) {
            HashSet hashSet = new HashSet();
            Cursor cursorGb = com.bytedance.sdk.component.adexpress.gb.gb.gb.gb().pFY().gb("template_diff_new", null, "rit=?", new String[]{str}, null, null, null);
            if (cursorGb != null) {
                try {
                    if (cursorGb.moveToFirst()) {
                        do {
                            hashSet.add(cursorGb.getString(cursorGb.getColumnIndex("id")));
                        } while (cursorGb.moveToNext());
                        cursorGb.close();
                        return hashSet;
                    }
                } catch (Exception unused) {
                } catch (Throwable th) {
                    cursorGb.close();
                    throw th;
                }
                cursorGb.close();
            }
        }
        return null;
    }

    public static cHk gb() {
        if (pFY == null) {
            synchronized (cHk.class) {
                try {
                    if (pFY == null) {
                        pFY = new cHk();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return pFY;
    }

    private cHk() {
    }

    private void gq(String str) {
        LruCache<String, com.bytedance.sdk.component.adexpress.gb.ax.pFY> lruCache;
        if (!TextUtils.isEmpty(str) && (lruCache = this.Czi) != null && lruCache.size() > 0) {
            synchronized (this.gq) {
                this.Czi.remove(str);
            }
        }
    }

    public static String ax() {
        return new StringBuilder("CREATE TABLE IF NOT EXISTS template_diff_new (_id INTEGER PRIMARY KEY AUTOINCREMENT,rit TEXT ,id TEXT UNIQUE,md5 TEXT ,url TEXT , data TEXT , version TEXT , update_time TEXT)").toString();
    }

    public com.bytedance.sdk.component.adexpress.gb.ax.pFY gb(String str) {
        com.bytedance.sdk.component.adexpress.gb.ax.pFY pfy;
        com.bytedance.sdk.component.adexpress.gb.ax.pFY pfyGb;
        if (TextUtils.isEmpty(str) || com.bytedance.sdk.component.adexpress.gb.gb.gb.gb().pFY() == null) {
            return null;
        }
        synchronized (this.gq) {
            pfy = this.Czi.get(String.valueOf(str));
        }
        if (pfy != null) {
            return pfy;
        }
        Cursor cursorGb = com.bytedance.sdk.component.adexpress.gb.gb.gb.gb().pFY().gb("template_diff_new", null, "id=?", new String[]{str}, null, null, null);
        if (cursorGb != null) {
            try {
                if (cursorGb.moveToFirst()) {
                    do {
                        String string = cursorGb.getString(cursorGb.getColumnIndex("rit"));
                        String string2 = cursorGb.getString(cursorGb.getColumnIndex("id"));
                        String string3 = cursorGb.getString(cursorGb.getColumnIndex("md5"));
                        String string4 = cursorGb.getString(cursorGb.getColumnIndex("url"));
                        String string5 = cursorGb.getString(cursorGb.getColumnIndex("data"));
                        String string6 = cursorGb.getString(cursorGb.getColumnIndex("version"));
                        pfyGb = new com.bytedance.sdk.component.adexpress.gb.ax.pFY().gb(string).pFY(string2).ax(string3).gq(string4).jK(string5).cHk(string6).gb(Long.valueOf(cursorGb.getLong(cursorGb.getColumnIndex("update_time"))));
                        synchronized (this.gq) {
                            this.Czi.put(string2, pfyGb);
                        }
                        this.ax.add(string2);
                    } while (cursorGb.moveToNext());
                    cursorGb.close();
                    return pfyGb;
                }
            } catch (Throwable unused) {
            }
            cursorGb.close();
        }
        return null;
    }

    public List<com.bytedance.sdk.component.adexpress.gb.ax.pFY> pFY() {
        if (com.bytedance.sdk.component.adexpress.gb.gb.gb.gb().pFY() == null) {
            return null;
        }
        boolean z = this.cHk.get();
        this.cHk.set(true);
        ArrayList arrayList = new ArrayList();
        Cursor cursorGb = com.bytedance.sdk.component.adexpress.gb.gb.gb.gb().pFY().gb("template_diff_new", null, null, null, null, null, null);
        if (cursorGb != null) {
            while (cursorGb.moveToNext()) {
                try {
                    String string = cursorGb.getString(cursorGb.getColumnIndex("rit"));
                    String string2 = cursorGb.getString(cursorGb.getColumnIndex("id"));
                    String string3 = cursorGb.getString(cursorGb.getColumnIndex("md5"));
                    String string4 = cursorGb.getString(cursorGb.getColumnIndex("url"));
                    String string5 = cursorGb.getString(cursorGb.getColumnIndex("data"));
                    String string6 = cursorGb.getString(cursorGb.getColumnIndex("version"));
                    arrayList.add(new com.bytedance.sdk.component.adexpress.gb.ax.pFY().gb(string).pFY(string2).ax(string3).gq(string4).jK(string5).cHk(string6).gb(Long.valueOf(cursorGb.getLong(cursorGb.getColumnIndex("update_time")))));
                    synchronized (this.gq) {
                        this.Czi.put(string2, (com.bytedance.sdk.component.adexpress.gb.ax.pFY) arrayList.get(arrayList.size() - 1));
                    }
                    this.ax.add(string2);
                    if (!z && com.bytedance.sdk.component.adexpress.gb.gb.gb.gb().cHk() != null) {
                        if (this.jK == null) {
                            this.jK = new ConcurrentHashMap<>();
                        }
                        if (string2 != null && !this.jK.contains(string2)) {
                            this.jK.put(string2, new com.bytedance.sdk.component.adexpress.gb.ax.ax(string, string2, string3));
                        }
                    }
                } catch (Throwable unused) {
                    cursorGb.close();
                }
            }
            cursorGb.close();
            return arrayList;
        }
        return arrayList;
    }

    public void gb(com.bytedance.sdk.component.adexpress.gb.ax.pFY pfy, boolean z) {
        if (pfy == null || com.bytedance.sdk.component.adexpress.gb.gb.gb.gb().pFY() == null || TextUtils.isEmpty(pfy.pFY())) {
            return;
        }
        Cursor cursorGb = com.bytedance.sdk.component.adexpress.gb.gb.gb.gb().pFY().gb("template_diff_new", null, "id=?", new String[]{pfy.pFY()}, null, null, null);
        boolean z2 = cursorGb != null && cursorGb.getCount() > 0;
        if (cursorGb != null) {
            try {
                string = cursorGb.moveToFirst() ? cursorGb.getString(cursorGb.getColumnIndex("rit")) : null;
                cursorGb.close();
            } catch (Throwable unused) {
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("rit", pfy.gb());
        contentValues.put("id", pfy.pFY());
        contentValues.put("md5", pfy.ax());
        contentValues.put("url", pfy.gq());
        contentValues.put("data", pfy.jK());
        contentValues.put("version", pfy.cHk());
        contentValues.put("update_time", pfy.Czi());
        if (z2) {
            com.bytedance.sdk.component.adexpress.gb.gb.gb.gb().pFY().gb("template_diff_new", contentValues, "id=?", new String[]{pfy.pFY()});
        } else {
            com.bytedance.sdk.component.adexpress.gb.gb.gb.gb().pFY().gb("template_diff_new", contentValues);
        }
        synchronized (this.gq) {
            this.Czi.put(pfy.pFY(), pfy);
        }
        this.ax.add(pfy.pFY());
        if (z) {
            return;
        }
        try {
            if (com.bytedance.sdk.component.adexpress.gb.gb.gb.gb().cHk() == null) {
                return;
            }
            if (this.jK == null) {
                this.jK = new ConcurrentHashMap<>();
            }
            com.bytedance.sdk.component.adexpress.gb.ax.ax axVar = new com.bytedance.sdk.component.adexpress.gb.ax.ax(pfy.gb(), pfy.pFY(), pfy.ax());
            this.jK.put(pfy.pFY(), axVar);
            if (string != null) {
                com.bytedance.sdk.component.adexpress.gb.gb.gb.gb().cHk();
                axVar.pFY();
            }
            com.bytedance.sdk.component.adexpress.gb.gb.gb.gb().cHk();
            pfy.gb();
        } catch (Throwable unused2) {
        }
    }

    public void gb(Set<String> set) {
        if (set == null || set.isEmpty() || com.bytedance.sdk.component.adexpress.gb.gb.gb.gb().pFY() == null) {
            return;
        }
        String[] strArr = (String[]) set.toArray(new String[set.size()]);
        if (strArr.length > 0) {
            for (int i = 0; i < strArr.length; i++) {
                gq(strArr[i]);
                com.bytedance.sdk.component.adexpress.gb.gb.gb.gb().pFY().gb("template_diff_new", "id=?", new String[]{strArr[i]});
                ax(strArr[i]);
            }
        }
    }
}
