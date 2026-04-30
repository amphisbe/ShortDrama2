package freemarker.core;

import freemarker.template.L111;
import java.util.Date;

/* JADX INFO: renamed from: freemarker.core.L丨1l, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class L1l extends AbstractC3301llI {

    /* JADX INFO: renamed from: freemarker.core.L丨1l$IL1Iii */
    public class IL1Iii implements freemarker.template.LL1IL {

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public final Environment f14691L11;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final Date f14693ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final int f14694;

        /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
        @Override // freemarker.template.LL1IL, freemarker.template.InterfaceC3346lIII
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.Object IL1Iii(java.util.List r12) throws freemarker.template.TemplateModelException {
            /*
                r11 = this;
                r0 = 2
                freemarker.core.L丨1l r1 = freemarker.core.L1l.this
                r2 = 1
                r1.li(r12, r2)
                r1 = 0
                java.lang.Object r12 = r12.get(r1)
                freemarker.template.L11丨丨丨1 r12 = (freemarker.template.L111) r12
                boolean r3 = r12 instanceof freemarker.template.IL1Iii
                if (r3 == 0) goto L23
                r3 = r12
                freemarker.template.IL1Iii r3 = (freemarker.template.IL1Iii) r3
                java.lang.Class<java.util.TimeZone> r4 = java.util.TimeZone.class
                java.lang.Object r3 = r3.getAdaptedObject(r4)
                boolean r4 = r3 instanceof java.util.TimeZone
                if (r4 == 0) goto L23
                java.util.TimeZone r3 = (java.util.TimeZone) r3
            L21:
                r9 = r3
                goto L33
            L23:
                boolean r3 = r12 instanceof freemarker.template.LIll
                if (r3 == 0) goto L7c
                freemarker.template.LI丨丨l丨l r12 = (freemarker.template.LIll) r12
                r3 = 0
                java.lang.String r12 = freemarker.core.ililL1L1.m9625llL1ii(r12, r3, r3)
                java.util.TimeZone r3 = freemarker.template.utility.DateUtil.Ilil(r12)     // Catch: freemarker.template.utility.UnrecognizedTimeZoneException -> L5d
                goto L21
            L33:
                freemarker.template.SimpleScalar r12 = new freemarker.template.SimpleScalar
                java.util.Date r4 = r11.f14693ill
                int r3 = r11.f14694
                if (r3 == r2) goto L3d
                r5 = r2
                goto L3e
            L3d:
                r5 = r1
            L3e:
                if (r3 == r0) goto L42
                r6 = r2
                goto L43
            L42:
                r6 = r1
            L43:
                freemarker.core.L丨1l r0 = freemarker.core.L1l.this
                freemarker.core.Environment r1 = r11.f14691L11
                boolean r7 = r0.L1li1(r4, r3, r1)
                freemarker.core.L丨1l r0 = freemarker.core.L1l.this
                int r8 = r0.f29675i1
                freemarker.core.Environment r0 = r11.f14691L11
                freemarker.template.utility.DateUtil$ILil r10 = r0.Li1iLi()
                java.lang.String r0 = freemarker.template.utility.DateUtil.ILil(r4, r5, r6, r7, r8, r9, r10)
                r12.<init>(r0)
                return r12
            L5d:
                freemarker.core._TemplateModelException r3 = new freemarker.core._TemplateModelException
                freemarker.core.L丨1l r4 = freemarker.core.L1l.this
                java.lang.String r4 = r4.f14705iI1iI
                freemarker.core.IllIli1 r5 = new freemarker.core.IllIli1
                r5.<init>(r12)
                r12 = 4
                java.lang.Object[] r12 = new java.lang.Object[r12]
                java.lang.String r6 = "The time zone string specified for ?"
                r12[r1] = r6
                r12[r2] = r4
                java.lang.String r1 = "(...) is not recognized as a valid time zone name: "
                r12[r0] = r1
                r0 = 3
                r12[r0] = r5
                r3.<init>(r12)
                throw r3
            L7c:
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.String r2 = "?"
                r0.append(r2)
                freemarker.core.L丨1l r2 = freemarker.core.L1l.this
                java.lang.String r2 = r2.f14705iI1iI
                r0.append(r2)
                java.lang.String r0 = r0.toString()
                java.lang.String r2 = "string or java.util.TimeZone"
                freemarker.template.TemplateModelException r12 = freemarker.core.AbstractC3317LI.I11L(r0, r1, r2, r12)
                throw r12
            */
            throw new UnsupportedOperationException("Method not decompiled: freemarker.core.L1l.IL1Iii.IL1Iii(java.util.List):java.lang.Object");
        }

        public IL1Iii(Date date, int i, Environment environment) {
            this.f14693ill = date;
            this.f14694 = i;
            this.f14691L11 = environment;
        }
    }

    public L1l(Boolean bool, int i) {
        super(bool, i);
    }

    @Override // freemarker.core.I11li1
    /* JADX INFO: renamed from: il丨iiL丨 */
    public L111 mo9436iliiL(Date date, int i, Environment environment) throws _MiscTemplateException {
        m9786i(i);
        return new IL1Iii(date, i, environment);
    }
}
