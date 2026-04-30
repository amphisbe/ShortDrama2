package lLLL1;

import java.io.IOException;
import java.io.Writer;
import org.jdom2.Comment;
import org.jdom2.DocType;
import org.jdom2.ProcessingInstruction;
import org.jdom2.output.Format;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class ILil extends IL1Iii implements IL {
    @Override // lLLL1.IL
    public void I1I(Writer writer, Format format, ProcessingInstruction processingInstruction) throws IOException {
        I1I i1i = new I1I(format);
        i1i.m13016IL(true);
        m13019lLi1LL(writer, i1i, processingInstruction);
        writer.flush();
    }

    @Override // lLLL1.IL
    public void IL1Iii(Writer writer, Format format, DocType docType) throws IOException {
        Ilil(writer, new I1I(format), docType);
        writer.flush();
    }

    @Override // lLLL1.IL
    public void ILil(Writer writer, Format format, Comment comment) throws IOException {
        m13017IL(writer, new I1I(format), comment);
        writer.flush();
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public void m13017IL(Writer writer, I1I i1i, Comment comment) throws IOException {
        m13018iILLL1(writer, "<!--");
        m13018iILLL1(writer, comment.getText());
        m13018iILLL1(writer, "-->");
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m13018iILLL1(Writer writer, String str) throws IOException {
        if (str == null) {
            return;
        }
        writer.write(str);
    }

    public void Ilil(Writer writer, I1I i1i, DocType docType) throws IOException {
        boolean z;
        String publicID = docType.getPublicID();
        String systemID = docType.getSystemID();
        String internalSubset = docType.getInternalSubset();
        m13018iILLL1(writer, "<!DOCTYPE ");
        m13018iILLL1(writer, docType.getElementName());
        if (publicID != null) {
            m13018iILLL1(writer, " PUBLIC \"");
            m13018iILLL1(writer, publicID);
            m13018iILLL1(writer, "\"");
            z = true;
        } else {
            z = false;
        }
        if (systemID != null) {
            if (!z) {
                m13018iILLL1(writer, " SYSTEM");
            }
            m13018iILLL1(writer, " \"");
            m13018iILLL1(writer, systemID);
            m13018iILLL1(writer, "\"");
        }
        if (internalSubset != null && !internalSubset.equals("")) {
            m13018iILLL1(writer, " [");
            m13018iILLL1(writer, i1i.IL1Iii());
            m13018iILLL1(writer, docType.getInternalSubset());
            m13018iILLL1(writer, "]");
        }
        m13018iILLL1(writer, ">");
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m13019lLi1LL(Writer writer, I1I i1i, ProcessingInstruction processingInstruction) throws IOException {
        String target = processingInstruction.getTarget();
        if (!i1i.ILil()) {
            if (target.equals("javax.xml.transform.disable-output-escaping")) {
                i1i.I1I(false);
                return;
            } else if (target.equals("javax.xml.transform.enable-output-escaping")) {
                i1i.I1I(true);
                return;
            }
        }
        String data = processingInstruction.getData();
        if (!"".equals(data)) {
            m13018iILLL1(writer, "<?");
            m13018iILLL1(writer, target);
            m13018iILLL1(writer, " ");
            m13018iILLL1(writer, data);
            m13018iILLL1(writer, "?>");
            return;
        }
        m13018iILLL1(writer, "<?");
        m13018iILLL1(writer, target);
        m13018iILLL1(writer, "?>");
    }
}
