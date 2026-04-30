package p034Il;

import android.content.Context;
import android.text.TextUtils;
import io.adjoe.sdk.internal.llI;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: I丨l.iLiLI丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class iLiLI {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final AtomicReference f21965IL1Iii = new AtomicReference();

    public static String IL1Iii(Context context) {
        AtomicReference atomicReference = f21965IL1Iii;
        if (TextUtils.isEmpty((String) atomicReference.get())) {
            atomicReference.set((String) llI.f30634ILil.IL1Iii(context).m10913IL("ADJOE_SDK_WRAPPER_NAME", String.class, null));
        }
        return (String) atomicReference.get();
    }

    public static void ILil(Context context, String str) {
        if (!TextUtils.isEmpty(str)) {
            AtomicReference atomicReference = f21965IL1Iii;
            if (!str.equals((String) atomicReference.get())) {
                atomicReference.set(str);
                llI.f30634ILil.IL1Iii(context).m10916lLi1LL("ADJOE_SDK_WRAPPER_NAME", str);
            }
        }
    }
}
