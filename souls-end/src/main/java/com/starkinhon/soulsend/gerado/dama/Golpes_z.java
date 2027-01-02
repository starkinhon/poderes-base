// Gerado por ferramentas/tradutor a partir da prévia aprovada. Não editar à mão: mudar a prévia e traduzir de novo.
package com.starkinhon.soulsend.gerado.dama;

import com.starkinhon.poderes.teatro.*;

@SuppressWarnings({"unused", "RedundantCast", "unchecked"})
public final class Golpes_z {
    Palco m_palco;
    Golpes_pecas m_golpes_pecas;
    Golpes_vidro m_golpes_vidro;
    Golpes_dama m_golpes_dama;
    Mundo m_mundo;
    Poses m_poses;
    Comum m_comum;
    private static final Ps p1 = new Ps("su");
    private static final Ps p2 = new Ps("cl");
    private static final Ps p3 = new Ps("mx");
    private static final Ps p4 = new Ps("eo");
    private static final Ps p5 = new Ps("lento");
    private static final Ps p6 = new Ps("v");
    private static final Ps p7 = new Ps("TAU");
    private static final Ps p8 = new Ps("push");
    private static final Ps p9 = new Ps("comum");
    private static final Ps p10 = new Ps("U");
    private static final Ps p11 = new Ps("M");
    private static final Ps p12 = new Ps("z");
    private static final Ps p13 = new Ps("gy");
    private static final Ps p14 = new Ps("yaw");
    private static final Ps p15 = new Ps("fase");
    private static final Ps p16 = new Ps("frente");
    private static final Ps p17 = new Ps("p");
    private static final Ps p18 = new Ps("U");
    private static final Ps p19 = new Ps("ver");
    private static final Ps p20 = new Ps("velha");
    private static final Ps p21 = new Ps("th");
    private static final Ps p22 = new Ps("em");
    private static final Ps p23 = new Ps("limpo");
    private static final Ps p24 = new Ps("limpo");
    private static final Ps p25 = new Ps("corpo");
    private static final Ps p26 = new Ps("q");
    private static final Ps p27 = new Ps("uLarg");
    private static final Ps p28 = new Ps("value");
    private static final Ps p29 = new Ps("em");
    private static final Ps p30 = new Ps("em");
    private static final Ps p31 = new Ps("em");
    private static final Ps p32 = new Ps("em");
    private static final Ps p33 = new Ps("em");
    private static final Ps p34 = new Ps("em");
    private static final Ps p35 = new Ps("uDark");
    private static final Ps p36 = new Ps("value");
    private static final Ps p37 = new Ps("uBola");
    private static final Ps p38 = new Ps("value");
    private static final Ps p39 = new Ps("uBr");
    private static final Ps p40 = new Ps("value");
    private static final Ps p41 = new Ps("uAlc");
    private static final Ps p42 = new Ps("value");
    private static final Ps p43 = new Ps("uLuz");
    private static final Ps p44 = new Ps("value");
    private static final Forma F0 = Forma.de("t", "hip", "fr", "fl", "lean", "ra", "la", "re", "le", "hp", "ease");
    private static final Forma F1 = Forma.de("t", "hip", "fr", "fl", "lean", "ra", "la", "hp", "ease");
    private static final Forma F2 = Forma.de("t", "hip", "fr", "fl", "lean", "cy", "ra", "la", "re", "hp", "ease");
    private static final Forma F3 = Forma.de("t", "hip", "fr", "fl", "lean", "cy", "ra", "la", "re", "xr", "hp", "ease");
    private static final Forma F4 = Forma.de("skin", "path");
    private static final Forma F5 = Forma.de("novo");
    private static final Forma F6 = Forma.de("length");
    private static final Forma F7 = Forma.de("p", "v", "g", "t", "dura", "cai", "estica", "cor");
    private static final Forma F8 = Forma.de("p", "v", "g", "t", "dura", "s");
    private static final Forma F9 = Forma.de("p", "r", "t", "dura", "f");
    private static final Forma F10 = Forma.de("freq", "sem", "caco", "uVe", "uRaio", "uAbre", "uVida", "uLanca", "uGrav", "uFreio", "uQuente", "p");
    private static final Forma F11 = Forma.de("freq", "sem", "caco", "uVe", "parte", "uRaio", "uAbre", "uVida", "uLanca", "uGrav", "uFreio", "uQuente", "p");
    private static final Forma F12 = Forma.de("c", "n", "r", "t", "dura", "f");
    private static final Forma F13 = Forma.de("olho", "alvo", "D", "lado", "alto", "solto", "fov");
    private static final Forma F14 = Forma.de("alvo");
    private static final Forma F15 = Forma.de("olha", "D", "lado", "alto", "bate", "solto", "fov");
    private static final Forma F16 = Forma.de("s", "x", "z", "yaw", "vento", "sum", "res", "abre", "sobe");
    Jo C_1849;
    Jo V_1850;
    Jo D_1851;
    double TAU_1853 = Double.NaN;
    double INI_1854 = Double.NaN;
    double SUM_1855 = Double.NaN;
    double VEL_1856 = Double.NaN;
    V3 EN_1857;
    double FIM_1858 = Double.NaN;
    Arr PT_1859;
    Curva cur_1861;
    double LEN_1862 = Double.NaN;
    double DUR_1863 = Double.NaN;
    double PARA_1864 = Double.NaN;
    double BATE_1865 = Double.NaN;
    Jo P0_1878;
    Fn PO_1879;
    double B_1880 = Double.NaN;
    Fn PB_1881;
    Object dama_1882;
    Object fa_1883;
    Object po_1884;
    Object cla_1885;
    Object cac_1886;
    Object cac2_1887;
    Object an_1888;

