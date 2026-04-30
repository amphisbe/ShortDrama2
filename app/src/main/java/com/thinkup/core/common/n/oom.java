package com.thinkup.core.common.n;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.safedk.android.utils.Logger;
import com.thinkup.core.activity.TUGdprAuthActivity;
import com.thinkup.core.api.AdError;
import com.thinkup.core.api.NetTrafficeCallback;
import com.thinkup.core.api.TUGDPRAuthCallback;
import com.thinkup.core.common.n.oo0;
import com.thinkup.core.common.ooo.onm;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class oom {
    private static volatile oom oo;
    Context m;
    int n;
    private final String o0 = oom.class.getSimpleName();
    final int o = -100;
    private ConcurrentHashMap<Integer, Boolean> om = new ConcurrentHashMap<>(5);

    public final boolean n() {
        com.thinkup.core.oo.m mVarM = com.thinkup.core.oo.o0.o(this.m).m(o0n.m().o00());
        return (mVarM == null || mVarM.mom()) ? this.n != 1 : this.n == 2 ? mVarM.non() == 0 : mVarM.noo() == 1 ? mVarM.no0() == 0 : this.n == 0 || mVarM.non() == 0;
    }

    public static oom o(Context context) {
        if (oo == null) {
            synchronized (oom.class) {
                try {
                    if (oo == null) {
                        oo = new oom(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return oo;
    }

    public final boolean m() {
        try {
            com.thinkup.core.oo.m mVarM = com.thinkup.core.oo.o0.o(this.m).m(o0n.m().o00());
            if (mVarM != null && !mVarM.mom()) {
                if (mVarM.non() == 0) {
                    return true;
                }
                int iNo0 = this.n;
                if (mVarM.noo() == 1) {
                    iNo0 = mVarM.no0();
                }
                return iNo0 == 0;
            }
            return this.n != 1;
        } catch (Throwable unused) {
            return false;
        }
    }

    public final boolean o0() {
        return onm.m(this.m, oo0.m.o, "EU_INFO", -100) == 1;
    }

    private oom(Context context) {
        this.n = 2;
        if (context != null) {
            this.m = context.getApplicationContext();
        }
        this.n = onm.m(this.m, oo0.m.o, "UPLOAD_DATA_LEVEL", 2);
    }

    public final void o(int i) {
        this.n = i;
        onm.o(this.m, oo0.m.o, "UPLOAD_DATA_LEVEL", i);
    }

    public final boolean m(int i) {
        if (com.thinkup.core.common.mo.n.o().m()) {
            return com.thinkup.core.common.mo.n.o().o(this.m, i);
        }
        return n();
    }

    public final boolean n(int i) {
        return this.om.get(Integer.valueOf(i)) != null;
    }

    public final int o() {
        return this.n;
    }

    public final void o(final Context context, final TUGDPRAuthCallback tUGDPRAuthCallback) {
        o0n.m().m(new Runnable() { // from class: com.thinkup.core.common.n.oom.1
            public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
                Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
                if (p1 == null) {
                    return;
                }
                p0.startActivity(p1);
            }

            @Override // java.lang.Runnable
            public final void run() {
                TUGdprAuthActivity.mCallback = tUGDPRAuthCallback;
                Intent intent = new Intent(context, (Class<?>) TUGdprAuthActivity.class);
                intent.setFlags(268435456);
                safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
            }
        });
    }

    public final boolean m(int i, boolean z) {
        return this.om.get(Integer.valueOf(i)) == null || this.om.get(Integer.valueOf(i)).booleanValue() != z;
    }

    public final void o(final NetTrafficeCallback netTrafficeCallback) {
        int iM = onm.m(this.m, oo0.m.o, "EU_INFO", -100);
        if (iM == -100) {
            new com.thinkup.core.common.n0.o00().o(0, new com.thinkup.core.common.n0.o0o() { // from class: com.thinkup.core.common.n.oom.2
                @Override // com.thinkup.core.common.n0.o0o
                public final void onLoadCanceled(int i) {
                }

                @Override // com.thinkup.core.common.n0.o0o
                public final void onLoadStart(int i) {
                }

                @Override // com.thinkup.core.common.n0.o0o
                public final void onLoadError(int i, String str, AdError adError) {
                    NetTrafficeCallback netTrafficeCallback2 = netTrafficeCallback;
                    if (netTrafficeCallback2 != null) {
                        netTrafficeCallback2.onErrorCallback(adError.printStackTrace());
                    }
                }

                @Override // com.thinkup.core.common.n0.o0o
                public final void onLoadFinish(int i, Object obj) {
                    try {
                        if (!(obj instanceof JSONObject)) {
                            NetTrafficeCallback netTrafficeCallback2 = netTrafficeCallback;
                            if (netTrafficeCallback2 != null) {
                                netTrafficeCallback2.onErrorCallback("There is no result.");
                                return;
                            }
                            return;
                        }
                        JSONObject jSONObject = (JSONObject) obj;
                        if (!jSONObject.has("is_eu")) {
                            NetTrafficeCallback netTrafficeCallback3 = netTrafficeCallback;
                            if (netTrafficeCallback3 != null) {
                                netTrafficeCallback3.onErrorCallback("There is no result.");
                                return;
                            }
                            return;
                        }
                        if (jSONObject.optInt("is_eu") == 1) {
                            NetTrafficeCallback netTrafficeCallback4 = netTrafficeCallback;
                            if (netTrafficeCallback4 != null) {
                                netTrafficeCallback4.onResultCallback(true);
                                return;
                            }
                            return;
                        }
                        NetTrafficeCallback netTrafficeCallback5 = netTrafficeCallback;
                        if (netTrafficeCallback5 != null) {
                            netTrafficeCallback5.onResultCallback(false);
                        }
                    } catch (Throwable unused) {
                        NetTrafficeCallback netTrafficeCallback6 = netTrafficeCallback;
                        if (netTrafficeCallback6 != null) {
                            netTrafficeCallback6.onErrorCallback("Internal error");
                        }
                    }
                }
            });
            return;
        }
        if (iM == 1) {
            if (netTrafficeCallback != null) {
                netTrafficeCallback.onResultCallback(true);
            }
        } else if (netTrafficeCallback != null) {
            netTrafficeCallback.onResultCallback(false);
        }
    }

    public final void o(final int i, final boolean z) {
        com.thinkup.core.common.ooo.m.m.o().m(new Runnable() { // from class: com.thinkup.core.common.n.oom.3
            @Override // java.lang.Runnable
            public final void run() {
                if (!oom.this.n(i) || oom.this.m(i, z)) {
                    String unused = oom.this.o0;
                    oom oomVarO = oom.o(o0n.m().on());
                    com.thinkup.core.oo.m mVarM = com.thinkup.core.oo.o0.o(o0n.m().on()).m(o0n.m().o00());
                    if (TextUtils.isEmpty(com.thinkup.core.common.mo.n.o().n())) {
                        if (oomVarO.n == 2 && mVarM.non() == 1 && mVarM.mm0() == 0) {
                            com.thinkup.core.common.oo0.oo.o(1, oomVarO.n, mVarM.non(), i);
                        }
                        if (oomVarO.n == 1 && mVarM.noo() == 0 && mVarM.non() == 0) {
                            com.thinkup.core.common.oo0.oo.o(2, oomVarO.n, mVarM.non(), i);
                        }
                    } else {
                        com.thinkup.core.common.oo0.oo.o(3, !z ? 1 : 0, mVarM.non(), i);
                    }
                    oom.this.om.put(Integer.valueOf(i), Boolean.valueOf(z));
                }
            }
        }, 2);
    }
}
