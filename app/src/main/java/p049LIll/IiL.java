package p049LIll;

import android.os.ParcelFileDescriptor;
import android.util.Log;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.IL;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import p049LIll.Lil;

/* JADX INFO: renamed from: LI丨丨l丨l.I丨iL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class IiL implements Lil {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final IL f22591IL1Iii;

    /* JADX INFO: renamed from: LI丨丨l丨l.I丨iL$I1I */
    public static final class I1I implements com.bumptech.glide.load.data.IL {

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public Object f1449L11;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final File f1450ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final IL f1451;

        @Override // com.bumptech.glide.load.data.IL
        public void cancel() {
        }

        @Override // com.bumptech.glide.load.data.IL
        public DataSource I1I() {
            return DataSource.LOCAL;
        }

        @Override // com.bumptech.glide.load.data.IL
        public Class IL1Iii() {
            return this.f1451.IL1Iii();
        }

        @Override // com.bumptech.glide.load.data.IL
        public void ILil() {
            Object obj = this.f1449L11;
            if (obj != null) {
                try {
                    this.f1451.ILil(obj);
                } catch (IOException unused) {
                }
            }
        }

        @Override // com.bumptech.glide.load.data.IL
        /* JADX INFO: renamed from: I丨L */
        public void mo2083IL(Priority priority, IL.IL1Iii iL1Iii) {
            try {
                Object objI1I = this.f1451.I1I(this.f1450ill);
                this.f1449L11 = objI1I;
                iL1Iii.Ilil(objI1I);
            } catch (FileNotFoundException e) {
                Log.isLoggable("FileLoader", 3);
                iL1Iii.mo2105lLi1LL(e);
            }
        }

        public I1I(File file, IL il2) {
            this.f1450ill = file;
            this.f1451 = il2;
        }
    }

    /* JADX INFO: renamed from: LI丨丨l丨l.I丨iL$IL1Iii */
    public static class IL1Iii implements LlLI1 {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final IL f22592IL1Iii;

        @Override // p049LIll.LlLI1
        /* JADX INFO: renamed from: I丨L */
        public final Lil mo2076IL(iIi1 iii1) {
            return new IiL(this.f22592IL1Iii);
        }

        public IL1Iii(IL il2) {
            this.f22592IL1Iii = il2;
        }
    }

    /* JADX INFO: renamed from: LI丨丨l丨l.I丨iL$ILil */
    public static class ILil extends IL1Iii {

        /* JADX INFO: renamed from: LI丨丨l丨l.I丨iL$ILil$IL1Iii */
        public class IL1Iii implements IL {
            @Override // p049LIll.IiL.IL
            public Class IL1Iii() {
                return ParcelFileDescriptor.class;
            }

            @Override // p049LIll.IiL.IL
            /* JADX INFO: renamed from: Ilil, reason: merged with bridge method [inline-methods] */
            public ParcelFileDescriptor I1I(File file) {
                return ParcelFileDescriptor.open(file, 268435456);
            }

            @Override // p049LIll.IiL.IL
            /* JADX INFO: renamed from: I丨L, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public void ILil(ParcelFileDescriptor parcelFileDescriptor) throws IOException {
                parcelFileDescriptor.close();
            }
        }

        public ILil() {
            super(new IL1Iii());
        }
    }

    /* JADX INFO: renamed from: LI丨丨l丨l.I丨iL$I丨L, reason: invalid class name */
    public interface IL {
        Object I1I(File file) throws FileNotFoundException;

        Class<Object> IL1Iii();

        void ILil(Object obj) throws IOException;
    }

    /* JADX INFO: renamed from: LI丨丨l丨l.I丨iL$l丨Li1LL, reason: invalid class name */
    public static class lLi1LL extends IL1Iii {

        /* JADX INFO: renamed from: LI丨丨l丨l.I丨iL$l丨Li1LL$IL1Iii */
        public class IL1Iii implements IL {
            @Override // p049LIll.IiL.IL
            public Class IL1Iii() {
                return InputStream.class;
            }

            @Override // p049LIll.IiL.IL
            /* JADX INFO: renamed from: Ilil, reason: merged with bridge method [inline-methods] */
            public InputStream I1I(File file) {
                return new FileInputStream(file);
            }

            @Override // p049LIll.IiL.IL
            /* JADX INFO: renamed from: I丨L, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public void ILil(InputStream inputStream) throws IOException {
                inputStream.close();
            }
        }

        public lLi1LL() {
            super(new IL1Iii());
        }
    }

    @Override // p049LIll.Lil
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public boolean ILil(File file) {
        return true;
    }

    @Override // p049LIll.Lil
    /* JADX INFO: renamed from: I1I, reason: merged with bridge method [inline-methods] */
    public Lil.IL1Iii IL1Iii(File file, int i, int i2, p266.lLi1LL lli1ll) {
        return new Lil.IL1Iii(new p121ili11.IL(file), new I1I(file, this.f22591IL1Iii));
    }

    public IiL(IL il2) {
        this.f22591IL1Iii = il2;
    }
}
