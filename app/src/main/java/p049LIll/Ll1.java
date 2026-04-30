package p049LIll;

import android.text.TextUtils;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: renamed from: LI丨丨l丨l.Ll丨1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class Ll1 implements InterfaceC1260il {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final Map f22596I1I;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public volatile Map f1452IL;

    /* JADX INFO: renamed from: LI丨丨l丨l.Ll丨1$IL1Iii */
    public static final class IL1Iii {

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public static final Map f22597Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public static final String f1453IL;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public boolean f22599IL1Iii = true;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public Map f22600ILil = f22597Ilil;

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public boolean f22598I1I = true;

        public Ll1 IL1Iii() {
            this.f22599IL1Iii = true;
            return new Ll1(this.f22600ILil);
        }

        public static String ILil() {
            String property = System.getProperty("http.agent");
            if (TextUtils.isEmpty(property)) {
                return property;
            }
            int length = property.length();
            StringBuilder sb = new StringBuilder(property.length());
            for (int i = 0; i < length; i++) {
                char cCharAt = property.charAt(i);
                if ((cCharAt > 31 || cCharAt == '\t') && cCharAt < 127) {
                    sb.append(cCharAt);
                } else {
                    sb.append('?');
                }
            }
            return sb.toString();
        }

        static {
            String strILil = ILil();
            f1453IL = strILil;
            HashMap map = new HashMap(2);
            if (!TextUtils.isEmpty(strILil)) {
                map.put("User-Agent", Collections.singletonList(new ILil(strILil)));
            }
            f22597Ilil = Collections.unmodifiableMap(map);
        }
    }

    /* JADX INFO: renamed from: LI丨丨l丨l.Ll丨1$ILil */
    public static final class ILil implements ILL {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final String f22601IL1Iii;

        @Override // p049LIll.ILL
        public String IL1Iii() {
            return this.f22601IL1Iii;
        }

        public boolean equals(Object obj) {
            if (obj instanceof ILil) {
                return this.f22601IL1Iii.equals(((ILil) obj).f22601IL1Iii);
            }
            return false;
        }

        public int hashCode() {
            return this.f22601IL1Iii.hashCode();
        }

        public String toString() {
            return "StringHeaderFactory{value='" + this.f22601IL1Iii + '\'' + AbstractJsonLexerKt.END_OBJ;
        }

        public ILil(String str) {
            this.f22601IL1Iii = str;
        }
    }

    public final Map I1I() {
        HashMap map = new HashMap();
        for (Map.Entry entry : this.f22596I1I.entrySet()) {
            String strILil = ILil((List) entry.getValue());
            if (!TextUtils.isEmpty(strILil)) {
                map.put(entry.getKey(), strILil);
            }
        }
        return map;
    }

    @Override // p049LIll.InterfaceC1260il
    public Map IL1Iii() {
        if (this.f1452IL == null) {
            synchronized (this) {
                try {
                    if (this.f1452IL == null) {
                        this.f1452IL = Collections.unmodifiableMap(I1I());
                    }
                } finally {
                }
            }
        }
        return this.f1452IL;
    }

    public final String ILil(List list) {
        StringBuilder sb = new StringBuilder();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            String strIL1Iii = ((ILL) list.get(i)).IL1Iii();
            if (!TextUtils.isEmpty(strIL1Iii)) {
                sb.append(strIL1Iii);
                if (i != list.size() - 1) {
                    sb.append(AbstractJsonLexerKt.COMMA);
                }
            }
        }
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj instanceof Ll1) {
            return this.f22596I1I.equals(((Ll1) obj).f22596I1I);
        }
        return false;
    }

    public int hashCode() {
        return this.f22596I1I.hashCode();
    }

    public String toString() {
        return "LazyHeaders{headers=" + this.f22596I1I + AbstractJsonLexerKt.END_OBJ;
    }

    public Ll1(Map map) {
        this.f22596I1I = Collections.unmodifiableMap(map);
    }
}
