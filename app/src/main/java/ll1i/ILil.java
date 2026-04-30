package ll1i;

import androidx.core.view.InputDeviceCompat;
import androidx.recyclerview.widget.ItemTouchHelper;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class ILil implements IiL {
    public int ILil() {
        return 5;
    }

    public static char I1I(char c, int i) {
        int i2 = c + ((i * 149) % 255) + 1;
        return i2 <= 255 ? (char) i2 : (char) (i2 + InputDeviceCompat.SOURCE_ANY);
    }

    @Override // ll1i.IiL
    public void IL1Iii(L11I l11i) {
        StringBuilder sb = new StringBuilder();
        sb.append((char) 0);
        while (true) {
            if (!l11i.m13428L11I()) {
                break;
            }
            sb.append(l11i.I1I());
            l11i.f17326IL++;
            if (ILL.m13408ILl(l11i.m13425IL(), l11i.f17326IL, ILil()) != ILil()) {
                l11i.Lil(0);
                break;
            }
        }
        int length = sb.length() - 1;
        int iIL1Iii = l11i.IL1Iii() + length + 1;
        l11i.m13432llL1ii(iIL1Iii);
        boolean z = l11i.m13429iILLL1().IL1Iii() - iIL1Iii > 0;
        if (l11i.m13428L11I() || z) {
            if (length <= 249) {
                sb.setCharAt(0, (char) length);
            } else {
                if (length > 1555) {
                    throw new IllegalStateException("Message length not in valid ranges: ".concat(String.valueOf(length)));
                }
                sb.setCharAt(0, (char) ((length / ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION) + 249));
                sb.insert(1, (char) (length % ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION));
            }
        }
        int length2 = sb.length();
        for (int i = 0; i < length2; i++) {
            l11i.m13431lIlii(I1I(sb.charAt(i), l11i.IL1Iii() + 1));
        }
    }
}
