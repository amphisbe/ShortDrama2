package iIiII;

import LIIiL.IL;
import LIIiL.lIiI;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.luck.picture.lib.entity.LocalMedia;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.thinkup.core.common.n.mo;
import java.io.File;
import java.util.ArrayList;
import p205Ii.IiL;
import p205Ii.InterfaceC3765il;
import p205Ii.lLi1LL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class IL1Iii implements p136iiIiiL.IL1Iii {

    public class I1I implements p205Ii.IL1Iii {
        public I1I() {
        }

        @Override // p205Ii.IL1Iii
        public boolean IL1Iii(String str) {
            if (p026I1L.I1I.m1090Ll1(str) && !p026I1L.I1I.m1092iILLL1(str)) {
                return true;
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: iIiII.IL1Iii$IL1Iii, reason: collision with other inner class name */
    public class C1040IL1Iii implements IiL {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ ArrayList f29989IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ LliLiLl.ILil f29990ILil;

        @Override // p205Ii.IiL
        public void ILil(int i, Throwable th) {
            if (i != -1) {
                LocalMedia localMedia = (LocalMedia) this.f29989IL1Iii.get(i);
                localMedia.m7230iILilI(false);
                localMedia.m7231iiIIi11(null);
                localMedia.li(null);
                if (i == this.f29989IL1Iii.size() - 1) {
                    this.f29990ILil.IL1Iii(this.f29989IL1Iii);
                }
            }
        }

        @Override // p205Ii.IiL
        public void onStart() {
        }

        public C1040IL1Iii(ArrayList arrayList, LliLiLl.ILil iLil) {
            this.f29989IL1Iii = arrayList;
            this.f29990ILil = iLil;
        }

        @Override // p205Ii.IiL
        public void IL1Iii(int i, File file) {
            LocalMedia localMedia = (LocalMedia) this.f29989IL1Iii.get(i);
            if (file.exists() && !TextUtils.isEmpty(file.getAbsolutePath())) {
                localMedia.m7230iILilI(true);
                localMedia.m7231iiIIi11(file.getAbsolutePath());
                localMedia.li(lIiI.m1928lLi1LL() ? localMedia.m7251il() : null);
            }
            if (i == this.f29989IL1Iii.size() - 1) {
                this.f29990ILil.IL1Iii(this.f29989IL1Iii);
            }
        }
    }

    public class ILil implements InterfaceC3765il {
        public ILil() {
        }

        @Override // p205Ii.InterfaceC3765il
        public String IL1Iii(String str) {
            int iLastIndexOf = str.lastIndexOf(mo.ono);
            return IL.I1I("CMP_") + (iLastIndexOf != -1 ? str.substring(iLastIndexOf) : BrandSafetyUtils.a);
        }
    }

    @Override // p136iiIiiL.IL1Iii
    public void IL1Iii(Context context, ArrayList arrayList, LliLiLl.ILil iLil) {
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            String strM7229iILLL1 = ((LocalMedia) arrayList.get(i)).m7229iILLL1();
            arrayList2.add((p026I1L.I1I.I1I(strM7229iILLL1) || p026I1L.I1I.m1092iILLL1(strM7229iILLL1)) ? Uri.parse(strM7229iILLL1) : Uri.fromFile(new File(strM7229iILLL1)));
        }
        if (arrayList2.size() == 0) {
            iLil.IL1Iii(arrayList);
        } else {
            lLi1LL.ILL(context).m15640lIlii(arrayList2).m15639lIiI(100).m15638Ll1(new I1I()).iIlLiL(new ILil()).iIi1(new C1040IL1Iii(arrayList, iLil)).m15637ILl();
        }
    }
}
