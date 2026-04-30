package LlLl111l;

import LiiLI.IiL;
import LiiLI.iILLL1;
import LiiLI.lLi1LL;
import com.google.firebase.encoders.EncodingException;
import ii.InterfaceC3374ILl;
import ii.lIiI;
import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;

/* JADX INFO: renamed from: LlLl111l.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class IL implements InterfaceC3374ILl {

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public static final LiiLI.IL f23232Ilil = new LiiLI.IL() { // from class: LlLl111l.IL1Iii
        @Override // LiiLI.ILil
        public final void IL1Iii(Object obj, Object obj2) {
            IL.I1I(obj, (lLi1LL) obj2);
        }
    };

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static final iILLL1 f2203lLi1LL = new iILLL1() { // from class: LlLl111l.ILil
        @Override // LiiLI.ILil
        public final void IL1Iii(Object obj, Object obj2) throws IOException {
            ((IiL) obj2).mo2356lLi1LL((String) obj);
        }
    };

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static final iILLL1 f2202iILLL1 = new iILLL1() { // from class: LlLl111l.I1I
        @Override // LiiLI.ILil
        public final void IL1Iii(Object obj, Object obj2) throws IOException {
            ((IiL) obj2).mo2355iILLL1(((Boolean) obj).booleanValue());
        }
    };

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static final ILil f2201IiL = new ILil(null);

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Map f23234IL1Iii = new HashMap();

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final Map f23235ILil = new HashMap();

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public LiiLI.IL f23233I1I = f23232Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public boolean f2204IL = false;

    /* JADX INFO: renamed from: LlLl111l.I丨L$IL1Iii */
    public class IL1Iii implements LiiLI.IL1Iii {
        public IL1Iii() {
        }

        @Override // LiiLI.IL1Iii
        public void IL1Iii(Object obj, Writer writer) {
            lLi1LL lli1ll = new lLi1LL(writer, IL.this.f23234IL1Iii, IL.this.f23235ILil, IL.this.f23233I1I, IL.this.f2204IL);
            lli1ll.ILL(obj, false);
            lli1ll.I11li1();
        }

        @Override // LiiLI.IL1Iii
        public String ILil(Object obj) {
            StringWriter stringWriter = new StringWriter();
            try {
                IL1Iii(obj, stringWriter);
            } catch (IOException unused) {
            }
            return stringWriter.toString();
        }
    }

    /* JADX INFO: renamed from: LlLl111l.I丨L$ILil */
    public static final class ILil implements iILLL1 {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public static final DateFormat f23237IL1Iii;

        public ILil() {
        }

        static {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
            f23237IL1Iii = simpleDateFormat;
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        }

        public /* synthetic */ ILil(IL1Iii iL1Iii) {
            this();
        }

        @Override // LiiLI.ILil
        /* JADX INFO: renamed from: ILil, reason: merged with bridge method [inline-methods] */
        public void IL1Iii(Date date, IiL iiL) throws IOException {
            iiL.mo2356lLi1LL(f23237IL1Iii.format(date));
        }
    }

    public static /* synthetic */ void I1I(Object obj, lLi1LL lli1ll) {
        throw new EncodingException("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
    }

    public IL ILL(boolean z) {
        this.f2204IL = z;
        return this;
    }

    @Override // ii.InterfaceC3374ILl
    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public IL IL1Iii(Class cls, LiiLI.IL il2) {
        this.f23234IL1Iii.put(cls, il2);
        this.f23235ILil.remove(cls);
        return this;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public LiiLI.IL1Iii m2651L11I() {
        return new IL1Iii();
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public IL m2652lIiI(Class cls, iILLL1 iilll1) {
        this.f23235ILil.put(cls, iilll1);
        this.f23234IL1Iii.remove(cls);
        return this;
    }

    public IL() {
        m2652lIiI(String.class, f2203lLi1LL);
        m2652lIiI(Boolean.class, f2202iILLL1);
        m2652lIiI(Date.class, f2201IiL);
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public IL m2653il(lIiI liii) {
        liii.IL1Iii(this);
        return this;
    }
}
