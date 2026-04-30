package Li1l;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class I1I {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static final I1I f22884I1I = new IL1Iii().IL1Iii();

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final String f22885IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final List f22886ILil;

    public static final class IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public String f22887IL1Iii = "";

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public List f22888ILil = new ArrayList();

        public IL1Iii I1I(String str) {
            this.f22887IL1Iii = str;
            return this;
        }

        public I1I IL1Iii() {
            return new I1I(this.f22887IL1Iii, Collections.unmodifiableList(this.f22888ILil));
        }

        public IL1Iii ILil(List list) {
            this.f22888ILil = list;
            return this;
        }
    }

    public static IL1Iii I1I() {
        return new IL1Iii();
    }

    public List IL1Iii() {
        return this.f22886ILil;
    }

    public String ILil() {
        return this.f22885IL1Iii;
    }

    public I1I(String str, List list) {
        this.f22885IL1Iii = str;
        this.f22886ILil = list;
    }
}
