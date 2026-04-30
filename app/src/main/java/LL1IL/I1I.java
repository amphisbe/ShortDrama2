package LL1IL;

import android.view.View;
import com.bigkoo.pickerview.R$id;
import com.bigkoo.pickerview.R$string;
import com.contrarywind.view.WheelView;
import com.smartdigimkt.f3.b;
import com.smartdigimkt.n8.g;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Calendar;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class I1I {

    /* JADX INFO: renamed from: iIlLiL, reason: collision with root package name */
    public static DateFormat f22671iIlLiL = new SimpleDateFormat(g.a);

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public WheelView f22672I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public View f22673IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public WheelView f22675ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public WheelView f22676Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public WheelView f1498IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public int f1499IiL;

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public int f22678LlLI1;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public boolean[] f1501L11I;

    /* JADX INFO: renamed from: iIi1, reason: collision with root package name */
    public p080LlLLL.IL1Iii f22679iIi1;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public WheelView f1502iILLL1;

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public int f1505llL1ii;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public WheelView f1506lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public int f1507il = 1900;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public int f22674ILL = 2100;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public int f1500Ll1 = 1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public int f1503lIiI = 12;

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public int f1497ILl = 1;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public int f22677Lil = 31;

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public boolean f1504lIlii = false;

    /* JADX INFO: renamed from: LL1IL.I1I$I1I, reason: collision with other inner class name */
    public class C0052I1I implements p099iILilI.ILil {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ List f22681IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ List f22682ILil;

        public C0052I1I(List list, List list2) {
            this.f22681IL1Iii = list;
            this.f22682ILil = list2;
        }

        @Override // p099iILilI.ILil
        public void IL1Iii(int i) {
            int i2 = i + I1I.this.f1507il;
            I1I.this.f22678LlLI1 = i2;
            int currentItem = I1I.this.f22672I1I.getCurrentItem();
            if (I1I.this.f1507il == I1I.this.f22674ILL) {
                I1I.this.f22672I1I.setAdapter(new llliI.lLi1LL(I1I.this.f1500Ll1, I1I.this.f1503lIiI));
                if (currentItem > I1I.this.f22672I1I.getAdapter().IL1Iii() - 1) {
                    currentItem = I1I.this.f22672I1I.getAdapter().IL1Iii() - 1;
                    I1I.this.f22672I1I.setCurrentItem(currentItem);
                }
                int i3 = currentItem + I1I.this.f1500Ll1;
                if (I1I.this.f1500Ll1 == I1I.this.f1503lIiI) {
                    I1I i1i = I1I.this;
                    i1i.m2167LLlI1(i2, i3, i1i.f1497ILl, I1I.this.f22677Lil, this.f22681IL1Iii, this.f22682ILil);
                } else if (i3 == I1I.this.f1500Ll1) {
                    I1I i1i2 = I1I.this;
                    i1i2.m2167LLlI1(i2, i3, i1i2.f1497ILl, 31, this.f22681IL1Iii, this.f22682ILil);
                } else if (i3 == I1I.this.f1503lIiI) {
                    I1I i1i3 = I1I.this;
                    i1i3.m2167LLlI1(i2, i3, 1, i1i3.f22677Lil, this.f22681IL1Iii, this.f22682ILil);
                } else {
                    I1I.this.m2167LLlI1(i2, i3, 1, 31, this.f22681IL1Iii, this.f22682ILil);
                }
            } else if (i2 == I1I.this.f1507il) {
                I1I.this.f22672I1I.setAdapter(new llliI.lLi1LL(I1I.this.f1500Ll1, 12));
                if (currentItem > I1I.this.f22672I1I.getAdapter().IL1Iii() - 1) {
                    currentItem = I1I.this.f22672I1I.getAdapter().IL1Iii() - 1;
                    I1I.this.f22672I1I.setCurrentItem(currentItem);
                }
                int i4 = currentItem + I1I.this.f1500Ll1;
                if (i4 == I1I.this.f1500Ll1) {
                    I1I i1i4 = I1I.this;
                    i1i4.m2167LLlI1(i2, i4, i1i4.f1497ILl, 31, this.f22681IL1Iii, this.f22682ILil);
                } else {
                    I1I.this.m2167LLlI1(i2, i4, 1, 31, this.f22681IL1Iii, this.f22682ILil);
                }
            } else if (i2 == I1I.this.f22674ILL) {
                I1I.this.f22672I1I.setAdapter(new llliI.lLi1LL(1, I1I.this.f1503lIiI));
                if (currentItem > I1I.this.f22672I1I.getAdapter().IL1Iii() - 1) {
                    currentItem = I1I.this.f22672I1I.getAdapter().IL1Iii() - 1;
                    I1I.this.f22672I1I.setCurrentItem(currentItem);
                }
                int i5 = 1 + currentItem;
                if (i5 == I1I.this.f1503lIiI) {
                    I1I i1i5 = I1I.this;
                    i1i5.m2167LLlI1(i2, i5, 1, i1i5.f22677Lil, this.f22681IL1Iii, this.f22682ILil);
                } else {
                    I1I.this.m2167LLlI1(i2, i5, 1, 31, this.f22681IL1Iii, this.f22682ILil);
                }
            } else {
                I1I.this.f22672I1I.setAdapter(new llliI.lLi1LL(1, 12));
                I1I i1i6 = I1I.this;
                i1i6.m2167LLlI1(i2, 1 + i1i6.f22672I1I.getCurrentItem(), 1, 31, this.f22681IL1Iii, this.f22682ILil);
            }
            if (I1I.this.f22679iIi1 != null) {
                I1I.this.f22679iIi1.IL1Iii();
            }
        }
    }

    public class IL1Iii implements p099iILilI.ILil {
        public IL1Iii() {
        }

        @Override // p099iILilI.ILil
        public void IL1Iii(int i) {
            int iM12921IiL;
            int i2 = i + I1I.this.f1507il;
            I1I.this.f22672I1I.setAdapter(new llliI.IL(p153lIII.IL1Iii.m12920IL(i2)));
            if (p153lIII.IL1Iii.m12922iILLL1(i2) == 0 || I1I.this.f22672I1I.getCurrentItem() <= p153lIII.IL1Iii.m12922iILLL1(i2) - 1) {
                I1I.this.f22672I1I.setCurrentItem(I1I.this.f22672I1I.getCurrentItem());
            } else {
                I1I.this.f22672I1I.setCurrentItem(I1I.this.f22672I1I.getCurrentItem() + 1);
            }
            int currentItem = I1I.this.f1498IL.getCurrentItem();
            if (p153lIII.IL1Iii.m12922iILLL1(i2) == 0 || I1I.this.f22672I1I.getCurrentItem() <= p153lIII.IL1Iii.m12922iILLL1(i2) - 1) {
                I1I.this.f1498IL.setAdapter(new llliI.IL(p153lIII.IL1Iii.ILil(p153lIII.IL1Iii.m12921IiL(i2, I1I.this.f22672I1I.getCurrentItem() + 1))));
                iM12921IiL = p153lIII.IL1Iii.m12921IiL(i2, I1I.this.f22672I1I.getCurrentItem() + 1);
            } else if (I1I.this.f22672I1I.getCurrentItem() == p153lIII.IL1Iii.m12922iILLL1(i2) + 1) {
                I1I.this.f1498IL.setAdapter(new llliI.IL(p153lIII.IL1Iii.ILil(p153lIII.IL1Iii.m12923lLi1LL(i2))));
                iM12921IiL = p153lIII.IL1Iii.m12923lLi1LL(i2);
            } else {
                I1I.this.f1498IL.setAdapter(new llliI.IL(p153lIII.IL1Iii.ILil(p153lIII.IL1Iii.m12921IiL(i2, I1I.this.f22672I1I.getCurrentItem()))));
                iM12921IiL = p153lIII.IL1Iii.m12921IiL(i2, I1I.this.f22672I1I.getCurrentItem());
            }
            int i3 = iM12921IiL - 1;
            if (currentItem > i3) {
                I1I.this.f1498IL.setCurrentItem(i3);
            }
            if (I1I.this.f22679iIi1 != null) {
                I1I.this.f22679iIi1.IL1Iii();
            }
        }
    }

    public class ILil implements p099iILilI.ILil {
        public ILil() {
        }

        @Override // p099iILilI.ILil
        public void IL1Iii(int i) {
            int iM12921IiL;
            int currentItem = I1I.this.f22675ILil.getCurrentItem() + I1I.this.f1507il;
            int currentItem2 = I1I.this.f1498IL.getCurrentItem();
            if (p153lIII.IL1Iii.m12922iILLL1(currentItem) == 0 || i <= p153lIII.IL1Iii.m12922iILLL1(currentItem) - 1) {
                int i2 = i + 1;
                I1I.this.f1498IL.setAdapter(new llliI.IL(p153lIII.IL1Iii.ILil(p153lIII.IL1Iii.m12921IiL(currentItem, i2))));
                iM12921IiL = p153lIII.IL1Iii.m12921IiL(currentItem, i2);
            } else if (I1I.this.f22672I1I.getCurrentItem() == p153lIII.IL1Iii.m12922iILLL1(currentItem) + 1) {
                I1I.this.f1498IL.setAdapter(new llliI.IL(p153lIII.IL1Iii.ILil(p153lIII.IL1Iii.m12923lLi1LL(currentItem))));
                iM12921IiL = p153lIII.IL1Iii.m12923lLi1LL(currentItem);
            } else {
                I1I.this.f1498IL.setAdapter(new llliI.IL(p153lIII.IL1Iii.ILil(p153lIII.IL1Iii.m12921IiL(currentItem, i))));
                iM12921IiL = p153lIII.IL1Iii.m12921IiL(currentItem, i);
            }
            int i3 = iM12921IiL - 1;
            if (currentItem2 > i3) {
                I1I.this.f1498IL.setCurrentItem(i3);
            }
            if (I1I.this.f22679iIi1 != null) {
                I1I.this.f22679iIi1.IL1Iii();
            }
        }
    }

    /* JADX INFO: renamed from: LL1IL.I1I$I丨L, reason: invalid class name */
    public class IL implements p099iILilI.ILil {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ List f22686IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ List f22687ILil;

        public IL(List list, List list2) {
            this.f22686IL1Iii = list;
            this.f22687ILil = list2;
        }

        @Override // p099iILilI.ILil
        public void IL1Iii(int i) {
            int i2 = i + 1;
            if (I1I.this.f1507il == I1I.this.f22674ILL) {
                int i3 = (i2 + I1I.this.f1500Ll1) - 1;
                if (I1I.this.f1500Ll1 == I1I.this.f1503lIiI) {
                    I1I i1i = I1I.this;
                    i1i.m2167LLlI1(i1i.f22678LlLI1, i3, I1I.this.f1497ILl, I1I.this.f22677Lil, this.f22686IL1Iii, this.f22687ILil);
                } else if (I1I.this.f1500Ll1 == i3) {
                    I1I i1i2 = I1I.this;
                    i1i2.m2167LLlI1(i1i2.f22678LlLI1, i3, I1I.this.f1497ILl, 31, this.f22686IL1Iii, this.f22687ILil);
                } else if (I1I.this.f1503lIiI == i3) {
                    I1I i1i3 = I1I.this;
                    i1i3.m2167LLlI1(i1i3.f22678LlLI1, i3, 1, I1I.this.f22677Lil, this.f22686IL1Iii, this.f22687ILil);
                } else {
                    I1I i1i4 = I1I.this;
                    i1i4.m2167LLlI1(i1i4.f22678LlLI1, i3, 1, 31, this.f22686IL1Iii, this.f22687ILil);
                }
            } else if (I1I.this.f22678LlLI1 == I1I.this.f1507il) {
                int i4 = (i2 + I1I.this.f1500Ll1) - 1;
                if (i4 == I1I.this.f1500Ll1) {
                    I1I i1i5 = I1I.this;
                    i1i5.m2167LLlI1(i1i5.f22678LlLI1, i4, I1I.this.f1497ILl, 31, this.f22686IL1Iii, this.f22687ILil);
                } else {
                    I1I i1i6 = I1I.this;
                    i1i6.m2167LLlI1(i1i6.f22678LlLI1, i4, 1, 31, this.f22686IL1Iii, this.f22687ILil);
                }
            } else if (I1I.this.f22678LlLI1 != I1I.this.f22674ILL) {
                I1I i1i7 = I1I.this;
                i1i7.m2167LLlI1(i1i7.f22678LlLI1, i2, 1, 31, this.f22686IL1Iii, this.f22687ILil);
            } else if (i2 == I1I.this.f1503lIiI) {
                I1I i1i8 = I1I.this;
                i1i8.m2167LLlI1(i1i8.f22678LlLI1, I1I.this.f22672I1I.getCurrentItem() + 1, 1, I1I.this.f22677Lil, this.f22686IL1Iii, this.f22687ILil);
            } else {
                I1I i1i9 = I1I.this;
                i1i9.m2167LLlI1(i1i9.f22678LlLI1, I1I.this.f22672I1I.getCurrentItem() + 1, 1, 31, this.f22686IL1Iii, this.f22687ILil);
            }
            if (I1I.this.f22679iIi1 != null) {
                I1I.this.f22679iIi1.IL1Iii();
            }
        }
    }

    /* JADX INFO: renamed from: LL1IL.I1I$l丨Li1LL, reason: invalid class name */
    public class lLi1LL implements p099iILilI.ILil {
        public lLi1LL() {
        }

        @Override // p099iILilI.ILil
        public void IL1Iii(int i) {
            I1I.this.f22679iIi1.IL1Iii();
        }
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public void m2156L111(Calendar calendar, Calendar calendar2) {
        if (calendar == null && calendar2 != null) {
            int i = calendar2.get(1);
            int i2 = calendar2.get(2) + 1;
            int i3 = calendar2.get(5);
            int i4 = this.f1507il;
            if (i > i4) {
                this.f22674ILL = i;
                this.f1503lIiI = i2;
                this.f22677Lil = i3;
                return;
            } else {
                if (i == i4) {
                    int i5 = this.f1500Ll1;
                    if (i2 > i5) {
                        this.f22674ILL = i;
                        this.f1503lIiI = i2;
                        this.f22677Lil = i3;
                        return;
                    } else {
                        if (i2 != i5 || i3 <= this.f1497ILl) {
                            return;
                        }
                        this.f22674ILL = i;
                        this.f1503lIiI = i2;
                        this.f22677Lil = i3;
                        return;
                    }
                }
                return;
            }
        }
        if (calendar == null || calendar2 != null) {
            if (calendar == null || calendar2 == null) {
                return;
            }
            this.f1507il = calendar.get(1);
            this.f22674ILL = calendar2.get(1);
            this.f1500Ll1 = calendar.get(2) + 1;
            this.f1503lIiI = calendar2.get(2) + 1;
            this.f1497ILl = calendar.get(5);
            this.f22677Lil = calendar2.get(5);
            return;
        }
        int i6 = calendar.get(1);
        int i7 = calendar.get(2) + 1;
        int i8 = calendar.get(5);
        int i9 = this.f22674ILL;
        if (i6 < i9) {
            this.f1500Ll1 = i7;
            this.f1497ILl = i8;
            this.f1507il = i6;
        } else if (i6 == i9) {
            int i10 = this.f1503lIiI;
            if (i7 < i10) {
                this.f1500Ll1 = i7;
                this.f1497ILl = i8;
                this.f1507il = i6;
            } else {
                if (i7 != i10 || i8 >= this.f22677Lil) {
                    return;
                }
                this.f1500Ll1 = i7;
                this.f1497ILl = i8;
                this.f1507il = i6;
            }
        }
    }

    public void I11L(int i) {
        this.f22674ILL = i;
    }

    public void I11li1(int i) {
        this.f1498IL.setDividerColor(i);
        this.f22672I1I.setDividerColor(i);
        this.f22675ILil.setDividerColor(i);
        this.f22676Ilil.setDividerColor(i);
        this.f1506lLi1LL.setDividerColor(i);
        this.f1502iILLL1.setDividerColor(i);
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public final String m2155ILl() {
        int currentItem;
        boolean z;
        StringBuilder sb = new StringBuilder();
        int currentItem2 = this.f22675ILil.getCurrentItem() + this.f1507il;
        if (p153lIII.IL1Iii.m12922iILLL1(currentItem2) == 0 || (this.f22672I1I.getCurrentItem() + 1) - p153lIII.IL1Iii.m12922iILLL1(currentItem2) <= 0) {
            int currentItem3 = this.f22672I1I.getCurrentItem();
            currentItem = currentItem3 + 1;
            z = false;
            int[] iArrILil = p153lIII.ILil.ILil(currentItem2, currentItem, this.f1498IL.getCurrentItem() + 1, z);
            sb.append(iArrILil[0]);
            sb.append("-");
            sb.append(iArrILil[1]);
            sb.append("-");
            sb.append(iArrILil[2]);
            sb.append(" ");
            sb.append(this.f22676Ilil.getCurrentItem());
            sb.append(":");
            sb.append(this.f1506lLi1LL.getCurrentItem());
            sb.append(":");
            sb.append(this.f1502iILLL1.getCurrentItem());
            return sb.toString();
        }
        if ((this.f22672I1I.getCurrentItem() + 1) - p153lIII.IL1Iii.m12922iILLL1(currentItem2) == 1) {
            currentItem = this.f22672I1I.getCurrentItem();
            z = true;
            int[] iArrILil2 = p153lIII.ILil.ILil(currentItem2, currentItem, this.f1498IL.getCurrentItem() + 1, z);
            sb.append(iArrILil2[0]);
            sb.append("-");
            sb.append(iArrILil2[1]);
            sb.append("-");
            sb.append(iArrILil2[2]);
            sb.append(" ");
            sb.append(this.f22676Ilil.getCurrentItem());
            sb.append(":");
            sb.append(this.f1506lLi1LL.getCurrentItem());
            sb.append(":");
            sb.append(this.f1502iILLL1.getCurrentItem());
            return sb.toString();
        }
        currentItem = this.f22672I1I.getCurrentItem();
        z = false;
        int[] iArrILil22 = p153lIII.ILil.ILil(currentItem2, currentItem, this.f1498IL.getCurrentItem() + 1, z);
        sb.append(iArrILil22[0]);
        sb.append("-");
        sb.append(iArrILil22[1]);
        sb.append("-");
        sb.append(iArrILil22[2]);
        sb.append(" ");
        sb.append(this.f22676Ilil.getCurrentItem());
        sb.append(":");
        sb.append(this.f1506lLi1LL.getCurrentItem());
        sb.append(":");
        sb.append(this.f1502iILLL1.getCurrentItem());
        return sb.toString();
    }

    public void LL1IL(int i, int i2, int i3, int i4, int i5, int i6) {
        if (!this.f1504lIlii) {
            m2166(i, i2, i3, i4, i5, i6);
        } else {
            int[] iArrM12924IL = p153lIII.ILil.m12924IL(i, i2 + 1, i3);
            m2158LlLLL(iArrM12924IL[0], iArrM12924IL[1] - 1, iArrM12924IL[2], iArrM12924IL[3] == 1, i4, i5, i6);
        }
    }

    public String Lil() {
        if (this.f1504lIlii) {
            return m2155ILl();
        }
        StringBuilder sb = new StringBuilder();
        if (this.f22678LlLI1 == this.f1507il) {
            int currentItem = this.f22672I1I.getCurrentItem();
            int i = this.f1500Ll1;
            if (currentItem + i == i) {
                sb.append(this.f22675ILil.getCurrentItem() + this.f1507il);
                sb.append("-");
                sb.append(this.f22672I1I.getCurrentItem() + this.f1500Ll1);
                sb.append("-");
                sb.append(this.f1498IL.getCurrentItem() + this.f1497ILl);
                sb.append(" ");
                sb.append(this.f22676Ilil.getCurrentItem());
                sb.append(":");
                sb.append(this.f1506lLi1LL.getCurrentItem());
                sb.append(":");
                sb.append(this.f1502iILLL1.getCurrentItem());
            } else {
                sb.append(this.f22675ILil.getCurrentItem() + this.f1507il);
                sb.append("-");
                sb.append(this.f22672I1I.getCurrentItem() + this.f1500Ll1);
                sb.append("-");
                sb.append(this.f1498IL.getCurrentItem() + 1);
                sb.append(" ");
                sb.append(this.f22676Ilil.getCurrentItem());
                sb.append(":");
                sb.append(this.f1506lLi1LL.getCurrentItem());
                sb.append(":");
                sb.append(this.f1502iILLL1.getCurrentItem());
            }
        } else {
            sb.append(this.f22675ILil.getCurrentItem() + this.f1507il);
            sb.append("-");
            sb.append(this.f22672I1I.getCurrentItem() + 1);
            sb.append("-");
            sb.append(this.f1498IL.getCurrentItem() + 1);
            sb.append(" ");
            sb.append(this.f22676Ilil.getCurrentItem());
            sb.append(":");
            sb.append(this.f1506lLi1LL.getCurrentItem());
            sb.append(":");
            sb.append(this.f1502iILLL1.getCurrentItem());
        }
        return sb.toString();
    }

    public void LlLI1(boolean z) {
        this.f1498IL.m4325L11I(z);
        this.f22672I1I.m4325L11I(z);
        this.f22675ILil.m4325L11I(z);
        this.f22676Ilil.m4325L11I(z);
        this.f1506lLi1LL.m4325L11I(z);
        this.f1502iILLL1.m4325L11I(z);
    }

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public void m2157L1l(int i) {
        this.f1498IL.setTextColorOut(i);
        this.f22672I1I.setTextColorOut(i);
        this.f22675ILil.setTextColorOut(i);
        this.f22676Ilil.setTextColorOut(i);
        this.f1506lLi1LL.setTextColorOut(i);
        this.f1502iILLL1.setTextColorOut(i);
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public final void m2158LlLLL(int i, int i2, int i3, boolean z, int i4, int i5, int i6) {
        WheelView wheelView = (WheelView) this.f22673IL1Iii.findViewById(R$id.year);
        this.f22675ILil = wheelView;
        wheelView.setAdapter(new llliI.IL(p153lIII.IL1Iii.Ilil(this.f1507il, this.f22674ILL)));
        this.f22675ILil.setLabel("");
        this.f22675ILil.setCurrentItem(i - this.f1507il);
        this.f22675ILil.setGravity(this.f1499IiL);
        WheelView wheelView2 = (WheelView) this.f22673IL1Iii.findViewById(R$id.month);
        this.f22672I1I = wheelView2;
        wheelView2.setAdapter(new llliI.IL(p153lIII.IL1Iii.m12920IL(i)));
        this.f22672I1I.setLabel("");
        int iM12922iILLL1 = p153lIII.IL1Iii.m12922iILLL1(i);
        if (iM12922iILLL1 == 0 || (i2 <= iM12922iILLL1 - 1 && !z)) {
            this.f22672I1I.setCurrentItem(i2);
        } else {
            this.f22672I1I.setCurrentItem(i2 + 1);
        }
        this.f22672I1I.setGravity(this.f1499IiL);
        this.f1498IL = (WheelView) this.f22673IL1Iii.findViewById(R$id.day);
        if (p153lIII.IL1Iii.m12922iILLL1(i) == 0) {
            this.f1498IL.setAdapter(new llliI.IL(p153lIII.IL1Iii.ILil(p153lIII.IL1Iii.m12921IiL(i, i2))));
        } else {
            this.f1498IL.setAdapter(new llliI.IL(p153lIII.IL1Iii.ILil(p153lIII.IL1Iii.m12923lLi1LL(i))));
        }
        this.f1498IL.setLabel("");
        this.f1498IL.setCurrentItem(i3 - 1);
        this.f1498IL.setGravity(this.f1499IiL);
        WheelView wheelView3 = (WheelView) this.f22673IL1Iii.findViewById(R$id.hour);
        this.f22676Ilil = wheelView3;
        wheelView3.setAdapter(new llliI.lLi1LL(0, 23));
        this.f22676Ilil.setCurrentItem(i4);
        this.f22676Ilil.setGravity(this.f1499IiL);
        WheelView wheelView4 = (WheelView) this.f22673IL1Iii.findViewById(R$id.min);
        this.f1506lLi1LL = wheelView4;
        wheelView4.setAdapter(new llliI.lLi1LL(0, 59));
        this.f1506lLi1LL.setCurrentItem(i5);
        this.f1506lLi1LL.setGravity(this.f1499IiL);
        WheelView wheelView5 = (WheelView) this.f22673IL1Iii.findViewById(R$id.second);
        this.f1502iILLL1 = wheelView5;
        wheelView5.setAdapter(new llliI.lLi1LL(0, 59));
        this.f1502iILLL1.setCurrentItem(i5);
        this.f1502iILLL1.setGravity(this.f1499IiL);
        this.f22675ILil.setOnItemSelectedListener(new IL1Iii());
        this.f22672I1I.setOnItemSelectedListener(new ILil());
        m2161lIlii(this.f1498IL);
        m2161lIlii(this.f22676Ilil);
        m2161lIlii(this.f1506lLi1LL);
        m2161lIlii(this.f1502iILLL1);
        boolean[] zArr = this.f1501L11I;
        if (zArr.length != 6) {
            throw new RuntimeException("type[] length is not 6");
        }
        this.f22675ILil.setVisibility(zArr[0] ? 0 : 8);
        this.f22672I1I.setVisibility(this.f1501L11I[1] ? 0 : 8);
        this.f1498IL.setVisibility(this.f1501L11I[2] ? 0 : 8);
        this.f22676Ilil.setVisibility(this.f1501L11I[3] ? 0 : 8);
        this.f1506lLi1LL.setVisibility(this.f1501L11I[4] ? 0 : 8);
        this.f1502iILLL1.setVisibility(this.f1501L11I[5] ? 0 : 8);
        iIi1();
    }

    public final void iIi1() {
        this.f1498IL.setTextSize(this.f1505llL1ii);
        this.f22672I1I.setTextSize(this.f1505llL1ii);
        this.f22675ILil.setTextSize(this.f1505llL1ii);
        this.f22676Ilil.setTextSize(this.f1505llL1ii);
        this.f1506lLi1LL.setTextSize(this.f1505llL1ii);
        this.f1502iILLL1.setTextSize(this.f1505llL1ii);
    }

    public void iIlLiL(boolean z) {
        this.f22675ILil.setCyclic(z);
        this.f22672I1I.setCyclic(z);
        this.f1498IL.setCyclic(z);
        this.f22676Ilil.setCyclic(z);
        this.f1506lLi1LL.setCyclic(z);
        this.f1502iILLL1.setCyclic(z);
    }

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public void m2159l1IIi1(int i) {
        this.f1498IL.setTextColorCenter(i);
        this.f22672I1I.setTextColorCenter(i);
        this.f22675ILil.setTextColorCenter(i);
        this.f22676Ilil.setTextColorCenter(i);
        this.f1506lLi1LL.setTextColorCenter(i);
        this.f1502iILLL1.setTextColorCenter(i);
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public void m2160lIII(boolean z) {
        this.f1504lIlii = z;
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public final void m2161lIlii(WheelView wheelView) {
        if (this.f22679iIi1 != null) {
            wheelView.setOnItemSelectedListener(new lLi1LL());
        }
    }

    public void llI(int i) {
        this.f1507il = i;
    }

    public void llliI(int i) {
        this.f1498IL.setItemsVisibleCount(i);
        this.f22672I1I.setItemsVisibleCount(i);
        this.f22675ILil.setItemsVisibleCount(i);
        this.f22676Ilil.setItemsVisibleCount(i);
        this.f1506lLi1LL.setItemsVisibleCount(i);
        this.f1502iILLL1.setItemsVisibleCount(i);
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public void m2162llL1ii(boolean z) {
        this.f1498IL.setAlphaGradient(z);
        this.f22672I1I.setAlphaGradient(z);
        this.f22675ILil.setAlphaGradient(z);
        this.f22676Ilil.setAlphaGradient(z);
        this.f1506lLi1LL.setAlphaGradient(z);
        this.f1502iILLL1.setAlphaGradient(z);
    }

    /* JADX INFO: renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public void m2163iILLl(int i, int i2, int i3, int i4, int i5, int i6) {
        this.f22675ILil.setTextXOffset(i);
        this.f22672I1I.setTextXOffset(i2);
        this.f1498IL.setTextXOffset(i3);
        this.f22676Ilil.setTextXOffset(i4);
        this.f1506lLi1LL.setTextXOffset(i5);
        this.f1502iILLL1.setTextXOffset(i6);
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public void m2164lL(WheelView.DividerType dividerType) {
        this.f1498IL.setDividerType(dividerType);
        this.f22672I1I.setDividerType(dividerType);
        this.f22675ILil.setDividerType(dividerType);
        this.f22676Ilil.setDividerType(dividerType);
        this.f1506lLi1LL.setDividerType(dividerType);
        this.f1502iILLL1.setDividerType(dividerType);
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public void m2165l(String str, String str2, String str3, String str4, String str5, String str6) {
        if (this.f1504lIlii) {
            return;
        }
        if (str != null) {
            this.f22675ILil.setLabel(str);
        } else {
            this.f22675ILil.setLabel(this.f22673IL1Iii.getContext().getString(R$string.pickerview_year));
        }
        if (str2 != null) {
            this.f22672I1I.setLabel(str2);
        } else {
            this.f22672I1I.setLabel(this.f22673IL1Iii.getContext().getString(R$string.pickerview_month));
        }
        if (str3 != null) {
            this.f1498IL.setLabel(str3);
        } else {
            this.f1498IL.setLabel(this.f22673IL1Iii.getContext().getString(R$string.pickerview_day));
        }
        if (str4 != null) {
            this.f22676Ilil.setLabel(str4);
        } else {
            this.f22676Ilil.setLabel(this.f22673IL1Iii.getContext().getString(R$string.pickerview_hours));
        }
        if (str5 != null) {
            this.f1506lLi1LL.setLabel(str5);
        } else {
            this.f1506lLi1LL.setLabel(this.f22673IL1Iii.getContext().getString(R$string.pickerview_minutes));
        }
        if (str6 != null) {
            this.f1502iILLL1.setLabel(str6);
        } else {
            this.f1502iILLL1.setLabel(this.f22673IL1Iii.getContext().getString(R$string.pickerview_seconds));
        }
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public final void m2166(int i, int i2, int i3, int i4, int i5, int i6) {
        int i7;
        int i8;
        String[] strArr = {"4", "6", b.j, "11"};
        List listAsList = Arrays.asList("1", "3", "5", "7", "8", "10", "12");
        List listAsList2 = Arrays.asList(strArr);
        this.f22678LlLI1 = i;
        WheelView wheelView = (WheelView) this.f22673IL1Iii.findViewById(R$id.year);
        this.f22675ILil = wheelView;
        wheelView.setAdapter(new llliI.lLi1LL(this.f1507il, this.f22674ILL));
        this.f22675ILil.setCurrentItem(i - this.f1507il);
        this.f22675ILil.setGravity(this.f1499IiL);
        WheelView wheelView2 = (WheelView) this.f22673IL1Iii.findViewById(R$id.month);
        this.f22672I1I = wheelView2;
        int i9 = this.f1507il;
        int i10 = this.f22674ILL;
        if (i9 == i10) {
            wheelView2.setAdapter(new llliI.lLi1LL(this.f1500Ll1, this.f1503lIiI));
            this.f22672I1I.setCurrentItem((i2 + 1) - this.f1500Ll1);
        } else if (i == i9) {
            wheelView2.setAdapter(new llliI.lLi1LL(this.f1500Ll1, 12));
            this.f22672I1I.setCurrentItem((i2 + 1) - this.f1500Ll1);
        } else if (i == i10) {
            wheelView2.setAdapter(new llliI.lLi1LL(1, this.f1503lIiI));
            this.f22672I1I.setCurrentItem(i2);
        } else {
            wheelView2.setAdapter(new llliI.lLi1LL(1, 12));
            this.f22672I1I.setCurrentItem(i2);
        }
        this.f22672I1I.setGravity(this.f1499IiL);
        this.f1498IL = (WheelView) this.f22673IL1Iii.findViewById(R$id.day);
        boolean z = (i % 4 == 0 && i % 100 != 0) || i % 400 == 0;
        int i11 = this.f1507il;
        int i12 = this.f22674ILL;
        if (i11 == i12 && this.f1500Ll1 == this.f1503lIiI) {
            int i13 = i2 + 1;
            if (listAsList.contains(String.valueOf(i13))) {
                if (this.f22677Lil > 31) {
                    this.f22677Lil = 31;
                }
                this.f1498IL.setAdapter(new llliI.lLi1LL(this.f1497ILl, this.f22677Lil));
            } else if (listAsList2.contains(String.valueOf(i13))) {
                if (this.f22677Lil > 30) {
                    this.f22677Lil = 30;
                }
                this.f1498IL.setAdapter(new llliI.lLi1LL(this.f1497ILl, this.f22677Lil));
            } else if (z) {
                if (this.f22677Lil > 29) {
                    this.f22677Lil = 29;
                }
                this.f1498IL.setAdapter(new llliI.lLi1LL(this.f1497ILl, this.f22677Lil));
            } else {
                if (this.f22677Lil > 28) {
                    this.f22677Lil = 28;
                }
                this.f1498IL.setAdapter(new llliI.lLi1LL(this.f1497ILl, this.f22677Lil));
            }
            this.f1498IL.setCurrentItem(i3 - this.f1497ILl);
        } else if (i == i11 && (i8 = i2 + 1) == this.f1500Ll1) {
            if (listAsList.contains(String.valueOf(i8))) {
                this.f1498IL.setAdapter(new llliI.lLi1LL(this.f1497ILl, 31));
            } else if (listAsList2.contains(String.valueOf(i8))) {
                this.f1498IL.setAdapter(new llliI.lLi1LL(this.f1497ILl, 30));
            } else {
                this.f1498IL.setAdapter(new llliI.lLi1LL(this.f1497ILl, z ? 29 : 28));
            }
            this.f1498IL.setCurrentItem(i3 - this.f1497ILl);
        } else if (i == i12 && (i7 = i2 + 1) == this.f1503lIiI) {
            if (listAsList.contains(String.valueOf(i7))) {
                if (this.f22677Lil > 31) {
                    this.f22677Lil = 31;
                }
                this.f1498IL.setAdapter(new llliI.lLi1LL(1, this.f22677Lil));
            } else if (listAsList2.contains(String.valueOf(i7))) {
                if (this.f22677Lil > 30) {
                    this.f22677Lil = 30;
                }
                this.f1498IL.setAdapter(new llliI.lLi1LL(1, this.f22677Lil));
            } else if (z) {
                if (this.f22677Lil > 29) {
                    this.f22677Lil = 29;
                }
                this.f1498IL.setAdapter(new llliI.lLi1LL(1, this.f22677Lil));
            } else {
                if (this.f22677Lil > 28) {
                    this.f22677Lil = 28;
                }
                this.f1498IL.setAdapter(new llliI.lLi1LL(1, this.f22677Lil));
            }
            this.f1498IL.setCurrentItem(i3 - 1);
        } else {
            int i14 = i2 + 1;
            if (listAsList.contains(String.valueOf(i14))) {
                this.f1498IL.setAdapter(new llliI.lLi1LL(1, 31));
            } else if (listAsList2.contains(String.valueOf(i14))) {
                this.f1498IL.setAdapter(new llliI.lLi1LL(1, 30));
            } else {
                this.f1498IL.setAdapter(new llliI.lLi1LL(this.f1497ILl, z ? 29 : 28));
            }
            this.f1498IL.setCurrentItem(i3 - 1);
        }
        this.f1498IL.setGravity(this.f1499IiL);
        WheelView wheelView3 = (WheelView) this.f22673IL1Iii.findViewById(R$id.hour);
        this.f22676Ilil = wheelView3;
        wheelView3.setAdapter(new llliI.lLi1LL(0, 23));
        this.f22676Ilil.setCurrentItem(i4);
        this.f22676Ilil.setGravity(this.f1499IiL);
        WheelView wheelView4 = (WheelView) this.f22673IL1Iii.findViewById(R$id.min);
        this.f1506lLi1LL = wheelView4;
        wheelView4.setAdapter(new llliI.lLi1LL(0, 59));
        this.f1506lLi1LL.setCurrentItem(i5);
        this.f1506lLi1LL.setGravity(this.f1499IiL);
        WheelView wheelView5 = (WheelView) this.f22673IL1Iii.findViewById(R$id.second);
        this.f1502iILLL1 = wheelView5;
        wheelView5.setAdapter(new llliI.lLi1LL(0, 59));
        this.f1502iILLL1.setCurrentItem(i6);
        this.f1502iILLL1.setGravity(this.f1499IiL);
        this.f22675ILil.setOnItemSelectedListener(new C0052I1I(listAsList, listAsList2));
        this.f22672I1I.setOnItemSelectedListener(new IL(listAsList, listAsList2));
        m2161lIlii(this.f1498IL);
        m2161lIlii(this.f22676Ilil);
        m2161lIlii(this.f1506lLi1LL);
        m2161lIlii(this.f1502iILLL1);
        boolean[] zArr = this.f1501L11I;
        if (zArr.length != 6) {
            throw new IllegalArgumentException("type[] length is not 6");
        }
        this.f22675ILil.setVisibility(zArr[0] ? 0 : 8);
        this.f22672I1I.setVisibility(this.f1501L11I[1] ? 0 : 8);
        this.f1498IL.setVisibility(this.f1501L11I[2] ? 0 : 8);
        this.f22676Ilil.setVisibility(this.f1501L11I[3] ? 0 : 8);
        this.f1506lLi1LL.setVisibility(this.f1501L11I[4] ? 0 : 8);
        this.f1502iILLL1.setVisibility(this.f1501L11I[5] ? 0 : 8);
        iIi1();
    }

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public final void m2167LLlI1(int i, int i2, int i3, int i4, List list, List list2) {
        int currentItem = this.f1498IL.getCurrentItem();
        if (list.contains(String.valueOf(i2))) {
            if (i4 > 31) {
                i4 = 31;
            }
            this.f1498IL.setAdapter(new llliI.lLi1LL(i3, i4));
        } else if (list2.contains(String.valueOf(i2))) {
            if (i4 > 30) {
                i4 = 30;
            }
            this.f1498IL.setAdapter(new llliI.lLi1LL(i3, i4));
        } else if ((i % 4 != 0 || i % 100 == 0) && i % 400 != 0) {
            if (i4 > 28) {
                i4 = 28;
            }
            this.f1498IL.setAdapter(new llliI.lLi1LL(i3, i4));
        } else {
            if (i4 > 29) {
                i4 = 29;
            }
            this.f1498IL.setAdapter(new llliI.lLi1LL(i3, i4));
        }
        if (currentItem > this.f1498IL.getAdapter().IL1Iii() - 1) {
            this.f1498IL.setCurrentItem(this.f1498IL.getAdapter().IL1Iii() - 1);
        }
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public void m21681(float f) {
        this.f1498IL.setLineSpacingMultiplier(f);
        this.f22672I1I.setLineSpacingMultiplier(f);
        this.f22675ILil.setLineSpacingMultiplier(f);
        this.f22676Ilil.setLineSpacingMultiplier(f);
        this.f1506lLi1LL.setLineSpacingMultiplier(f);
        this.f1502iILLL1.setLineSpacingMultiplier(f);
    }

    public I1I(View view, boolean[] zArr, int i, int i2) {
        this.f22673IL1Iii = view;
        this.f1501L11I = zArr;
        this.f1499IiL = i;
        this.f1505llL1ii = i2;
    }
}
