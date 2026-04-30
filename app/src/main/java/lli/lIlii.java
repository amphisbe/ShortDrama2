package lLi;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;

/* JADX INFO: renamed from: lLi.lI丨lii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public interface lIlii {

    /* JADX INFO: renamed from: lLi.lI丨lii$IL1Iii */
    public interface IL1Iii {
    }

    /* JADX INFO: renamed from: lLi.lI丨lii$ILil */
    public interface ILil {
        @KeepForSdk
        void IL1Iii(int i, @Nullable Bundle bundle);
    }

    @Nullable
    @KeepForSdk
    IL1Iii I1I(@NonNull String str, @NonNull ILil iLil);

    @KeepForSdk
    void IL1Iii(@NonNull String str, @NonNull String str2, @Nullable Bundle bundle);

    @KeepForSdk
    void ILil(@NonNull String str, @NonNull String str2, @NonNull Object obj);
}
