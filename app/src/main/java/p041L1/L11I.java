package p041L1;

import java.io.PrintStream;
import java.io.PrintWriter;
import p165lil.L1l;

/* JADX INFO: renamed from: L1丨.L丨1丨1丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class L11I {
    public static void IL1Iii(L1l l1l, PrintStream printStream) {
        L1l[] children = l1l.getChildren();
        if (children != null && children.length != 0) {
            for (L1l l1l2 : children) {
                printStream.println("Contains: " + l1l2.getMessage());
                Throwable thIL1Iii = l1l2.IL1Iii();
                if (thIL1Iii != null) {
                    thIL1Iii.printStackTrace(printStream);
                }
                IL1Iii(l1l2, printStream);
            }
        }
    }

    public static void ILil(L1l l1l, PrintWriter printWriter) {
        L1l[] children = l1l.getChildren();
        if (children != null && children.length != 0) {
            for (L1l l1l2 : children) {
                printWriter.println("Contains: " + l1l2.getMessage());
                printWriter.flush();
                Throwable thIL1Iii = l1l2.IL1Iii();
                if (thIL1Iii != null) {
                    thIL1Iii.printStackTrace(printWriter);
                }
                ILil(l1l2, printWriter);
            }
        }
    }
}
