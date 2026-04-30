package p049LIll;

import android.util.Base64;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.IL;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import p049LIll.Lil;

/* JADX INFO: renamed from: LI丨丨l丨l.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public final class lLi1LL implements Lil {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final IL1Iii f22633IL1Iii;

    /* JADX INFO: renamed from: LI丨丨l丨l.l丨Li1LL$I1I */
    public static final class I1I implements LlLI1 {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final IL1Iii f22634IL1Iii = new IL1Iii();

        /* JADX INFO: renamed from: LI丨丨l丨l.l丨Li1LL$I1I$IL1Iii */
        public class IL1Iii implements IL1Iii {
            public IL1Iii() {
            }

            @Override // p049LIll.lLi1LL.IL1Iii
            public Class IL1Iii() {
                return InputStream.class;
            }

            @Override // p049LIll.lLi1LL.IL1Iii
            /* JADX INFO: renamed from: Ilil, reason: merged with bridge method [inline-methods] */
            public InputStream I1I(String str) {
                if (!str.startsWith("data:image")) {
                    throw new IllegalArgumentException("Not a valid image data URL.");
                }
                int iIndexOf = str.indexOf(44);
                if (iIndexOf == -1) {
                    throw new IllegalArgumentException("Missing comma in data URL.");
                }
                if (str.substring(0, iIndexOf).endsWith(";base64")) {
                    return new ByteArrayInputStream(Base64.decode(str.substring(iIndexOf + 1), 0));
                }
                throw new IllegalArgumentException("Not a base64 image data URL.");
            }

            @Override // p049LIll.lLi1LL.IL1Iii
            /* JADX INFO: renamed from: I丨L, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public void ILil(InputStream inputStream) throws IOException {
                inputStream.close();
            }
        }

        @Override // p049LIll.LlLI1
        /* JADX INFO: renamed from: I丨L */
        public Lil mo2076IL(iIi1 iii1) {
            return new lLi1LL(this.f22634IL1Iii);
        }
    }

    /* JADX INFO: renamed from: LI丨丨l丨l.l丨Li1LL$IL1Iii */
    public interface IL1Iii {
        Object I1I(String str) throws IllegalArgumentException;

        Class<Object> IL1Iii();

        void ILil(Object obj) throws IOException;
    }

    /* JADX INFO: renamed from: LI丨丨l丨l.l丨Li1LL$ILil */
    public static final class ILil implements IL {

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public Object f1475L11;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final String f1476ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final IL1Iii f1477;

        @Override // com.bumptech.glide.load.data.IL
        public void cancel() {
        }

        @Override // com.bumptech.glide.load.data.IL
        public DataSource I1I() {
            return DataSource.LOCAL;
        }

        @Override // com.bumptech.glide.load.data.IL
        public Class IL1Iii() {
            return this.f1477.IL1Iii();
        }

        @Override // com.bumptech.glide.load.data.IL
        public void ILil() {
            try {
                this.f1477.ILil(this.f1475L11);
            } catch (IOException unused) {
            }
        }

        @Override // com.bumptech.glide.load.data.IL
        /* JADX INFO: renamed from: I丨L */
        public void mo2083IL(Priority priority, IL.IL1Iii iL1Iii) {
            try {
                Object objI1I = this.f1477.I1I(this.f1476ill);
                this.f1475L11 = objI1I;
                iL1Iii.Ilil(objI1I);
            } catch (IllegalArgumentException e) {
                iL1Iii.mo2105lLi1LL(e);
            }
        }

        public ILil(String str, IL1Iii iL1Iii) {
            this.f1476ill = str;
            this.f1477 = iL1Iii;
        }
    }

    @Override // p049LIll.Lil
    public Lil.IL1Iii IL1Iii(Object obj, int i, int i2, p266.lLi1LL lli1ll) {
        return new Lil.IL1Iii(new p121ili11.IL(obj), new ILil(obj.toString(), this.f22633IL1Iii));
    }

    public lLi1LL(IL1Iii iL1Iii) {
        this.f22633IL1Iii = iL1Iii;
    }

    @Override // p049LIll.Lil
    public boolean ILil(Object obj) {
        return obj.toString().startsWith("data:image");
    }
}
