package p041L1;

import java.util.ArrayList;
import org.greenrobot.eclipse.core.runtime.OperationCanceledException;
import p165lil.InterfaceC3673LLlI1;
import p165lil.L1l;

/* JADX INFO: renamed from: L1丨.丨il, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public abstract class AbstractC1234il {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static ArrayList f22246IL1Iii = new ArrayList(5);

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static ArrayList f22247ILil = new ArrayList(5);

    public static void I1I(L1l l1l) {
        synchronized (f22246IL1Iii) {
            try {
                if (f22246IL1Iii.isEmpty()) {
                    f22247ILil.add(l1l);
                    return;
                }
                ArrayList arrayList = f22246IL1Iii;
                InterfaceC3673LLlI1[] interfaceC3673LLlI1Arr = (InterfaceC3673LLlI1[]) arrayList.toArray(new InterfaceC3673LLlI1[arrayList.size()]);
                if (interfaceC3673LLlI1Arr != null) {
                    for (InterfaceC3673LLlI1 interfaceC3673LLlI1 : interfaceC3673LLlI1Arr) {
                        try {
                            throw null;
                        } catch (Exception e) {
                            IL1Iii(e);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void IL1Iii(Throwable th) {
        if (th instanceof OperationCanceledException) {
            return;
        }
        th.printStackTrace();
    }

    public static boolean ILil() {
        boolean zIsEmpty;
        synchronized (f22246IL1Iii) {
            zIsEmpty = f22246IL1Iii.isEmpty();
        }
        return zIsEmpty;
    }
}
