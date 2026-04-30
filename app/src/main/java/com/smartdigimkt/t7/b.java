package com.smartdigimkt.t7;

import android.content.Context;
import android.content.res.XmlResourceParser;
import android.text.TextUtils;
import com.smartdigimkt.n8.c;
import com.smartdigimkt.sdk.api.IntegrationCheckListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class b implements com.smartdigimkt.t7.a {
    private final String a = getClass().getSimpleName();
    private volatile String b = null;

    public class a implements Runnable {
        final /* synthetic */ Map X;
        final /* synthetic */ Context Y;
        final /* synthetic */ IntegrationCheckListener Z;

        public a(Map map, Context context, IntegrationCheckListener integrationCheckListener) {
            this.X = map;
            this.Y = context;
            this.Z = integrationCheckListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                c.a(new HashMap(this.X));
            } catch (Throwable unused) {
            }
            b bVar = b.this;
            String strA = bVar.a(this.Y, bVar.b(), com.smartdigimkt.m6.b.p().i());
            String unused2 = b.this.a;
            TextUtils.isEmpty(strA);
            if (this.Z != null) {
                if (TextUtils.isEmpty(strA)) {
                    b.this.b = "";
                    this.Z.onValidationSucceed();
                    return;
                }
                b.this.b = "The " + strA + " resources are missing, If shrinkResources is enabled, the " + strA + " resources must be added to the whitelist (keep.xml)";
                this.Z.onValidationFail(b.this.b);
            }
        }
    }

    public List<String> b() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("sdm_myoffer_full_screen");
        arrayList.add("sdm_myoffer_splash_ad_layout_asseblem_vertical_port");
        return arrayList;
    }

    @Override // com.smartdigimkt.t7.a
    public void a(Context context, Map<String, Object> map, IntegrationCheckListener integrationCheckListener) {
        if (this.b == null) {
            com.smartdigimkt.l7.b.a().g(new a(map, context, integrationCheckListener));
        } else if (integrationCheckListener != null) {
            if (TextUtils.isEmpty(this.b)) {
                integrationCheckListener.onValidationSucceed();
            } else {
                integrationCheckListener.onValidationFail(this.b);
            }
        }
    }

    @Override // com.smartdigimkt.t7.a
    public String a() {
        return this.b;
    }

    public String a(Context context, List<String> list, String str) {
        String str2;
        if (list == null || list.size() == 0) {
            return "";
        }
        boolean z = false;
        try {
            int size = list.size();
            str2 = "";
            int i = 0;
            boolean z2 = true;
            while (true) {
                if (i >= size) {
                    z = z2;
                    break;
                }
                try {
                    String str3 = list.get(i);
                    try {
                        if (TextUtils.isEmpty(str2)) {
                            str2 = str3.split("_")[0] + "_*";
                        }
                        int identifier = !TextUtils.isEmpty(str) ? context.getResources().getIdentifier(str3, "layout", str) : -1;
                        if (identifier <= 0) {
                            identifier = context.getResources().getIdentifier(str3, "layout", context.getPackageName());
                        }
                        if (identifier <= 0) {
                            break;
                        }
                        XmlResourceParser layout = null;
                        try {
                            layout = context.getResources().getLayout(identifier);
                        } finally {
                            try {
                                if (layout != null) {
                                    break;
                                }
                                i++;
                            } finally {
                            }
                        }
                        while (true) {
                            int next = layout.next();
                            if (next == 1) {
                                break;
                            }
                            if (next == 2) {
                                if ("x".equalsIgnoreCase(layout.getName())) {
                                    if (layout.getAttributeCount() == 0) {
                                        z2 = false;
                                        break;
                                    }
                                } else if (layout.getAttributeCount() >= 0) {
                                    break;
                                }
                                i++;
                            }
                        }
                        layout.close();
                        i++;
                    } catch (Throwable unused) {
                    }
                } catch (Throwable th) {
                    th = th;
                    th.printStackTrace();
                }
            }
        } catch (Throwable th2) {
            th = th2;
            str2 = "";
        }
        return z ? "" : str2;
    }
}
