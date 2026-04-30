package freemarker.core;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.exoplayer.rtsp.SessionDescription;
import com.applovin.sdk.AppLovinMediationProvider;
import com.safedk.android.analytics.brandsafety.m;
import com.smartdigimkt.q0.b;
import com.tapjoy.TJAdUnitConstants;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import freemarker.core.I11IIi;
import freemarker.core.L1li1;
import freemarker.core.ii111i;
import freemarker.template.IIi;
import freemarker.template.L111;
import freemarker.template.LIll;
import freemarker.template.TemplateModelException;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class iIi1 extends ii111i implements Cloneable {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public static final Set f14702I1L11L = new TreeSet();

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public static final Set f14703ILLIi = new TreeSet();

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public static final HashMap f14704li11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public ii111i f29568LLL;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public String f14705iI1iI;

    @Override // freemarker.core.ii111i
    public boolean ILI1Ll() {
        return false;
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: 丨iI丨丨LLl */
    public int mo9440iILLl() {
        return 2;
    }

    static {
        HashMap map = new HashMap(428, 1.0f);
        f14704li11 = map;
        m9547iLiLI("abs", new L1li1.I1I());
        m9548ili("absolute_template_name", "absoluteTemplateName", new C3240IiL());
        m9547iLiLI("ancestors", new C3309ILI());
        m9547iLiLI(m.O, new i11i());
        m9547iLiLI(TypedValues.Custom.S_BOOLEAN, new LIIIiI());
        m9547iLiLI("byte", new L1li1.IL());
        m9547iLiLI("c", new L1iI1());
        m9548ili("cap_first", "capFirst", new li1Ii1i());
        m9547iLiLI("capitalize", new lI11lLL());
        m9547iLiLI("ceiling", new L1li1.lLi1LL());
        m9547iLiLI("children", new lLIL1());
        m9548ili("chop_linebreak", "chopLinebreak", new C3284iLI());
        m9547iLiLI("contains", new LllI11());
        m9547iLiLI("date", new C3292lL(2));
        m9548ili("date_if_unknown", "dateIfUnknown", new l1IIi1(2));
        m9547iLiLI("datetime", new C3292lL(3));
        m9548ili("datetime_if_unknown", "datetimeIfUnknown", new l1IIi1(3));
        m9547iLiLI("default", new C3281ill());
        m9547iLiLI("double", new L1li1.iILLL1());
        m9548ili("drop_while", "dropWhile", new I11IIi.lLi1LL());
        m9548ili("ends_with", "endsWith", new IL1());
        m9548ili("ensure_ends_with", "ensureEndsWith", new Ll1());
        m9548ili("ensure_starts_with", "ensureStartsWith", new LIiiILi());
        m9547iLiLI("esc", new C3254Li1l());
        m9547iLiLI("eval", new l1ILIl());
        m9547iLiLI("exists", new C1028());
        m9547iLiLI(b.P0, new I11IIi.iILLL1());
        m9547iLiLI("first", new I11IIi.IiL());
        m9547iLiLI(TypedValues.Custom.S_FLOAT, new L1li1.IiL());
        m9547iLiLI("floor", new L1li1.L11I());
        m9547iLiLI("chunk", new I11IIi.IL());
        m9547iLiLI("counter", new I1L11L());
        m9548ili("item_cycle", "itemCycle", new iI());
        m9548ili("has_api", "hasApi", new l1Lll());
        m9548ili("has_content", "hasContent", new L11());
        m9548ili("has_next", "hasNext", new ILLIi());
        m9547iLiLI("html", new illl());
        m9548ili("if_exists", "ifExists", new C3256LlIl());
        m9547iLiLI(TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, new C3307li11());
        m9548ili("index_of", "indexOf", new lIlIl(false));
        m9547iLiLI(m.w, new L1li1.C3253il());
        m9547iLiLI("interpret", new C3274iiilI());
        m9548ili("is_boolean", "isBoolean", new I1IILIIL());
        m9548ili("is_collection", "isCollection", new ill1LI1l());
        m9548ili("is_collection_ex", "isCollectionEx", new lIIiIlL());
        i11LL i11ll = new i11LL();
        m9548ili("is_date", "isDate", i11ll);
        m9548ili("is_date_like", "isDateLike", i11ll);
        m9548ili("is_date_only", "isDateOnly", new iIl1il(2));
        m9548ili("is_even_item", "isEvenItem", new iIilII1());
        m9548ili("is_first", "isFirst", new i1());
        m9548ili("is_last", "isLast", new ili11());
        m9548ili("is_unknown_date_like", "isUnknownDateLike", new iIl1il(0));
        m9548ili("is_datetime", "isDatetime", new iIl1il(3));
        m9548ili("is_directive", "isDirective", new LI11());
        m9548ili("is_enumerable", "isEnumerable", new LiL1());
        m9548ili("is_hash_ex", "isHashEx", new i1I1I1l());
        m9548ili("is_hash", "isHash", new Liil1L1l());
        m9548ili("is_infinite", "isInfinite", new L1li1.ILL());
        m9548ili("is_indexable", "isIndexable", new C3267iI1LI());
        m9548ili("is_macro", "isMacro", new C1());
        m9548ili("is_markup_output", "isMarkupOutput", new iILiiLl());
        m9548ili("is_method", "isMethod", new ILI1Ll());
        m9548ili("is_nan", "isNan", new L1li1.Ll1());
        m9548ili("is_node", "isNode", new l());
        m9548ili("is_number", "isNumber", new C1iIl());
        m9548ili("is_odd_item", "isOddItem", new LIl());
        m9548ili("is_sequence", "isSequence", new LII());
        m9548ili("is_string", "isString", new LIlLi());
        m9548ili("is_time", "isTime", new iIl1il(1));
        m9548ili("is_transform", "isTransform", new lI1I1());
        m9548ili("iso_utc", "isoUtc", new iILLl(null, 6, true));
        m9548ili("iso_utc_fz", "isoUtcFZ", new iILLl(Boolean.TRUE, 6, true));
        Boolean bool = Boolean.FALSE;
        m9548ili("iso_utc_nz", "isoUtcNZ", new iILLl(bool, 6, true));
        m9548ili("iso_utc_ms", "isoUtcMs", new iILLl(null, 7, true));
        m9548ili("iso_utc_ms_nz", "isoUtcMsNZ", new iILLl(bool, 7, true));
        m9548ili("iso_utc_m", "isoUtcM", new iILLl(null, 5, true));
        m9548ili("iso_utc_m_nz", "isoUtcMNZ", new iILLl(bool, 5, true));
        m9548ili("iso_utc_h", "isoUtcH", new iILLl(null, 4, true));
        m9548ili("iso_utc_h_nz", "isoUtcHNZ", new iILLl(bool, 4, true));
        m9548ili("iso_local", "isoLocal", new iILLl(null, 6, false));
        m9548ili("iso_local_nz", "isoLocalNZ", new iILLl(bool, 6, false));
        m9548ili("iso_local_ms", "isoLocalMs", new iILLl(null, 7, false));
        m9548ili("iso_local_ms_nz", "isoLocalMsNZ", new iILLl(bool, 7, false));
        m9548ili("iso_local_m", "isoLocalM", new iILLl(null, 5, false));
        m9548ili("iso_local_m_nz", "isoLocalMNZ", new iILLl(bool, 5, false));
        m9548ili("iso_local_h", "isoLocalH", new iILLl(null, 4, false));
        m9548ili("iso_local_h_nz", "isoLocalHNZ", new iILLl(bool, 4, false));
        m9547iLiLI("iso", new L1l(null, 6));
        m9548ili("iso_nz", "isoNZ", new L1l(bool, 6));
        m9548ili("iso_ms", "isoMs", new L1l(null, 7));
        m9548ili("iso_ms_nz", "isoMsNZ", new L1l(bool, 7));
        m9548ili("iso_m", "isoM", new L1l(null, 5));
        m9548ili("iso_m_nz", "isoMNZ", new L1l(bool, 5));
        m9548ili("iso_h", "isoH", new L1l(null, 4));
        m9548ili("iso_h_nz", "isoHNZ", new L1l(bool, 4));
        m9548ili("j_string", "jString", new I1i1LL1());
        m9547iLiLI("join", new I11IIi.L11I());
        m9548ili("js_string", "jsString", new C3261iIL());
        m9548ili("json_string", "jsonString", new LI1());
        m9548ili("keep_after", "keepAfter", new iIIi1());
        m9548ili("keep_before", "keepBefore", new LLil());
        m9548ili("keep_after_last", "keepAfterLast", new C3341l1L());
        m9548ili("keep_before_last", "keepBeforeLast", new IlL1ll1());
        m9547iLiLI("keys", new IIiI());
        m9548ili("last_index_of", "lastIndexOf", new lIlIl(true));
        m9547iLiLI("last", new I11IIi.C3238il());
        m9548ili("left_pad", "leftPad", new IliLL1i(true));
        m9547iLiLI(SessionDescription.ATTR_LENGTH, new C3311IiIi());
        m9547iLiLI("long", new L1li1.lIiI());
        m9548ili("lower_abc", "lowerAbc", new L1li1.C3252ILl());
        m9548ili("lower_case", "lowerCase", new LIIlL());
        m9547iLiLI("map", new I11IIi.ILL());
        m9547iLiLI("namespace", new C3293li());
        m9547iLiLI("new", new LIIiL());
        m9548ili("markup_string", "markupString", new iiIIi11());
        m9548ili("node_name", "nodeName", new C3269iLiLI());
        m9548ili("node_namespace", "nodeNamespace", new C3325ili());
        m9548ili("node_type", "nodeType", new Li1IL1());
        m9548ili("no_esc", "noEsc", new llI11I());
        m9547iLiLI(AppLovinMediationProvider.MAX, new I11IIi.Ll1());
        m9547iLiLI("min", new I11IIi.lIiI());
        m9547iLiLI("number", new LllL());
        m9548ili("number_to_date", "numberToDate", new L1li1.Lil(2));
        m9548ili("number_to_time", "numberToTime", new L1li1.Lil(1));
        m9548ili("number_to_datetime", "numberToDatetime", new L1li1.Lil(3));
        m9547iLiLI("parent", new iliiL());
        m9548ili("previous_sibling", "previousSibling", new IIi1II());
        m9548ili("next_sibling", "nextSibling", new iI1L1Ll());
        m9548ili("item_parity", "itemParity", new LlLiLL());
        m9548ili("item_parity_cap", "itemParityCap", new I());
        m9547iLiLI("reverse", new I11IIi.C3237ILl());
        m9548ili("right_pad", "rightPad", new IliLL1i(false));
        m9547iLiLI("root", new C3321i());
        m9547iLiLI("round", new L1li1.LlLI1());
        m9548ili("remove_ending", "removeEnding", new i1lL1l());
        m9548ili("remove_beginning", "removeBeginning", new C3313L());
        m9547iLiLI("rtf", new IiILI());
        m9548ili("seq_contains", "seqContains", new I11IIi.Lil());
        m9548ili("seq_index_of", "seqIndexOf", new I11IIi.LlLI1(true));
        m9548ili("seq_last_index_of", "seqLastIndexOf", new I11IIi.LlLI1(false));
        m9547iLiLI("sequence", new I11IIi.llL1ii());
        m9547iLiLI("short", new L1li1.llL1ii());
        m9547iLiLI("size", new IillIi());
        m9548ili("sort_by", "sortBy", new I11IIi.iIi1());
        m9547iLiLI("sort", new I11IIi.lIlii());
        m9547iLiLI(TJAdUnitConstants.String.STYLE_SPLIT, new C3340Lii());
        m9547iLiLI("switch", new LLIIllII());
        m9548ili("starts_with", "startsWith", new C3288iLl());
        m9547iLiLI("string", new iil1());
        m9547iLiLI("substring", new C3276ii1());
        m9548ili("take_while", "takeWhile", new I11IIi.iIlLiL());
        m9547iLiLI("then", new LLlIiil());
        m9547iLiLI("time", new C3292lL(1));
        m9548ili("time_if_unknown", "timeIfUnknown", new l1IIi1(1));
        m9547iLiLI("trim", new C3277iiLL());
        m9547iLiLI("truncate", new iL11ll());
        m9548ili("truncate_w", "truncateW", new C3289l11());
        m9548ili("truncate_c", "truncateC", new LilI());
        m9548ili("truncate_m", "truncateM", new IliI());
        m9548ili("truncate_w_m", "truncateWM", new IlILI());
        m9548ili("truncate_c_m", "truncateCM", new iIli1());
        m9548ili("uncap_first", "uncapFirst", new i1iL1());
        m9548ili("upper_abc", "upperAbc", new L1li1.lIlii());
        m9548ili("upper_case", "upperCase", new C3241IlLLl());
        m9547iLiLI("url", new C3337IiL());
        m9548ili("url_path", "urlPath", new IlILil());
        m9547iLiLI("values", new lliiI1());
        m9548ili("web_safe", "webSafe", (iIi1) map.get("html"));
        m9548ili("word_list", "wordList", new C3290l1L());
        m9547iLiLI("xhtml", new LLii1I());
        m9547iLiLI("xml", new C3242Ili());
        m9547iLiLI("matches", new C3278il());
        m9547iLiLI("groups", new C3338I());
        m9547iLiLI("replace", new Lii1ii());
        if (285 >= map.size()) {
            return;
        }
        throw new AssertionError("Update NUMBER_OF_BIS! Should be: " + map.size());
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0080  */
    /* JADX INFO: renamed from: iI1L1丨Ll, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static freemarker.core.iIi1 m9546iI1L1Ll(int r8, freemarker.core.ii111i r9, freemarker.core.ll1111i r10, freemarker.core.C3333lL1 r11) throws freemarker.core.ParseException {
        /*
            java.lang.String r0 = r10.f14876lliiI1
            java.util.HashMap r1 = freemarker.core.iIi1.f14704li11
            java.lang.Object r2 = r1.get(r0)
            freemarker.core.iIi1 r2 = (freemarker.core.iIi1) r2
            if (r2 != 0) goto L93
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "Unknown built-in: "
            r8.<init>(r9)
            java.lang.String r9 = li1.IIi.llI(r0)
            r8.append(r9)
            java.lang.String r9 = ". "
            r8.append(r9)
            java.lang.String r9 = "Help (latest version): https://freemarker.apache.org/docs/ref_builtins.html; you're using FreeMarker "
            r8.append(r9)
            freemarker.template.Version r9 = freemarker.template.I1I.m9904il1L()
            r8.append(r9)
            java.lang.String r9 = ".\nThe alphabetical list of built-ins:"
            r8.append(r9)
            java.util.ArrayList r9 = new java.util.ArrayList
            java.util.Set r0 = r1.keySet()
            int r0 = r0.size()
            r9.<init>(r0)
            java.util.Set r0 = r1.keySet()
            r9.addAll(r0)
            java.util.Collections.sort(r9)
            int r11 = r11.f14979LIl
            r0 = 11
            r1 = 10
            if (r11 == r1) goto L50
            goto L51
        L50:
            r11 = r0
        L51:
            java.util.Iterator r9 = r9.iterator()
            r2 = 0
            r3 = 1
            r4 = r2
        L58:
            boolean r5 = r9.hasNext()
            if (r5 == 0) goto L88
            java.lang.Object r5 = r9.next()
            java.lang.String r5 = (java.lang.String) r5
            int r6 = freemarker.core.IILLi.ILil(r5)
            r7 = 12
            if (r11 != r7) goto L6f
            if (r6 == r0) goto L58
            goto L71
        L6f:
            if (r6 == r7) goto L58
        L71:
            if (r3 == 0) goto L75
            r3 = r2
            goto L7a
        L75:
            java.lang.String r6 = ", "
            r8.append(r6)
        L7a:
            char r6 = r5.charAt(r2)
            if (r6 == r4) goto L84
            r8.append(r1)
            r4 = r6
        L84:
            r8.append(r5)
            goto L58
        L88:
            freemarker.core.ParseException r9 = new freemarker.core.ParseException
            java.lang.String r8 = r8.toString()
            r11 = 0
            r9.<init>(r8, r11, r10)
            throw r9
        L93:
            boolean r10 = r2 instanceof freemarker.core.InterfaceC3273iiLl
            if (r10 == 0) goto La8
            r10 = r2
            freemarker.core.iiLl r10 = (freemarker.core.InterfaceC3273iiLl) r10
            int r11 = r10.I1I()
            if (r8 >= r11) goto La8
            java.lang.Object r10 = r10.mo9512lLi1LL()
            r2 = r10
            freemarker.core.iIi1 r2 = (freemarker.core.iIi1) r2
            goto L93
        La8:
            java.lang.Object r8 = r2.clone()     // Catch: java.lang.CloneNotSupportedException -> Lb4
            freemarker.core.iIi1 r8 = (freemarker.core.iIi1) r8     // Catch: java.lang.CloneNotSupportedException -> Lb4
            r8.f14705iI1iI = r0
            r8.mo9418Li1IL1(r9)
            return r8
        Lb4:
            java.lang.InternalError r8 = new java.lang.InternalError
            r8.<init>()
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: freemarker.core.iIi1.m9546iI1L1Ll(int, freemarker.core.丨ii丨111i, freemarker.core.ll1丨111i, freemarker.core.丨l丨L1):freemarker.core.iIi1");
    }

    /* JADX INFO: renamed from: iLiLI丨, reason: contains not printable characters */
    public static void m9547iLiLI(String str, iIi1 iii1) {
        f14704li11.put(str, iii1);
        f14703ILLIi.add(str);
        f14702I1L11L.add(str);
    }

    /* JADX INFO: renamed from: 丨ili丨, reason: contains not printable characters */
    public static void m9548ili(String str, String str2, iIi1 iii1) {
        HashMap map = f14704li11;
        map.put(str, iii1);
        map.put(str2, iii1);
        f14703ILLIi.add(str);
        f14702I1L11L.add(str2);
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: I丨Ii */
    public C3310ILlLl mo9437IIi(int i) {
        if (i == 0) {
            return C3310ILlLl.f29695I1I;
        }
        if (i == 1) {
            return C3310ILlLl.f14906IL;
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: L11丨丨丨1 */
    public String mo9438L111() {
        return this.f29568LLL.mo9438L111() + "?" + this.f14705iI1iI;
    }

    public final void LIlLi(int i, int i2) throws TemplateModelException {
        if (i == i2) {
            return;
        }
        throw AbstractC3317LI.m9824il("?" + this.f14705iI1iI, i, i2);
    }

    /* JADX INFO: renamed from: Li1丨IL1 */
    public void mo9418Li1IL1(ii111i ii111iVar) {
        this.f29568LLL = ii111iVar;
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: L丨1l */
    public String mo9439L1l() {
        return "?" + this.f14705iI1iI;
    }

    public final void lI1I1(int i, int i2, int i3) throws TemplateModelException {
        if (i < i2 || i > i3) {
            throw AbstractC3317LI.ILL("?" + this.f14705iI1iI, i, i2, i3);
        }
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: 丨丨丨丨 */
    public Object mo9441(int i) {
        if (i == 0) {
            return this.f29568LLL;
        }
        if (i == 1) {
            return this.f14705iI1iI;
        }
        throw new IndexOutOfBoundsException();
    }

    public final Number iIlL1(List list, int i) {
        if (list.size() > i) {
            return m9549iil1(list, i);
        }
        return null;
    }

    /* JADX INFO: renamed from: iil1丨, reason: contains not printable characters */
    public final Number m9549iil1(List list, int i) throws TemplateModelException {
        L111 l111 = (L111) list.get(i);
        if (l111 instanceof IIi) {
            return ililL1L1.LlLI1((IIi) l111, null);
        }
        throw AbstractC3317LI.iIlLiL("?" + this.f14705iI1iI, i, l111);
    }

    @Override // freemarker.core.ii111i
    public ii111i ill1LI1l(String str, ii111i ii111iVar, ii111i.IL1Iii iL1Iii) {
        try {
            iIi1 iii1 = (iIi1) clone();
            iii1.f29568LLL = this.f29568LLL.I1IILIIL(str, ii111iVar, iL1Iii);
            return iii1;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException("Internal error: " + e);
        }
    }

    public final String lLIL1(List list, int i) throws TemplateModelException {
        L111 l111 = (L111) list.get(i);
        if (l111 instanceof LIll) {
            return ililL1L1.m9625llL1ii((LIll) l111, null, null);
        }
        throw AbstractC3317LI.I11li1("?" + this.f14705iI1iI, i, l111);
    }

    public final void li(List list, int i) throws TemplateModelException {
        LIlLi(list.size(), i);
    }

    /* JADX INFO: renamed from: 丨ILI, reason: contains not printable characters */
    public final String m9550ILI(List list, int i) {
        if (list.size() > i) {
            return lLIL1(list, i);
        }
        return null;
    }

    /* JADX INFO: renamed from: 丨IillIi, reason: contains not printable characters */
    public final void m9551IillIi(List list, int i, int i2) throws TemplateModelException {
        lI1I1(list.size(), i, i2);
    }
}
