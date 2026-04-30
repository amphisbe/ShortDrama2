package p042L1ll;

import freemarker.core.IllIli1;
import freemarker.core._TemplateModelException;
import freemarker.template.InterfaceC3344ILl;
import freemarker.template.L111;
import freemarker.template.LL1IL;
import freemarker.template.TemplateModelException;
import java.text.MessageFormat;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.MissingResourceException;
import java.util.ResourceBundle;
import java.util.Set;
import p082LlllL.ILil;

/* JADX INFO: renamed from: L1丨ll.IIi丨丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class IIiI extends IL implements LL1IL {

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public static final ILil f1132iI1iI = new IL1Iii();

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public Hashtable f22254LLL;

    /* JADX INFO: renamed from: L1丨ll.IIi丨丨I$IL1Iii */
    public static class IL1Iii implements ILil {
        @Override // p082LlllL.ILil
        public L111 IL1Iii(Object obj, InterfaceC3344ILl interfaceC3344ILl) {
            return new IIiI((ResourceBundle) obj, (iILLL1) interfaceC3344ILl);
        }
    }

    public String LlLI1(String str, Object[] objArr) {
        String str2;
        if (this.f22254LLL == null) {
            this.f22254LLL = new Hashtable();
        }
        MessageFormat messageFormat = (MessageFormat) this.f22254LLL.get(str);
        if (messageFormat == null) {
            messageFormat = new MessageFormat(((ResourceBundle) this.f1142ill).getString(str));
            messageFormat.setLocale(m1693lIlii().getLocale());
            this.f22254LLL.put(str, messageFormat);
        }
        synchronized (messageFormat) {
            str2 = messageFormat.format(objArr);
        }
        return str2;
    }

    @Override // p042L1ll.IL, freemarker.template.l
    public boolean isEmpty() {
        return !((ResourceBundle) this.f1142ill).getKeys().hasMoreElements() && super.isEmpty();
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public ResourceBundle m1693lIlii() {
        return (ResourceBundle) this.f1142ill;
    }

    @Override // p042L1ll.IL
    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public L111 mo1694lLi1LL(Map map, Class cls, String str) throws _TemplateModelException {
        try {
            return m1712ILl(((ResourceBundle) this.f1142ill).getObject(str));
        } catch (MissingResourceException e) {
            throw new _TemplateModelException(e, "No ", new IllIli1(str), " key in the ResourceBundle. Note that conforming to the ResourceBundle Java API, this is an error and not just a missing sub-variable (a null).");
        }
    }

    public IIiI(ResourceBundle resourceBundle, iILLL1 iilll1) {
        super(resourceBundle, iilll1);
        this.f22254LLL = null;
    }

    @Override // freemarker.template.LL1IL, freemarker.template.InterfaceC3346lIII
    public Object IL1Iii(List list) throws TemplateModelException {
        if (list.size() >= 1) {
            Iterator it = list.iterator();
            String string = m1713Ll1((L111) it.next()).toString();
            try {
                if (!it.hasNext()) {
                    return m1712ILl(((ResourceBundle) this.f1142ill).getObject(string));
                }
                int size = list.size() - 1;
                Object[] objArr = new Object[size];
                for (int i = 0; i < size; i++) {
                    objArr[i] = m1713Ll1((L111) it.next());
                }
                return new i1(LlLI1(string, objArr), this.f1143);
            } catch (MissingResourceException unused) {
                throw new TemplateModelException("No such key: " + string);
            } catch (Exception e) {
                throw new TemplateModelException(e.getMessage());
            }
        }
        throw new TemplateModelException("No message key was specified");
    }

    @Override // p042L1ll.IL
    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public Set mo1692IiL() {
        Set setMo1692IiL = super.mo1692IiL();
        Enumeration<String> keys = ((ResourceBundle) this.f1142ill).getKeys();
        while (keys.hasMoreElements()) {
            setMo1692IiL.add(keys.nextElement());
        }
        return setMo1692IiL;
    }

    @Override // p042L1ll.IL, freemarker.template.LlLLL, freemarker.template.InterfaceC3345ill
    public int size() {
        return mo1692IiL().size();
    }
}
