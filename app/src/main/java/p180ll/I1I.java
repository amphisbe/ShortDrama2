package p180ll;

import freemarker.template.LIll;
import org.w3c.dom.CharacterData;
import org.w3c.dom.Comment;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class I1I extends ILL implements LIll {
    @Override // freemarker.template.l
    public boolean isEmpty() {
        return true;
    }

    @Override // freemarker.template.L1l
    /* JADX INFO: renamed from: I丨L */
    public String mo9938IL() {
        return this.f17742ill instanceof Comment ? "@comment" : "@text";
    }

    @Override // freemarker.template.LIll
    public String getAsString() {
        return ((CharacterData) this.f17742ill).getData();
    }

    public I1I(CharacterData characterData) {
        super(characterData);
    }
}
