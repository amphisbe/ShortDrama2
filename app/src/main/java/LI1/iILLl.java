package li1;

import freemarker.template.IIi;
import freemarker.template.InterfaceC1031;
import freemarker.template.TemplateModelException;
import freemarker.template.lIlii;
import java.io.IOException;
import java.io.Writer;
import java.util.Map;

/* JADX INFO: renamed from: li1.丨iI丨丨LLl, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class iILLl implements InterfaceC1031 {

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public static final iILLl f17025 = new iILLl();

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public int f17026ill;

    /* JADX INFO: renamed from: li1.丨iI丨丨LLl$IL1Iii */
    public static class IL1Iii extends Writer implements AutoCloseable {

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public final boolean f17028L11;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final Writer f17030ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final char[] f17032;

        /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
        public int f17029LlIl = 0;

        /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
        public boolean f17027IIiI = true;

        /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
        public int f17031lliiI1 = 0;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final void m13068IL(char[] cArr, int i, int i2) {
            int i3 = i2 + i;
            while (i < i3) {
                char c = cArr[i];
                if (Character.isWhitespace(c)) {
                    this.f17027IIiI = true;
                    I1I(c);
                } else if (this.f17027IIiI) {
                    this.f17027IIiI = false;
                    Ilil();
                    char[] cArr2 = this.f17032;
                    int i4 = this.f17029LlIl;
                    this.f17029LlIl = i4 + 1;
                    cArr2[i4] = c;
                } else {
                    char[] cArr3 = this.f17032;
                    int i5 = this.f17029LlIl;
                    this.f17029LlIl = i5 + 1;
                    cArr3[i5] = c;
                }
                i++;
            }
        }

        public final void I1I(char c) {
            int i = this.f17031lliiI1;
            if (i != 2) {
                if (i != 3) {
                    return;
                }
                if (c == '\n') {
                    this.f17031lliiI1 = 5;
                    return;
                } else {
                    this.f17031lliiI1 = 4;
                    return;
                }
            }
            if (c == '\r') {
                this.f17031lliiI1 = 3;
            } else if (c == '\n') {
                this.f17031lliiI1 = 6;
            }
        }

        public final void ILil() throws IOException {
            this.f17030ill.write(this.f17032, 0, this.f17029LlIl);
            this.f17029LlIl = 0;
        }

        public final void Ilil() {
            switch (this.f17031lliiI1) {
                case 1:
                case 2:
                    char[] cArr = this.f17032;
                    int i = this.f17029LlIl;
                    this.f17029LlIl = i + 1;
                    cArr[i] = ' ';
                    break;
                case 3:
                case 4:
                    char[] cArr2 = this.f17032;
                    int i2 = this.f17029LlIl;
                    this.f17029LlIl = i2 + 1;
                    cArr2[i2] = '\r';
                    break;
                case 5:
                    char[] cArr3 = this.f17032;
                    int i3 = this.f17029LlIl;
                    this.f17029LlIl = i3 + 1;
                    cArr3[i3] = '\r';
                case 6:
                    char[] cArr4 = this.f17032;
                    int i4 = this.f17029LlIl;
                    this.f17029LlIl = i4 + 1;
                    cArr4[i4] = '\n';
                    break;
            }
            this.f17031lliiI1 = this.f17028L11 ? 1 : 2;
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i, int i2) throws IOException {
            while (true) {
                int length = (this.f17032.length - this.f17029LlIl) - 2;
                if (length >= i2) {
                    m13068IL(cArr, i, i2);
                    return;
                } else if (length <= 0) {
                    ILil();
                } else {
                    m13068IL(cArr, i, length);
                    ILil();
                    i += length;
                    i2 -= length;
                }
            }
        }

        public IL1Iii(Writer writer, int i, boolean z) {
            this.f17030ill = writer;
            this.f17028L11 = z;
            this.f17032 = new char[i];
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            ILil();
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() throws IOException {
            ILil();
            this.f17030ill.flush();
        }
    }

    public iILLl() {
        this(2048);
    }

    public iILLl(int i) {
        this.f17026ill = i;
    }

    @Override // freemarker.template.InterfaceC1031
    public Writer Lil(Writer writer, Map map) throws TemplateModelException {
        int iIntValue = this.f17026ill;
        boolean asBoolean = false;
        if (map != null) {
            try {
                IIi iIi = (IIi) map.get("buffer_size");
                if (iIi != null) {
                    iIntValue = iIi.getAsNumber().intValue();
                }
                try {
                    lIlii lilii = (lIlii) map.get("single_line");
                    if (lilii != null) {
                        asBoolean = lilii.getAsBoolean();
                    }
                } catch (ClassCastException unused) {
                    throw new TemplateModelException("Expecting boolean argument to single_line");
                }
            } catch (ClassCastException unused2) {
                throw new TemplateModelException("Expecting numerical argument to buffer_size");
            }
        }
        return new IL1Iii(writer, iIntValue, asBoolean);
    }
}
