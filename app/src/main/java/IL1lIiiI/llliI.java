package IL1lIiiI;

import IL1lIiiI.lL;
import java.util.Iterator;
import java.util.List;
import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class llliI {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final int f21324I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final String f21325IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final long f21326ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final lL.IL1Iii f234IL;

    public boolean IL1Iii(llliI lllii) {
        return lllii.f21326ILil == this.f21326ILil && lllii.f21324I1I == this.f21324I1I;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f21325IL1Iii);
        sb.append(" [address ");
        sb.append(this.f21326ILil);
        sb.append(", size ");
        sb.append(this.f21324I1I);
        sb.append("]: ");
        List listIL1Iii = this.f234IL.I1I(5).IL1Iii();
        if (listIL1Iii.isEmpty()) {
            sb.append("No modification report");
        } else {
            sb.append(IOUtils.LINE_SEPARATOR_UNIX);
            Iterator it = listIL1Iii.iterator();
            while (it.hasNext()) {
                ((lL.ILil) it.next()).I1I(sb, 1);
            }
        }
        return sb.toString();
    }

    public llliI(String str, long j, int i, lL.IL1Iii iL1Iii) {
        this.f21325IL1Iii = str;
        this.f21326ILil = j;
        this.f21324I1I = i;
        this.f234IL = iL1Iii;
    }
}
