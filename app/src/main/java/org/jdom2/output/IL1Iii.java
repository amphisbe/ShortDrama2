package org.jdom2.output;

import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import lLLL1.IL;
import org.jdom2.Comment;
import org.jdom2.DocType;
import org.jdom2.ProcessingInstruction;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class IL1Iii implements Cloneable {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public static final ILil f19059L11 = new ILil();

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public Format f19060ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public IL f19061;

    public static final class ILil extends lLLL1.ILil {
        public ILil() {
        }
    }

    public IL1Iii(Format format, IL il2) {
        this.f19060ill = null;
        this.f19061 = null;
        this.f19060ill = format == null ? Format.iIi1() : format.clone();
        this.f19061 = il2 == null ? f19059L11 : il2;
    }

    public final void I1I(DocType docType, Writer writer) throws IOException {
        this.f19061.IL1Iii(writer, this.f19060ill, docType);
        writer.flush();
    }

    public final void ILil(Comment comment, Writer writer) throws IOException {
        this.f19061.ILil(writer, this.f19060ill, comment);
        writer.flush();
    }

    public final String Ilil(Comment comment) {
        StringWriter stringWriter = new StringWriter();
        try {
            ILil(comment, stringWriter);
        } catch (IOException unused) {
        }
        return stringWriter.toString();
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final void m15537IL(ProcessingInstruction processingInstruction, Writer writer) throws IOException {
        this.f19061.I1I(writer, this.f19060ill, processingInstruction);
        writer.flush();
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final String m15538L11I(ProcessingInstruction processingInstruction) {
        StringWriter stringWriter = new StringWriter();
        try {
            m15537IL(processingInstruction, stringWriter);
        } catch (IOException unused) {
        }
        return stringWriter.toString();
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final String m15539lLi1LL(DocType docType) {
        StringWriter stringWriter = new StringWriter();
        try {
            I1I(docType, stringWriter);
        } catch (IOException unused) {
        }
        return stringWriter.toString();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("XMLOutputter[omitDeclaration = ");
        sb.append(this.f19060ill.f19054LlIl);
        sb.append(", ");
        sb.append("encoding = ");
        sb.append(this.f19060ill.f19053L11);
        sb.append(", ");
        sb.append("omitEncoding = ");
        sb.append(this.f19060ill.f19051IIiI);
        sb.append(", ");
        sb.append("indent = '");
        sb.append(this.f19060ill.f19056ill);
        sb.append("'");
        sb.append(", ");
        sb.append("expandEmptyElements = ");
        sb.append(this.f19060ill.f32934LLL);
        sb.append(", ");
        sb.append("lineSeparator = '");
        for (char c : this.f19060ill.f19058.toCharArray()) {
            if (c == '\t') {
                sb.append("\\t");
            } else if (c == '\n') {
                sb.append("\\n");
            } else if (c != '\r') {
                sb.append("[" + ((int) c) + "]");
            } else {
                sb.append("\\r");
            }
        }
        sb.append("', ");
        sb.append("textMode = ");
        sb.append(this.f19060ill.f19050I1L11L + "]");
        return sb.toString();
    }

    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public IL1Iii clone() {
        try {
            return (IL1Iii) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e.toString());
        }
    }

    public IL1Iii() {
        this(null, null);
    }
}
