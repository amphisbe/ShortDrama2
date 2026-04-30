package com.smartdigimkt.j8;

import android.text.TextUtils;
import com.smartdigimkt.h8.g;
import com.smartdigimkt.h8.j;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class b implements com.smartdigimkt.g8.a {
    private static final String e = "b";
    private final String a;
    private boolean b;
    private final com.smartdigimkt.h8.a c;
    private final int d;

    private com.smartdigimkt.h8.a a(com.smartdigimkt.g8.d dVar) {
        j.c cVar = new j.c(dVar.a(), dVar.b());
        cVar.a(false);
        return cVar.a();
    }

    @Override // com.smartdigimkt.g8.a
    public void clear() {
        com.smartdigimkt.h8.a aVar = this.c;
        if (aVar != null) {
            aVar.clear();
        }
    }

    @Override // com.smartdigimkt.g8.a
    public boolean contains(String str) {
        com.smartdigimkt.h8.a aVar = this.c;
        return aVar != null && aVar.contains(str);
    }

    @Override // com.smartdigimkt.g8.a
    public Map<String, Object> getAll() {
        com.smartdigimkt.h8.a aVar = this.c;
        if (aVar != null) {
            return aVar.getAll();
        }
        return null;
    }

    @Override // com.smartdigimkt.g8.a
    public void remove(String str) {
        com.smartdigimkt.h8.a aVar = this.c;
        if (aVar != null) {
            aVar.remove(str);
            a(this.d);
        }
    }

    public b(com.smartdigimkt.g8.d dVar) {
        this.c = a(dVar);
        this.d = dVar.d();
        this.a = dVar.b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.smartdigimkt.g8.a
    public <V> V b(String str, V v) {
        com.smartdigimkt.h8.a aVar;
        if (!TextUtils.isEmpty(str) && v != 0 && (aVar = this.c) != null) {
            try {
                if (v instanceof String) {
                    return (V) aVar.getString(str, (String) v);
                }
                if (v instanceof Integer) {
                    return (V) Integer.valueOf(aVar.getInt(str, ((Integer) v).intValue()));
                }
                if (v instanceof Long) {
                    return (V) Long.valueOf(aVar.getLong(str, ((Long) v).longValue()));
                }
                if (v instanceof Double) {
                    return (V) Double.valueOf(aVar.a(str, ((Double) v).doubleValue()));
                }
                if (v instanceof Float) {
                    return (V) Float.valueOf(aVar.getFloat(str, ((Float) v).floatValue()));
                }
                if (v instanceof Boolean) {
                    return (V) Boolean.valueOf(aVar.getBoolean(str, ((Boolean) v).booleanValue()));
                }
                return (V) aVar.j(str);
            } catch (Throwable th) {
                th.getMessage();
            }
        }
        return v;
    }

    @Override // com.smartdigimkt.g8.a
    public <V> void a(String str, V v) {
        a(str, v, this.d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.smartdigimkt.g8.a
    public <V> void a(String str, V v, int i) {
        if (TextUtils.isEmpty(str) || v == 0 || this.c == null) {
            return;
        }
        try {
            String string = v.toString();
            if (v instanceof String) {
                this.c.putString(str, (String) v);
            } else if (v instanceof Integer) {
                this.c.putInt(str, Integer.parseInt(string));
            } else if (v instanceof Long) {
                this.c.putLong(str, Long.parseLong(string));
            } else if (v instanceof Double) {
                this.c.b(str, Double.parseDouble(string));
            } else if (v instanceof Float) {
                this.c.putFloat(str, Float.parseFloat(string));
            } else if (v instanceof Boolean) {
                this.c.putBoolean(str, Boolean.parseBoolean(string));
            }
            a(i);
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public void a(boolean z) {
        this.b = z;
        a("is_migrated", Boolean.valueOf(z));
    }

    private void a(int i) {
        com.smartdigimkt.h8.a aVar = this.c;
        if (aVar == null) {
            return;
        }
        if (aVar instanceof g) {
            i = ((g) aVar).s();
        } else if ((aVar instanceof j) && i == 0) {
            i = 1;
        }
        this.c.getClass();
        if (i == 1) {
            this.c.apply();
        } else if (i == 2) {
            this.c.commit();
        }
    }
}
