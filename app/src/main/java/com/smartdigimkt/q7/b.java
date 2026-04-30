package com.smartdigimkt.q7;

import java.util.Collection;
import java.util.List;
import org.json.JSONArray;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class b implements a {
    private List<String> a;
    private JSONArray b;

    @Override // com.smartdigimkt.q7.a
    public void a(List<String> list) {
        this.a = list;
        if (list != null) {
            try {
                if (!list.isEmpty()) {
                    this.b = new JSONArray((Collection) this.a);
                    return;
                }
            } catch (Throwable unused) {
                return;
            }
        }
        this.b = null;
    }

    @Override // com.smartdigimkt.q7.a
    public JSONArray c() {
        return this.b;
    }

    @Override // com.smartdigimkt.q7.a
    public List<String> d() {
        return this.a;
    }
}