    void liga(Tudo t) {
        m_palco = t.palco;
        m_golpes_pecas = t.golpes_pecas;
        m_golpes_vidro = t.golpes_vidro;
        m_golpes_dama = t.golpes_dama;
        m_mundo = t.mundo;
        m_poses = t.poses;
        m_comum = t.comum;
    }
    void inicia() {
        inicio0();
        inicio1();
    }

    private static final class Q3865 {
        Object eu_;
        Jo P_1894;
        Jo U_1895;
        Jo M_1896;
        Fn r_1897;
        Fn rr_1898;
        Arr K_1901;
        Arr Q_1902;
        double lado_1908;
        V3 H_1918;
    }

    private static final class Q3872 {
        Object eu_;
        double t_1937;
        Jo e_1938;
        Jo P_1939;
        Jo U_1940;
        String ver_1941;
        V3 p_1942;
        boolean inv_1943;
        double cor_1944;
        Object s_1945;
        double yaw_1947;
        double y2_1948;
        double sum_1950;
        double res_1951;
        double q_1952;
        Jo I_1953;
        double pr_1954;
        double ol_1955;
        double b_1956;
        double d_1957;
        double k_1958;
        double l_1959;
        double q_1960;
    }

    Object path_3860() {
return this.EN_1857.clone();
    }

    Arr depois_3864() {
return new Arr();
    }

    Object monta_3865(Jo P_1894p) {
final Q3865 q3865 = new Q3865();
q3865.eu_ = null;
q3865.P_1894 = P_1894p;
this.monta_3865_1(q3865);
this.monta_3865_2(q3865);
this.monta_3865_3(q3865);
return null;
    }

    Object estado_3866(double t_1924, Jo e_1925) {
final V3 p_1926 = this.ponto_4231(t_1924);
p13.pd(e_1925, 0.);
p14.pd(e_1925, 0.);
p15.pd(e_1925, 0.);
p16.pd(e_1925, 0.);
Js.nada((V3) (p17.p(e_1925, p_1926)));
return null;
    }

    Jo camera_3867(double t_1927, Jo e_1928, double k_1929) {
final V3 p_1930 = this.ponto_4231(t_1927);
final double c_1931 = (this.m_mundo.su_3624((t_1927 - this.SUM_1855) / 0.6)) * ((1. - (this.m_mundo.su_3624((((t_1927 - this.BATE_1865) - 0.5)) / 1.))));
final double b_1932 = (t_1927 > this.BATE_1865) ? (Js.exp((-(t_1927 - this.BATE_1865)) * 5.)) : 0.;
return new Jo(F13, this.m_golpes_pecas.v_3720(p_1930.x, 1.62, p_1930.z), (this.EN_1857.clone()).setY(1.25), (Object) ((4.4 - ((0.9 * k_1929) * ((1. - (this.m_mundo.su_3624((t_1927 - this.SUM_1855) / 0.4)))))) + ((0.5 * c_1931) * k_1929)), (Object) (1.35), (Object) (0.35 + ((0.35 * c_1931) * k_1929)), (Object) (1.), (Object) (70. + (k_1929 * ((((7. * c_1931) * ((1. - (this.m_mundo.su_3624((t_1927 - this.PARA_1864) / 0.4))))) - (6. * b_1932))))));
    }

    Jo olhos_3868(Object t_1933) {
return new Jo(F14, (this.EN_1857.clone()).setY(1.4));
    }

    Jo contra_3869(double t_1934) {
final V3 p_1935 = this.ponto_4231(t_1934);
return new Jo(F15, (t_1934 < 3.6) ? (this.m_golpes_pecas.v_3720(this.m_palco.mx_3673(0., 4., this.m_mundo.su_3624((t_1934 - this.SUM_1855) / 1.)), 1.1, this.m_palco.mx_3673(0., 4., this.m_mundo.su_3624((t_1934 - this.SUM_1855) / 1.4)))) : (this.m_golpes_pecas.v_3720(this.m_palco.mx_3673(4., 6., this.m_mundo.su_3624((t_1934 - 3.6) / 0.8)), 1.1, this.m_palco.mx_3673(4., 10., this.m_mundo.su_3624((t_1934 - 3.6) / 0.8)))), (Object) (4.6), (Object) (1.3), (Object) (0.5), (Object) (1000000000.), (Object) (2.), (Object) (70.));
    }

    V3 foco_3870() {
return this.m_golpes_pecas.v_3720(3., 1., 8.);
    }

    double tremor_3871(double t_1936) {
return (t_1936 > this.BATE_1865) ? (0.1 * (Js.exp((-(t_1936 - this.BATE_1865)) * 9.))) : 0.;
    }

    Object quadro_3872(double t_1937p, Jo e_1938p, Jo P_1939p) {
final Q3872 q3872 = new Q3872();
q3872.eu_ = null;
q3872.t_1937 = t_1937p;
q3872.e_1938 = e_1938p;
q3872.P_1939 = P_1939p;
this.quadro_3872_1(q3872);
this.quadro_3872_2(q3872);
this.quadro_3872_3(q3872);
return null;
    }

    double sobeY_4230(double t_1890) {
return this.m_palco.mx_3673(-0.15, 2.35, this.m_mundo.su_3624((((t_1890 - this.INI_1854) - 0.12)) / (((this.SUM_1855 - this.INI_1854) - 0.1))));
    }

    V3 ponto_4231(double t_1874) {
return this.cur_1861.getPointAt(this.m_palco.cl_3672((this.and_4343(t_1874)) / this.LEN_1862, (Object) null, (Object) null));
    }

    double rumo_4232(double t_1876) {
final V3 d_1877 = this.cur_1861.getTangentAt(this.m_palco.cl_3672((this.and_4343(t_1876)) / this.LEN_1862, (Object) (0.), (Object) (0.985)));
return Js.atan2(d_1877.x, d_1877.z);
    }

