package p139il1Li;

import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: i丨l1Li.ll丨L1ii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class llL1ii {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final HashMap f30851IL1Iii;

    public llL1ii() {
        this.f30851IL1Iii = new HashMap();
    }

    public final Map I1I() {
        return this.f30851IL1Iii;
    }

    public final llL1ii IL1Iii(llL1ii newFields) {
        Intrinsics.checkNotNullParameter(newFields, "newFields");
        for (Map.Entry entry : newFields.f30851IL1Iii.entrySet()) {
            ILil((String) entry.getKey(), (String) entry.getValue());
        }
        return this;
    }

    public final llL1ii ILil(String key, Object obj) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (key != null && key.length() != 0) {
            this.f30851IL1Iii.put(key, String.valueOf(obj));
        }
        return this;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public llL1ii(llL1ii loggerFields) {
        this();
        Intrinsics.checkNotNullParameter(loggerFields, "loggerFields");
        this.f30851IL1Iii.putAll(loggerFields.f30851IL1Iii);
    }
}
