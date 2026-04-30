package p069LllI11;

import android.util.SparseArray;
import com.google.android.datatransport.Priority;
import java.util.HashMap;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class IL1Iii {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static SparseArray f23311IL1Iii = new SparseArray();

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static HashMap f23312ILil;

    static {
        HashMap map = new HashMap();
        f23312ILil = map;
        map.put(Priority.DEFAULT, 0);
        f23312ILil.put(Priority.VERY_LOW, 1);
        f23312ILil.put(Priority.HIGHEST, 2);
        for (Priority priority : f23312ILil.keySet()) {
            f23311IL1Iii.append(((Integer) f23312ILil.get(priority)).intValue(), priority);
        }
    }

    public static int IL1Iii(Priority priority) {
        Integer num = (Integer) f23312ILil.get(priority);
        if (num != null) {
            return num.intValue();
        }
        throw new IllegalStateException("PriorityMapping is missing known Priority value " + priority);
    }

    public static Priority ILil(int i) {
        Priority priority = (Priority) f23311IL1Iii.get(i);
        if (priority != null) {
            return priority;
        }
        throw new IllegalArgumentException("Unknown Priority for value " + i);
    }
}
