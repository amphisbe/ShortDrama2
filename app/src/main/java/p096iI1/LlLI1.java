package p096iI1;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FilterInputStream;
import java.io.InputStream;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class LlLI1 extends FilterInputStream {
    public LlLI1(File file) {
        this(file.getAbsolutePath(), null);
    }

    public LlLI1(String str, String str2) {
        super(ILil(str, str2));
    }

    public static InputStream ILil(String str, String str2) {
        File file = new File(str);
        if (!file.exists()) {
            if (str2 == null) {
                str2 = String.valueOf(file.getAbsolutePath()) + ".bak";
            }
            file = new File(str2);
        }
        return new BufferedInputStream(new FileInputStream(file));
    }
}
