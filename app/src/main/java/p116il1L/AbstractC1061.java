package p116il1L;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;
import java.util.List;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: renamed from: il1L丨.丨丨丨丨, reason: contains not printable characters */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class AbstractC1061 {
    public static void IL1Iii(InputStream inputStream, File file) throws Throwable {
        if (inputStream == null) {
            return;
        }
        byte[] bArr = new byte[8192];
        GZIPOutputStream gZIPOutputStream = null;
        try {
            GZIPOutputStream gZIPOutputStream2 = new GZIPOutputStream(new FileOutputStream(file));
            while (true) {
                try {
                    int i = inputStream.read(bArr);
                    if (i <= 0) {
                        gZIPOutputStream2.finish();
                        AbstractC3393il.m10659iILLL1(gZIPOutputStream2);
                        return;
                    }
                    gZIPOutputStream2.write(bArr, 0, i);
                } catch (Throwable th) {
                    th = th;
                    gZIPOutputStream = gZIPOutputStream2;
                    AbstractC3393il.m10659iILLL1(gZIPOutputStream);
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static void ILil(File file, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            InterfaceC3391ill interfaceC3391ill = (InterfaceC3391ill) it.next();
            InputStream stream = null;
            try {
                stream = interfaceC3391ill.getStream();
                if (stream != null) {
                    IL1Iii(stream, new File(file, interfaceC3391ill.IL1Iii()));
                }
            } catch (IOException unused) {
            } catch (Throwable th) {
                AbstractC3393il.m10659iILLL1(null);
                throw th;
            }
            AbstractC3393il.m10659iILLL1(stream);
        }
    }
}
