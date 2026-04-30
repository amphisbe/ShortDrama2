package p205Ii;

import java.io.InputStream;
import p079LilIi.ILil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class I1I implements IL {
    public abstract InputStream IL1Iii();

    @Override // p205Ii.IL
    public void close() {
        ILil.m2829IL().IL1Iii();
    }

    @Override // p205Ii.IL
    public InputStream open() {
        return IL1Iii();
    }
}
