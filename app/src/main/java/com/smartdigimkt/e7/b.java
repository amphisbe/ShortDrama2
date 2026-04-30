package com.smartdigimkt.e7;

import android.text.TextUtils;
import com.smartdigimkt.d7.d;
import com.smartdigimkt.d7.e;
import com.smartdigimkt.n8.l;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class b extends com.smartdigimkt.f7.b {
    e i;
    a j;
    String k;

    public interface a {
        void a(e eVar);

        void a(e eVar, String str);
    }

    @Override // com.smartdigimkt.f7.b
    public void a(String str, String str2) {
    }

    @Override // com.smartdigimkt.f7.b
    public Map<String, String> e() {
        return null;
    }

    public b(e eVar) {
        super(eVar.b);
        this.i = eVar;
        this.k = d.c().d(eVar.a, l.b(eVar.b));
    }

    public void a(a aVar) {
        this.j = aVar;
    }

    @Override // com.smartdigimkt.f7.b
    public void b(String str, String str2) {
        a aVar = this.j;
        if (aVar != null) {
            aVar.a(this.i, str2);
        }
    }

    @Override // com.smartdigimkt.f7.b
    public void d() {
        a aVar = this.j;
        if (aVar != null) {
            aVar.a(this.i);
        }
    }

    @Override // com.smartdigimkt.f7.b
    public boolean a(InputStream inputStream) {
        FileOutputStream fileOutputStream;
        try {
        } catch (Throwable th) {
            th.printStackTrace();
        }
        if (TextUtils.isEmpty(this.k)) {
            return false;
        }
        try {
            String strB = d.c().b(this.i.a);
            if (TextUtils.isEmpty(strB)) {
                return false;
            }
            File file = new File(strB);
            if (!file.exists()) {
                file.mkdirs();
            }
            fileOutputStream = new FileOutputStream(this.k);
            try {
                byte[] bArr = new byte[2048];
                while (true) {
                    int i = inputStream.read(bArr);
                    if (i != -1) {
                        fileOutputStream.write(bArr, 0, i);
                    } else {
                        fileOutputStream.close();
                        fileOutputStream.close();
                        return true;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
            fileOutputStream = null;
        }
        try {
            th.printStackTrace();
            if (fileOutputStream != null) {
                fileOutputStream.close();
            }
            return false;
        } catch (Throwable th4) {
            if (fileOutputStream != null) {
                try {
                    fileOutputStream.close();
                } catch (Throwable th5) {
                    th5.printStackTrace();
                }
            }
            throw th4;
        }
    }

    @Override // com.smartdigimkt.f7.b
    public void a(com.smartdigimkt.l7.d dVar) {
        com.smartdigimkt.l7.b.a().a(dVar, 4);
    }
}