    Jo corrida_4234(Object t_1961, Object k_1962) {
final double a_1963 = (Js.n(t_1961)) * 13.4;
final Tudo.LArr_O q_1964 = (s_1965) -> {
return new Arr((Object) ((Js.n(s_1965)) * 1.9), (Object) (((Math.max(0., Js.sin(a_1963 + ((((Js.n(s_1965)) > 0.) ? 0. : Math.PI))))) * 3.8) * (Js.n(k_1962))), (Object) ((((Js.cos(a_1963 + ((((Js.n(s_1965)) > 0.) ? 0. : Math.PI)))) * 6.6) * (Js.n(k_1962))) + 0.5));
};
final double w_1966 = ((Js.sin(a_1963)) * 20.) * (Js.n(k_1962));
return new Jo().copiaDe(this.m_comum.BASE_284).com("hip", new Arr((Object) (0.), (Object) (11.5 - ((0.5 * (Js.n(k_1962))) * (Math.abs(Js.cos(a_1963))))), (Object) (0.))).com("fr", q_1964.c((Object) (-1.))).com("fl", q_1964.c((Object) (1.))).com("lean", (Object) (20. * (Js.n(k_1962)))).com("ra", new Arr((Object) (34.), (Object) ((-64.) + w_1966))).com("la", new Arr((Object) (-34.), (Object) ((-64.) - w_1966))).com("re", (Object) (0.3)).com("le", (Object) (0.3)).com("hp", (Object) ((-8.) * (Js.n(k_1962)))).com("cy", (Object) ((5. * (Js.n(k_1962))) * (Js.sin(a_1963))));
    }

    double lerpA_4235(double a_1967, double b_1968, double k_1969) {
double d_1970 = b_1968 - a_1967;
d_1970 = Js.atan2(Js.sin(d_1970), Js.cos(d_1970));
return a_1967 + (d_1970 * k_1969);
    }

    double and_4343(double t_1867) {
final double q_1868 = t_1867 - this.SUM_1855;
final double a_1869 = 0.18;
double s_1870 = (q_1868 <= 0.) ? 0. : ((q_1868 < a_1869) ? (((this.VEL_1856 * q_1868) * q_1868) / (2. * a_1869)) : (this.VEL_1856 * ((q_1868 - (a_1869 / 2.)))));
final double fimm_1871 = this.LEN_1862 - 0.9;
if ((s_1870 > fimm_1871)) {
final double e_1872 = s_1870 - fimm_1871;
s_1870 = fimm_1871 + (0.9 * ((1. - (Js.exp((-e_1872) / 0.9)))));
}
return Math.min(s_1870, this.LEN_1862);
    }

    private Object monta_3865_1(final Q3865 q3865) {

q3865.U_1895 = (Jo) (p10.g(q3865.P_1894));
q3865.M_1896 = (Jo) (p11.g(q3865.P_1894));
q3865.r_1897 = this.m_mundo.semente_3622((Object) (5.));
q3865.rr_1898 = ((Fn) (eu4229, a4229) -> {
final Object a_1899 = Js.arg(a4229, 0);
final Object b_1900 = Js.arg(a4229, 1);
return Js.soma(a_1899, (Object) ((((Js.n(b_1900)) - (Js.n(a_1899)))) * (Js.n(Js.ch(q3865.r_1897)))));
});
this.m_golpes_dama.lugar_3851(q3865.U_1895);
this.dama_1882 = Js.novo(this.m_golpes_dama.Dama_1673, q3865.P_1894);
q3865.K_1901 = new Arr();
q3865.Q_1902 = new Arr();
{
double i_1903 = 0.;
for (; (i_1903 < 170.); i_1903 = i_1903 + 1.) {
final double t_1904 = (this.INI_1854 + 0.15) + ((((this.SUM_1855 - this.INI_1854) - 0.1)) * (i_1903 / 170.));
final double a_1905 = (Js.n(Js.ch(q3865.r_1897))) * this.m_golpes_pecas.TAU_976;
final double y_1906 = this.sobeY_4230(t_1904);
final double R_1907 = Js.n(Js.ch(q3865.rr_1898, (Object) (0.2), (Object) (0.42)));
q3865.K_1901.push(new Jo(F7, this.m_golpes_pecas.v_3720((Js.cos(a_1905)) * R_1907, Math.max(0.05, y_1906 + (Js.n(Js.ch(q3865.rr_1898, (Object) (-0.08), (Object) (0.08))))), ((Js.sin(a_1905)) * R_1907) * 0.7), this.m_golpes_pecas.v_3720((Js.cos(a_1905)) * (Js.n(Js.ch(q3865.rr_1898, (Object) (0.2), (Object) (1.3)))), Js.n(Js.ch(q3865.rr_1898, (Object) (0.2), (Object) (1.5))), (Js.sin(a_1905)) * (Js.n(Js.ch(q3865.rr_1898, (Object) (0.2), (Object) (1.3))))), (Object) (Js.n(Js.ch(q3865.rr_1898, (Object) (0.006), (Object) (0.017)))), (Object) (t_1904), (Object) (Js.n(Js.ch(q3865.rr_1898, (Object) (0.3), (Object) (0.8)))), (Object) (-0.6), (Object) (0.5), (Object) (((i_1903 % 5.) == 0.) ? 2. : 3.)));
}
}
q3865.lado_1908 = 1.;
return Js.SEGUE;
    }

