package com.smartdigimkt.k1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class b implements d {
    private static final String a = "AppletSchemeCallBack";

    @Override // com.smartdigimkt.k1.d
    public void a() {
        try {
            b();
        } catch (Exception e) {
            if (com.smartdigimkt.b.b.a) {
                e.getMessage();
            }
        }
    }

    public abstract void b();

    @Override // com.smartdigimkt.k1.d
    public void b(int i, String str, String str2) {
        try {
            c(i, str, str2);
        } catch (Exception e) {
            if (com.smartdigimkt.b.b.a) {
                e.getMessage();
            }
        }
    }

    public abstract void b(String str);

    public abstract void c(int i, String str, String str2);

    @Override // com.smartdigimkt.k1.d
    public void a(String str) {
        try {
            b(str);
        } catch (Exception e) {
            if (com.smartdigimkt.b.b.a) {
                e.getMessage();
            }
        }
    }

    @Override // com.smartdigimkt.k1.d
    public void a(int i, String str, String str2) {
        try {
            c(i, str, str2);
        } catch (Exception e) {
            if (com.smartdigimkt.b.b.a) {
                e.getMessage();
            }
        }
    }
}
