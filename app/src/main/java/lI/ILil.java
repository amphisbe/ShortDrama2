package LI;

import LI.IL1Iii;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.nightwhistler.htmlspanner.style.Style;
import org.htmlcleaner.lL;
import p081LllI.IL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class ILil {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public IL f22361I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public List f22362IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public List f22363ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public String f1241IL;

    public Style IL1Iii(Style style) {
        Iterator it = this.f22363ILil.iterator();
        while (it.hasNext()) {
            style = ((IL1Iii.I11L) it.next()).IL1Iii(style, this.f22361I1I);
        }
        return style;
    }

    public boolean ILil(lL lLVar) {
        Iterator it = this.f22362IL1Iii.iterator();
        while (it.hasNext()) {
            if (I1I((List) it.next(), lLVar)) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        return this.f1241IL;
    }

    public ILil(IL il2, List list, List list2, String str) {
        this.f22362IL1Iii = new ArrayList();
        new ArrayList();
        this.f22361I1I = il2;
        this.f22362IL1Iii = list;
        this.f22363ILil = list2;
        this.f1241IL = str;
    }

    public static boolean I1I(List list, lL lLVar) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (!((IL1Iii.l) it.next()).IL1Iii(lLVar)) {
                return false;
            }
            lLVar = lLVar.Lil();
        }
        return true;
    }
}
