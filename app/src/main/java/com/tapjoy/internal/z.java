package com.tapjoy.internal;

import com.tapjoy.TJAdUnitConstants;
import java.io.Closeable;
import java.io.IOException;
import java.io.StringWriter;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class z implements Closeable, AutoCloseable {
    public final StringWriter a;
    public final ArrayList b;
    public final String c;

    public final void a(boolean z) throws IOException {
        ArrayList arrayList = this.b;
        int iOrdinal = ((w) arrayList.get(arrayList.size() - 1)).ordinal();
        if (iOrdinal == 0) {
            w wVar = w.b;
            ArrayList arrayList2 = this.b;
            arrayList2.set(arrayList2.size() - 1, wVar);
            return;
        }
        if (iOrdinal == 1) {
            this.a.append(AbstractJsonLexerKt.COMMA);
            return;
        }
        if (iOrdinal == 3) {
            this.a.append((CharSequence) this.c);
            w wVar2 = w.e;
            ArrayList arrayList3 = this.b;
            arrayList3.set(arrayList3.size() - 1, wVar2);
            return;
        }
        if (iOrdinal != 5) {
            if (iOrdinal == 6) {
                throw new IllegalStateException("JSON must have only one top-level value.");
            }
            throw new IllegalStateException("Nesting problem: " + this.b);
        }
        if (!z) {
            throw new IllegalStateException("JSON must start with an array or an object.");
        }
        w wVar3 = w.g;
        ArrayList arrayList4 = this.b;
        arrayList4.set(arrayList4.size() - 1, wVar3);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.a.close();
        if (((w) this.b.get(r0.size() - 1)) != w.g) {
            throw new IOException("Incomplete document");
        }
    }

    public z(StringWriter stringWriter) {
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        arrayList.add(w.f);
        this.c = ":";
        this.a = stringWriter;
    }

    public final z a(w wVar, w wVar2, String str) throws IOException {
        w wVar3 = (w) this.b.get(r0.size() - 1);
        if (wVar3 != wVar2 && wVar3 != wVar) {
            throw new IllegalStateException("Nesting problem: " + this.b);
        }
        this.b.remove(r3.size() - 1);
        this.a.write(str);
        return this;
    }

    public final void a(Object obj) throws IOException {
        if (obj == null) {
            a(false);
            this.a.write(AbstractJsonLexerKt.NULL);
            return;
        }
        if (obj instanceof Boolean) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            a(false);
            this.a.write(zBooleanValue ? "true" : TJAdUnitConstants.String.FALSE);
            return;
        }
        if (obj instanceof Number) {
            if (obj instanceof Long) {
                long jLongValue = ((Number) obj).longValue();
                a(false);
                this.a.write(Long.toString(jLongValue));
                return;
            }
            if (obj instanceof Double) {
                double dDoubleValue = ((Number) obj).doubleValue();
                if (!Double.isNaN(dDoubleValue) && !Double.isInfinite(dDoubleValue)) {
                    a(false);
                    this.a.append((CharSequence) Double.toString(dDoubleValue));
                    return;
                }
                throw new IllegalArgumentException("Numeric values must be finite, but was " + dDoubleValue);
            }
            Number number = (Number) obj;
            String string = number.toString();
            if (!string.equals("-Infinity") && !string.equals("Infinity") && !string.equals("NaN")) {
                a(false);
                this.a.append((CharSequence) string);
                return;
            }
            throw new IllegalArgumentException("Numeric values must be finite, but was " + number);
        }
        if (obj instanceof String) {
            a(false);
            a((String) obj);
            return;
        }
        if (!(obj instanceof r)) {
            if (obj instanceof Collection) {
                w wVar = w.a;
                a(true);
                this.b.add(wVar);
                this.a.write("[");
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    a(it.next());
                }
                a(w.a, w.b, "]");
                return;
            }
            if (obj instanceof Map) {
                w wVar2 = w.c;
                a(true);
                this.b.add(wVar2);
                this.a.write("{");
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    String strValueOf = String.valueOf(entry.getKey());
                    ArrayList arrayList = this.b;
                    w wVar3 = (w) arrayList.get(arrayList.size() - 1);
                    if (wVar3 == w.e) {
                        this.a.write(44);
                    } else if (wVar3 != w.c) {
                        throw new IllegalStateException("Nesting problem: " + this.b);
                    }
                    w wVar4 = w.d;
                    ArrayList arrayList2 = this.b;
                    arrayList2.set(arrayList2.size() - 1, wVar4);
                    a(strValueOf);
                    a(entry.getValue());
                }
                a(w.c, w.e, "}");
                return;
            }
            if (obj instanceof Date) {
                String str = ((DateFormat) l.a.get()).format((Date) obj);
                if (str == null) {
                    a(false);
                    this.a.write(AbstractJsonLexerKt.NULL);
                    return;
                } else {
                    a(false);
                    a(str);
                    return;
                }
            }
            if (obj instanceof Object[]) {
                w wVar5 = w.a;
                a(true);
                this.b.add(wVar5);
                this.a.write("[");
                for (Object obj2 : (Object[]) obj) {
                    a(obj2);
                }
                a(w.a, w.b, "]");
                return;
            }
            throw new IllegalArgumentException("Unknown type: ".concat(obj.getClass().getName()));
        }
        a(false);
        throw null;
    }

    public final void a(String str) throws IOException {
        this.a.write("\"");
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt == '\f') {
                this.a.write("\\f");
            } else if (cCharAt == '\r') {
                this.a.write("\\r");
            } else if (cCharAt == '\"' || cCharAt == '\\') {
                this.a.write(92);
                this.a.write(cCharAt);
            } else if (cCharAt != 8232 && cCharAt != 8233) {
                switch (cCharAt) {
                    case '\b':
                        this.a.write("\\b");
                        break;
                    case '\t':
                        this.a.write("\\t");
                        break;
                    case '\n':
                        this.a.write("\\n");
                        break;
                    default:
                        if (cCharAt <= 31) {
                            this.a.write(String.format("\\u%04x", Integer.valueOf(cCharAt)));
                        } else {
                            this.a.write(cCharAt);
                        }
                        break;
                }
            } else {
                this.a.write(String.format("\\u%04x", Integer.valueOf(cCharAt)));
            }
        }
        this.a.write("\"");
    }
}