    private Object monta_3865_2(final Q3865 q3865) {

{
double t_1909 = this.SUM_1855 + 0.1;
for (; (t_1909 < this.PARA_1864); t_1909 = t_1909 + 0.235) {
q3865.lado_1908 = -q3865.lado_1908;
final V3 p_1910 = this.ponto_4231(t_1909);
final double y_1911 = this.rumo_4232(t_1909);
final double fx_1912 = Js.sin(y_1911);
final double fz_1913 = Js.cos(y_1911);
final V3 q_1914 = this.m_golpes_pecas.v_3720(p_1910.x + ((fz_1913 * 0.14) * q3865.lado_1908), 0.02, p_1910.z - ((fx_1912 * 0.14) * q3865.lado_1908));
{
double i_1915 = 0.;
for (; (i_1915 < 4.); i_1915 = i_1915 + 1.) {
q3865.Q_1902.push(new Jo(F8, (q_1914.clone()).add(this.m_golpes_pecas.v_3720(Js.n(Js.ch(q3865.rr_1898, (Object) (-0.1), (Object) (0.1))), 0., Js.n(Js.ch(q3865.rr_1898, (Object) (-0.1), (Object) (0.1))))), this.m_golpes_pecas.v_3720(((-fx_1912) * (Js.n(Js.ch(q3865.rr_1898, (Object) (0.3), (Object) (1.3))))) + (Js.n(Js.ch(q3865.rr_1898, (Object) (-0.3), (Object) (0.3)))), Js.n(Js.ch(q3865.rr_1898, (Object) (0.2), (Object) (0.5))), ((-fz_1913) * (Js.n(Js.ch(q3865.rr_1898, (Object) (0.3), (Object) (1.3))))) + (Js.n(Js.ch(q3865.rr_1898, (Object) (-0.3), (Object) (0.3))))), (Object) (Js.n(Js.ch(q3865.rr_1898, (Object) (0.05), (Object) (0.12)))), (Object) (t_1909 + (0.01 * i_1915)), (Object) (Js.n(Js.ch(q3865.rr_1898, (Object) (0.35), (Object) (0.6)))), new Arr((Object) (Js.n(Js.ch(q3865.r_1897))), (Object) (Js.n(Js.ch(q3865.r_1897))), (Object) (Js.n(Js.ch(q3865.r_1897))))));
}
}
{
double i_1916 = 0.;
for (; (i_1916 < 5.); i_1916 = i_1916 + 1.) {
final double h_1917 = Js.n(Js.ch(q3865.rr_1898, (Object) (0.1), (Object) (1.5)));
q3865.K_1901.push(new Jo(F7, this.m_golpes_pecas.v_3720(p_1910.x + (Js.n(Js.ch(q3865.rr_1898, (Object) (-0.2), (Object) (0.2)))), h_1917, p_1910.z + (Js.n(Js.ch(q3865.rr_1898, (Object) (-0.2), (Object) (0.2))))), this.m_golpes_pecas.v_3720((-fx_1912) * (Js.n(Js.ch(q3865.rr_1898, (Object) (0.2), (Object) (1.)))), Js.n(Js.ch(q3865.rr_1898, (Object) (-0.1), (Object) (0.5))), (-fz_1913) * (Js.n(Js.ch(q3865.rr_1898, (Object) (0.2), (Object) (1.))))), (Object) (Js.n(Js.ch(q3865.rr_1898, (Object) (0.012), (Object) (0.026)))), (Object) (t_1909 + (Js.n(Js.ch(q3865.rr_1898, (Object) (0.), (Object) (0.14))))), (Object) (Js.n(Js.ch(q3865.rr_1898, (Object) (0.18), (Object) (0.5)))), (Object) (0.), (Object) (0.4), (Object) (((i_1916 % 3.) == 0.) ? 2. : 3.)));
}
}
}
}
q3865.H_1918 = this.m_golpes_pecas.v_3720(0.2, 1.25, 12.55);
{
double i_1919 = 0.;
for (; (i_1919 < 90.); i_1919 = i_1919 + 1.) {
final V3 d_1920 = this.m_golpes_pecas.cone_3798(q3865.r_1897, this.m_golpes_pecas.v_3720(0., 0.1, -1.), 1.3);
q3865.K_1901.push(new Jo(F7, q3865.H_1918.clone(), d_1920.multiplyScalar(Js.n(Js.ch(q3865.rr_1898, (Object) (3.), (Object) (13.)))), (Object) (Js.n(Js.ch(q3865.rr_1898, (Object) (0.01), (Object) (0.028)))), (Object) (this.BATE_1865 + (0.01 * (Js.n(Js.ch(q3865.r_1897))))), (Object) (Js.n(Js.ch(q3865.rr_1898, (Object) (0.2), (Object) (0.55)))), (Object) (7.), (Object) (1.2), (Object) (((i_1919 % 6.) == 0.) ? 2. : 0.)));
}
}
return Js.SEGUE;
    }

