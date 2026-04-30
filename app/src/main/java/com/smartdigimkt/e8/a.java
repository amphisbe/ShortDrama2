package com.smartdigimkt.e8;

import com.smartdigimkt.d8.c;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class a extends c {
    private static final String i = "a";
    private static final int j = 1;

    @Override // com.smartdigimkt.e8.c
    public synchronized void a(com.smartdigimkt.d8.c cVar, c.a aVar) throws Exception {
        try {
            int iA = a(this.d.getInputStream());
            if (iA != 1) {
                throw new Exception("Response Error Code:" + iA);
            }
            if (aVar != null) {
                aVar.a(cVar);
            }
            cVar.toString();
        } catch (Throwable th) {
            throw th;
        }
    }
}
