package ILIIiI;

import android.content.Intent;
import android.os.Bundle;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: ILIIiI.L丨1丨1丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class L11I {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final List f21341IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final Map f21342ILil;

    /* JADX INFO: renamed from: ILIIiI.L丨1丨1丨I$ILil */
    public static class ILil {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public static final L11I f21343IL1Iii = new L11I();
    }

    public Object IL1Iii(Intent intent) {
        if (intent == null) {
            return null;
        }
        String stringExtra = intent.getStringExtra("leb_ipc_processor_name");
        Bundle bundleExtra = intent.getBundleExtra("leb_ipc_bundle");
        if (stringExtra != null && stringExtra.length() != 0 && bundleExtra != null) {
            if (!this.f21342ILil.containsKey(stringExtra)) {
                try {
                    this.f21342ILil.put(stringExtra, (IiL) Class.forName(stringExtra).newInstance());
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            IiL iiL = (IiL) this.f21342ILil.get(stringExtra);
            if (iiL == null) {
                return null;
            }
            try {
                return iiL.IL1Iii(bundleExtra);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return null;
    }

    public L11I() {
        LinkedList<IiL> linkedList = new LinkedList(Arrays.asList(new ILL(), new IL(), new ILIIiI.IL1Iii(), new ILIIiI.ILil(), new I1I(), new lLi1LL(), new C1165il(), new iILLL1()));
        this.f21341IL1Iii = linkedList;
        this.f21342ILil = new HashMap();
        for (IiL iiL : linkedList) {
            this.f21342ILil.put(iiL.getClass().getName(), iiL);
        }
    }

    public static L11I ILil() {
        return ILil.f21343IL1Iii;
    }
}
