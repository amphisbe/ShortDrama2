package com.smartdigimkt.t;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class a {
    public static final String b = "a";
    private static volatile a c;
    SharedPreferences a;

    public static a b() {
        if (c == null) {
            synchronized (a.class) {
                try {
                    if (c == null) {
                        c = new a();
                    }
                } finally {
                }
            }
        }
        return c;
    }

    public void a(String str, String str2) {
        try {
            Context contextD = com.smartdigimkt.u.a.f().d();
            if (contextD == null) {
                return;
            }
            if (this.a == null) {
                this.a = contextD.getSharedPreferences(com.smartdigimkt.b0.a.s, 0);
            }
            SharedPreferences.Editor editorEdit = this.a.edit();
            editorEdit.putString(str, str2);
            editorEdit.apply();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public Long c(String str) {
        try {
            Context contextD = com.smartdigimkt.u.a.f().d();
            if (contextD == null) {
                return 0L;
            }
            if (this.a == null) {
                this.a = contextD.getSharedPreferences(com.smartdigimkt.b0.a.s, 0);
            }
            return Long.valueOf(this.a.getLong(str, 0L));
        } catch (Exception e) {
            e.printStackTrace();
            return 0L;
        }
    }

    private a() {
    }

    public void d(String str) {
        Context contextD = com.smartdigimkt.u.a.f().d();
        if (contextD == null) {
            return;
        }
        if (this.a == null) {
            this.a = contextD.getSharedPreferences(com.smartdigimkt.b0.a.s, 0);
        }
        this.a.edit().remove(str).apply();
    }

    public void b(String str, int i) {
        try {
            Context contextD = com.smartdigimkt.u.a.f().d();
            if (contextD == null) {
                return;
            }
            if (this.a == null) {
                this.a = contextD.getSharedPreferences(com.smartdigimkt.b0.a.s, 0);
            }
            SharedPreferences.Editor editorEdit = this.a.edit();
            editorEdit.putInt(str, i);
            editorEdit.apply();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void a(String str, long j) {
        try {
            Context contextD = com.smartdigimkt.u.a.f().d();
            if (contextD == null) {
                return;
            }
            if (this.a == null) {
                this.a = contextD.getSharedPreferences(com.smartdigimkt.b0.a.s, 0);
            }
            SharedPreferences.Editor editorEdit = this.a.edit();
            editorEdit.putLong(str, j);
            editorEdit.apply();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public int b(String str) {
        try {
            Context contextD = com.smartdigimkt.u.a.f().d();
            if (contextD == null) {
                return 0;
            }
            if (this.a == null) {
                this.a = contextD.getSharedPreferences(com.smartdigimkt.b0.a.s, 0);
            }
            return this.a.getInt(str, 0);
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    public int a(String str, int i) {
        try {
            Context contextD = com.smartdigimkt.u.a.f().d();
            if (contextD == null) {
                return i;
            }
            if (this.a == null) {
                this.a = contextD.getSharedPreferences(com.smartdigimkt.b0.a.s, 0);
            }
            return this.a.getInt(str, i);
        } catch (Exception e) {
            e.printStackTrace();
            return i;
        }
    }

    public String a(String str) {
        try {
            Context contextD = com.smartdigimkt.u.a.f().d();
            if (contextD == null) {
                return null;
            }
            if (this.a == null) {
                this.a = contextD.getSharedPreferences(com.smartdigimkt.b0.a.s, 0);
            }
            return this.a.getString(str, "");
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public List<String> a() {
        ArrayList arrayList = new ArrayList();
        Context contextD = com.smartdigimkt.u.a.f().d();
        if (contextD == null) {
            return null;
        }
        if (this.a == null) {
            this.a = contextD.getSharedPreferences(com.smartdigimkt.b0.a.s, 0);
        }
        Iterator<Map.Entry<String, ?>> it = this.a.getAll().entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getKey());
        }
        return arrayList;
    }
}
