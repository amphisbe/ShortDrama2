package lli;

import androidx.privacysandbox.ads.adservices.topics.IL1Iii;
import com.thinkup.core.common.n.mo;
import freemarker.template.I1I;
import freemarker.template.Template;
import freemarker.template.TemplateNotFoundException;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.io.IOUtils;

/* JADX INFO: renamed from: lli.L丨lLLL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class LlLLL {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public Pattern f31526I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public Pattern f31527IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public Pattern f31528ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public Template f31529Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public Template f17363IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public Template f17364IiL;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public Template f17365L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public Template f17366iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public Template f17367lLi1LL;

    public final void I1I(Template template, File file, String str, String str2, llI lli2, LL1IL ll1il) throws Exception {
        m13504IL(template, file, str, str2, lli2, ll1il, null);
    }

    public final Pattern ILil(String str) {
        return Pattern.compile(".*^\\s*?//\\s*?KEEP " + str + ".*?\n(.*?)^\\s*// KEEP " + str + " END.*?\n", 40);
    }

    public void Ilil(llI lli2, String str, String str2, String str3) throws Exception {
        File file;
        long jCurrentTimeMillis = System.currentTimeMillis();
        File fileM13506iILLL1 = m13506iILLL1(str);
        File fileM13506iILLL12 = str2 != null ? m13506iILLL1(str2) : fileM13506iILLL1;
        File fileM13506iILLL13 = str3 != null ? m13506iILLL1(str3) : null;
        lli2.m13516L11I();
        lli2.m13521il();
        System.out.println("Processing schema version " + lli2.m13514IiL() + "...");
        List<LL1IL> listM13520lLi1LL = lli2.m13520lLi1LL();
        for (LL1IL ll1il : listM13520lLi1LL) {
            File file2 = fileM13506iILLL1;
            I1I(this.f17363IL, file2, ll1il.iIlLiL(), ll1il.m13471ILl(), lli2, ll1il);
            if (ll1il.m13486l1IIi1() || ll1il.m13480L1l()) {
                file = fileM13506iILLL12;
            } else {
                File file3 = fileM13506iILLL12;
                I1I(this.f17366iILLL1, file3, ll1il.iIi1(), ll1il.m13487lIiI(), lli2, ll1il);
                file = file3;
            }
            if (fileM13506iILLL13 != null && !ll1il.m13493iILLl()) {
                String strI11li1 = ll1il.I11li1();
                String strLil = ll1il.Lil();
                File fileM13505IiL = m13505IiL(fileM13506iILLL13, strI11li1, strLil);
                if (fileM13505IiL.exists()) {
                    System.out.println("Skipped " + fileM13505IiL.getCanonicalPath());
                } else {
                    I1I(this.f17364IiL, fileM13506iILLL13, strI11li1, strLil, lli2, ll1il);
                }
            }
            Iterator it = ll1il.LlLI1().iterator();
            while (it.hasNext()) {
                IL1Iii.IL1Iii(it.next());
                HashMap map = new HashMap();
                map.put("contentProvider", null);
                m13504IL(this.f17365L11I, file2, ll1il.iIi1(), ll1il.m13487lIiI() + "ContentProvider", lli2, ll1il, map);
            }
            fileM13506iILLL1 = file2;
            fileM13506iILLL12 = file;
        }
        File file4 = fileM13506iILLL1;
        I1I(this.f31529Ilil, file4, lli2.m13513IL(), lli2.m13517iILLL1() + "DaoMaster", lli2, null);
        I1I(this.f17367lLi1LL, file4, lli2.m13513IL(), lli2.m13517iILLL1() + "DaoSession", lli2, null);
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        System.out.println("Processed " + listM13520lLi1LL.size() + " entities in " + jCurrentTimeMillis2 + "ms");
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final void m13504IL(Template template, File file, String str, String str2, llI lli2, LL1IL ll1il, Map map) throws Exception {
        HashMap map2 = new HashMap();
        map2.put("schema", lli2);
        map2.put("entity", ll1il);
        if (map != null) {
            map2.putAll(map);
        }
        try {
            File fileM13505IiL = m13505IiL(file, str, str2);
            fileM13505IiL.getParentFile().mkdirs();
            if (ll1il != null && ll1il.m13489lIlii().booleanValue()) {
                IL1Iii(fileM13505IiL, map2);
            }
            FileWriter fileWriter = new FileWriter(fileM13505IiL);
            try {
                template.Ili(map2, fileWriter);
                fileWriter.flush();
                System.out.println("Written " + fileM13505IiL.getCanonicalPath());
            } finally {
                fileWriter.close();
            }
        } catch (Exception e) {
            System.err.println("Data map for template: " + map2);
            System.err.println("Error while generating " + str + mo.ono + str2 + " (" + file.getCanonicalPath() + ")");
            throw e;
        }
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public File m13505IiL(File file, String str, String str2) {
        return new File(new File(file, str.replace(FilenameUtils.EXTENSION_SEPARATOR, IOUtils.DIR_SEPARATOR_UNIX)), str2 + ".java");
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public File m13506iILLL1(String str) throws IOException {
        File file = new File(str);
        if (file.exists()) {
            return file;
        }
        throw new IOException(str + " does not exist. This check is to prevent accidental file generation into a wrong path.");
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final I1I m13507lLi1LL(String str) throws Throwable {
        I1I i1i = new I1I(I1I.f15031IliLL1i);
        i1i.m9911LII1(getClass(), "/");
        try {
            i1i.I1LilL(str);
            return i1i;
        } catch (TemplateNotFoundException e) {
            File file = new File("src/main/resources/");
            if (!file.exists()) {
                file = new File("DaoGenerator/src/main/resources/");
            }
            if (!file.exists() || !new File(file, str).exists()) {
                throw e;
            }
            i1i.I1i(file);
            i1i.I1LilL(str);
            return i1i;
        }
    }

    public LlLLL() throws Throwable {
        System.out.println("greenDAO Generator");
        System.out.println("Copyright 2011-2016 Markus Junginger, greenrobot.de. Licensed under GPL V3.");
        System.out.println("This program comes with ABSOLUTELY NO WARRANTY");
        this.f31527IL1Iii = ILil("INCLUDES");
        this.f31528ILil = ILil("FIELDS");
        this.f31526I1I = ILil("METHODS");
        I1I i1iM13507lLi1LL = m13507lLi1LL("dao.ftl");
        this.f17363IL = i1iM13507lLi1LL.I1LilL("dao.ftl");
        this.f31529Ilil = i1iM13507lLi1LL.I1LilL("dao-master.ftl");
        this.f17367lLi1LL = i1iM13507lLi1LL.I1LilL("dao-session.ftl");
        this.f17366iILLL1 = i1iM13507lLi1LL.I1LilL("entity.ftl");
        this.f17364IiL = i1iM13507lLi1LL.I1LilL("dao-unit-test.ftl");
        this.f17365L11I = i1iM13507lLi1LL.I1LilL("content-provider.ftl");
    }

    public final void IL1Iii(File file, Map map) {
        if (file.exists()) {
            try {
                String str = new String(AbstractC3677lIII.m13511lLi1LL(file));
                Matcher matcher = this.f31527IL1Iii.matcher(str);
                if (matcher.matches()) {
                    map.put("keepIncludes", matcher.group(1));
                }
                Matcher matcher2 = this.f31528ILil.matcher(str);
                if (matcher2.matches()) {
                    map.put("keepFields", matcher2.group(1));
                }
                Matcher matcher3 = this.f31526I1I.matcher(str);
                if (matcher3.matches()) {
                    map.put("keepMethods", matcher3.group(1));
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}
