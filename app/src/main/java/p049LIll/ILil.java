package p049LIll;

import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.IL;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.ByteBuffer;
import p049LIll.Lil;
import p266.lLi1LL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class ILil implements Lil {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final InterfaceC0050ILil f22583IL1Iii;

    public static class I1I implements com.bumptech.glide.load.data.IL {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final byte[] f1445ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final InterfaceC0050ILil f1446;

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
            return this.f1446.IL1Iii();
        }

        @Override // com.bumptech.glide.load.data.IL
        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public void mo2083IL(Priority priority, IL.IL1Iii iL1Iii) {
            iL1Iii.Ilil(this.f1446.ILil(this.f1445ill));
        }

        public I1I(byte[] bArr, InterfaceC0050ILil interfaceC0050ILil) {
            this.f1445ill = bArr;
            this.f1446 = interfaceC0050ILil;
        }
    }

    public static class IL1Iii implements LlLI1 {

        /* JADX INFO: renamed from: LI丨丨l丨l.ILil$IL1Iii$IL1Iii, reason: collision with other inner class name */
        public class C0049IL1Iii implements InterfaceC0050ILil {
            public C0049IL1Iii() {
            }

            @Override // p049LIll.ILil.InterfaceC0050ILil
            public Class IL1Iii() {
                return ByteBuffer.class;
            }

            @Override // p049LIll.ILil.InterfaceC0050ILil
            /* JADX INFO: renamed from: I1I, reason: merged with bridge method [inline-methods] */
            public ByteBuffer ILil(byte[] bArr) {
                return ByteBuffer.wrap(bArr);
            }
        }

        @Override // p049LIll.LlLI1
        /* JADX INFO: renamed from: I丨L */
        public Lil mo2076IL(iIi1 iii1) {
            return new ILil(new C0049IL1Iii());
        }
    }

    /* JADX INFO: renamed from: LI丨丨l丨l.ILil$ILil, reason: collision with other inner class name */
    public interface InterfaceC0050ILil {
        Class<Object> IL1Iii();

        Object ILil(byte[] bArr);
    }

    /* JADX INFO: renamed from: LI丨丨l丨l.ILil$I丨L, reason: invalid class name */
    public static class IL implements LlLI1 {

        /* JADX INFO: renamed from: LI丨丨l丨l.ILil$I丨L$IL1Iii */
        public class IL1Iii implements InterfaceC0050ILil {
            public IL1Iii() {
            }

            @Override // p049LIll.ILil.InterfaceC0050ILil
            /* JADX INFO: renamed from: I1I, reason: merged with bridge method [inline-methods] */
            public InputStream ILil(byte[] bArr) {
                return new ByteArrayInputStream(bArr);
            }

            @Override // p049LIll.ILil.InterfaceC0050ILil
            public Class IL1Iii() {
                return InputStream.class;
            }
        }

        @Override // p049LIll.LlLI1
        /* JADX INFO: renamed from: I丨L */
        public Lil mo2076IL(iIi1 iii1) {
            return new ILil(new IL1Iii());
        }
    }

    @Override // p049LIll.Lil
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public boolean ILil(byte[] bArr) {
        return true;
    }

    @Override // p049LIll.Lil
    /* JADX INFO: renamed from: I1I, reason: merged with bridge method [inline-methods] */
    public Lil.IL1Iii IL1Iii(byte[] bArr, int i, int i2, lLi1LL lli1ll) {
        return new Lil.IL1Iii(new p121ili11.IL(bArr), new I1I(bArr, this.f22583IL1Iii));
    }

    public ILil(InterfaceC0050ILil interfaceC0050ILil) {
        this.f22583IL1Iii = interfaceC0050ILil;
    }
}
