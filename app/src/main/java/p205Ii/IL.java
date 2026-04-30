package p205Ii;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: 丨Ii.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public interface IL {
    void close();

    int getIndex();

    String getPath();

    InputStream open() throws IOException;
}
