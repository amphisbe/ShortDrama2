package li1;

import freemarker.template.InterfaceC1031;
import java.io.IOException;
import java.io.Writer;
import java.util.Map;

/* JADX INFO: renamed from: li1.L丨lLLL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class LlLLL implements InterfaceC1031 {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public static final char[] f17011ill = "&lt;".toCharArray();

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public static final char[] f17012 = "&gt;".toCharArray();

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public static final char[] f17009L11 = "&amp;".toCharArray();

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public static final char[] f17010LlIl = "&quot;".toCharArray();

    /* JADX INFO: renamed from: li1.L丨lLLL$IL1Iii */
    public class IL1Iii extends Writer implements AutoCloseable {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ Writer f17013ill;

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.Writer
        public void write(int i) throws IOException {
            if (i == 34) {
                this.f17013ill.write(LlLLL.f17010LlIl, 0, 6);
                return;
            }
            if (i == 38) {
                this.f17013ill.write(LlLLL.f17009L11, 0, 5);
                return;
            }
            if (i == 60) {
                this.f17013ill.write(LlLLL.f17011ill, 0, 4);
            } else if (i != 62) {
                this.f17013ill.write(i);
            } else {
                this.f17013ill.write(LlLLL.f17012, 0, 4);
            }
        }

        public IL1Iii(Writer writer) {
            this.f17013ill = writer;
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() throws IOException {
            this.f17013ill.flush();
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i, int i2) throws IOException {
            int i3 = i2 + i;
            int i4 = i;
            while (i < i3) {
                char c = cArr[i];
                if (c == '\"') {
                    this.f17013ill.write(cArr, i4, i - i4);
                    this.f17013ill.write(LlLLL.f17010LlIl, 0, 6);
                } else if (c == '&') {
                    this.f17013ill.write(cArr, i4, i - i4);
                    this.f17013ill.write(LlLLL.f17009L11, 0, 5);
                } else if (c == '<') {
                    this.f17013ill.write(cArr, i4, i - i4);
                    this.f17013ill.write(LlLLL.f17011ill, 0, 4);
                } else if (c != '>') {
                    i++;
                } else {
                    this.f17013ill.write(cArr, i4, i - i4);
                    this.f17013ill.write(LlLLL.f17012, 0, 4);
                }
                i4 = i + 1;
                i++;
            }
            int i5 = i3 - i4;
            if (i5 > 0) {
                this.f17013ill.write(cArr, i4, i5);
            }
        }
    }

    @Override // freemarker.template.InterfaceC1031
    public Writer Lil(Writer writer, Map map) {
        return new IL1Iii(writer);
    }
}