    private Object monta_3865_3(final Q3865 q3865) {

{
double i_1921 = 0.;
for (; (i_1921 < 26.); i_1921 = i_1921 + 1.) {
final double a_1922 = (Js.n(Js.ch(q3865.r_1897))) * this.m_golpes_pecas.TAU_976;
q3865.Q_1902.push(new Jo(F8, this.m_golpes_pecas.v_3720(this.EN_1857.x + ((Js.cos(a_1922)) * 0.3), 0.02, this.EN_1857.z + ((Js.sin(a_1922)) * 0.3)), this.m_golpes_pecas.v_3720((Js.cos(a_1922)) * (Js.n(Js.ch(q3865.rr_1898, (Object) (1.), (Object) (3.4)))), Js.n(Js.ch(q3865.rr_1898, (Object) (0.2), (Object) (0.8))), ((Js.sin(a_1922)) * (Js.n(Js.ch(q3865.rr_1898, (Object) (1.), (Object) (3.4))))) - 1.5), (Object) (Js.n(Js.ch(q3865.rr_1898, (Object) (0.1), (Object) (0.24)))), (Object) (this.BATE_1865 + 0.02), (Object) (Js.n(Js.ch(q3865.rr_1898, (Object) (0.45), (Object) (0.9)))), new Arr((Object) (Js.n(Js.ch(q3865.r_1897))), (Object) (Js.n(Js.ch(q3865.r_1897))), (Object) (Js.n(Js.ch(q3865.r_1897))))));
}
}
this.fa_1883 = Js.novo(this.m_golpes_pecas.Faiscas_1087, q3865.P_1894, q3865.K_1901);
this.po_1884 = Js.novo(this.m_golpes_pecas.Poeiras_1099, q3865.P_1894, q3865.Q_1902);
this.cla_1885 = Js.novo(this.m_golpes_pecas.Claroes_1105, q3865.P_1894, new Arr(new Jo(F9, q3865.H_1918, (Object) (0.9), (Object) (this.BATE_1865 - 0.01), (Object) (0.16), (Object) (0.8))));
this.cac_1886 = Js.novo(this.m_golpes_vidro.Cacos_1567, q3865.P_1894, new Jo(F10, (Object) (3.), (Object) (9.), (Object) (1.), (Object) (0.3), (Object) (0.8), (Object) (0.), (Object) (0.9), (Object) (2.6), (Object) (1.6), (Object) (3.), (Object) (7.), this.m_golpes_pecas.v_3720(0.25, 1., 13.55)));
this.cac2_1887 = Js.novo(this.m_golpes_vidro.Cacos_1567, q3865.P_1894, new Jo(F11, (Object) (3.), (Object) (21.), (Object) (2.), (Object) (0.45), ((Fn) (eu4233, a4233) -> {
final Object a_1923 = Js.arg(a4233, 0);
return (Object) ((p12.d(a_1923)) < (-0.2));
}), (Object) (0.75), (Object) (0.05), (Object) (0.7), (Object) (6.), (Object) (2.), (Object) (3.4), (Object) (9.), this.m_golpes_pecas.v_3720(0.2, 1.25, 12.9)));
this.an_1888 = Js.novo(this.m_golpes_vidro.AneisAr_1544, q3865.P_1894, new Arr(new Jo(F12, this.m_golpes_pecas.v_3720(0.2, 1.25, 12.35), this.m_golpes_pecas.v_3720(0., 0., 1.), (Object) (1.9), (Object) (this.BATE_1865), (Object) (0.4), (Object) (1.)), new Jo(F12, this.m_golpes_pecas.v_3720(0.2, 1.25, 11.4), this.m_golpes_pecas.v_3720(0., 0., 1.), (Object) (1.3), (Object) (this.BATE_1865 + 0.06), (Object) (0.4), (Object) (0.7)), new Jo(F12, this.m_golpes_pecas.v_3720(0., 1., 0.), this.m_golpes_pecas.v_3720(0., 1., 0.), (Object) (1.5), (Object) (this.INI_1854 + 0.2), (Object) (0.6), (Object) (0.8)), new Jo(F12, this.m_golpes_pecas.v_3720(0., 2.1, 0.), this.m_golpes_pecas.v_3720(0., 1., 0.), (Object) (1.2), (Object) (this.SUM_1855 - 0.12), (Object) (0.5), (Object) (0.8))));
return Js.SEGUE;
    }

    private Object quadro_3872_1(final Q3872 q3872) {

q3872.U_1940 = (Jo) (p18.g(q3872.P_1939));
q3872.ver_1941 = (String) (p19.g(this.m_palco.estado_564));
q3872.p_1942 = this.ponto_4231(q3872.t_1937);
q3872.inv_1943 = (q3872.t_1937 > this.SUM_1855) && (q3872.t_1937 < this.BATE_1865);
q3872.cor_1944 = (this.m_mundo.su_3624((((q3872.t_1937 - this.SUM_1855) - 0.12)) / 0.2)) * ((1. - (this.m_mundo.su_3624((((q3872.t_1937 - this.PARA_1864) + 0.28)) / 0.25))));
q3872.s_1945 = !((Js.b(p20.g(this.m_palco.estado_564)))) ? (this.m_poses.poseZ_3855(q3872.t_1937 * 20., (Object) (q3872.cor_1944))) : ((q3872.t_1937 < (this.SUM_1855 + 0.2)) ? (Js.ch(this.PO_1879, (Object) (q3872.t_1937))) : ((q3872.t_1937 > (this.PARA_1864 - 0.2)) ? (Js.ch(this.PB_1881, (Object) (q3872.t_1937))) : (this.m_palco.um_3666(true ? (this.corrida_4234((Object) (q3872.t_1937), (Object) (q3872.cor_1944))) : (new Jo())))));
q3872.yaw_1947 = (q3872.t_1937 < this.SUM_1855) ? 0. : ((this.m_palco.mx_3673(this.rumo_4232(q3872.t_1937), Math.PI, 0.)) * 1.);
q3872.y2_1948 = (q3872.t_1937 > (this.PARA_1864 - 0.5)) ? (this.lerpA_4235(this.rumo_4232(Math.min(q3872.t_1937, this.PARA_1864 - 0.1)), Js.atan2(this.EN_1857.x - q3872.p_1942.x, this.EN_1857.z - q3872.p_1942.z), this.m_mundo.su_3624((((q3872.t_1937 - this.PARA_1864) + 0.5)) / 0.45))) : ((q3872.t_1937 < (this.SUM_1855 + 0.2)) ? (this.lerpA_4235(0., this.rumo_4232(q3872.t_1937), this.m_mundo.su_3624((((q3872.t_1937 - this.SUM_1855) + 0.1)) / 0.3))) : (this.rumo_4232(q3872.t_1937)));
q3872.sum_1950 = (q3872.t_1937 < (this.INI_1854 + 0.1)) ? (-99.) : ((q3872.t_1937 < (this.SUM_1855 + 0.1)) ? (this.sobeY_4230(q3872.t_1937)) : ((q3872.t_1937 < (this.BATE_1865 - 0.02)) ? 9. : ((q3872.t_1937 < (this.BATE_1865 + 0.2)) ? (this.m_palco.mx_3673(2.3, -0.3, this.m_palco.eo_3675((((q3872.t_1937 - this.BATE_1865) + 0.02)) / 0.2, (Object) (1.6)))) : (-99.))));
q3872.res_1951 = (q3872.inv_1943 && ((Js.eq(q3872.ver_1941, "dono")) || (Js.eq(q3872.ver_1941, "rosto")))) ? 0.3 : (q3872.inv_1943 ? 0. : ((q3872.t_1937 < this.BATE_1865) ? (((0.25 * ((1. - (this.m_mundo.su_3624((q3872.t_1937 - this.SUM_1855) / 0.25))))) * (((Js.eq(q3872.ver_1941, "dono")) ? 1. : 1.))) + (((Js.eq(q3872.ver_1941, "dono")) ? (0.3 * (this.m_mundo.su_3624((q3872.t_1937 - this.SUM_1855) / 0.25))) : 0.))) : 0.));
return Js.SEGUE;
    }

