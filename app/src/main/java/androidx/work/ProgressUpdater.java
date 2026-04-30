package androidx.work;

import android.content.Context;
import androidx.annotation.NonNull;
import com.google.common.util.concurrent.lL;
import java.util.UUID;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public interface ProgressUpdater {
    @NonNull
    lL updateProgress(@NonNull Context context, @NonNull UUID uuid, @NonNull Data data);
}
