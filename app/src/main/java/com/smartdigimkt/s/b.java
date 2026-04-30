package com.smartdigimkt.s;

import com.smartdigimkt.l7.d;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class b extends com.smartdigimkt.f7.b {
    String i;

    @Override // com.smartdigimkt.f7.b
    public void a(String str, String str2) {
    }

    @Override // com.smartdigimkt.f7.b
    public void b(String str, String str2) {
    }

    @Override // com.smartdigimkt.f7.b
    public void d() {
    }

    @Override // com.smartdigimkt.f7.b
    public Map<String, String> e() {
        return null;
    }

    @Override // com.smartdigimkt.f7.b
    public boolean a(InputStream inputStream) {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(this.i);
            byte[] bArr = new byte[2048];
            while (true) {
                int i = inputStream.read(bArr);
                if (i == -1) {
                    fileOutputStream.close();
                    return true;
                }
                fileOutputStream.write(bArr, 0, i);
            }
        } catch (Throwable unused) {
            return false;
        }
    }

    public b(String str, String str2) {
        super(str);
        this.i = str2;
    }

    @Override // com.smartdigimkt.f7.b
    public void a(d dVar) {
        com.smartdigimkt.l7.b.a().a(dVar, 2);
    }
}
