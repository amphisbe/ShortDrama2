package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;
import android.util.SparseArray;
import androidx.exifinterface.media.ExifInterface;
import com.inmobi.media.G1;
import java.lang.ref.WeakReference;
import java.util.Queue;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public abstract class G1 implements Runnable {
    public final WeakReference b;
    public final String a = G1.class.getSimpleName();
    public final Handler c = new Handler(Looper.getMainLooper());

    public static final void a(G1 this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Object obj = this$0.b.get();
        if (obj != null) {
            A a = A.a;
            int iHashCode = obj.hashCode();
            try {
                SparseArray sparseArray = A.b;
                Queue queue = (Queue) sparseArray.get(iHashCode);
                if (queue != null) {
                    queue.poll();
                    G1 g1 = (G1) queue.peek();
                    if (queue.size() > 0 && g1 != null) {
                        try {
                            A.c.execute(g1);
                        } catch (OutOfMemoryError unused) {
                            g1.c();
                        }
                    }
                    if (queue.size() == 0) {
                        sparseArray.remove(iHashCode);
                    }
                }
            } catch (Exception e) {
                S5 s5 = S5.a;
                S5.d.a(AbstractC2465w5.a(e, "event"));
            }
        }
    }

    public abstract void a();

    public final void b() {
        this.c.post(new Runnable() { // from class: i丨l.i1iL1
            @Override // java.lang.Runnable
            public final void run() {
                G1.a(this.f16285ill);
            }
        });
    }

    public void c() {
        String TAG = this.a;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        AbstractC2228h7.a((byte) 1, TAG, "Could not execute runnable due to OutOfMemory.");
        Object obj = this.b.get();
        if (obj != null) {
            A a = A.a;
            int iHashCode = obj.hashCode();
            SparseArray sparseArray = A.b;
            sparseArray.remove(iHashCode);
            Intrinsics.checkNotNullExpressionValue(ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "TAG");
            sparseArray.size();
        }
    }

    public G1(Object obj) {
        this.b = new WeakReference(obj);
    }

    @Override // java.lang.Runnable
    public final void run() {
        a();
        b();
    }
}
