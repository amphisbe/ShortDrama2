package LlLI1;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public interface I1I extends Closeable {
    @Nullable
    String I11L();

    @Nullable
    String error();

    boolean isSuccessful();

    @NonNull
    InputStream llliI() throws IOException;
}
