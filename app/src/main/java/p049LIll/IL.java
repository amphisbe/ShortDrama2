package p049LIll;

import android.util.Log;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.IL;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import p049LIll.Lil;
import p266.lLi1LL;

/* JADX INFO: renamed from: LI丨丨l丨l.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class IL implements Lil {

    /* JADX INFO: renamed from: LI丨丨l丨l.I丨L$IL1Iii */
    public static final class IL1Iii implements com.bumptech.glide.load.data.IL {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final File f1448ill;

        @Override // com.bumptech.glide.load.data.IL
        public void ILil() {
        }

        @Override // com.bumptech.glide.load.data.IL
        public void cancel() {
        }

        @Override // com.bumptech.glide.load.data.IL
        public DataSource I1I() {
            return DataSource.LOCAL;
        }

        @Override // com.bumptech.glide.load.data.IL
        public Class IL1Iii() {
            return ByteBuffer.class;
        }

        @Override // com.bumptech.glide.load.data.IL
        /* JADX INFO: renamed from: I丨L */
        public void mo2083IL(Priority priority, IL.IL1Iii iL1Iii) {
            try {
                iL1Iii.Ilil(p048LIl.IL1Iii.IL1Iii(this.f1448ill));
            } catch (IOException e) {
                Log.isLoggable("ByteBufferFileLoader", 3);
                iL1Iii.mo2105lLi1LL(e);
            }
        }

        public IL1Iii(File file) {
            this.f1448ill = file;
        }
    }

    /* JADX INFO: renamed from: LI丨丨l丨l.I丨L$ILil */
    public static class ILil implements LlLI1 {
        @Override // p049LIll.LlLI1
        /* JADX INFO: renamed from: I丨L */
        public Lil mo2076IL(iIi1 iii1) {
            return new IL();
        }
    }

    @Override // p049LIll.Lil
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public boolean ILil(File file) {
        return true;
    }

    @Override // p049LIll.Lil
    /* JADX INFO: renamed from: I1I, reason: merged with bridge method [inline-methods] */
    public Lil.IL1Iii IL1Iii(File file, int i, int i2, lLi1LL lli1ll) {
        return new Lil.IL1Iii(new p121ili11.IL(file), new IL1Iii(file));
    }
}
