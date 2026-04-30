package freemarker.core;

import freemarker.template.L111;
import freemarker.template.SimpleSequence;
import java.util.StringTokenizer;

/* JADX INFO: renamed from: freemarker.core.l1L, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class C3290l1L extends L111 {
    @Override // freemarker.core.L111
    /* JADX INFO: renamed from: il丨iiL丨 */
    public L111 mo9458iliiL(String str, Environment environment) {
        SimpleSequence simpleSequence = new SimpleSequence();
        StringTokenizer stringTokenizer = new StringTokenizer(str);
        while (stringTokenizer.hasMoreTokens()) {
            simpleSequence.add(stringTokenizer.nextToken());
        }
        return simpleSequence;
    }
}