    private Object quadro_3872_2(final Q3872 q3872) {

if (((p21.d(q3872.e_1938)) < 0.)) {
p22.c(this.dama_1882, (Object) (q3872.t_1937), new Jo(F16, q3872.s_1945, (Object) (q3872.p_1942.x), (Object) (q3872.p_1942.z), (Object) (q3872.y2_1948), (Object) (0.1 + (0.75 * q3872.cor_1944)), (Object) ((Js.b(p23.g(this.m_palco.estado_564))) ? (-99.) : q3872.sum_1950), (Object) ((Js.b(p24.g(this.m_palco.estado_564))) ? 0. : q3872.res_1951), (Object) ((q3872.t_1937 < this.SUM_1855) ? (0.5 * (this.m_mundo.su_3624((q3872.t_1937 - this.INI_1854) / 0.4))) : ((q3872.t_1937 > this.BATE_1865) ? (0.5 * (Js.exp((-(q3872.t_1937 - this.BATE_1865)) * 2.))) : 0.)), (Object) ((q3872.t_1937 < this.SUM_1855) ? (0.35 * (this.m_mundo.su_3624((q3872.t_1937 - this.INI_1854) / 0.5))) : 0.)));
}
p28.pd((Jo) (p27.g((Jo) (p26.g((Jo) (p25.g(this.dama_1882)))))), 0.38);
{
q3872.q_1952 = q3872.t_1937 - this.BATE_1865;
q3872.I_1953 = this.m_palco.inim_586;
if ((q3872.q_1952 < 0.)) {
q3872.pr_1954 = this.m_mundo.su_3624((((q3872.t_1937 - this.SUM_1855) - 0.1)) / 0.4);
q3872.ol_1955 = q3872.pr_1954 * (((1.05 * (Js.sin((q3872.t_1937 - this.SUM_1855) * 2.1))) + (0.25 * (Js.sin((q3872.t_1937 - this.SUM_1855) * 5.3)))));
q3872.b_1956 = Math.PI + (q3872.ol_1955 * 0.55);
this.m_palco.pose_3680(this.m_palco.inim_586, this.m_palco.um_3666(new Jo().copiaDe(this.m_golpes_dama.stand_3850(q3872.t_1937, 0.)).com("cy", (Object) (q3872.ol_1955 * 18.)).com("lean", (Object) (6. + (5. * q3872.pr_1954))).com("hp", (Object) ((4. * q3872.pr_1954) * (Js.sin(q3872.t_1937 * 3.))))));
this.m_palco.poe_3679(this.m_palco.inim_586, this.EN_1857.x, 0., this.EN_1857.z, q3872.b_1956);
} else {
q3872.d_1957 = 3.1 * ((1. - (Js.exp((-q3872.q_1952) * 3.6))));
q3872.k_1958 = Js.exp((-q3872.q_1952) * 4.);
q3872.l_1959 = this.m_mundo.su_3624((q3872.q_1952 - 0.9) / 0.6);
this.m_palco.pose_3680(this.m_palco.inim_586, this.m_palco.um_3666(new Jo().copiaDe(this.m_comum.BASE_284).com("hip", new Arr((Object) (0.), (Object) (11.6 - ((2.6 * (this.m_mundo.su_3624(q3872.q_1952 / 0.25))) * (1. - q3872.l_1959))), (Object) (0.))).com("fr", new Arr((Object) (-2.6), (Object) (0.), (Object) (3. - (2. * q3872.l_1959)))).com("fl", new Arr((Object) (2.6), (Object) (1.6 * q3872.k_1958), (Object) ((-4.5) + (3. * q3872.l_1959)))).com("lean", (Object) (((44. * (this.m_mundo.su_3624(q3872.q_1952 / 0.1))) * (1. - q3872.l_1959)) + 6.)).com("ra", new Arr((Object) (40.), (Object) (this.m_palco.mx_3673(20., -60., this.m_mundo.su_3624(q3872.q_1952 / 0.7))))).com("la", new Arr((Object) (-40.), (Object) (this.m_palco.mx_3673(26., -60., this.m_mundo.su_3624(q3872.q_1952 / 0.7))))).com("hp", (Object) ((-34.) * q3872.k_1958))));
this.m_palco.poe_3679(this.m_palco.inim_586, this.EN_1857.x, 0., this.EN_1857.z - q3872.d_1957, Math.PI);
}
}
p29.c(this.fa_1883, (Object) (q3872.t_1937));
p30.c(this.po_1884, (Object) (q3872.t_1937));
p31.c(this.cla_1885, (Object) (q3872.t_1937));
p32.c(this.cac_1886, (Object) ((q3872.t_1937 - this.BATE_1865) + 0.02));
p33.c(this.cac2_1887, (Object) (q3872.t_1937 - this.BATE_1865));
p34.c(this.an_1888, (Object) (q3872.t_1937));
p36.pd((Jo) (p35.g(q3872.U_1940)), 0.);
q3872.q_1960 = q3872.t_1937 - this.BATE_1865;
return Js.SEGUE;
    }

