package L1li1;

import android.content.Context;
import java.io.Closeable;
import java.io.IOException;
import p256li1Ii1i.IL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class I11L implements Closeable, AutoCloseable {

    public interface IL1Iii {
        IL1Iii IL1Iii(Context context);

        I11L build();
    }

    public abstract lL I1I();

    public abstract IL ILil();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        ILil().close();
    }
}
