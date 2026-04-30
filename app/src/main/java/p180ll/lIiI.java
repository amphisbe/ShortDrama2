package p180ll;

import freemarker.template.LIll;
import org.w3c.dom.ProcessingInstruction;

/* JADX INFO: renamed from: l丨l.lIi丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class lIiI extends ILL implements LIll {
    @Override // freemarker.template.l
    public boolean isEmpty() {
        return true;
    }

    @Override // freemarker.template.L1l
    /* JADX INFO: renamed from: I丨L */
    public String mo9938IL() {
        return "@pi$" + ((ProcessingInstruction) this.f17742ill).getTarget();
    }

    @Override // freemarker.template.LIll
    public String getAsString() {
        return ((ProcessingInstruction) this.f17742ill).getData();
    }

    public lIiI(ProcessingInstruction processingInstruction) {
        super(processingInstruction);
    }
}
