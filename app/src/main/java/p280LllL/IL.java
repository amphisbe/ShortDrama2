package p280LllL;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Collection;
import java.util.RandomAccess;
import java.util.regex.Pattern;
import p016IiL.LlLI1;

/* JADX INFO: renamed from: 丨丨LllL.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class IL extends lLi1LL {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final Pattern f34087IL1Iii = IL1Iii();

    /* JADX INFO: renamed from: 丨丨LllL.I丨L$IL1Iii */
    public static class IL1Iii extends AbstractList implements RandomAccess, Serializable {
        private static final long serialVersionUID = 0;
    }

    public static boolean I1I(double d) {
        return Double.NEGATIVE_INFINITY < d && d < Double.POSITIVE_INFINITY;
    }

    public static Pattern IL1Iii() {
        return Pattern.compile(("[+-]?(?:NaN|Infinity|" + ("(?:\\d+#(?:\\.\\d*#)?|\\.\\d+#)(?:[eE][+-]?\\d+#)?[fFdD]?") + "|" + ("0[xX](?:[0-9a-fA-F]+#(?:\\.[0-9a-fA-F]*#)?|\\.[0-9a-fA-F]+#)[pP][+-]?\\d+#[fFdD]?") + ")").replace("#", "+"));
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static double[] m17174IL(Collection collection) {
        if (collection instanceof IL1Iii) {
            androidx.privacysandbox.ads.adservices.topics.IL1Iii.IL1Iii(collection);
            throw null;
        }
        Object[] array = collection.toArray();
        int length = array.length;
        double[] dArr = new double[length];
        for (int i = 0; i < length; i++) {
            dArr[i] = ((Number) LlLI1.m416llL1ii(array[i])).doubleValue();
        }
        return dArr;
    }

    public static int ILil(double d) {
        return Double.valueOf(d).hashCode();
    }
}
