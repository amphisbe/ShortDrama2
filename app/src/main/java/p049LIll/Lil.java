package p049LIll;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.data.IL;
import java.util.Collections;
import java.util.List;
import p048LIl.ILL;
import p266.ILil;
import p266.lLi1LL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public interface Lil {

    public static class IL1Iii {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final IL f22593I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final ILil f22594IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final List f22595ILil;

        public IL1Iii(ILil iLil, IL il2) {
            this(iLil, Collections.EMPTY_LIST, il2);
        }

        public IL1Iii(ILil iLil, List list, IL il2) {
            this.f22594IL1Iii = (ILil) ILL.m2054IL(iLil);
            this.f22595ILil = (List) ILL.m2054IL(list);
            this.f22593I1I = (IL) ILL.m2054IL(il2);
        }
    }

    @Nullable
    IL1Iii IL1Iii(@NonNull Object obj, int i, int i2, @NonNull lLi1LL lli1ll);

    boolean ILil(@NonNull Object obj);
}
