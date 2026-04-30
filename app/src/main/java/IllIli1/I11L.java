package IllIli1;

import freemarker.template.utility.NullArgumentException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public abstract class I11L {

    public static final class I1I extends I11L {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final String f21798IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final Object f21799ILil;

        @Override // IllIli1.I11L
        public boolean Ilil() {
            return true;
        }

        public I1I(String str, Object obj) {
            super();
            NullArgumentException.check("templateName", str);
            NullArgumentException.check("templateSource", obj);
            if (obj instanceof I11L) {
                throw new IllegalArgumentException();
            }
            this.f21798IL1Iii = str;
            this.f21799ILil = obj;
        }

        @Override // IllIli1.I11L
        public Object I1I() {
            return this.f21799ILil;
        }

        @Override // IllIli1.I11L
        /* JADX INFO: renamed from: I丨L */
        public String mo1049IL() {
            return this.f21798IL1Iii;
        }
    }

    public static final class ILil extends I11L {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public static final ILil f21800IL1Iii = new ILil();

        public ILil() {
            super();
        }

        @Override // IllIli1.I11L
        public Object I1I() {
            return null;
        }

        @Override // IllIli1.I11L
        public boolean Ilil() {
            return false;
        }

        @Override // IllIli1.I11L
        /* JADX INFO: renamed from: I丨L */
        public String mo1049IL() {
            return null;
        }
    }

    public abstract Object I1I();

    public abstract boolean Ilil();

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public abstract String mo1049IL();

    public I11L() {
    }

    public static I11L ILil(String str, Object obj) {
        return obj != null ? new I1I(str, obj) : IL1Iii();
    }

    public static I11L IL1Iii() {
        return ILil.f21800IL1Iii;
    }
}
