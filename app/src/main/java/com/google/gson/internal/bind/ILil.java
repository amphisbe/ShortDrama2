package com.google.gson.internal.bind;

import com.google.gson.C2080il;
import com.google.gson.IiL;
import com.google.gson.L11I;
import com.google.gson.Ll1;
import com.google.gson.lLi1LL;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.MalformedJsonException;
import java.io.Reader;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import kotlin.text.Typography;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.io.FilenameUtils;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class ILil extends p028IILLI.IL1Iii {

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public String[] f7674I;

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public int f7675LlLiLL;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public Object[] f27388iI;

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public int[] f7676iiIIi11;

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public static final Reader f7673iILilI = new IL1Iii();

    /* JADX INFO: renamed from: I1, reason: collision with root package name */
    public static final Object f27387I1 = new Object();

    public class IL1Iii extends Reader implements AutoCloseable {
        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            throw new AssertionError();
        }

        @Override // java.io.Reader
        public int read(char[] cArr, int i, int i2) {
            throw new AssertionError();
        }
    }

    @Override // p028IILLI.IL1Iii
    /* JADX INFO: renamed from: IL丨丨l */
    public String mo1112ILl() {
        return m6915Ll1(true);
    }

    @Override // p028IILLI.IL1Iii
    /* JADX INFO: renamed from: L丨lLLL */
    public String mo1121LlLLL() {
        return iIilII1(false);
    }

    @Override // p028IILLI.IL1Iii, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f27388iI = new Object[]{f27387I1};
        this.f7675LlLiLL = 1;
    }

    @Override // p028IILLI.IL1Iii
    public String getPath() {
        return m6915Ll1(false);
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.ILil$ILil, reason: collision with other inner class name */
    public static /* synthetic */ class C0473ILil {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public static final /* synthetic */ int[] f27389IL1Iii;

        static {
            int[] iArr = new int[JsonToken.values().length];
            f27389IL1Iii = iArr;
            try {
                iArr[JsonToken.NAME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f27389IL1Iii[JsonToken.END_ARRAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f27389IL1Iii[JsonToken.END_OBJECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f27389IL1Iii[JsonToken.END_DOCUMENT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public ILil(IiL iiL) {
        super(f7673iILilI);
        this.f27388iI = new Object[32];
        this.f7675LlLiLL = 0;
        this.f7674I = new String[32];
        this.f7676iiIIi11 = new int[32];
        iI(iiL);
    }

    private String iIi1() {
        return " at path " + getPath();
    }

    @Override // p028IILLI.IL1Iii
    public void I1I() {
        m6913ILLIi(JsonToken.BEGIN_OBJECT);
        iI(((C2080il) i1()).entrySet().iterator());
    }

    @Override // p028IILLI.IL1Iii
    public void ILil() {
        m6913ILLIi(JsonToken.BEGIN_ARRAY);
        iI(((lLi1LL) i1()).iterator());
        this.f7676iiIIi11[this.f7675LlLiLL - 1] = 0;
    }

    @Override // p028IILLI.IL1Iii
    /* JADX INFO: renamed from: I丨iL */
    public void mo1115IiL() {
        m6913ILLIi(JsonToken.END_OBJECT);
        this.f7674I[this.f7675LlLiLL - 1] = null;
        m6916ili11();
        m6916ili11();
        int i = this.f7675LlLiLL;
        if (i > 0) {
            int[] iArr = this.f7676iiIIi11;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
    }

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public void m6914LIl() {
        m6913ILLIi(JsonToken.NAME);
        Map.Entry entry = (Map.Entry) ((Iterator) i1()).next();
        iI(entry.getValue());
        iI(new Ll1((String) entry.getKey()));
    }

    @Override // p028IILLI.IL1Iii
    public void LL1IL() {
        m6913ILLIi(JsonToken.NULL);
        m6916ili11();
        int i = this.f7675LlLiLL;
        if (i > 0) {
            int[] iArr = this.f7676iiIIi11;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final String m6915Ll1(boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append(Typography.dollar);
        int i = 0;
        while (true) {
            int i2 = this.f7675LlLiLL;
            if (i >= i2) {
                return sb.toString();
            }
            Object[] objArr = this.f27388iI;
            Object obj = objArr[i];
            if (obj instanceof lLi1LL) {
                i++;
                if (i < i2 && (objArr[i] instanceof Iterator)) {
                    int i3 = this.f7676iiIIi11[i];
                    if (z && i3 > 0 && (i == i2 - 1 || i == i2 - 2)) {
                        i3--;
                    }
                    sb.append(AbstractJsonLexerKt.BEGIN_LIST);
                    sb.append(i3);
                    sb.append(AbstractJsonLexerKt.END_LIST);
                }
            } else if ((obj instanceof C2080il) && (i = i + 1) < i2 && (objArr[i] instanceof Iterator)) {
                sb.append(FilenameUtils.EXTENSION_SEPARATOR);
                String str = this.f7674I[i];
                if (str != null) {
                    sb.append(str);
                }
            }
            i++;
        }
    }

    public final Object i1() {
        return this.f27388iI[this.f7675LlLiLL - 1];
    }

    public final void iI(Object obj) {
        int i = this.f7675LlLiLL;
        Object[] objArr = this.f27388iI;
        if (i == objArr.length) {
            int i2 = i * 2;
            this.f27388iI = Arrays.copyOf(objArr, i2);
            this.f7676iiIIi11 = Arrays.copyOf(this.f7676iiIIi11, i2);
            this.f7674I = (String[]) Arrays.copyOf(this.f7674I, i2);
        }
        Object[] objArr2 = this.f27388iI;
        int i3 = this.f7675LlLiLL;
        this.f7675LlLiLL = i3 + 1;
        objArr2[i3] = obj;
    }

    public final String iIilII1(boolean z) {
        m6913ILLIi(JsonToken.NAME);
        Map.Entry entry = (Map.Entry) ((Iterator) i1()).next();
        String str = (String) entry.getKey();
        this.f7674I[this.f7675LlLiLL - 1] = z ? "<skipped>" : str;
        iI(entry.getValue());
        return str;
    }

    @Override // p028IILLI.IL1Iii
    public boolean iIlLiL() {
        m6913ILLIi(JsonToken.BOOLEAN);
        boolean zM6877IiL = ((Ll1) m6916ili11()).m6877IiL();
        int i = this.f7675LlLiLL;
        if (i > 0) {
            int[] iArr = this.f7676iiIIi11;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return zM6877IiL;
    }

    @Override // p028IILLI.IL1Iii
    /* JADX INFO: renamed from: iI丨LLL1 */
    public void mo1122iILLL1() {
        m6913ILLIi(JsonToken.END_ARRAY);
        m6916ili11();
        m6916ili11();
        int i = this.f7675LlLiLL;
        if (i > 0) {
            int[] iArr = this.f7676iiIIi11;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
    }

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public final Object m6916ili11() {
        Object[] objArr = this.f27388iI;
        int i = this.f7675LlLiLL - 1;
        this.f7675LlLiLL = i;
        Object obj = objArr[i];
        objArr[i] = null;
        return obj;
    }

    @Override // p028IILLI.IL1Iii
    public JsonToken llI() throws MalformedJsonException {
        if (this.f7675LlLiLL == 0) {
            return JsonToken.END_DOCUMENT;
        }
        Object objI1 = i1();
        if (objI1 instanceof Iterator) {
            boolean z = this.f27388iI[this.f7675LlLiLL - 2] instanceof C2080il;
            Iterator it = (Iterator) objI1;
            if (!it.hasNext()) {
                return z ? JsonToken.END_OBJECT : JsonToken.END_ARRAY;
            }
            if (z) {
                return JsonToken.NAME;
            }
            iI(it.next());
            return llI();
        }
        if (objI1 instanceof C2080il) {
            return JsonToken.BEGIN_OBJECT;
        }
        if (objI1 instanceof lLi1LL) {
            return JsonToken.BEGIN_ARRAY;
        }
        if (objI1 instanceof Ll1) {
            Ll1 ll1 = (Ll1) objI1;
            if (ll1.m6881llL1ii()) {
                return JsonToken.STRING;
            }
            if (ll1.m6876ILl()) {
                return JsonToken.BOOLEAN;
            }
            if (ll1.LlLI1()) {
                return JsonToken.NUMBER;
            }
            throw new AssertionError();
        }
        if (objI1 instanceof L11I) {
            return JsonToken.NULL;
        }
        if (objI1 == f27387I1) {
            throw new IllegalStateException("JsonReader is closed");
        }
        throw new MalformedJsonException("Custom JsonElement subclass " + objI1.getClass().getName() + " is not supported");
    }

    @Override // p028IILLI.IL1Iii
    public String toString() {
        return ILil.class.getSimpleName() + iIi1();
    }

    @Override // p028IILLI.IL1Iii
    public double I11li1() throws MalformedJsonException {
        JsonToken jsonTokenLlI = llI();
        JsonToken jsonToken = JsonToken.NUMBER;
        if (jsonTokenLlI != jsonToken && jsonTokenLlI != JsonToken.STRING) {
            throw new IllegalStateException("Expected " + jsonToken + " but was " + jsonTokenLlI + iIi1());
        }
        double dM6879L11I = ((Ll1) i1()).m6879L11I();
        if (!LlLI1() && (Double.isNaN(dM6879L11I) || Double.isInfinite(dM6879L11I))) {
            throw new MalformedJsonException("JSON forbids NaN and infinities: " + dM6879L11I);
        }
        m6916ili11();
        int i = this.f7675LlLiLL;
        if (i > 0) {
            int[] iArr = this.f7676iiIIi11;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return dM6879L11I;
    }

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final void m6913ILLIi(JsonToken jsonToken) {
        if (llI() == jsonToken) {
            return;
        }
        throw new IllegalStateException("Expected " + jsonToken + " but was " + llI() + iIi1());
    }

    @Override // p028IILLI.IL1Iii
    public void LLL() throws MalformedJsonException {
        int i = C0473ILil.f27389IL1Iii[llI().ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        m6916ili11();
                        int i2 = this.f7675LlLiLL;
                        if (i2 > 0) {
                            int[] iArr = this.f7676iiIIi11;
                            int i3 = i2 - 1;
                            iArr[i3] = iArr[i3] + 1;
                            return;
                        }
                        return;
                    }
                    return;
                }
                mo1115IiL();
                return;
            }
            mo1122iILLL1();
            return;
        }
        iIilII1(true);
    }

    @Override // p028IILLI.IL1Iii
    public boolean Lil() throws MalformedJsonException {
        JsonToken jsonTokenLlI = llI();
        if (jsonTokenLlI != JsonToken.END_OBJECT && jsonTokenLlI != JsonToken.END_ARRAY && jsonTokenLlI != JsonToken.END_DOCUMENT) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public IiL m6917li11() throws MalformedJsonException {
        JsonToken jsonTokenLlI = llI();
        if (jsonTokenLlI != JsonToken.NAME && jsonTokenLlI != JsonToken.END_ARRAY && jsonTokenLlI != JsonToken.END_OBJECT && jsonTokenLlI != JsonToken.END_DOCUMENT) {
            IiL iiL = (IiL) i1();
            LLL();
            return iiL;
        }
        throw new IllegalStateException("Unexpected " + jsonTokenLlI + " when reading a JsonElement.");
    }

    @Override // p028IILLI.IL1Iii
    /* JADX INFO: renamed from: 丨l丨 */
    public int mo1128l() throws MalformedJsonException {
        JsonToken jsonTokenLlI = llI();
        JsonToken jsonToken = JsonToken.NUMBER;
        if (jsonTokenLlI != jsonToken && jsonTokenLlI != JsonToken.STRING) {
            throw new IllegalStateException("Expected " + jsonToken + " but was " + jsonTokenLlI + iIi1());
        }
        int iM6882il = ((Ll1) i1()).m6882il();
        m6916ili11();
        int i = this.f7675LlLiLL;
        if (i > 0) {
            int[] iArr = this.f7676iiIIi11;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return iM6882il;
    }

    @Override // p028IILLI.IL1Iii
    /* JADX INFO: renamed from: 丨丨LLlI1 */
    public String mo1130LLlI1() throws MalformedJsonException {
        JsonToken jsonTokenLlI = llI();
        JsonToken jsonToken = JsonToken.STRING;
        if (jsonTokenLlI != jsonToken && jsonTokenLlI != JsonToken.NUMBER) {
            throw new IllegalStateException("Expected " + jsonToken + " but was " + jsonTokenLlI + iIi1());
        }
        String strM6880lIiI = ((Ll1) m6916ili11()).m6880lIiI();
        int i = this.f7675LlLiLL;
        if (i > 0) {
            int[] iArr = this.f7676iiIIi11;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return strM6880lIiI;
    }

    @Override // p028IILLI.IL1Iii
    /* JADX INFO: renamed from: 丨丨丨1丨 */
    public long mo11311() throws MalformedJsonException {
        JsonToken jsonTokenLlI = llI();
        JsonToken jsonToken = JsonToken.NUMBER;
        if (jsonTokenLlI != jsonToken && jsonTokenLlI != JsonToken.STRING) {
            throw new IllegalStateException("Expected " + jsonToken + " but was " + jsonTokenLlI + iIi1());
        }
        long jILL = ((Ll1) i1()).ILL();
        m6916ili11();
        int i = this.f7675LlLiLL;
        if (i > 0) {
            int[] iArr = this.f7676iiIIi11;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return jILL;
    }
}
