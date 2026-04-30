package lLLL1;

import java.io.IOException;
import java.io.Writer;
import org.jdom2.Comment;
import org.jdom2.DocType;
import org.jdom2.ProcessingInstruction;
import org.jdom2.output.Format;

/* JADX INFO: renamed from: lLLL1.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public interface IL {
    void I1I(Writer writer, Format format, ProcessingInstruction processingInstruction) throws IOException;

    void IL1Iii(Writer writer, Format format, DocType docType) throws IOException;

    void ILil(Writer writer, Format format, Comment comment) throws IOException;
}
