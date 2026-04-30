package com.smartdigimkt.e3;

import android.text.TextUtils;
import com.smartdigimkt.i7.a;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public abstract class b implements com.smartdigimkt.e3.a {
    private volatile boolean closeCallbacked = false;
    private final String showId;

    public class a implements a.InterfaceC0776a {
        final /* synthetic */ Map a;

        public a(Map map) {
            this.a = map;
        }

        @Override // com.smartdigimkt.i7.a.InterfaceC0776a
        public void a(String str) {
            if (!b.this.showId.equals(str) || b.this.closeCallbacked) {
                return;
            }
            Map map = this.a;
            if (map != null) {
                map.put("close_scene", 3);
            }
            b.this.onAdClose(false, "", 0.0f);
        }
    }

    @Override // com.smartdigimkt.e3.a
    public void onAdClose(boolean z, String str, float f) {
        if (this.closeCallbacked) {
            return;
        }
        this.closeCallbacked = true;
    }

    public b(Map<String, Object> map, String str) {
        this.showId = str;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (map != null) {
            map.put("close_scene", 4);
        }
        com.smartdigimkt.i7.a.a().a(str, new a(map));
    }
}
