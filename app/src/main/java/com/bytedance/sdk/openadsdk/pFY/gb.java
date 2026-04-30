package com.bytedance.sdk.openadsdk.pFY;

import com.bytedance.sdk.component.utils.Czi;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class gb {
    protected boolean gb = false;
    private final ExecutorService pFY = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.pFY.gb$gb, reason: collision with other inner class name */
    public class CallableC0351gb implements Callable<Void> {
        private final File pFY;

        private CallableC0351gb(File file) {
            this.pFY = file;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
        public Void call() throws Exception {
            gb.this.pFY(this.pFY);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pFY(File file) throws IOException {
        if (!this.gb) {
            try {
                Czi.pFY(file);
            } catch (Throwable unused) {
            }
            gb(Czi.gb(file.getParentFile()));
        } else {
            List<File> listGb = Czi.gb(file);
            listGb.toString();
            gb(listGb);
        }
    }

    public abstract void gb(List<File> list);

    public abstract boolean gb(long j, int i);

    public abstract boolean gb(File file, long j, int i);

    public void gb(File file) throws IOException {
        this.pFY.submit(new CallableC0351gb(file));
    }

    public long pFY(List<File> list) {
        Iterator<File> it = list.iterator();
        long length = 0;
        while (it.hasNext()) {
            length += it.next().length();
        }
        return length;
    }
}
