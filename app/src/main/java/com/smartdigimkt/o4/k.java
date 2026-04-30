package com.smartdigimkt.o4;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class k {
    private final Map<String, Object> a = new HashMap();
    private final List<String> b = new ArrayList();

    public k a(String str, String str2) {
        return a(str, (Object) str2);
    }

    public k a(String str, long j) {
        return a(str, Long.valueOf(j));
    }

    public List<String> b() {
        return Collections.unmodifiableList(new ArrayList(this.b));
    }

    public k a(String str, byte[] bArr) {
        return a(str, (Object) Arrays.copyOf(bArr, bArr.length));
    }

    public k a(String str) {
        this.b.add(str);
        this.a.remove(str);
        return this;
    }

    public Map<String, Object> a() {
        HashMap map = new HashMap(this.a);
        for (Map.Entry entry : map.entrySet()) {
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                byte[] bArr = (byte[]) value;
                entry.setValue(Arrays.copyOf(bArr, bArr.length));
            }
        }
        return Collections.unmodifiableMap(map);
    }

    private k a(String str, Object obj) {
        this.a.put((String) com.smartdigimkt.p4.a.a(str), com.smartdigimkt.p4.a.a(obj));
        this.b.remove(str);
        return this;
    }
}
