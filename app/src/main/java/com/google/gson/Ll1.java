package com.google.gson;

import com.google.gson.internal.LazilyParsedNumber;
import java.math.BigInteger;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.gson.Ll丨1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class Ll1 extends IiL {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final Object f7633ill;

    public Ll1(Boolean bool) {
        Objects.requireNonNull(bool);
        this.f7633ill = bool;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Ll1.class != obj.getClass()) {
            return false;
        }
        Ll1 ll1 = (Ll1) obj;
        if (this.f7633ill == null) {
            return ll1.f7633ill == null;
        }
        if (Lil(this) && Lil(ll1)) {
            return m6878Ll1().longValue() == ll1.m6878Ll1().longValue();
        }
        Object obj2 = this.f7633ill;
        if (!(obj2 instanceof Number) || !(ll1.f7633ill instanceof Number)) {
            return obj2.equals(ll1.f7633ill);
        }
        double dDoubleValue = m6878Ll1().doubleValue();
        double dDoubleValue2 = ll1.m6878Ll1().doubleValue();
        return dDoubleValue == dDoubleValue2 || (Double.isNaN(dDoubleValue) && Double.isNaN(dDoubleValue2));
    }

    public static boolean Lil(Ll1 ll1) {
        Object obj = ll1.f7633ill;
        if (!(obj instanceof Number)) {
            return false;
        }
        Number number = (Number) obj;
        return (number instanceof BigInteger) || (number instanceof Long) || (number instanceof Integer) || (number instanceof Short) || (number instanceof Byte);
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public boolean m6876ILl() {
        return this.f7633ill instanceof Boolean;
    }

    public boolean LlLI1() {
        return this.f7633ill instanceof Number;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public Number m6878Ll1() {
        Object obj = this.f7633ill;
        if (obj instanceof Number) {
            return (Number) obj;
        }
        if (obj instanceof String) {
            return new LazilyParsedNumber((String) obj);
        }
        throw new UnsupportedOperationException("Primitive is neither a number nor a string");
    }

    public int hashCode() {
        long jDoubleToLongBits;
        if (this.f7633ill == null) {
            return 31;
        }
        if (Lil(this)) {
            jDoubleToLongBits = m6878Ll1().longValue();
        } else {
            Object obj = this.f7633ill;
            if (!(obj instanceof Number)) {
                return obj.hashCode();
            }
            jDoubleToLongBits = Double.doubleToLongBits(m6878Ll1().doubleValue());
        }
        return (int) ((jDoubleToLongBits >>> 32) ^ jDoubleToLongBits);
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public String m6880lIiI() {
        Object obj = this.f7633ill;
        if (obj instanceof String) {
            return (String) obj;
        }
        if (LlLI1()) {
            return m6878Ll1().toString();
        }
        if (m6876ILl()) {
            return ((Boolean) this.f7633ill).toString();
        }
        throw new AssertionError("Unexpected value type: " + this.f7633ill.getClass());
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public boolean m6881llL1ii() {
        return this.f7633ill instanceof String;
    }

    public Ll1(Number number) {
        Objects.requireNonNull(number);
        this.f7633ill = number;
    }

    public long ILL() {
        if (LlLI1()) {
            return m6878Ll1().longValue();
        }
        return Long.parseLong(m6880lIiI());
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public boolean m6877IiL() {
        if (m6876ILl()) {
            return ((Boolean) this.f7633ill).booleanValue();
        }
        return Boolean.parseBoolean(m6880lIiI());
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public double m6879L11I() {
        if (LlLI1()) {
            return m6878Ll1().doubleValue();
        }
        return Double.parseDouble(m6880lIiI());
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public int m6882il() {
        if (LlLI1()) {
            return m6878Ll1().intValue();
        }
        return Integer.parseInt(m6880lIiI());
    }

    public Ll1(String str) {
        Objects.requireNonNull(str);
        this.f7633ill = str;
    }
}