    private Object quadro_3872_3(final Q3872 q3872) {

Js.nada(((V3) (p38.g((Jo) (p37.g(q3872.U_1940))))).copy((q3872.q_1960 > (-0.05)) ? (this.m_golpes_pecas.v_3720(0.2, 1.3, 12.7)) : (this.m_golpes_pecas.v_3720(0., Math.max(0.2, this.sobeY_4230(q3872.t_1937)), 0.3))));
p40.pd((Jo) (p39.g(q3872.U_1940)), 0.3);
p42.pd((Jo) (p41.g(q3872.U_1940)), (q3872.q_1960 > (-0.05)) ? 6. : 2.6);
p44.pd((Jo) (p43.g(q3872.U_1940)), (q3872.q_1960 > 0.) ? (0.5 * (Js.exp((-q3872.q_1960) * 8.))) : ((0.22 * (this.m_mundo.su_3624((q3872.t_1937 - this.INI_1854) / 0.2))) * ((1. - (this.m_mundo.su_3624((((q3872.t_1937 - this.SUM_1855) + 0.1)) / 0.2))))));
this.m_palco.f_3697(new Arr((Object) (0.9), (Object) (0.97), (Object) (1.)), 0.12, 2., q3872.q_1960 * 20.);
if (((q3872.q_1960 > 0.) && (q3872.q_1960 < 0.3))) {
this.m_palco.f_3696(this.m_golpes_pecas.v_3720(0.2, 1.2, 12.3), 3.4, 0.5 * ((1. - (q3872.q_1960 / 0.3))), 2., (Object) ((this.m_palco.eo_3675(q3872.q_1960 / 0.3, (Object) (2.))) * 0.9), (Object) (0.2));
}
return Js.SEGUE;
    }

    private void inicio0() {
{
this.C_1849 = this.m_golpes_pecas.Cla_1021;
this.V_1850 = this.m_golpes_vidro.Vid_1604;
this.D_1851 = this.m_golpes_dama.Da_1706;
this.TAU_1853 = Js.n(p7.g(this.C_1849));
}
{
this.INI_1854 = 0.3;
this.SUM_1855 = 1.05;
this.VEL_1856 = 5.612 * 1.4;
this.EN_1857 = this.m_golpes_pecas.v_3720(0.2, 0., 12.);
this.FIM_1858 = 7.6;
}
{
this.PT_1859 = (new Arr(new Arr((Object) (0.), (Object) (0.)), new Arr((Object) (1.2), (Object) (0.8)), new Arr((Object) (4.6), (Object) (3.4)), new Arr((Object) (7.2), (Object) (7.4)), new Arr((Object) (7.7), (Object) (12.)), new Arr((Object) (5.6), (Object) (16.4)), new Arr((Object) (2.6), (Object) (17.4)), new Arr((Object) (0.9), (Object) (15.6)), new Arr((Object) (0.25), (Object) (13.55)))).map(((Fn) (eu3859, a3859) -> {
final Object p_1860 = Js.arg(a3859, 0);
return this.m_golpes_pecas.v_3720(Js.n(Js.get(p_1860, 0.)), 0., Js.n(Js.get(p_1860, 1.)));
}));
this.cur_1861 = new Curva(this.PT_1859, (Object) (false), "centripetal");
this.LEN_1862 = this.cur_1861.getLength();
this.DUR_1863 = this.LEN_1862 / this.VEL_1856;
}
{
this.PARA_1864 = (this.SUM_1855 + this.DUR_1863) + 0.18;
this.BATE_1865 = this.PARA_1864 + 0.55;
}
{
this.P0_1878 = this.m_golpes_dama.PAR_1687;
this.PO_1879 = this.m_golpes_pecas.chaves_3800(new Arr(new Jo().com("t", (Object) (0.)).copiaDe(this.P0_1878), new Jo().com("t", (Object) (this.INI_1854 * 20.)).copiaDe(this.P0_1878), new Jo(F0, (Object) (12.), new Arr((Object) (0.), (Object) (11.4), (Object) (0.)), new Arr((Object) (-2.), (Object) (0.), (Object) (1.6)), new Arr((Object) (2.), (Object) (0.), (Object) (-1.8)), (Object) (4.), new Arr((Object) (-32.), (Object) (-34.)), new Arr((Object) (32.), (Object) (-30.)), (Object) (0.5), (Object) (0.5), (Object) (10.), "inout"), new Jo(F0, (Object) ((this.SUM_1855 * 20.) - 1.), new Arr((Object) (0.), (Object) (11.9), (Object) (0.)), new Arr((Object) (-2.), (Object) (0.), (Object) (1.6)), new Arr((Object) (2.), (Object) (0.), (Object) (-1.8)), (Object) (-5.), new Arr((Object) (26.), (Object) (52.)), new Arr((Object) (-26.), (Object) (52.)), (Object) (0.), (Object) (0.), (Object) (-12.), "inout"), new Jo(F1, (Object) ((this.SUM_1855 * 20.) + 3.), new Arr((Object) (0.), (Object) (10.9), (Object) (0.6)), new Arr((Object) (-2.), (Object) (0.), (Object) (-4.)), new Arr((Object) (2.), (Object) (0.), (Object) (3.6)), (Object) (16.), new Arr((Object) (40.), (Object) (-50.)), new Arr((Object) (-40.), (Object) (-50.)), (Object) (-4.), "inout")));
}
{
this.B_1880 = this.BATE_1865 * 20.;
this.PB_1881 = this.m_golpes_pecas.chaves_3800(new Arr(new Jo().com("t", (Object) ((this.PARA_1864 * 20.) - 4.)).copiaDe(this.P0_1878).com("lean", (Object) (8.)), new Jo(F2, (Object) (this.B_1880 - 5.), new Arr((Object) (0.), (Object) (10.6), (Object) (-1.4)), new Arr((Object) (-2.4), (Object) (0.), (Object) (-4.6)), new Arr((Object) (2.4), (Object) (0.), (Object) (2.6)), (Object) (-6.), (Object) (34.), new Arr((Object) (66.), (Object) (-6.)), new Arr((Object) (-10.), (Object) (8.)), (Object) (0.9), (Object) (0.), "inout"), new Jo(F3, (Object) (this.B_1880 - 0.6), new Arr((Object) (0.), (Object) (10.2), (Object) (2.4)), new Arr((Object) (-2.6), (Object) (0.), (Object) (-4.6)), new Arr((Object) (2.4), (Object) (0.), (Object) (6.)), (Object) (16.), (Object) (-26.), new Arr((Object) (-22.), (Object) (4.)), new Arr((Object) (-58.), (Object) (-40.)), (Object) (0.), (Object) (1.12), (Object) (-4.), "in"), new Jo(F3, (Object) (this.B_1880 + 7.), new Arr((Object) (0.), (Object) (10.1), (Object) (2.5)), new Arr((Object) (-2.6), (Object) (0.), (Object) (-4.6)), new Arr((Object) (2.4), (Object) (0.), (Object) (6.)), (Object) (18.), (Object) (-28.), new Arr((Object) (-24.), (Object) (2.)), new Arr((Object) (-60.), (Object) (-42.)), (Object) (0.), (Object) (1.08), (Object) (-4.), "inout"), new Jo().com("t", (Object) (this.B_1880 + 26.)).copiaDe(this.P0_1878).com("ease", "inout"), new Jo().com("t", (Object) (this.B_1880 + 60.)).copiaDe(this.P0_1878).com("ra", new Arr((Object) (22.), (Object) (-74.))).com("ease", "inout")));
}
    }

