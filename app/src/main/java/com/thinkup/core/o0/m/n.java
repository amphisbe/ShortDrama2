package com.thinkup.core.o0.m;

import android.os.Handler;
import android.os.Looper;
import com.thinkup.core.api.TUAdRequest;
import com.thinkup.core.common.on.o0mm;
import com.thinkup.core.common.on.o0mo;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class n implements m {
    private static final String o = "PlacementStatRecWrapper";
    private final m n = new o0();
    private final Handler m = com.thinkup.core.common.ooo.m.m.o().o(11);

    @Override // com.thinkup.core.o0.m.m
    public final void m(String str) {
        m mVar = this.n;
        if (mVar != null) {
            mVar.m(str);
        }
    }

    @Override // com.thinkup.core.o0.m.m
    public final void o(final String str, final String str2, final int i, final TUAdRequest tUAdRequest, final o0mm o0mmVar) {
        o(new Runnable() { // from class: com.thinkup.core.o0.m.n.1
            @Override // java.lang.Runnable
            public final void run() {
                if (n.this.n != null) {
                    n.this.n.o(str, str2, i, tUAdRequest, o0mmVar);
                }
            }
        });
    }

    @Override // com.thinkup.core.o0.m.m
    public final void o(final o0mo o0moVar, final o0mm o0mmVar) {
        o(new Runnable() { // from class: com.thinkup.core.o0.m.n.2
            @Override // java.lang.Runnable
            public final void run() {
                if (n.this.n != null) {
                    n.this.n.o(o0moVar, o0mmVar);
                }
            }
        });
    }

    @Override // com.thinkup.core.o0.m.m
    public final List<com.thinkup.core.o0.o.o> o(int i, String str, int i2) {
        Looper.myLooper();
        Looper.getMainLooper();
        m mVar = this.n;
        return mVar != null ? mVar.o(i, str, i2) : new ArrayList();
    }

    @Override // com.thinkup.core.o0.m.m
    public final JSONObject o(String str) {
        return o(str, 0);
    }

    @Override // com.thinkup.core.o0.m.m
    public final JSONObject o(String str, int i) {
        Looper.myLooper();
        Looper.getMainLooper();
        m mVar = this.n;
        return mVar != null ? mVar.o(str, i) : new JSONObject();
    }

    @Override // com.thinkup.core.o0.m.m
    public final JSONObject o(String str, int i, int i2) {
        Looper.myLooper();
        Looper.getMainLooper();
        m mVar = this.n;
        return mVar != null ? mVar.o(str, i, i2) : new JSONObject();
    }

    @Override // com.thinkup.core.o0.m.m
    public final com.thinkup.core.o0.o.o0 o(String str, int i, com.thinkup.core.oo.om omVar) {
        m mVar = this.n;
        return mVar != null ? mVar.o(str, i, omVar) : new com.thinkup.core.o0.o.o0();
    }

    private void o(Runnable runnable) {
        Handler handler = this.m;
        if (handler != null) {
            handler.post(runnable);
        }
    }
}
