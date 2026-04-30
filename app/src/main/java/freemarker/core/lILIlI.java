package freemarker.core;

import freemarker.template.InterfaceC1030;
import freemarker.template.InterfaceC3345ill;
import freemarker.template.L111;
import freemarker.template.LIll;
import freemarker.template.SimpleScalar;
import freemarker.template.SimpleSequence;
import freemarker.template.lIlii;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class lILIlI implements lIlii, freemarker.template.iIi1, InterfaceC3345ill {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public InterfaceC3345ill f14820IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public Matcher f14821L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public Boolean f14822LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final Pattern f14823ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public ArrayList f14824lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final String f14825;

    public class I1I implements InterfaceC1030 {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public int f14827ill = 0;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final /* synthetic */ ArrayList f14828;

        public I1I(ArrayList arrayList) {
            this.f14828 = arrayList;
        }

        @Override // freemarker.template.InterfaceC1030
        public boolean hasNext() {
            return this.f14827ill < this.f14828.size();
        }

        @Override // freemarker.template.InterfaceC1030
        public L111 next() throws _TemplateModelException {
            try {
                ArrayList arrayList = this.f14828;
                int i = this.f14827ill;
                this.f14827ill = i + 1;
                return (L111) arrayList.get(i);
            } catch (IndexOutOfBoundsException e) {
                throw new _TemplateModelException(e, "There were no more regular expression matches");
            }
        }
    }

    public class IL1Iii implements InterfaceC3345ill {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ Matcher f14829ill;

        public IL1Iii(Matcher matcher) {
            this.f14829ill = matcher;
        }

        @Override // freemarker.template.InterfaceC3345ill
        public L111 get(int i) throws _TemplateModelException {
            try {
                return new SimpleScalar(this.f14829ill.group(i));
            } catch (Exception e) {
                throw new _TemplateModelException(e, "Failed to read regular expression match group");
            }
        }

        @Override // freemarker.template.InterfaceC3345ill
        public int size() throws _TemplateModelException {
            try {
                return this.f14829ill.groupCount() + 1;
            } catch (Exception e) {
                throw new _TemplateModelException(e, "Failed to get regular expression match group count");
            }
        }
    }

    public class ILil implements InterfaceC1030 {

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public final /* synthetic */ Matcher f14831L11;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public int f14833ill = 0;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public boolean f14834;

        public ILil(Matcher matcher) {
            this.f14831L11 = matcher;
            this.f14834 = matcher.find();
        }

        @Override // freemarker.template.InterfaceC1030
        public boolean hasNext() {
            ArrayList arrayList = lILIlI.this.f14824lliiI1;
            return arrayList == null ? this.f14834 : this.f14833ill < arrayList.size();
        }

        @Override // freemarker.template.InterfaceC1030
        public L111 next() throws _TemplateModelException {
            ArrayList arrayList = lILIlI.this.f14824lliiI1;
            if (arrayList != null) {
                try {
                    int i = this.f14833ill;
                    this.f14833ill = i + 1;
                    return (L111) arrayList.get(i);
                } catch (IndexOutOfBoundsException e) {
                    throw new _TemplateModelException(e, "There were no more regular expression matches");
                }
            }
            if (!this.f14834) {
                throw new _TemplateModelException("There were no more regular expression matches");
            }
            IL il2 = new IL(lILIlI.this.f14825, this.f14831L11);
            this.f14833ill++;
            this.f14834 = this.f14831L11.find();
            return il2;
        }
    }

    /* JADX INFO: renamed from: freemarker.core.lILIlI$I丨L, reason: invalid class name */
    public static class IL implements LIll {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final String f14835ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final SimpleSequence f14836;

        @Override // freemarker.template.LIll
        public String getAsString() {
            return this.f14835ill;
        }

        public IL(String str, Matcher matcher) {
            this.f14835ill = str.substring(matcher.start(), matcher.end());
            int iGroupCount = matcher.groupCount() + 1;
            this.f14836 = new SimpleSequence(iGroupCount);
            for (int i = 0; i < iGroupCount; i++) {
                this.f14836.add(matcher.group(i));
            }
        }
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final boolean m9772IiL() {
        Matcher matcher = this.f14823ill.matcher(this.f14825);
        boolean zMatches = matcher.matches();
        this.f14821L11 = matcher;
        this.f14822LlIl = Boolean.valueOf(zMatches);
        return zMatches;
    }

    @Override // freemarker.template.InterfaceC3345ill
    public L111 get(int i) {
        ArrayList arrayListM9773iILLL1 = this.f14824lliiI1;
        if (arrayListM9773iILLL1 == null) {
            arrayListM9773iILLL1 = m9773iILLL1();
        }
        return (L111) arrayListM9773iILLL1.get(i);
    }

    @Override // freemarker.template.lIlii
    public boolean getAsBoolean() {
        Boolean bool = this.f14822LlIl;
        return bool != null ? bool.booleanValue() : m9772IiL();
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final ArrayList m9773iILLL1() {
        ArrayList arrayList = new ArrayList();
        Matcher matcher = this.f14823ill.matcher(this.f14825);
        while (matcher.find()) {
            arrayList.add(new IL(this.f14825, matcher));
        }
        this.f14824lliiI1 = arrayList;
        return arrayList;
    }

    @Override // freemarker.template.iIi1
    public InterfaceC1030 iterator() {
        ArrayList arrayList = this.f14824lliiI1;
        return arrayList == null ? new ILil(this.f14823ill.matcher(this.f14825)) : new I1I(arrayList);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public L111 m9774lLi1LL() {
        InterfaceC3345ill interfaceC3345ill = this.f14820IIiI;
        if (interfaceC3345ill != null) {
            return interfaceC3345ill;
        }
        Matcher matcher = this.f14821L11;
        if (matcher == null) {
            m9772IiL();
            matcher = this.f14821L11;
        }
        IL1Iii iL1Iii = new IL1Iii(matcher);
        this.f14820IIiI = iL1Iii;
        return iL1Iii;
    }

    @Override // freemarker.template.InterfaceC3345ill
    public int size() {
        ArrayList arrayListM9773iILLL1 = this.f14824lliiI1;
        if (arrayListM9773iILLL1 == null) {
            arrayListM9773iILLL1 = m9773iILLL1();
        }
        return arrayListM9773iILLL1.size();
    }

    public lILIlI(Pattern pattern, String str) {
        this.f14823ill = pattern;
        this.f14825 = str;
    }
}