    private void inicio1() {
{
Js.n(p8.c(this.m_palco.Golpes_566, new Jo().copiaDe((Jo) (p9.g(this.D_1851))).com("id", "z").com("nome", "Z").com("tecla", "véu de refração").com("rival", new Jo(F4, "rival", ((Fn) (e_, a_) -> this.path_3860()))).com("FIM", (Object) (this.FIM_1858)).com("ceuU", this.m_golpes_dama.ceuU_3852()).com("volU", this.m_golpes_pecas.volU_3794()).com("bloom", (Object) (0.3)).com("marcas", new Arr(new Arr((Object) (this.INI_1854), "A onda sobe"), new Arr((Object) (this.SUM_1855), "Sumiu: 5 s, 40% mais rápida"), new Arr((Object) (this.BATE_1865), "Ataca e reaparece"))).com("aquece", new Arr((Object) (0.8), (Object) (2.), (Object) (this.BATE_1865 + 0.05))).com("nota", new Jo(F5, "Uma onda de vidro sobe pelo corpo dela e, por onde passa, ela deixa de existir. Na câmera Dama Astral sobra um contorno bem fraco, pra quem joga não se perder. Em Inimigo e em Livre ela some 100%: só dá pra ver a poeira e o brilho de cada passo. O golpe invisível sai com dano bônus, empurra de leve e encerra o véu.")).acesso("sons", ((Fn) (eu3861, a3861) -> {
return new Arr(Js.junta(new Arr("z_veu", (Object) (this.INI_1854), (Object) (1.), (Object) (this.SUM_1855), (Object) (0.75)), new Arr("z_some", (Object) (this.SUM_1855 - 0.01), (Object) (1.)), new Arr("z_vulto", (Object) (this.SUM_1855), (Object) (1.), (Object) (this.PARA_1864), (Object) (3.76)), Js.esp(Js.from(new Jo(F6, (Object) (Math.max(0., Math.ceil((((this.PARA_1864 - this.SUM_1855) - 0.1)) / 0.235)))), ((Fn) (eu3862, a3862) -> {
final Object __1891 = Js.arg(a3862, 0);
final Object i_1892 = Js.arg(a3862, 1);
return new Arr(("z_passo_") + Js.s((((Js.n(i_1892)) % 6.) + 1.)), (Object) ((this.SUM_1855 + 0.1) + (0.235 * (Js.n(i_1892)))), (Object) ((Js.b((Js.n(i_1892)) % 2.)) ? 0.8 : 1.));
}))), new Arr("z_arma", (Object) (this.PARA_1864), (Object) (1.), (Object) (this.BATE_1865), (Object) (0.55)), new Arr("z_bate", (Object) (this.BATE_1865 - 0.01), (Object) (1.)), new Arr("z_arrasta", (Object) (this.BATE_1865 + 0.12), (Object) (1.))));
}), null).acesso("sons", null, ((Fn) (eu3863, a3863) -> {
final Object __1893 = Js.arg(a3863, 0);
return null;
})).com("depois", ((Fn) (e_, a_) -> this.depois_3864())).com("monta", ((Fn) (e_, a_) -> this.monta_3865((Jo) (Js.arg(a_, 0))))).com("estado", ((Fn) (e_, a_) -> this.estado_3866(Js.n(Js.arg(a_, 0)),(Jo) (Js.arg(a_, 1))))).com("camera", ((Fn) (e_, a_) -> this.camera_3867(Js.n(Js.arg(a_, 0)),(Jo) (Js.arg(a_, 1)),Js.n(Js.arg(a_, 2))))).com("olhos", ((Fn) (e_, a_) -> this.olhos_3868(Js.arg(a_, 0)))).com("contra", ((Fn) (e_, a_) -> this.contra_3869(Js.n(Js.arg(a_, 0))))).com("orbL", new Arr((Object) (-2.), (Object) (0.34), (Object) (17.))).com("foco", ((Fn) (e_, a_) -> this.foco_3870())).com("tremor", ((Fn) (e_, a_) -> (Object) (this.tremor_3871(Js.n(Js.arg(a_, 0)))))).com("quadro", ((Fn) (e_, a_) -> this.quadro_3872(Js.n(Js.arg(a_, 0)),(Jo) (Js.arg(a_, 1)),(Jo) (Js.arg(a_, 2)))))));
}
    }
}
