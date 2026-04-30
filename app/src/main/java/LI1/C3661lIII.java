package li1;

import freemarker.template.InterfaceC1031;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.Reader;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.Writer;
import java.util.Map;

/* JADX INFO: renamed from: li1.lI丨II, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class C3661lIII implements InterfaceC1031 {

    /* JADX INFO: renamed from: li1.lI丨II$IL1Iii */
    public class IL1Iii extends Writer implements AutoCloseable {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ StringBuilder f17016ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final /* synthetic */ Writer f17017;

        public IL1Iii(StringBuilder sb, Writer writer) {
            this.f17016ill = sb;
            this.f17017 = writer;
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            StringReader stringReader = new StringReader(this.f17016ill.toString());
            StringWriter stringWriter = new StringWriter();
            C3661lIII.this.I1I(stringReader, stringWriter);
            this.f17017.write(stringWriter.toString());
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() throws IOException {
            this.f17017.flush();
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i, int i2) {
            this.f17016ill.append(cArr, i, i2);
        }
    }

    public void I1I(Reader reader, Writer writer) throws IOException {
        BufferedReader bufferedReader = reader instanceof BufferedReader ? (BufferedReader) reader : new BufferedReader(reader);
        PrintWriter printWriter = writer instanceof PrintWriter ? (PrintWriter) writer : new PrintWriter(writer);
        String line = bufferedReader.readLine();
        if (line != null && line.length() > 0) {
            printWriter.println(line);
        }
        while (true) {
            String line2 = bufferedReader.readLine();
            if (line2 == null) {
                return;
            } else {
                printWriter.println(line2);
            }
        }
    }

    @Override // freemarker.template.InterfaceC1031
    public Writer Lil(Writer writer, Map map) {
        return new IL1Iii(new StringBuilder(), writer);
    }
}
