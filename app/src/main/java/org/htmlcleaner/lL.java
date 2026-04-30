package org.htmlcleaner;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: renamed from: org.htmlcleaner.丨lL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class lL extends I11L implements IL1Iii {

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public boolean f32919ILL;

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public boolean f18989ILl;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final LinkedHashMap f32920Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public lL f18990IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public List f18991IiL;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public boolean f32921Lil;

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public final boolean f32922LlLI1;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public boolean f18992Ll1;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public Map f18993L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public C3757il f18994iILLL1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public boolean f18995lIiI;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final List f18996lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public transient boolean f18997il;

    public lL(String str) {
        this(str, false);
    }

    public final void LlLI1() {
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public boolean m15472llL1ii(String str) {
        if (str == null) {
            return false;
        }
        Iterator it = this.f32920Ilil.keySet().iterator();
        while (it.hasNext()) {
            if (((String) it.next()).equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public void m15478() {
        llI(true);
    }

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public void m15479LLlI1(boolean z) {
        this.f18995lIiI = true;
        this.f18992Ll1 = z;
        if (z) {
            return;
        }
        m15466LlLLL(m15469lIiI());
    }

    public lL(String str, boolean z) {
        super(str);
        this.f32920Ilil = new LinkedHashMap();
        this.f18996lLi1LL = new ArrayList();
        this.f18995lIiI = false;
        this.f18989ILl = true;
        this.f32922LlLI1 = z;
    }

    public lL I11L() {
        lL lLVar = new lL(this.f32847I1I, true);
        lLVar.f32920Ilil.putAll(this.f32920Ilil);
        return lLVar;
    }

    public boolean I11li1() {
        return this.f18997il;
    }

    @Override // org.htmlcleaner.I11L
    public void I1I(String str, String str2) {
        if (str != null) {
            String strTrim = str.trim();
            if (!this.f18992Ll1 && this.f18995lIiI) {
                strTrim = strTrim.toLowerCase();
            }
            if (str2 == null) {
                str2 = "";
            }
            if (this.f18989ILl) {
                str2 = str2.trim().replaceAll("\\p{Cntrl}", " ");
            }
            if (strTrim.length() == 0 || this.f32920Ilil.containsKey(strTrim)) {
                return;
            }
            this.f32920Ilil.put(strTrim, str2);
        }
    }

    public String ILL(String str) {
        if (str == null) {
            return null;
        }
        return (String) m15469lIiI().get(str.toLowerCase());
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public List m15460ILl() {
        return this.f18991IiL;
    }

    public void Ilil(Object obj) {
        if (obj == null) {
            return;
        }
        if (obj instanceof List) {
            m15473lLi1LL((List) obj);
            return;
        }
        if (obj instanceof lIlii) {
            this.f18996lLi1LL.add(((lIlii) obj).m15423IIi());
            return;
        }
        if (!(obj instanceof IL1Iii)) {
            throw new RuntimeException("Attempted to add invalid child object to TagNode; class=" + obj.getClass());
        }
        this.f18996lLi1LL.add((IL1Iii) obj);
        if (obj instanceof lL) {
            ((lL) obj).f18990IL = this;
        }
    }

    @Override // org.htmlcleaner.I11L
    /* JADX INFO: renamed from: I丨L */
    public String mo15327IL() {
        if (this.f18992Ll1) {
            return this.f32847I1I;
        }
        String str = this.f32847I1I;
        if (str == null) {
            return null;
        }
        return str.toLowerCase();
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public void m15461IiL(String str, String str2) {
        if (this.f18993L11I == null) {
            this.f18993L11I = new TreeMap();
        }
        this.f18993L11I.put(str, str2);
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public void m15462L111(C3757il c3757il) {
        this.f18994iILLL1 = c3757il;
    }

    public void LL1IL(boolean z) {
        this.f32919ILL = z;
    }

    public lL Lil() {
        return this.f18990IL;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public Map m15463Ll1() {
        return new LinkedHashMap(this.f32920Ilil);
    }

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public void m15464L1l(boolean z) {
        this.f32921Lil = z;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final Map m15465L11I() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = this.f32920Ilil.entrySet().iterator();
        while (it.hasNext()) {
            String str = (String) ((Map.Entry) it.next()).getKey();
            if (!linkedHashMap.containsKey(str.toLowerCase())) {
                linkedHashMap.put(str.toLowerCase(), this.f32920Ilil.get(str));
            }
        }
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public final void m15466LlLLL(Map map) {
        this.f32920Ilil.clear();
        this.f32920Ilil.putAll(map);
    }

    public boolean iIi1() {
        return this.f32922LlLI1;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m15467iILLL1(Object obj) {
        if (this.f18991IiL == null) {
            this.f18991IiL = new ArrayList();
        }
        if (obj instanceof IL1Iii) {
            this.f18991IiL.add((IL1Iii) obj);
            return;
        }
        throw new RuntimeException("Attempt to add invalid item for moving; class=" + obj.getClass());
    }

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public void m15468l1IIi1(List list) {
        this.f18991IiL = list;
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public void m15470lIII(Map map) {
        if (this.f18995lIiI) {
            m15466LlLLL(map);
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            String str = (String) ((Map.Entry) it.next()).getKey();
            if (Thread.currentThread().isInterrupted()) {
                LlLI1();
                return;
            }
            String str2 = (String) map.get(str);
            if (!this.f18995lIiI) {
                String str3 = str;
                for (String str4 : this.f32920Ilil.keySet()) {
                    if (str4.equalsIgnoreCase(str)) {
                        str3 = str4;
                    }
                }
                str = str3;
            }
            if (!linkedHashMap.containsKey(str)) {
                linkedHashMap.put(str, str2);
            }
        }
        m15466LlLLL(linkedHashMap);
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public boolean m15471lIlii() {
        return this.f32919ILL;
    }

    public void llI(boolean z) {
        this.f18997il = z;
    }

    public void llliI(String str) {
        if (str == null || "".equals(str.trim())) {
            return;
        }
        this.f32920Ilil.remove(str.toLowerCase());
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m15473lLi1LL(List list) {
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Ilil(it.next());
            }
        }
    }

    /* JADX INFO: renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public void m15474iILLl(boolean z) {
        this.f18989ILl = z;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public List m15475il() {
        return this.f18996lLi1LL;
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public boolean m15476lL() {
        return this.f32921Lil;
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public boolean m15477l(Object obj) {
        return this.f18996lLi1LL.remove(obj);
    }

    /* JADX INFO: renamed from: 丨丨丨1丨 */
    public boolean mo154241() {
        lL lLVar = this.f18990IL;
        if (lLVar != null) {
            return lLVar.m15477l(this);
        }
        return false;
    }

    public boolean iIlLiL() {
        if (!m15476lL()) {
            for (Object obj : this.f18996lLi1LL) {
                if (obj instanceof lL) {
                    if (!((lL) obj).m15476lL()) {
                        return false;
                    }
                } else if (obj instanceof L11I) {
                    if (!((L11I) obj).m15409IL()) {
                        return false;
                    }
                } else {
                    boolean z = obj instanceof IiL;
                    return false;
                }
            }
            return true;
        }
        return true;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public Map m15469lIiI() {
        return m15465L11I();
    }
}
